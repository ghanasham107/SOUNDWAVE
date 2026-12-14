package com.example.viewmodel

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.IndianCreatorsCatalog
import com.example.data.catalog.RegionalHitsCatalog
import com.example.data.catalog.SpotifyMusicAppPlaylistsCatalog
import com.example.data.catalog.WorldCountriesCatalog
import com.example.data.firestore.SoundWaveFirestoreRepository
import com.example.data.local.DownloadedTrackDao
import com.example.data.local.DownloadedTrackEntity
import com.example.data.spotify.SpotifyConnectionStatus
import com.example.data.spotify.SpotifyRepository
import com.example.model.AudioQuality
import com.example.model.EditorialPlaylist
import com.example.model.LikedTrack
import com.example.model.PlayerUiConfig
import com.example.model.PlayerUiPreferences
import com.example.model.RecentPlayEntry
import com.example.model.SupportedLanguages
import com.example.model.Track
import com.example.model.UserPlaylist
import com.example.model.UserProfile
import com.example.player.PlaybackState
import com.example.player.SoundWavePlayerEngine
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

private const val VM_TAG = "SoundWaveVM"
private const val SEARCH_PREFS = "soundwave_search_history"
private const val TREND_SYNC_PREFS = "soundwave_trend_sync"
private const val KEY_LAST_TREND_SYNC_MS = "last_trend_sync_ms"
private const val AUTO_TREND_INTERVAL_MS = 15 * 60_000L
private const val RESUME_STALE_MS = 10 * 60_000L
private const val MAX_RECENT_SEARCHES = 15

