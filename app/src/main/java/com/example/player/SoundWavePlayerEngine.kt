package com.example.player

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaMetadataRetriever
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.OpenableColumns
import android.util.Log
import com.example.data.local.DownloadedTrackDao
import com.example.data.local.DownloadedTrackEntity
import com.example.data.spotify.SpotifyRepository
import com.example.model.AudioQuality
import com.example.model.RepeatMode
import com.example.model.Track
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.math.abs

private const val PLAYER_TAG = "SoundWavePlayer"

data class PlaybackState(
    val currentTrack: Track? = null,
    val queue: List<Track> = emptyList(),
    val queueTitle: String = "SoundWave Radio",
    val currentIndex: Int = -1,
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val shuffleEnabled: Boolean = false,
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val isPlayingOfflineFile: Boolean = false,
    val isFullLength: Boolean = false,
    val playSessionToken: Long = 0L,
    val errorMessage: String? = null
)

/**
 * 100% native full-length audio playback & offline download engine powered by Android MediaPlayer.
 * Streams full-length 320kbps JioSaavn AAC/MP4, Audius 320kbps MP3, Internet Archive full MP3,
 * and device-imported full songs cleanly from 0:00 to the exact end with zero login prompts.
 */
class SoundWavePlayerEngine(
    context: Context,
    private val downloadDao: DownloadedTrackDao,
    private val spotifyRepository: SpotifyRepository
) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val offlineDir = File(appContext.filesDir, "offline_audio").apply { mkdirs() }

    private val _playbackState = MutableStateFlow(PlaybackState())
    val playbackState: StateFlow<PlaybackState> = _playbackState.asStateFlow()

    private val _downloadingProgress = MutableStateFlow<Map<String, Float>>(emptyMap())
    val downloadingProgress: StateFlow<Map<String, Float>> = _downloadingProgress.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private var isPrepared: Boolean = false
    private var playbackJob: Job? = null
    private var progressJob: Job? = null

    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private var focusRequest: AudioFocusRequest? = null
    private var resumeOnFocusGain = false

    private val audioFocusListener = AudioManager.OnAudioFocusChangeListener { change ->
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS -> {
                resumeOnFocusGain = false
                pausePlayback()
            }
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> {
                resumeOnFocusGain = _playbackState.value.isPlaying
                pausePlayback()
            }
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> {
                runCatching { mediaPlayer?.setVolume(0.25f, 0.25f) }
            }
            AudioManager.AUDIOFOCUS_GAIN -> {
                runCatching { mediaPlayer?.setVolume(1.0f, 1.0f) }
                if (resumeOnFocusGain) {
                    resumeOnFocusGain = false
                    resumePlayback()
                }
            }
        }
    }

    private var onTrackStartedCallback: ((Track) -> Unit)? = null
    private var onTrackResolvedCallback: ((Track) -> Unit)? = null

    fun setOnTrackStartedListener(listener: (Track) -> Unit) {
        onTrackStartedCallback = listener
    }

    fun setOnTrackResolvedListener(listener: (Track) -> Unit) {
        onTrackResolvedCallback = listener
    }

    fun playTrack(
        track: Track,
        queue: List<Track> = listOf(track),
        queueTitle: String = "SoundWave",
        offlineOnly: Boolean = false,
        autoSkipUnavailable: Boolean = false,
        remainingAutoSkips: Int = if (autoSkipUnavailable) 6 else 0
    ) {
        val effectiveQueue = if (queue.any { it.id == track.id }) queue else listOf(track) + queue
        val index = effectiveQueue.indexOfFirst { it.id == track.id }.coerceAtLeast(0)

        _playbackState.update {
            it.copy(
                currentTrack = track,
                queue = effectiveQueue,
                queueTitle = queueTitle,
                currentIndex = index,
                isBuffering = true,
                isPlaying = false,
                positionMs = 0L,
                durationMs = track.durationMs.coerceAtLeast(1_000L),
                isPlayingOfflineFile = false,
                isFullLength = track.isFullLengthStream,
                playSessionToken = it.playSessionToken + 1L,
                errorMessage = null
            )
        }
        startRealMusicPlayback(track, offlineOnly, remainingAutoSkips)
    }

    private fun startRealMusicPlayback(
        track: Track,
        offlineOnly: Boolean,
        remainingAutoSkips: Int = 0
    ) {
        releaseMediaPlayer()
        playbackJob?.cancel()
        playbackJob = scope.launch {
            try {
                val downloaded = withContext(Dispatchers.IO) { downloadDao.getById(track.id) }
                val offlineFile = downloaded?.localFilePath?.let { File(it) }
                val validExts = setOf("m4a", "mp3", "aac", "wav", "flac", "ogg", "opus")
                val validOfflineFile = offlineFile?.takeIf {
                    it.exists() && it.length() > 4096L && it.extension.lowercase() in validExts
                }

                if (validOfflineFile != null) {
                    prepareAndPlayDataSource(
                        dataSource = validOfflineFile.absolutePath,
                        resolvedTrack = track.copy(
                            coverUrl = track.coverUrl ?: downloaded.coverUrl,
                            isFullLengthStream = true
                        ),
                        isOffline = true,
                        offlineOnly = offlineOnly
                    )
                    return@launch
                }

                if (offlineOnly) {
                    _playbackState.update {
                        it.copy(
                            isBuffering = false,
                            isPlaying = false,
                            errorMessage = "Offline mode is active. Download or import \"${track.title}\" to play offline."
                        )
                    }
                    return@launch
                }

                // Resolve verified full-length audio stream (Audius 320kbps, Internet Archive MP3, or official YouTube Data API v3)
                val resolved = spotifyRepository.resolveRealAudioForTrack(track)
                if (resolved != track) {
                    onTrackResolvedCallback?.invoke(resolved)
                    _playbackState.update { state ->
                        if (state.currentTrack?.id == track.id) {
                            val updatedQueue = state.queue.map { if (it.id == track.id) resolved else it }
                            state.copy(
                                currentTrack = resolved,
                                queue = updatedQueue,
                                isFullLength = resolved.isFullLengthStream
                            )
                        } else {
                            state
                        }
                    }
                }

                val rawStreamUrl = resolved.previewUrl
                if (rawStreamUrl.isNullOrBlank()) {
                    val state = _playbackState.value
                    if (remainingAutoSkips > 0 && state.queue.size > 1 && state.currentIndex + 1 < state.queue.size) {
                        Log.i(PLAYER_TAG, "Auto-skipping unavailable track '${track.title}' to next playable song")
                        playNext(
                            offlineOnly = offlineOnly,
                            wrapAround = false,
                            remainingAutoSkips = remainingAutoSkips - 1
                        )
                        return@launch
                    }

                    _playbackState.update {
                        it.copy(
                            isBuffering = false,
                            isPlaying = false,
                            errorMessage = "Audio stream for \"${track.title}\" isn't available right now. Try another song or import it in Downloads."
                        )
                    }
                    return@launch
                }

                val finalStreamUrl = spotifyRepository.resolveFinalStreamUrl(rawStreamUrl)
                prepareAndPlayDataSource(
                    dataSource = finalStreamUrl,
                    resolvedTrack = resolved,
                    isOffline = false,
                    offlineOnly = offlineOnly
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(PLAYER_TAG, "Real music playback error for ${track.title}", e)
                releaseMediaPlayer()
                val state = _playbackState.value
                if (remainingAutoSkips > 0 && state.queue.size > 1 && state.currentIndex + 1 < state.queue.size) {
                    Log.i(PLAYER_TAG, "Auto-skipping failed stream '${track.title}' to next playable song")
                    playNext(
                        offlineOnly = offlineOnly,
                        wrapAround = false,
                        remainingAutoSkips = remainingAutoSkips - 1
                    )
                    return@launch
                }
                _playbackState.update {
                    it.copy(
                        isBuffering = false,
                        isPlaying = false,
                        errorMessage = "Playback failed for \"${track.title}\". Tap to retry."
                    )
                }
            }
        }
    }

    private suspend fun prepareAndPlayDataSource(
        dataSource: String,
        resolvedTrack: Track,
        isOffline: Boolean,
        offlineOnly: Boolean
    ) {
        val player = MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            setWakeMode(appContext, PowerManager.PARTIAL_WAKE_LOCK)
            if (dataSource.startsWith("http://", ignoreCase = true) ||
                dataSource.startsWith("https://", ignoreCase = true)
            ) {
                setDataSource(
                    appContext,
                    Uri.parse(dataSource),
                    mapOf(
                        "User-Agent" to "SoundWave/1.0 (Android)",
                        "Accept" to "audio/mpeg, audio/*;q=0.9, */*;q=0.5"
                    )
                )
            } else {
                setDataSource(dataSource)
            }
        }
        mediaPlayer = player
        isPrepared = false

        withTimeout(12_000L) {
            suspendCancellableCoroutine<Unit> { cont ->
                player.setOnPreparedListener {
                    if (cont.isActive) {
                        cont.resume(Unit)
                    }
                }
                player.setOnErrorListener { _, what, extra ->
                    Log.e(PLAYER_TAG, "MediaPlayer error what=$what extra=$extra for ${resolvedTrack.title}")
                    if (cont.isActive) {
                        cont.resumeWithException(IllegalStateException("Audio stream error ($what/$extra)"))
                    }
                    true
                }
                cont.invokeOnCancellation {
                    runCatching {
                        player.setOnPreparedListener(null)
                        player.setOnErrorListener(null)
                        player.setOnCompletionListener(null)
                        player.release()
                    }
                }
                player.prepareAsync()
            }
        }

        if (mediaPlayer !== player) {
            runCatching { player.release() }
            return
        }

        isPrepared = true
        val actualDurationMs = runCatching { player.duration.toLong() }
            .getOrDefault(0L)
            .takeIf { it > 0L } ?: resolvedTrack.durationMs.coerceAtLeast(30_000L)

        val trulyFullLength = actualDurationMs >= 45_000L || resolvedTrack.isFullLengthStream

        player.setOnCompletionListener {
            scope.launch {
                handleTrackCompleted(offlineOnly)
            }
        }

        // Request system audio focus & start foreground background-play service
        requestAudioFocus()
        SoundWavePlaybackService.startService(appContext)

        // Always start cleanly from 0:00
        runCatching { player.seekTo(0) }
        player.start()

        _playbackState.update {
            it.copy(
                currentTrack = resolvedTrack.copy(isFullLengthStream = trulyFullLength),
                isBuffering = false,
                isPlaying = true,
                positionMs = 0L,
                durationMs = actualDurationMs,
                isPlayingOfflineFile = isOffline,
                isFullLength = trulyFullLength,
                errorMessage = null
            )
        }
        onTrackStartedCallback?.invoke(resolvedTrack)
        startProgressPolling(resolvedTrack.id, actualDurationMs)
    }

    private fun startProgressPolling(trackId: String, fallbackDurationMs: Long) {
        progressJob?.cancel()
        progressJob = scope.launch {
            while (isActive) {
                val player = mediaPlayer
                if (player != null && isPrepared) {
                    val playing = runCatching { player.isPlaying }.getOrDefault(false)
                    if (playing) {
                        val pos = runCatching { player.currentPosition.toLong() }.getOrDefault(0L)
                        val dur = runCatching { player.duration.toLong() }
                            .getOrDefault(fallbackDurationMs)
                            .takeIf { it > 0L } ?: fallbackDurationMs
                        _playbackState.update { state ->
                            if (state.currentTrack?.id == trackId) {
                                state.copy(
                                    positionMs = pos.coerceIn(0L, dur),
                                    durationMs = dur,
                                    isPlaying = true
                                )
                            } else {
                                state
                            }
                        }
                    }
                }
                delay(200L)
            }
        }
    }

    private fun handleTrackCompleted(offlineOnly: Boolean) {
        val state = _playbackState.value
        val activeTrack = state.currentTrack ?: return
        when (state.repeatMode) {
            RepeatMode.ONE -> {
                val player = mediaPlayer
                if (player != null && isPrepared) {
                    runCatching {
                        player.seekTo(0)
                        player.start()
                        _playbackState.update { it.copy(isPlaying = true, positionMs = 0L) }
                    }.onFailure {
                        playTrack(activeTrack, state.queue, state.queueTitle, offlineOnly)
                    }
                } else {
                    playTrack(activeTrack, state.queue, state.queueTitle, offlineOnly)
                }
            }
            RepeatMode.ALL -> {
                playNext(offlineOnly = offlineOnly, wrapAround = true)
            }
            RepeatMode.OFF -> {
                if (state.currentIndex + 1 < state.queue.size || state.shuffleEnabled) {
                    playNext(offlineOnly = offlineOnly, wrapAround = false)
                } else {
                    _playbackState.update { it.copy(isPlaying = false, positionMs = it.durationMs) }
                }
            }
        }
    }

    fun togglePlayPause() {
        val state = _playbackState.value
        val player = mediaPlayer
        if (player == null || !isPrepared) {
            state.currentTrack?.let { playTrack(it, state.queue, state.queueTitle) }
            return
        }
        runCatching {
            if (player.isPlaying) {
                pausePlayback()
            } else {
                resumePlayback()
            }
        }.onFailure {
            state.currentTrack?.let { playTrack(it, state.queue, state.queueTitle) }
        }
    }

    fun pausePlayback() {
        val player = mediaPlayer ?: return
        if (!isPrepared) return
        runCatching {
            if (player.isPlaying) {
                player.pause()
            }
            _playbackState.update { it.copy(isPlaying = false) }
        }
    }

    fun resumePlayback() {
        val player = mediaPlayer
        if (player == null || !isPrepared) return
        requestAudioFocus()
        SoundWavePlaybackService.startService(appContext)
        runCatching {
            player.start()
            _playbackState.update { it.copy(isPlaying = true) }
        }
    }

    fun stopPlayback() {
        playbackJob?.cancel()
        playbackJob = null
        releaseMediaPlayer()
        abandonAudioFocus()
        _playbackState.update {
            it.copy(
                currentTrack = null,
                isPlaying = false,
                isBuffering = false,
                positionMs = 0L
            )
        }
    }

    private fun requestAudioFocus() {
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAcceptsDelayedFocusGain(true)
                    .setOnAudioFocusChangeListener(audioFocusListener)
                    .build()
                focusRequest = req
                audioManager.requestAudioFocus(req)
            } else {
                @Suppress("DEPRECATION")
                audioManager.requestAudioFocus(
                    audioFocusListener,
                    AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN
                )
            }
        }
    }

    private fun abandonAudioFocus() {
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                focusRequest?.let { audioManager.abandonAudioFocusRequest(it) }
                focusRequest = null
            } else {
                @Suppress("DEPRECATION")
                audioManager.abandonAudioFocus(audioFocusListener)
            }
        }
    }

    fun seekTo(positionMs: Long) {
        val state = _playbackState.value
        val clamped = positionMs.coerceIn(0L, state.durationMs.coerceAtLeast(1L))
        val player = mediaPlayer
        if (player != null && isPrepared) {
            runCatching { player.seekTo(clamped.toInt()) }
        }
        _playbackState.update { it.copy(positionMs = clamped) }
    }

    fun playNext(
        offlineOnly: Boolean = false,
        wrapAround: Boolean = true,
        remainingAutoSkips: Int = 5
    ) {
        val state = _playbackState.value
        if (state.queue.isEmpty()) return
        val nextIndex = if (state.shuffleEnabled && state.queue.size > 1) {
            val candidates = state.queue.indices.filter { it != state.currentIndex }
            candidates.random()
        } else {
            val candidate = state.currentIndex + 1
            if (candidate < state.queue.size) candidate else if (wrapAround) 0 else return
        }
        playTrack(
            track = state.queue[nextIndex],
            queue = state.queue,
            queueTitle = state.queueTitle,
            offlineOnly = offlineOnly,
            autoSkipUnavailable = remainingAutoSkips > 0,
            remainingAutoSkips = remainingAutoSkips
        )
    }

    fun playPrevious(offlineOnly: Boolean = false) {
        val state = _playbackState.value
        if (state.queue.isEmpty()) return
        if (state.positionMs > 4_000L) {
            seekTo(0L)
            return
        }
        val prevIndex = if (state.currentIndex > 0) state.currentIndex - 1 else state.queue.lastIndex
        playTrack(state.queue[prevIndex], state.queue, state.queueTitle, offlineOnly)
    }

    fun toggleShuffle() {
        _playbackState.update { it.copy(shuffleEnabled = !it.shuffleEnabled) }
    }

    fun cycleRepeatMode() {
        _playbackState.update {
            val next = when (it.repeatMode) {
                RepeatMode.OFF -> RepeatMode.ALL
                RepeatMode.ALL -> RepeatMode.ONE
                RepeatMode.ONE -> RepeatMode.OFF
            }
            it.copy(repeatMode = next)
        }
    }

    fun clearError() {
        _playbackState.update { it.copy(errorMessage = null) }
    }

    // --- ZERO-PERMISSION DEVICE FULL-SONG IMPORT (SAF OpenMultipleDocuments) ---

    suspend fun importLocalAudioFiles(uris: List<Uri>): Result<Int> = withContext(Dispatchers.IO) {
        try {
            var importedCount = 0
            val resolver = appContext.contentResolver
            for (uri in uris) {
                val displayName = queryDisplayName(uri) ?: "Song_${System.currentTimeMillis()}.mp3"
                val ext = displayName.substringAfterLast('.', "mp3")
                    .lowercase()
                    .takeIf { it in setOf("mp3", "m4a", "wav", "flac", "ogg", "aac", "opus") }
                    ?: "mp3"

                val trackId = "local_${abs((displayName + uri.toString()).hashCode())}"
                val targetFile = File(offlineDir, "$trackId.$ext")

                resolver.openInputStream(uri)?.use { input ->
                    FileOutputStream(targetFile).use { output ->
                        input.copyTo(output)
                        output.flush()
                    }
                } ?: continue

                if (targetFile.length() < 4096L) {
                    targetFile.delete()
                    continue
                }

                var metaTitle: String? = null
                var metaArtist: String? = null
                var metaAlbum: String? = null
                var metaDurationMs = 180_000L

                val retriever = MediaMetadataRetriever()
                try {
                    retriever.setDataSource(targetFile.absolutePath)
                    metaTitle = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_TITLE)
                    metaArtist = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ARTIST)
                    metaAlbum = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ALBUM)
                    metaDurationMs = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
                        ?.toLongOrNull()
                        ?.coerceAtLeast(1_000L)
                        ?: 180_000L
                } catch (_: Exception) {
                    // Use filename fallback
                } finally {
                    runCatching { retriever.release() }
                }

                val cleanTitle = metaTitle?.trim().takeUnless { it.isNullOrBlank() }
                    ?: displayName.substringBeforeLast('.').replace('_', ' ').trim()
                val cleanArtist = metaArtist?.trim().takeUnless { it.isNullOrBlank() } ?: "On Device"
                val cleanAlbum = metaAlbum?.trim().takeUnless { it.isNullOrBlank() } ?: "Local Library"

                downloadDao.insertDownload(
                    DownloadedTrackEntity(
                        trackId = trackId,
                        title = cleanTitle.take(120),
                        artist = cleanArtist.take(120),
                        album = cleanAlbum.take(120),
                        language = "Device",
                        durationMs = metaDurationMs,
                        accentHex = 0xFF1DB954L,
                        coverUrl = null,
                        localFilePath = targetFile.absolutePath,
                        fileSizeBytes = targetFile.length(),
                        qualityLabel = "Full Song"
                    )
                )
                importedCount++
            }
            Result.success(importedCount)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(PLAYER_TAG, "Local audio import failed", e)
            Result.failure(e)
        }
    }

    private fun queryDisplayName(uri: Uri): String? {
        return runCatching {
            appContext.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0) else null
                }
        }.getOrNull()
    }

    // --- REAL AUDIO OFFLINE DOWNLOAD MANAGER ---

    suspend fun downloadTrackForOffline(track: Track, quality: AudioQuality): Result<Unit> {
        if (_downloadingProgress.value.containsKey(track.id)) {
            return Result.success(Unit)
        }
        _downloadingProgress.update { it + (track.id to 0.08f) }
        return withContext(Dispatchers.IO) {
            try {
                val resolved = spotifyRepository.resolveRealAudioForTrack(track)
                val rawUrl = resolved.previewUrl
                    ?: return@withContext Result.failure(IllegalStateException("Real audio stream unavailable"))
                val streamUrl = spotifyRepository.resolveFinalStreamUrl(rawUrl)

                if (resolved != track) {
                    onTrackResolvedCallback?.invoke(resolved)
                }

                _downloadingProgress.update { it + (track.id to 0.22f) }

                val ext = if (streamUrl.contains(".mp3", ignoreCase = true) || resolved.isFullLengthStream) "mp3" else "m4a"
                val safeName = sanitizeFileName(resolved.id)
                val offlineFile = File(offlineDir, "$safeName.$ext")
                val tempFile = File(offlineDir, "$safeName.$ext.tmp")

                val request = Request.Builder().url(streamUrl).build()
                spotifyRepository.okHttp.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IllegalStateException("HTTP ${response.code} downloading audio")
                    }
                    val body = response.body ?: throw IllegalStateException("Empty audio body")
                    val totalBytes = body.contentLength().coerceAtLeast(1L)
                    body.byteStream().use { input ->
                        FileOutputStream(tempFile).use { output ->
                            val buffer = ByteArray(8192)
                            var copied = 0L
                            var read = input.read(buffer)
                            while (read != -1) {
                                output.write(buffer, 0, read)
                                copied += read
                                val pct = (0.25f + (copied.toFloat() / totalBytes.toFloat()) * 0.70f).coerceIn(0.25f, 0.95f)
                                _downloadingProgress.update { it + (track.id to pct) }
                                read = input.read(buffer)
                            }
                            output.flush()
                        }
                    }
                }

                if (offlineFile.exists()) offlineFile.delete()
                if (!tempFile.renameTo(offlineFile)) {
                    tempFile.copyTo(offlineFile, overwrite = true)
                    tempFile.delete()
                }

                downloadDao.insertDownload(
                    DownloadedTrackEntity(
                        trackId = resolved.id,
                        title = resolved.title,
                        artist = resolved.artist,
                        album = resolved.album,
                        language = resolved.language,
                        durationMs = resolved.durationMs,
                        accentHex = resolved.accentHex,
                        coverUrl = resolved.coverUrl,
                        localFilePath = offlineFile.absolutePath,
                        fileSizeBytes = offlineFile.length(),
                        qualityLabel = "Full • ${quality.label}"
                    )
                )
                _downloadingProgress.update { it - track.id }
                Result.success(Unit)
            } catch (e: CancellationException) {
                _downloadingProgress.update { it - track.id }
                throw e
            } catch (e: Exception) {
                Log.e(PLAYER_TAG, "Offline download failed for ${track.title}", e)
                _downloadingProgress.update { it - track.id }
                Result.failure(e)
            }
        }
    }

    suspend fun removeOfflineDownload(trackId: String) {
        withContext(Dispatchers.IO) {
            val existing = downloadDao.getById(trackId)
            existing?.localFilePath?.let { path ->
                runCatching { File(path).delete() }
            }
            downloadDao.deleteById(trackId)
        }
    }

    private fun releaseMediaPlayer() {
        progressJob?.cancel()
        progressJob = null
        isPrepared = false
        mediaPlayer?.let { player ->
            runCatching {
                player.setOnPreparedListener(null)
                player.setOnCompletionListener(null)
                player.setOnErrorListener(null)
                if (player.isPlaying) player.stop()
                player.reset()
                player.release()
            }
        }
        mediaPlayer = null
    }

    fun release() {
        playbackJob?.cancel()
        playbackJob = null
        releaseMediaPlayer()
        abandonAudioFocus()
        scope.cancel()
    }

    private fun sanitizeFileName(id: String): String =
        id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(64).ifBlank { "track" }
}