class SoundWaveViewModel(
    appContext: Context,
    private val currentUserId: String,
    private val userDisplayName: String,
    private val userPhotoUrl: String?,
    private val firestoreRepository: SoundWaveFirestoreRepository,
    private val spotifyRepository: SpotifyRepository,
    private val downloadDao: DownloadedTrackDao,
    val playerEngine: SoundWavePlayerEngine
) : ViewModel() {

    private val appCtx = appContext.applicationContext
    private val searchPrefs = appCtx
        .getSharedPreferences(SEARCH_PREFS, Context.MODE_PRIVATE)
    private val trendSyncPrefs = appCtx
        .getSharedPreferences(TREND_SYNC_PREFS, Context.MODE_PRIVATE)
    private val searchHistoryKey = "recent_queries_$currentUserId"

    private val _playerUiConfig = MutableStateFlow(PlayerUiPreferences.load(appCtx))
    val playerUiConfig: StateFlow<PlayerUiConfig> = _playerUiConfig.asStateFlow()

    fun updatePlayerUiConfig(config: PlayerUiConfig) {
        _playerUiConfig.value = config
        PlayerUiPreferences.save(appCtx, config)
    }

    val profileState: StateFlow<UiState<UserProfile?>> =
        firestoreRepository.observeUserProfile(currentUserId)
            .map<UserProfile?, UiState<UserProfile?>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = unwrapFirestoreError(error)
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(VM_TAG, "Error observing profile", root)
                emit(UiState.Error(root.message ?: "Unable to sync profile"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = UiState.Loading
            )

    val likedTracks: StateFlow<List<LikedTrack>> =
        firestoreRepository.observeLikedTracks(currentUserId)
            .catch { error ->
                val firestoreError = unwrapFirestoreError(error)
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(VM_TAG, "Error observing liked tracks", firestoreError ?: error)
                emit(emptyList())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = emptyList()
            )

    val userPlaylists: StateFlow<List<UserPlaylist>> =
        firestoreRepository.observePlaylists(currentUserId)
            .catch { error ->
                val firestoreError = unwrapFirestoreError(error)
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(VM_TAG, "Error observing playlists", firestoreError ?: error)
                emit(emptyList())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = emptyList()
            )

    val recentlyPlayed: StateFlow<List<RecentPlayEntry>> =
        firestoreRepository.observeRecentlyPlayed(currentUserId)
            .catch { error ->
                val firestoreError = unwrapFirestoreError(error)
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(VM_TAG, "Error observing recently played", firestoreError ?: error)
                emit(emptyList())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = emptyList()
            )

    val downloadedTracks: StateFlow<List<DownloadedTrackEntity>> =
        downloadDao.observeDownloads()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = emptyList()
            )

    val playbackState: StateFlow<PlaybackState> = playerEngine.playbackState
    val downloadingProgress: StateFlow<Map<String, Float>> = playerEngine.downloadingProgress

    private val _catalogTracks = MutableStateFlow(RegionalHitsCatalog.ALL_TRACKS)
    val catalogTracks: StateFlow<List<Track>> = _catalogTracks.asStateFlow()

    private val _spotifyStatus = MutableStateFlow(spotifyRepository.currentOnlineStatus())
    val spotifyStatus: StateFlow<SpotifyConnectionStatus> = _spotifyStatus.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Track>>(emptyList())
    val searchResults: StateFlow<List<Track>> = _searchResults.asStateFlow()

    private val _recentSearches = MutableStateFlow(loadRecentSearches())
    val recentSearches: StateFlow<List<String>> = _recentSearches.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _isRefreshingTrends = MutableStateFlow(false)
    val isRefreshingTrends: StateFlow<Boolean> = _isRefreshingTrends.asStateFlow()

    private val _lastUpdatedLabel = MutableStateFlow(formatLastTrendSyncLabel())
    val lastUpdatedLabel: StateFlow<String> = _lastUpdatedLabel.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private var searchJob: Job? = null

    init {
        playerEngine.setOnTrackStartedListener { track ->
            viewModelScope.launch {
                firestoreRepository.recordRecentPlay(track)
            }
        }

        playerEngine.setOnTrackResolvedListener { resolved ->
            _catalogTracks.update { list ->
                val idx = list.indexOfFirst { it.id == resolved.id }
                if (idx >= 0) {
                    list.toMutableList().apply { this[idx] = resolved }
                } else {
                    list + resolved
                }
            }
        }

        viewModelScope.launch {
            firestoreRepository.ensureUserProfileExists(
                displayName = userDisplayName,
                photoUrl = userPhotoUrl
            )
        }

        // Load verified full-length trending, Phonk, Devotional & regional tracks on startup
        viewModelScope.launch {
            val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
            if (!offline) {
                refreshSpotifyHitsForLanguages(getPreferredLanguages())
            }
        }

        // Periodic automatic trend updater every 15 minutes while app is active
        viewModelScope.launch {
            while (true) {
                delay(AUTO_TREND_INTERVAL_MS)
                val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
                if (!offline) {
                    refreshSpotifyHitsForLanguages(getPreferredLanguages())
                }
            }
        }

        // Keep relative "Updated Xm ago" indicator fresh every minute
        viewModelScope.launch {
            while (true) {
                delay(60_000L)
                _lastUpdatedLabel.value = formatLastTrendSyncLabel()
            }
        }
    }

    fun onAppResumed() {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline || _isRefreshingTrends.value) return
        val lastSync = trendSyncPrefs.getLong(KEY_LAST_TREND_SYNC_MS, 0L)
        if (System.currentTimeMillis() - lastSync >= RESUME_STALE_MS) {
            refreshSpotifyHitsForLanguages(getPreferredLanguages())
        } else {
            _lastUpdatedLabel.value = formatLastTrendSyncLabel()
        }
    }

    fun refreshSpotifyHitsForLanguages(languages: List<String>) {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (_isRefreshingTrends.value) return
        viewModelScope.launch {
            _isRefreshingTrends.value = true
            try {
                val (fetched, status) = spotifyRepository.fetchFullLengthCatalogForLanguages(languages, offline)
                _spotifyStatus.value = status
                if (fetched.isNotEmpty()) {
                    _catalogTracks.update { existing ->
                        (fetched + existing).distinctBy { it.id }
                    }
                    trendSyncPrefs.edit()
                        .putLong(KEY_LAST_TREND_SYNC_MS, System.currentTimeMillis())
                        .apply()
                }
            } finally {
                _isRefreshingTrends.value = false
                _lastUpdatedLabel.value = formatLastTrendSyncLabel()
            }
        }
    }

    fun refreshMusicCatalog() {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) {
            showMessage("Turn off Offline Mode to refresh latest music")
            return
        }
        showMessage("Updating trending music, Phonk & Devotional hits…")
        refreshSpotifyHitsForLanguages(getPreferredLanguages())
    }

    private fun formatLastTrendSyncLabel(): String {
        val last = trendSyncPrefs.getLong(KEY_LAST_TREND_SYNC_MS, 0L)
        if (last <= 0L) return "Live Trends"
        val elapsedMin = ((System.currentTimeMillis() - last) / 60_000L).coerceAtLeast(0L)
        return when {
            elapsedMin < 1L -> "Updated just now"
            elapsedMin < 60L -> "Updated ${elapsedMin}m ago"
            else -> "Updated ${elapsedMin / 60L}h ago"
        }
    }

    fun saveLanguagePreferences(languages: List<String>) {
        val chosen = languages.ifEmpty { listOf("English", "Hindi") }
        viewModelScope.launch {
            val result = firestoreRepository.updateLanguagePreferences(chosen, onboardingCompleted = true)
            if (result.isSuccess) {
                showMessage("Updated ${chosen.size} music languages")
                refreshSpotifyHitsForLanguages(chosen)
            } else {
                showMessage("Could not save language preferences")
            }
        }
    }

    fun updateAudioQuality(quality: AudioQuality) {
        val currentOffline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        viewModelScope.launch {
            val res = firestoreRepository.updatePlaybackSettings(quality, currentOffline)
            if (res.isSuccess) {
                showMessage("Audio quality set to ${quality.label}")
            }
        }
    }

    fun toggleOfflineMode(enabled: Boolean) {
        val currentQuality = AudioQuality.fromRaw((profileState.value as? UiState.Success)?.data?.audioQuality)
        viewModelScope.launch {
            val res = firestoreRepository.updatePlaybackSettings(currentQuality, enabled)
            if (res.isSuccess) {
                _spotifyStatus.value = if (enabled) {
                    SpotifyConnectionStatus.OFFLINE
                } else {
                    spotifyRepository.currentOnlineStatus()
                }
                showMessage(if (enabled) "Offline Mode enabled" else "Online streaming restored")
            }
        }
    }

    fun playTrack(
        track: Track,
        queue: List<Track> = _catalogTracks.value,
        queueTitle: String = "SoundWave",
        autoSkipUnavailable: Boolean = false
    ) {
        val offlineOnly = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        playerEngine.playTrack(track, queue, queueTitle, offlineOnly, autoSkipUnavailable)
    }

    fun playRecentEntry(entry: RecentPlayEntry) {
        val track = findTrack(entry.trackId) ?: Track(
            id = entry.trackId,
            title = entry.title,
            artist = entry.artist,
            album = entry.language,
            language = entry.language.ifBlank { "Hindi" },
            durationMs = 210_000L,
            accentHex = entry.accentHex,
            coverUrl = entry.coverUrl,
            isRegionalHit = !entry.language.equals("English", ignoreCase = true)
        )
        val historyQueue = recentlyPlayed.value.map { recent ->
            findTrack(recent.trackId) ?: Track(
                id = recent.trackId,
                title = recent.title,
                artist = recent.artist,
                album = recent.language,
                language = recent.language.ifBlank { "Hindi" },
                durationMs = 210_000L,
                accentHex = recent.accentHex,
                coverUrl = recent.coverUrl,
                isRegionalHit = !recent.language.equals("English", ignoreCase = true)
            )
        }
        playTrack(track, historyQueue.ifEmpty { listOf(track) }, "Music History")
    }

    fun playPlaylist(playlist: EditorialPlaylist, shuffle: Boolean = false) {
        val tracks = resolveTracksByIds(playlist.trackIds)
        if (tracks.isEmpty()) {
            showMessage("No tracks in ${playlist.title} yet")
            return
        }
        val ordered = if (shuffle) tracks.shuffled() else tracks
        val downloadedIds = downloadedTracks.value.map { it.trackId }.toSet()
        val firstPlayable = ordered.firstOrNull { isInstantlyPlayable(it, downloadedIds) } ?: ordered.first()
        playTrack(firstPlayable, ordered, playlist.title, autoSkipUnavailable = true)
    }

    private fun isInstantlyPlayable(track: Track, downloadedIds: Set<String>): Boolean =
        track.isFullLengthStream ||
            !track.youtubeVideoId.isNullOrBlank() ||
            !track.previewUrl.isNullOrBlank() ||
            track.id in downloadedIds

    fun toggleLikeTrack(track: Track) {
        val alreadyLiked = likedTracks.value.any { it.trackId == track.id }
        viewModelScope.launch {
            if (alreadyLiked) {
                firestoreRepository.unlikeTrack(track.id)
                showMessage("Removed from Liked Songs")
            } else {
                firestoreRepository.likeTrack(track)
                showMessage("Added to Liked Songs")
            }
        }
    }

    fun downloadTrack(track: Track) {
        val quality = AudioQuality.fromRaw((profileState.value as? UiState.Success)?.data?.audioQuality)
        viewModelScope.launch {
            val res = playerEngine.downloadTrackForOffline(track, quality)
            if (res.isSuccess) {
                showMessage("Downloaded full song \"${track.title}\" for offline listening")
            } else {
                showMessage("Full-length open stream unavailable for \"${track.title}\". Try a FULL track or import from device.")
            }
        }
    }

    fun downloadPlaylistTracks(tracks: List<Track>, label: String) {
        val quality = AudioQuality.fromRaw((profileState.value as? UiState.Success)?.data?.audioQuality)
        val alreadyDownloaded = downloadedTracks.value.map { it.trackId }.toSet()
        val toDownload = tracks.filter { it.id !in alreadyDownloaded }
        if (toDownload.isEmpty()) {
            showMessage("All tracks in $label are already downloaded")
            return
        }
        showMessage("Downloading ${toDownload.size} songs offline...")
        viewModelScope.launch {
            var count = 0
            for (track in toDownload) {
                if (playerEngine.downloadTrackForOffline(track, quality).isSuccess) {
                    count++
                }
            }
            showMessage("Downloaded $count songs from $label")
        }
    }

    fun removeDownload(trackId: String, title: String) {
        viewModelScope.launch {
            playerEngine.removeOfflineDownload(trackId)
            showMessage("Removed \"$title\" from Downloads")
        }
    }

    fun importDeviceSongs(uris: List<Uri>) {
        if (uris.isEmpty()) return
        showMessage("Importing ${uris.size} full song(s)…")
        viewModelScope.launch {
            val res = playerEngine.importLocalAudioFiles(uris)
            val count = res.getOrDefault(0)
            if (count > 0) {
                showMessage("Imported $count full song(s) ready to play offline")
            } else {
                showMessage("Could not import selected audio files")
            }
        }
    }

    fun createPlaylist(name: String, description: String) {
        viewModelScope.launch {
            val palette = listOf(0xFF1DB954L, 0xFFFF6D00L, 0xFF7C4DFFL, 0xFFE91E63L, 0xFF2979FFL, 0xFF00BFA5L)
            val result = firestoreRepository.createPlaylist(
                name = name,
                description = description,
                coverColorHex = palette.random()
            )
            if (result.isSuccess) {
                showMessage("Created playlist \"$name\"")
            } else {
                showMessage("Could not create playlist")
            }
        }
    }

    fun addTrackToPlaylist(playlist: UserPlaylist, track: Track) {
        viewModelScope.launch {
            val result = firestoreRepository.addTrackToPlaylist(playlist, track.id)
            if (result.isSuccess) {
                showMessage("Added \"${track.title}\" to ${playlist.name}")
            } else {
                showMessage("Could not add to playlist")
            }
        }
    }

    fun deletePlaylist(playlist: UserPlaylist) {
        viewModelScope.launch {
            val result = firestoreRepository.deletePlaylist(playlist.id)
            if (result.isSuccess) {
                showMessage("Deleted playlist \"${playlist.name}\"")
            }
        }
    }

    // --- SEARCH & MUSIC HISTORY ---

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        triggerSearch()
    }

    fun commitSearchQuery(query: String) {
        val clean = query.trim()
        if (clean.length < 2) return
        val updated = (listOf(clean) + _recentSearches.value.filterNot { it.equals(clean, ignoreCase = true) })
            .take(MAX_RECENT_SEARCHES)
        _recentSearches.value = updated
        saveRecentSearches(updated)
    }

    fun removeSearchHistory(query: String) {
        val updated = _recentSearches.value.filterNot { it.equals(query, ignoreCase = true) }
        _recentSearches.value = updated
        saveRecentSearches(updated)
    }

    fun clearSearchHistory() {
        _recentSearches.value = emptyList()
        saveRecentSearches(emptyList())
    }

    fun removeRecentPlay(entry: RecentPlayEntry) {
        val docId = entry.id.ifBlank { entry.trackId }
        if (docId.isBlank()) return
        viewModelScope.launch {
            firestoreRepository.deleteRecentPlay(docId)
        }
    }

    fun clearMusicHistory() {
        val ids = recentlyPlayed.value.map { it.id.ifBlank { it.trackId } }.filter { it.isNotBlank() }
        if (ids.isEmpty()) return
        viewModelScope.launch {
            firestoreRepository.clearRecentlyPlayed(ids)
            showMessage("Music history cleared")
        }
    }

    private fun triggerSearch() {
        searchJob?.cancel()
        val query = _searchQuery.value
        if (query.isBlank()) {
            _isSearching.value = false
            _searchResults.value = emptyList()
            return
        }
        searchJob = viewModelScope.launch {
            val preferred = getPreferredLanguages()
            val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
            _isSearching.value = true
            delay(280L)
            val (results, status) = spotifyRepository.searchAllTracks(query, preferred, offline)
            _searchResults.value = results
            _spotifyStatus.value = status
            _isSearching.value = false
            if (results.isNotEmpty()) {
                _catalogTracks.update { existing -> (existing + results).distinctBy { it.id } }
            }
        }
    }

    private fun loadRecentSearches(): List<String> {
        val raw = searchPrefs.getString(searchHistoryKey, "").orEmpty()
        if (raw.isBlank()) return emptyList()
        return raw.split("\n").map { it.trim() }.filter { it.isNotBlank() }.take(MAX_RECENT_SEARCHES)
    }

    private fun saveRecentSearches(queries: List<String>) {
        searchPrefs.edit()
            .putString(searchHistoryKey, queries.joinToString("\n"))
            .apply()
    }

    fun resolveTracksByIds(ids: List<String>): List<Track> {
        val lookup = _catalogTracks.value.associateBy { it.id }
        val likedLookup = likedTracks.value.associateBy { it.trackId }
        val downloadLookup = downloadedTracks.value.associateBy { it.trackId }
        return ids.mapNotNull { id ->
            lookup[id]
                ?: likedLookup[id]?.toTrack()
                ?: downloadLookup[id]?.toTrack()
                ?: RegionalHitsCatalog.findTrackById(id)
        }
    }

    fun findTrack(trackId: String): Track? =
        _catalogTracks.value.firstOrNull { it.id == trackId }
            ?: likedTracks.value.firstOrNull { it.trackId == trackId }?.toTrack()
            ?: downloadedTracks.value.firstOrNull { it.trackId == trackId }?.toTrack()
            ?: RegionalHitsCatalog.findTrackById(trackId)

    fun showMessage(message: String) {
        _snackbarMessage.value = message
    }

    fun consumeMessage() {
        _snackbarMessage.value = null
    }

    fun getPreferredLanguages(): List<String> {
        val profile = (profileState.value as? UiState.Success)?.data
        return profile?.preferredLanguages?.ifEmpty {
            listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu")
        } ?: listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu")
    }

    fun getAllEditorialPlaylists(): List<EditorialPlaylist> {
        val preferred = getPreferredLanguages()
        val catalogById = _catalogTracks.value.associateBy { it.id }
        val liveExternalTracks = _catalogTracks.value.filter { track ->
            track.isFullLengthStream &&
                (track.id.startsWith("js_") || track.id.startsWith("au_") || track.id.startsWith("ia_"))
        }
        val liveDevotionalTracks = liveExternalTracks.filter { it.isDevotional }
        val livePhonkTracks = liveExternalTracks.filter { it.isPhonk }

        val base = RegionalHitsCatalog.EDITORIAL_PLAYLISTS.map { pl ->
            val existingTitleKeys = pl.trackIds.mapNotNull { id ->
                (catalogById[id] ?: RegionalHitsCatalog.findTrackById(id))?.let { normalizePlaylistKey(it.title) }
            }.toMutableSet()

            val matchingLiveTracks = when (pl.id) {
                "pl_every_music_2025_2026" -> liveExternalTracks.filter {
                    it.releaseYear in 2025..2026
                }
                "pl_new_regional_2025_2026" -> liveExternalTracks.filter {
                    it.isRegionalHit && !it.isDevotional && !it.isPhonk && it.releaseYear in 2025..2026
                }
                "pl_trending_now" -> liveExternalTracks.filter {
                    !it.isDevotional && it.releaseYear in 2025..2026
                }
                "pl_phonk_drift", "pl_brazilian_phonk" -> livePhonkTracks
                "pl_devotional_mega", "pl_morning_mantras" -> liveDevotionalTracks
                "pl_south_devotional" -> liveDevotionalTracks.filter {
                    it.language in setOf("Kannada", "Malayalam", "Tamil", "Telugu", "Sanskrit")
                }.ifEmpty { liveDevotionalTracks }
                "pl_hanuman_ansh" -> liveExternalTracks.filter {
                    it.album.contains("Hanuman Ansh", ignoreCase = true) ||
                        it.artist.contains("Sadhu Tiwari", ignoreCase = true) ||
                        it.artist.contains("Sadhu S. Tiwari", ignoreCase = true) ||
                        it.artist.contains("Suneel Lodhi", ignoreCase = true) ||
                        it.artist.contains("Shreyas Dharmadhikari", ignoreCase = true) ||
                        it.title.contains("Bajrang Baanka", ignoreCase = true) ||
                        it.title.contains("Aavagaman", ignoreCase = true) ||
                        it.title.contains("Hey Kharari", ignoreCase = true) ||
                        it.title.contains("Maine Tere Hi Bharose", ignoreCase = true)
                }
                "pl_sai_abhyankkar" -> liveExternalTracks.filter {
                    it.artist.contains("Sai Abhyankkar", ignoreCase = true) ||
                        it.title.contains("FA FA FA", ignoreCase = true)
                }
                "pl_indian_regional_mega" -> liveExternalTracks.filter {
                    it.isRegionalHit && !it.isDevotional && !it.isPhonk
                }
                "pl_golden_oldies" -> liveExternalTracks.filter { it.releaseYear <= 1999 }
                "pl_evergreen_2000s" -> liveExternalTracks.filter { it.releaseYear in 2000..2019 }
                "pl_english_global" -> liveExternalTracks.filter {
                    it.language.equals("English", ignoreCase = true) && !it.isDevotional && !it.isPhonk
                }
                "pl_marathi_bengali" -> liveExternalTracks.filter {
                    (it.language.equals("Marathi", ignoreCase = true) || it.language.equals("Bengali", ignoreCase = true)) &&
                        !it.isDevotional
                }
                "pl_gujarati_folk_sufi" -> liveExternalTracks.filter {
                    it.language in setOf("Gujarati", "Rajasthani", "Urdu", "Odia", "Assamese", "Bhojpuri", "Haryanvi") &&
                        !it.isDevotional
                }
                else -> liveExternalTracks.filter {
                    it.language.equals(pl.language, ignoreCase = true) && !it.isDevotional && !it.isPhonk
                }
            }
                .sortedByDescending { it.releaseYear }
                .filter { candidate ->
                    val key = normalizePlaylistKey(candidate.title)
                    key.isNotBlank() && existingTitleKeys.add(key)
                }
                .take(18)
                .map { it.id }

            val combinedIds = if (matchingLiveTracks.isNotEmpty()) {
                (pl.trackIds + matchingLiveTracks).distinct()
            } else {
                pl.trackIds
            }
            val downloadedIds = downloadedTracks.value.map { it.trackId }.toSet()
            val prioritizedIds = combinedIds.sortedWith(
                compareByDescending<String> { id ->
                    val t = catalogById[id] ?: RegionalHitsCatalog.findTrackById(id)
                    t != null && isInstantlyPlayable(t, downloadedIds)
                }
            )
            pl.copy(trackIds = prioritizedIds)
        }
        val allIndianCreatorsMega = IndianCreatorsCatalog.buildAllIndianCreatorsMegaPlaylist(_catalogTracks.value)
        val creatorPlaylists = IndianCreatorsCatalog.buildAllCreatorPlaylists(_catalogTracks.value)
        val spotifyAndMusicAppPlaylists = SpotifyMusicAppPlaylistsCatalog.buildAllEditorialPlaylists(_catalogTracks.value)
        val combined = listOf(allIndianCreatorsMega) + spotifyAndMusicAppPlaylists + base + creatorPlaylists

        return combined.sortedByDescending { pl ->
            when {
                pl.id == "pl_every_music_2025_2026" -> 112
                pl.id == "pl_indian_creators_bangers_mega" -> 111
                pl.id in setOf("sp_chart_top50_india", "sp_chart_top50_global", "sp_chart_apple_top100_india", "sp_chart_apple_top100_global") -> 109
                pl.id == "pl_new_regional_2025_2026" -> 108
                pl.id == "pl_trending_now" -> 106
                pl.id == "pl_hanuman_ansh" -> 105
                pl.id == "pl_sai_abhyankkar" -> 104
                pl.id == "pl_indian_regional_mega" -> 100
                pl.id == "pl_phonk_drift" -> 97
                pl.id == "pl_devotional_mega" -> 96
                pl.id == "pl_brazilian_phonk" -> 94
                pl.id == "pl_morning_mantras" -> 92
                pl.id == "pl_golden_oldies" -> 90
                pl.id == "pl_south_devotional" -> 88
                pl.id == "pl_evergreen_2000s" -> 85
                pl.language.equals("Moods", ignoreCase = true) -> 82
                pl.language.equals(SpotifyMusicAppPlaylistsCatalog.EDITORIAL_LANGUAGE_KEY, ignoreCase = true) -> 80
                pl.language.equals("Indian Creators", ignoreCase = true) -> 76
                preferred.any { it.equals(pl.language, ignoreCase = true) } -> 50
                else -> 10
            }
        }
    }

    private fun normalizePlaylistKey(raw: String): String =
        raw.lowercase()
            .replace(Regex("\\([^)]*\\)"), "")
            .replace(Regex("[^a-z0-9]"), "")

    fun buildLanguagePlaylist(languageName: String): EditorialPlaylist {
        val lang = SupportedLanguages.byName(languageName)
        val seenTitles = mutableSetOf<String>()
        val downloadedIds = downloadedTracks.value.map { it.trackId }.toSet()
        val tracks = _catalogTracks.value
            .filter { it.language.equals(languageName, ignoreCase = true) }
            .sortedWith(
                compareByDescending<Track> { isInstantlyPlayable(it, downloadedIds) }
                    .thenByDescending { it.releaseYear }
                    .thenBy { it.id.startsWith("au_") || it.id.startsWith("yt_") || it.id.startsWith("ia_") }
            )
            .filter { t ->
                val key = normalizePlaylistKey(t.title)
                key.isBlank() || seenTitles.add(key)
            }
        return EditorialPlaylist(
            id = "lang_${lang.id.lowercase()}",
            title = "${lang.name} Hits 2025–2026 & Classics",
            subtitle = "${lang.nativeLabel} • ${lang.tagline}",
            language = lang.name,
            accentHex = lang.accentHex,
            secondaryHex = lang.secondaryHex,
            trackIds = tracks.map { it.id }
        )
    }

    fun ensureLanguageTracksLoaded(languageName: String) {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) return
        val hasLive = _catalogTracks.value.any {
            it.language.equals(languageName, ignoreCase = true) && it.isFullLengthStream
        }
        if (hasLive) return
        val lang = SupportedLanguages.byName(languageName)
        viewModelScope.launch {
            val (fetched, _) = spotifyRepository.fetchTracksForLanguage(lang.name, offlineMode = false)
            if (fetched.isNotEmpty()) {
                _catalogTracks.update { existing -> (fetched + existing).distinctBy { it.id } }
            }
        }
    }

    fun buildCountryPlaylist(countryCode: String): EditorialPlaylist =
        WorldCountriesCatalog.buildCountryPlaylist(countryCode, _catalogTracks.value)

    fun ensureCountryTracksLoaded(countryCode: String) {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) return
        viewModelScope.launch {
            val fetched = spotifyRepository.fetchTracksForCountry(countryCode, offlineMode = false)
            if (fetched.isNotEmpty()) {
                _catalogTracks.update { existing -> (fetched + existing).distinctBy { it.id } }
            }
        }
    }

    fun buildCreatorPlaylist(creatorId: String): EditorialPlaylist =
        IndianCreatorsCatalog.buildCreatorPlaylist(creatorId, _catalogTracks.value)

    fun ensureCreatorTracksLoaded(creatorId: String) {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) return
        val creator = IndianCreatorsCatalog.byId(creatorId)
        viewModelScope.launch {
            val fetched = spotifyRepository.fetchTracksForCreator(creator.id, offlineMode = false)
            if (fetched.isNotEmpty()) {
                _catalogTracks.update { existing -> (fetched + existing).distinctBy { it.id } }
                trendSyncPrefs.edit()
                    .putLong(KEY_LAST_TREND_SYNC_MS, System.currentTimeMillis())
                    .apply()
                _lastUpdatedLabel.value = formatLastTrendSyncLabel()
            }
        }
    }

    fun buildChartPlaylist(playlistId: String): EditorialPlaylist =
        SpotifyMusicAppPlaylistsCatalog.buildEditorialPlaylist(playlistId, _catalogTracks.value)

    fun ensureChartPlaylistLoaded(playlistId: String) {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) return
        val def = SpotifyMusicAppPlaylistsCatalog.byId(playlistId)
        viewModelScope.launch {
            val fetched = spotifyRepository.fetchTracksForChartPlaylist(def.id, offlineMode = false)
            if (fetched.isNotEmpty()) {
                _catalogTracks.update { existing -> (fetched + existing).distinctBy { it.id } }
                trendSyncPrefs.edit()
                    .putLong(KEY_LAST_TREND_SYNC_MS, System.currentTimeMillis())
                    .apply()
                _lastUpdatedLabel.value = formatLastTrendSyncLabel()
            }
        }
    }

    fun ensureHanumanAnshTracksLoaded() {
        val offline = (profileState.value as? UiState.Success)?.data?.offlineMode == true
        if (offline) return
        viewModelScope.launch {
            val fetched = spotifyRepository.fetchHanumanAnshTracks(offlineMode = false)
            if (fetched.isNotEmpty()) {
                _catalogTracks.update { existing -> (fetched + existing).distinctBy { it.id } }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        // Keep shared SoundWavePlayerEngine alive for background foreground-service playback.
        // Playback stops cleanly when the user taps Stop in the notification or signs out.
    }

    private fun unwrapFirestoreError(error: Throwable): FirebaseFirestoreException? =
        generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
}

fun LikedTrack.toTrack(): Track = Track(
    id = trackId.ifBlank { id },
    title = title,
    artist = artist,
    album = album,
    language = language,
    durationMs = durationMs,
    accentHex = accentHex,
    coverUrl = coverUrl,
    previewUrl = previewUrl,
    isRegionalHit = !language.equals("English", ignoreCase = true)
)

fun DownloadedTrackEntity.toTrack(): Track = Track(
    id = trackId,
    title = title,
    artist = artist,
    album = album,
    language = language,
    durationMs = durationMs,
    accentHex = accentHex,
    coverUrl = coverUrl,
    isRegionalHit = !language.equals("English", ignoreCase = true),
    isFullLengthStream = qualityLabel.contains("Full", ignoreCase = true) || trackId.startsWith("local_")
)
