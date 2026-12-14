package com.example.data.spotify

import android.util.Log
import com.example.R
import com.example.data.catalog.RegionalHitsCatalog
import com.example.data.music.ArchiveOrgApi
import com.example.data.music.AudiusSearchApi
import com.example.data.music.AudiusTrackDto
import com.example.data.music.ItunesSearchApi
import com.example.data.music.ItunesTrackDto
import com.example.data.music.SaavnMusicApi
import com.example.data.music.SaavnSongDto
import com.example.data.music.YouTubeDataApi
import com.example.data.music.YouTubeParsingUtils
import com.example.data.music.YouTubeVideoItemDto
import com.example.model.MusicEra
import com.example.model.SupportedLanguages
import com.example.model.Track
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import kotlin.math.abs

private const val MUSIC_API_TAG = "SoundWaveAudio"

enum class SpotifyConnectionStatus(val label: String) {
    LIVE("Full Songs"),
    CATALOG_MODE("Full Songs"),
    OFFLINE("Offline Mode")
}

/**
 * Full-length real music repository streaming natively via Android MediaPlayer
 * (zero YouTube login, zero external redirects, zero bundled third-party API keys).
 */
class SpotifyRepository {

    private val youtubeApiKey: String = ""

    val hasYouTubeApiKey: Boolean = false

    fun currentOnlineStatus(): SpotifyConnectionStatus =
        SpotifyConnectionStatus.LIVE

    private val moshi: Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    val okHttp: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(18, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private val noRedirectHttp: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .followRedirects(false)
        .followSslRedirects(false)
        .build()

    private val saavnPrimaryApi: SaavnMusicApi = Retrofit.Builder()
        .baseUrl("https://saavn.sumit.co/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(SaavnMusicApi::class.java)

    private val saavnMirrorApi: SaavnMusicApi = Retrofit.Builder()
        .baseUrl("https://saavn.dev/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(SaavnMusicApi::class.java)

    private val youtubeApi: YouTubeDataApi = Retrofit.Builder()
        .baseUrl("https://www.googleapis.com/youtube/v3/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(YouTubeDataApi::class.java)

    private val audiusApi: AudiusSearchApi = Retrofit.Builder()
        .baseUrl("https://api.audius.co/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(AudiusSearchApi::class.java)

    private val archiveApi: ArchiveOrgApi = Retrofit.Builder()
        .baseUrl("https://archive.org/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(ArchiveOrgApi::class.java)

    private val itunesApi: ItunesSearchApi = Retrofit.Builder()
        .baseUrl("https://itunes.apple.com/")
        .client(okHttp)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(ItunesSearchApi::class.java)

    private val resolvedTrackCache = ConcurrentHashMap<String, Track>()

    /**
     * Resolves multi-hop HTTP 30x redirects (such as Audius `/v1/tracks/{id}/stream` and
     * Internet Archive `/download/...`) to the direct content-node HTTPS MP3 URL so Android
     * MediaPlayer streams cleanly from 0:00 to end without choking on redirects.
     */
    suspend fun resolveFinalStreamUrl(rawUrl: String): String = withContext(Dispatchers.IO) {
        val needsRedirectCheck = rawUrl.contains("api.audius.co", ignoreCase = true) ||
            rawUrl.contains("archive.org/download/", ignoreCase = true)
        if (!needsRedirectCheck) {
            return@withContext rawUrl
        }
        var currentUrl = rawUrl
        try {
            repeat(5) {
                val req = Request.Builder()
                    .url(currentUrl)
                    .get()
                    .header("User-Agent", "SoundWave/1.0 (Android)")
                    .header("Accept", "audio/mpeg, audio/*;q=0.9, */*;q=0.5")
                    .header("Range", "bytes=0-0")
                    .build()
                noRedirectHttp.newCall(req).execute().use { resp ->
                    val code = resp.code
                    val location = resp.header("Location")
                    if (code in setOf(301, 302, 303, 307, 308) && !location.isNullOrBlank()) {
                        currentUrl = java.net.URI(currentUrl).resolve(location).toString()
                    } else {
                        return@withContext currentUrl
                    }
                }
            }
            currentUrl
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "Redirect resolve failed, using last URL: ${e.message}")
            currentUrl
        }
    }

    /**
     * Resolves a verified FULL-LENGTH native Android MediaPlayer stream (0:00 to the exact end)
     * with ZERO YouTube WebView / login prompts and ZERO external app redirects.
     * Priority:
     * 1) JioSaavn 320kbps / 160kbps full-length AAC/MP4
     * 2) Audius 320kbps full-length MP3
     * 3) Internet Archive full-length MP3 (classics & devotional)
     * 4) Strictly verified Apple iTunes India/US AAC fallback only if no full-length stream matched
     */
    suspend fun resolveRealAudioForTrack(track: Track): Track {
        if (track.isFullLengthStream && !track.previewUrl.isNullOrBlank()) return track
        resolvedTrackCache[track.id]?.let { cached ->
            if (!cached.previewUrl.isNullOrBlank()) {
                return cached
            }
        }

        return withContext(Dispatchers.IO) {
            // 1. Run all full-length native streams in parallel (JioSaavn 320kbps + Audius 320kbps + Archive)
            val fullNativeMatch = resolveFullLengthNativeAudio(track)
            if (fullNativeMatch != null && !fullNativeMatch.previewUrl.isNullOrBlank()) {
                val enriched = fullNativeMatch.copy(isFullLengthStream = true)
                resolvedTrackCache[track.id] = enriched
                return@withContext enriched
            }

            // 2. Last-resort verified native audio fallback so the exact song still plays inside the app
            val lastResort = resolveNativeAudioFallbackForTrack(track)
            if (lastResort != null && !lastResort.previewUrl.isNullOrBlank()) {
                resolvedTrackCache[track.id] = lastResort
                return@withContext lastResort
            }

            // Never play a wrong song
            track.copy(previewUrl = null, isFullLengthStream = false)
        }
    }

    /**
     * Resolves ONLY full-length native Android MediaPlayer streams (>= 60 seconds):
     * JioSaavn 320kbps full AAC/MP4, Audius 320kbps full MP3, and Internet Archive full MP3 in parallel.
     */
    suspend fun resolveFullLengthNativeAudio(track: Track): Track? = withContext(Dispatchers.IO) {
        if (track.isFullLengthStream && !track.previewUrl.isNullOrBlank()) return@withContext track

        val artists = track.artist.split(",", "&", "feat.", ignoreCase = true)
            .map { it.trim() }
            .filter { it.isNotBlank() }
        val primaryArtist = artists.firstOrNull().orEmpty()
        val secondaryArtist = artists.getOrNull(1).orEmpty()
        val cleanTitle = cleanTrackTitle(track.title)
        val cleanAlbum = cleanTrackTitle(track.album)
        val rawTitleNoBrackets = track.title.replace("(", " ").replace(")", " ").replace(Regex("\\s+"), " ").trim()

        val candidateQueries = buildList {
            if (rawTitleNoBrackets != cleanTitle && primaryArtist.isNotBlank()) {
                add("$rawTitleNoBrackets $primaryArtist")
            }
            if (primaryArtist.isNotBlank()) add("$cleanTitle $primaryArtist")
            val asciiArtist = primaryArtist.replace("$", "S")
            if (asciiArtist != primaryArtist) add("$cleanTitle $asciiArtist")
            if (secondaryArtist.isNotBlank()) add("$cleanTitle $secondaryArtist")
            if (cleanAlbum.isNotBlank() && !isGenericAlbumName(cleanAlbum) && !cleanAlbum.equals(cleanTitle, ignoreCase = true)) {
                add("$cleanTitle $cleanAlbum")
            }
            add(cleanTitle)
        }.distinct()

        coroutineScope {
            val saavnDeferred = async {
                withTimeoutOrNull(4_800L) {
                    tryResolveSaavnFullTrack(track, candidateQueries, cleanTitle, cleanAlbum)
                }
            }

            val audiusDeferred = async {
                withTimeoutOrNull(3_200L) {
                    for (q in candidateQueries.take(2)) {
                        val audiusMatch = try {
                            val resp = audiusApi.searchTracks(query = q)
                            pickBestFullAudiusMatch(resp.data, track, primaryArtist)
                        } catch (e: CancellationException) {
                            throw e
                        } catch (_: Exception) {
                            null
                        }
                        if (audiusMatch != null && !audiusMatch.id.isNullOrBlank()) {
                            val streamUrl = "https://api.audius.co/v1/tracks/${audiusMatch.id}/stream?app_name=SoundWave"
                            val audiusCover = audiusMatch.artwork?.large
                                ?: audiusMatch.artwork?.medium
                                ?: audiusMatch.trackImage?.large
                                ?: audiusMatch.trackImage?.medium
                            val fullDur = (audiusMatch.duration ?: 0) * 1000L
                            return@withTimeoutOrNull track.copy(
                                previewUrl = streamUrl,
                                coverUrl = track.coverUrl ?: audiusCover,
                                durationMs = if (fullDur >= 60_000L) fullDur else track.durationMs,
                                isFullLengthStream = true
                            )
                        }
                    }
                    null
                }
            }

            // Only query Internet Archive for pre-2022 classics or devotional recordings
            val archiveDeferred = async {
                if (track.releaseYear >= 2022 && !track.isDevotional) return@async null
                withTimeoutOrNull(3_000L) {
                    val archiveUrl = tryResolveArchiveFullMp3(track, cleanTitle, primaryArtist, cleanAlbum)
                    if (!archiveUrl.isNullOrBlank()) {
                        track.copy(previewUrl = archiveUrl, isFullLengthStream = true)
                    } else {
                        null
                    }
                }
            }

            // Priority: 1) JioSaavn 320kbps full AAC, 2) Audius 320kbps full MP3, 3) Internet Archive full MP3
            saavnDeferred.await() ?: audiusDeferred.await() ?: archiveDeferred.await()
        }
    }

    private suspend fun tryResolveSaavnFullTrack(
        track: Track,
        queries: List<String>,
        cleanTitle: String,
        cleanAlbum: String
    ): Track? {
        val apis = listOf(saavnPrimaryApi, saavnMirrorApi)
        for (query in queries.take(3)) {
            for (api in apis) {
                val results = try {
                    api.searchSongs(
                        query = query,
                        limit = 10
                    ).data?.results.orEmpty()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "JioSaavn resolve failed for '$query': ${e.message}")
                    emptyList()
                }
                if (results.isEmpty()) continue

                val best = pickBestFullSaavnMatch(results, track, cleanTitle, cleanAlbum)
                val audioUrl = best?.bestAudioUrl()
                if (best != null && !audioUrl.isNullOrBlank()) {
                    val fullDurMs = (best.duration ?: 0) * 1000L
                    return track.copy(
                        previewUrl = audioUrl,
                        coverUrl = best.bestCoverUrl() ?: track.coverUrl,
                        durationMs = if (fullDurMs >= 60_000L) fullDurMs else track.durationMs,
                        isFullLengthStream = true
                    )
                }
                // API responded cleanly (no network error); try next query if no match
                break
            }
        }
        return null
    }

    private fun pickBestFullSaavnMatch(
        candidates: List<SaavnSongDto>,
        target: Track,
        cleanTitle: String,
        cleanAlbum: String
    ): SaavnSongDto? {
        var bestDto: SaavnSongDto? = null
        var bestScore = 0

        for (dto in candidates) {
            val streamUrl = dto.bestAudioUrl() ?: continue
            if (!streamUrl.startsWith("https://", ignoreCase = true)) continue
            val durSec = dto.duration ?: 0
            if (durSec !in 60..1500) continue

            val candTitle = YouTubeParsingUtils.decodeHtmlEntities(dto.name.orEmpty())
            if (candTitle.isBlank()) continue
            if (isRejectedAudioVariant(candTitle.lowercase())) continue

            val candArtists = YouTubeParsingUtils.decodeHtmlEntities(dto.bestArtistNames())
            val candAlbum = YouTubeParsingUtils.decodeHtmlEntities(dto.album?.name.orEmpty())
            val candCreator = listOf(candArtists, candAlbum).filter { it.isNotBlank() }.joinToString(" ")

            val score = scoreCandidateMatch(
                target = target,
                cleanTargetTitle = cleanTitle,
                cleanTargetAlbum = cleanAlbum,
                candRawTitle = candTitle,
                candRawCreator = candCreator,
                isYouTube = false
            )
            if (score > bestScore && score >= 135) {
                bestScore = score
                bestDto = dto
            }
        }
        return bestDto
    }

    private suspend fun searchSaavnFullTracks(
        query: String,
        defaultLanguage: String,
        limit: Int = 18,
        forceDevotional: Boolean = false,
        forcePhonk: Boolean = false
    ): List<Track> {
        val apis = listOf(saavnPrimaryApi, saavnMirrorApi)
        for (api in apis) {
            val results = try {
                api.searchSongs(
                    query = query,
                    limit = limit
                ).data?.results.orEmpty()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(MUSIC_API_TAG, "JioSaavn search failed for '$query': ${e.message}")
                null
            }
            if (results != null) {
                return results.mapNotNull { it.toDomainTrack(defaultLanguage, forceDevotional, forcePhonk) }
            }
        }
        return emptyList()
    }

    private fun SaavnSongDto.toDomainTrack(
        defaultLanguage: String,
        forceDevotional: Boolean = false,
        forcePhonk: Boolean = false
    ): Track? {
        val audioUrl = bestAudioUrl() ?: return null
        val durSec = duration ?: 0
        if (durSec < 60 || durSec > 1500) return null

        val rawTitle = YouTubeParsingUtils.decodeHtmlEntities(name.orEmpty()).ifBlank { return null }
        if (isRejectedAudioVariant(rawTitle.lowercase())) return null
        val rawArtist = YouTubeParsingUtils.decodeHtmlEntities(bestArtistNames()).ifBlank { "Artist" }
        val rawAlbum = YouTubeParsingUtils.decodeHtmlEntities(album?.name.orEmpty()).ifBlank { "Single" }

        val phonk = forcePhonk || isPhonkText("$rawTitle $rawAlbum", rawArtist)
        val devotional = !phonk && (forceDevotional || isDevotionalText("$rawTitle $rawAlbum", rawArtist))
        val detectedLang = detectLanguage(
            genre = language.orEmpty(),
            album = rawAlbum,
            title = rawTitle,
            artist = rawArtist,
            fallback = defaultLanguage
        )
        val langMeta = SupportedLanguages.byName(detectedLang)
        val trackYear = year?.take(4)?.toIntOrNull()?.coerceIn(1950, 2026) ?: 2025
        val safeId = id?.replace(Regex("[^a-zA-Z0-9_\\-]"), "") ?: abs(rawTitle.hashCode()).toString()

        return Track(
            id = "js_$safeId",
            title = rawTitle.take(120),
            artist = rawArtist.take(120),
            album = rawAlbum.take(120),
            language = langMeta.name,
            durationMs = (durSec * 1000L).coerceIn(60_000L, 1_500_000L),
            accentHex = when {
                phonk -> 0xFFAA00FF
                devotional -> 0xFFFFB300
                else -> langMeta.accentHex
            },
            coverUrl = bestCoverUrl(),
            previewUrl = audioUrl,
            localCoverRes = if (devotional) R.drawable.img_devotional_cover_1797078917191 else null,
            tempoBpm = when {
                phonk -> 132
                devotional -> 86
                else -> 114
            },
            scaleType = when {
                phonk -> "SYNTH"
                devotional -> "RAGA"
                langMeta.isIndianRegional -> "MELODY"
                else -> "POP"
            },
            isRegionalHit = langMeta.isIndianRegional,
            releaseYear = trackYear,
            era = if (phonk) MusicEra.TRENDING else eraForYear(trackYear),
            isFullLengthStream = true,
            isDevotional = devotional,
            isPhonk = phonk
        )
    }

    /**
     * Resolves a native Android MediaPlayer fallback for the EXACT same song.
     */
    suspend fun resolveNativeAudioFallbackForTrack(track: Track): Track? = withContext(Dispatchers.IO) {
        if (!track.previewUrl.isNullOrBlank()) return@withContext track

        val artists = track.artist.split(",", "&", "feat.", ignoreCase = true)
            .map { it.trim() }
            .filter { it.isNotBlank() }
        val primaryArtist = artists.firstOrNull().orEmpty()
        val cleanTitle = cleanTrackTitle(track.title)
        val cleanAlbum = cleanTrackTitle(track.album)

        withTimeoutOrNull(4_500L) {
            tryResolveItunesVerifiedAudio(track, cleanTitle, primaryArtist, cleanAlbum)
        }
    }

    private suspend fun tryResolveItunesVerifiedAudio(
        track: Track,
        cleanTitle: String,
        primaryArtist: String,
        cleanAlbum: String
    ): Track? {
        val asciiArtist = primaryArtist.replace("$", "S")
        val queries = buildList {
            if (primaryArtist.isNotBlank()) add("$cleanTitle $primaryArtist")
            if (asciiArtist.isNotBlank() && asciiArtist != primaryArtist) add("$cleanTitle $asciiArtist")
            if (cleanAlbum.isNotBlank() && !isGenericAlbumName(cleanAlbum) && !cleanAlbum.equals(cleanTitle, ignoreCase = true)) {
                add("$cleanTitle $cleanAlbum")
            }
            add(cleanTitle)
        }.distinct().take(3)

        val countries = if (track.isRegionalHit) listOf("IN", "US") else listOf("US", "IN")

        for (country in countries) {
            for (query in queries) {
                val best = try {
                    val resp = itunesApi.searchSongs(term = query, country = country, limit = 10)
                    pickBestVerifiedItunesMatch(resp.results, track, cleanTitle, cleanAlbum)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "iTunes audio resolve failed for '$query' ($country): ${e.message}")
                    null
                }
                if (best != null && !best.previewUrl.isNullOrBlank()) {
                    val hiResCover = best.artworkUrl100?.replace("100x100bb", "600x600bb")
                    return track.copy(
                        previewUrl = best.previewUrl,
                        coverUrl = track.coverUrl ?: hiResCover,
                        durationMs = best.trackTimeMillis?.takeIf { it > 0L } ?: track.durationMs,
                        isFullLengthStream = false
                    )
                }
            }
        }
        return null
    }

    private fun pickBestVerifiedItunesMatch(
        candidates: List<ItunesTrackDto>,
        target: Track,
        cleanTitle: String,
        cleanAlbum: String
    ): ItunesTrackDto? {
        var bestDto: ItunesTrackDto? = null
        var bestScore = 0

        for (dto in candidates) {
            val preview = dto.previewUrl?.takeIf { it.startsWith("https://", ignoreCase = true) } ?: continue
            val candTitle = dto.trackName.orEmpty()
            val candArtist = listOfNotNull(dto.artistName, dto.collectionName).joinToString(" ")
            if (candTitle.isBlank()) continue
            if (isRejectedAudioVariant(candTitle.lowercase())) continue

            val score = scoreCandidateMatch(
                target = target,
                cleanTargetTitle = cleanTitle,
                cleanTargetAlbum = cleanAlbum,
                candRawTitle = candTitle,
                candRawCreator = candArtist,
                isYouTube = false
            )
            if (score > bestScore && score >= 145) {
                bestScore = score
                bestDto = dto
            }
        }
        return bestDto
    }

    /**
     * Loads verified FULL-LENGTH songs across JioSaavn 320kbps live trending streams (India & World),
     * plus open 320kbps Audius & Internet Archive streams across every world country, Indian regional
     * languages, English, Phonk, and Devotional hits — 100% native playback with zero YouTube login.
     */
    suspend fun fetchFullLengthCatalogForLanguages(
        languages: List<String>,
        offlineMode: Boolean
    ): Pair<List<Track>, SpotifyConnectionStatus> = withContext(Dispatchers.IO) {
        if (offlineMode) return@withContext emptyList<Track>() to SpotifyConnectionStatus.OFFLINE

        val targetLangs = languages.ifEmpty {
            listOf("Hindi", "Kannada", "Malayalam", "Tamil", "Telugu", "English")
        }.take(6)

        var saavnConnected = false

        val fetched = coroutineScope {
            val saavnIndiaTrendingDeferred = async {
                val tracks = searchSaavnFullTracks(query = "top hindi bollywood hits 2025 2026", defaultLanguage = "Hindi", limit = 20)
                if (tracks.isNotEmpty()) saavnConnected = true
                tracks
            }

            val saavnGlobalTrendingDeferred = async {
                val tracks = searchSaavnFullTracks(query = "top english global pop hits 2025 2026", defaultLanguage = "English", limit = 16)
                if (tracks.isNotEmpty()) saavnConnected = true
                tracks
            }

            val saavnWorldDeferred = async {
                val kpop = searchSaavnFullTracks(query = "BTS BLACKPINK Jungkook kpop", defaultLanguage = "Korean", limit = 6)
                val latin = searchSaavnFullTracks(query = "Bad Bunny Karol G reggaeton latin", defaultLanguage = "Spanish", limit = 6)
                val afro = searchSaavnFullTracks(query = "Burna Boy Rema Tyla afrobeats", defaultLanguage = "Afrobeats", limit = 6)
                val combined = (kpop + latin + afro)
                if (combined.isNotEmpty()) saavnConnected = true
                combined
            }

            val saavnDevotionalDeferred = async {
                val generalDevotional = searchSaavnFullTracks(
                    query = "hanuman chalisa shiv tandav bhajan mantra",
                    defaultLanguage = "Hindi",
                    limit = 12,
                    forceDevotional = true
                )
                val hanumanAnshTracks = searchSaavnFullTracks(
                    query = "Hanuman Ansh Sadhu Tiwari",
                    defaultLanguage = "Hindi",
                    limit = 12,
                    forceDevotional = true
                )
                val combined = (hanumanAnshTracks + generalDevotional).distinctBy { it.id }
                if (combined.isNotEmpty()) saavnConnected = true
                combined
            }

            val indianCreatorsLiveDeferred = async {
                val creatorQueries = listOf(
                    "Anirudh Ravichander latest hit songs 2025 2026" to "Tamil",
                    "Karan Aujla Diljit Dosanjh latest hit songs 2025 2026" to "Punjabi",
                    "Hanumankind Yo Yo Honey Singh Badshah latest 2025 2026" to "Hindi",
                    "Arijit Singh A R Rahman latest hit songs 2025 2026" to "Hindi",
                    "Sidhu Moose Wala Shubh AP Dhillon hit songs" to "Punjabi",
                    "Devi Sri Prasad Sushin Shyam Ravi Basrur hit songs 2025" to "Telugu"
                )
                val batches = creatorQueries.map { (q, lang) ->
                    async {
                        searchSaavnFullTracks(query = q, defaultLanguage = lang, limit = 8)
                    }
                }.awaitAll().flatten()
                if (batches.isNotEmpty()) saavnConnected = true
                batches
            }

            val spotifyChartsLiveDeferred = async {
                val chartQueries = listOf(
                    "Top 50 India trending" to "Hindi",
                    "Top 50 Global english hits" to "English"
                )
                val batches = chartQueries.map { (q, lang) ->
                    async {
                        fetchSaavnPlaylistTracks(query = q, defaultLanguage = lang, limit = 12)
                    }
                }.awaitAll().flatten()
                if (batches.isNotEmpty()) saavnConnected = true
                batches
            }

            val trendingWeekDeferred = async {
                try {
                    audiusApi.getTrendingTracks(time = "week")
                        .data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(15)
                        .map { dto ->
                            val track = dto.toDomainTrack(defaultLanguage = "English")
                            track.copy(
                                releaseYear = track.releaseYear.coerceAtLeast(2025),
                                era = MusicEra.TRENDING
                            )
                        }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius weekly trending fetch failed: ${e.message}")
                    emptyList()
                }
            }

            val trendingMonthDeferred = async {
                try {
                    audiusApi.getTrendingTracks(time = "month")
                        .data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(10)
                        .map { it.toDomainTrack(defaultLanguage = "English") }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius monthly trending fetch failed: ${e.message}")
                    emptyList()
                }
            }

            val classicsDeferred = async {
                searchArchiveFullTracks("indian classical OR bollywood classic", "Hindi")
            }

            val phonkDeferred = async {
                try {
                    val q1 = audiusApi.searchTracks(query = "phonk drift").data
                    val q2 = audiusApi.searchTracks(query = "brazilian phonk funk").data
                    (q1 + q2)
                        .filter { isEligibleFullAudiusTrack(it) }
                        .distinctBy { it.id }
                        .take(20)
                        .map {
                            it.toDomainTrack(defaultLanguage = "English", forcePhonk = true)
                        }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius phonk fetch failed: ${e.message}")
                    emptyList()
                }
            }

            val viralTrendDeferred = async {
                try {
                    val q1 = audiusApi.searchTracks(query = "trending viral 2026").data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(8)
                        .map { dto ->
                            val track = dto.toDomainTrack(defaultLanguage = "English")
                            track.copy(releaseYear = track.releaseYear.coerceAtLeast(2025), era = MusicEra.TRENDING)
                        }
                    val q2 = audiusApi.searchTracks(query = "bollywood trending 2026").data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(8)
                        .map { dto ->
                            val track = dto.toDomainTrack(defaultLanguage = "Hindi")
                            track.copy(releaseYear = track.releaseYear.coerceAtLeast(2025), era = MusicEra.TRENDING)
                        }
                    val q3 = audiusApi.searchTracks(query = "Sai Abhyankkar FA FA FA").data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(5)
                        .map { dto ->
                            val track = dto.toDomainTrack(defaultLanguage = "Tamil")
                            track.copy(releaseYear = track.releaseYear.coerceAtLeast(2025), era = MusicEra.TRENDING)
                        }
                    val q4 = audiusApi.searchTracks(query = "Boom Shaka KRSNA Dhanda Nyoliwala").data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(4)
                        .map { dto ->
                            val track = dto.toDomainTrack(defaultLanguage = "Hindi")
                            track.copy(releaseYear = track.releaseYear.coerceAtLeast(2025), era = MusicEra.TRENDING)
                        }
                    val q5 = audiusApi.searchTracks(query = "295 Sidhu Moose Wala").data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(4)
                        .map { it.toDomainTrack(defaultLanguage = "Punjabi").copy(era = MusicEra.TRENDING) }
                    (q4 + q5 + q3 + q2 + q1).distinctBy { it.id }.take(26)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius viral trend fetch failed: ${e.message}")
                    emptyList()
                }
            }

            val devotionalAudiusDeferred = async {
                try {
                    val q1 = audiusApi.searchTracks(query = "bhajan mantra devotional").data
                    val q2 = audiusApi.searchTracks(query = "shiva krishna kirtan").data
                    (q1 + q2)
                        .filter { isEligibleFullAudiusTrack(it) }
                        .distinctBy { it.id }
                        .take(18)
                        .map {
                            it.toDomainTrack(defaultLanguage = "Hindi", forceDevotional = true)
                        }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius devotional fetch failed: ${e.message}")
                    emptyList()
                }
            }

            val devotionalArchiveDeferred = async {
                searchArchiveFullTracks(
                    query = "hanuman chalisa OR gayatri mantra OR bhajan OR stotram OR kirtan",
                    defaultLanguage = "Sanskrit",
                    forceDevotional = true
                )
            }

            val langDeferreds = targetLangs.map { lang ->
                async {
                    val (tracks, status) = fetchTracksForLanguage(lang, offlineMode = false)
                    if (status == SpotifyConnectionStatus.LIVE) saavnConnected = true
                    tracks
                }
            }

            val allLists = listOf(
                saavnIndiaTrendingDeferred.await(),
                indianCreatorsLiveDeferred.await(),
                spotifyChartsLiveDeferred.await(),
                saavnGlobalTrendingDeferred.await(),
                saavnWorldDeferred.await(),
                saavnDevotionalDeferred.await(),
                trendingWeekDeferred.await(),
                viralTrendDeferred.await(),
                phonkDeferred.await(),
                trendingMonthDeferred.await(),
                devotionalAudiusDeferred.await(),
                devotionalArchiveDeferred.await(),
                classicsDeferred.await()
            ) + langDeferreds.awaitAll()
            allLists.flatten()
        }

        val unique = fetched.distinctBy { it.id }
        unique.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) {
                resolvedTrackCache[t.id] = t
            }
        }
        val status = if (saavnConnected) {
            SpotifyConnectionStatus.LIVE
        } else {
            SpotifyConnectionStatus.CATALOG_MODE
        }
        unique to status
    }

    suspend fun fetchTracksForCountry(
        countryCode: String,
        offlineMode: Boolean
    ): List<Track> = withContext(Dispatchers.IO) {
        val country = com.example.data.catalog.WorldCountriesCatalog.byCode(countryCode)
        if (offlineMode) return@withContext emptyList()
        val saavnTracks = searchSaavnFullTracks(
            query = country.searchQuery,
            defaultLanguage = country.language,
            limit = 14
        )
        val audiusTracks = try {
            audiusApi.searchTracks(query = country.searchQuery)
                .data
                .filter { isEligibleFullAudiusTrack(it) }
                .take(8)
                .map { it.toDomainTrack(defaultLanguage = country.language) }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            emptyList()
        }
        val combined = (saavnTracks + audiusTracks).distinctBy { it.id }
        combined.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) resolvedTrackCache[t.id] = t
        }
        combined
    }

    /**
     * Fetches the latest & biggest full-length 320kbps banger songs for an Indian Creator
     * directly from live internet music APIs (JioSaavn + Audius) so creator playlists stay updated.
     */
    suspend fun fetchTracksForCreator(
        creatorId: String,
        offlineMode: Boolean
    ): List<Track> = withContext(Dispatchers.IO) {
        if (offlineMode) return@withContext emptyList()
        val creator = com.example.data.catalog.IndianCreatorsCatalog.byId(creatorId)
        val combined = coroutineScope {
            val latestSaavn = async {
                searchSaavnFullTracks(
                    query = creator.searchQuery,
                    defaultLanguage = creator.language,
                    limit = 18
                )
            }
            val topHitsSaavn = async {
                searchSaavnFullTracks(
                    query = "${creator.name} best hit songs",
                    defaultLanguage = creator.language,
                    limit = 14
                )
            }
            val audiusLive = async {
                try {
                    audiusApi.searchTracks(query = creator.name)
                        .data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(8)
                        .map { it.toDomainTrack(defaultLanguage = creator.language) }
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    emptyList()
                }
            }
            (latestSaavn.await() + topHitsSaavn.await() + audiusLive.await()).distinctBy { it.id }
        }
        combined.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) resolvedTrackCache[t.id] = t
        }
        combined
    }

    /**
     * Live-fetches real full-length 320kbps tracks for any Spotify / Apple Music / Music App
     * chart playlist from public music playlists + songs (JioSaavn Playlists & Songs + Audius).
     */
    suspend fun fetchTracksForChartPlaylist(
        playlistId: String,
        offlineMode: Boolean
    ): List<Track> = withContext(Dispatchers.IO) {
        if (offlineMode) return@withContext emptyList()
        val def = com.example.data.catalog.SpotifyMusicAppPlaylistsCatalog.byId(playlistId)
        val combined = coroutineScope {
            val playlistTracksDeferred = async {
                fetchSaavnPlaylistTracks(
                    query = def.playlistSearchQuery,
                    defaultLanguage = def.language,
                    limit = 20
                )
            }
            val songSearchDeferred = async {
                searchSaavnFullTracks(
                    query = def.songSearchQuery,
                    defaultLanguage = def.language,
                    limit = 16
                )
            }
            val audiusDeferred = async {
                try {
                    audiusApi.searchTracks(query = def.songSearchQuery)
                        .data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(8)
                        .map { it.toDomainTrack(defaultLanguage = def.language) }
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    emptyList()
                }
            }
            (playlistTracksDeferred.await() + songSearchDeferred.await() + audiusDeferred.await())
                .distinctBy { it.id }
        }
        combined.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) resolvedTrackCache[t.id] = t
        }
        combined
    }

    private suspend fun fetchSaavnPlaylistTracks(
        query: String,
        defaultLanguage: String,
        limit: Int = 20
    ): List<Track> {
        val apis = listOf(saavnPrimaryApi, saavnMirrorApi)
        for (api in apis) {
            try {
                val searchResp = api.searchPlaylists(query = query, limit = 4)
                val playlistId = searchResp.data?.results
                    ?.firstOrNull { !it.id.isNullOrBlank() }
                    ?.id
                    ?: continue
                val detailResp = api.getPlaylistById(id = playlistId, limit = limit)
                val songs = detailResp.data?.songs.orEmpty()
                if (songs.isNotEmpty()) {
                    val mapped = songs.mapNotNull { dto ->
                        dto.toDomainTrack(defaultLanguage = defaultLanguage)
                    }.distinctBy { it.id }
                    if (mapped.isNotEmpty()) return mapped
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(MUSIC_API_TAG, "Saavn playlist fetch failed for '$query': ${e.message}")
            }
        }
        return emptyList()
    }

    /**
     * Live-fetches full-length 320kbps tracks from the Hanuman Ansh (2026) soundtrack via JioSaavn.
     */
    suspend fun fetchHanumanAnshTracks(offlineMode: Boolean): List<Track> = withContext(Dispatchers.IO) {
        if (offlineMode) return@withContext emptyList()
        val combined = coroutineScope {
            val albumSearch = async {
                searchSaavnFullTracks(
                    query = "Hanuman Ansh",
                    defaultLanguage = "Hindi",
                    limit = 16,
                    forceDevotional = true
                )
            }
            val artistSearch = async {
                searchSaavnFullTracks(
                    query = "Hanuman Ansh Sadhu Tiwari Shreyas Dharmadhikari Suneel Lodhi",
                    defaultLanguage = "Hindi",
                    limit = 14,
                    forceDevotional = true
                )
            }
            (albumSearch.await() + artistSearch.await()).distinctBy { it.id }
        }
        combined.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) resolvedTrackCache[t.id] = t
        }
        combined
    }

    suspend fun fetchTracksForLanguage(
        languageName: String,
        offlineMode: Boolean
    ): Pair<List<Track>, SpotifyConnectionStatus> = withContext(Dispatchers.IO) {
        if (offlineMode) {
            return@withContext RegionalHitsCatalog.tracksByLanguage(languageName) to SpotifyConnectionStatus.OFFLINE
        }
        val langMeta = SupportedLanguages.byName(languageName)
        val saavnQuery = when (langMeta.name.lowercase()) {
            "hindi" -> "hindi hit songs 2025 2026"
            "english" -> "top english pop hits 2025"
            "kannada" -> "kannada hit songs 2025"
            "malayalam" -> "malayalam hit songs 2025"
            "tamil" -> "tamil hit songs 2025"
            "telugu" -> "telugu hit songs 2025"
            "punjabi" -> "punjabi hit songs 2025"
            "marathi" -> "marathi hit songs 2025"
            "bengali" -> "bengali hit songs 2025"
            "gujarati" -> "gujarati garba hits"
            "urdu" -> "urdu sufi ghazal hits"
            "sanskrit" -> "sanskrit mantra stotram bhajan"
            "korean" -> "kpop BTS BLACKPINK Jungkook"
            "japanese" -> "jpop anime YOASOBI Fujii Kaze"
            "chinese" -> "mandopop Jay Chou"
            "spanish" -> "reggaeton latin Bad Bunny Karol G"
            "portuguese" -> "brazilian funk Anitta"
            "french" -> "french pop Stromae Indila"
            "german" -> "german pop Robin Schulz"
            "italian" -> "italian pop Maneskin"
            "arabic" -> "arabic pop Amr Diab"
            "turkish" -> "turkish pop Tarkan"
            "afrobeats" -> "afrobeats Burna Boy Rema Tyla"
            "caribbean" -> "reggae Bob Marley Sean Paul"
            else -> langMeta.spotifyQuery
        }

        // 1. JioSaavn 320kbps full-length tracks (zero login, direct MediaPlayer audio)
        val saavnTracks = searchSaavnFullTracks(
            query = saavnQuery,
            defaultLanguage = langMeta.name,
            limit = 14,
            forceDevotional = langMeta.name.equals("Sanskrit", ignoreCase = true)
        )

        // 2. Open full-length 320kbps Audius tracks so every language & country always plays full audio
        val audiusTracks = try {
            audiusApi.searchTracks(query = saavnQuery)
                .data
                .filter { isEligibleFullAudiusTrack(it) }
                .take(12)
                .map { it.toDomainTrack(defaultLanguage = langMeta.name) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "Audius language fetch failed for $languageName: ${e.message}")
            emptyList()
        }

        val combined = (saavnTracks + audiusTracks).distinctBy { it.id }
        combined.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) {
                resolvedTrackCache[t.id] = t
            }
        }
        combined to SpotifyConnectionStatus.LIVE
    }

    /**
     * Unified FULL-LENGTH search across JioSaavn 320kbps full songs, Audius 320kbps full songs,
     * Internet Archive full MP3s, and curated world + Indian catalog.
     */
    suspend fun searchAllTracks(
        query: String,
        preferredLanguages: List<String>,
        offlineMode: Boolean
    ): Pair<List<Track>, SpotifyConnectionStatus> = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        val preferredSet = preferredLanguages.map { it.lowercase() }.toSet()

        if (trimmed.isEmpty()) {
            return@withContext emptyList<Track>() to if (offlineMode) {
                SpotifyConnectionStatus.OFFLINE
            } else {
                currentOnlineStatus()
            }
        }

        if (offlineMode) {
            return@withContext emptyList<Track>() to SpotifyConnectionStatus.OFFLINE
        }

        val fallbackLang = preferredLanguages.firstOrNull() ?: "Hindi"
        val inferredLang = inferLanguageFromQuery(trimmed, fallbackLang)

        val liveResults = coroutineScope {
            val saavnDeferred = async {
                searchSaavnFullTracks(
                    query = trimmed,
                    defaultLanguage = inferredLang,
                    limit = 20
                )
            }

            val audiusDeferred = async {
                try {
                    audiusApi.searchTracks(query = trimmed)
                        .data
                        .filter { isEligibleFullAudiusTrack(it) }
                        .take(25)
                        .map { it.toDomainTrack(defaultLanguage = inferredLang) }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(MUSIC_API_TAG, "Audius search failed: ${e.message}")
                    emptyList()
                }
            }

            val archiveDeferred = async {
                searchArchiveFullTracks(trimmed, inferredLang)
            }

            saavnDeferred.await() + audiusDeferred.await() + archiveDeferred.await()
        }

        val catalogMatches = RegionalHitsCatalog.ALL_TRACKS.filter { track ->
            track.title.contains(trimmed, ignoreCase = true) ||
                track.artist.contains(trimmed, ignoreCase = true) ||
                track.album.contains(trimmed, ignoreCase = true) ||
                track.language.contains(trimmed, ignoreCase = true)
        }

        val results = liveResults + catalogMatches
        results.forEach { t ->
            if (!t.previewUrl.isNullOrBlank()) {
                resolvedTrackCache[t.id] = t
            }
        }

        val ranked = results
            .distinctBy { normalizeKey(it.title) + "|" + normalizeKey(it.artist.substringBefore(",")) }
            .sortedWith(compareByDescending { scoreSearchRelevance(it, trimmed, preferredSet) })

        ranked to SpotifyConnectionStatus.LIVE
    }

    // --- OFFICIAL YOUTUBE DATA API v3 HELPERS ---

    private suspend fun fetchYouTubeTrendingChart(
        regionCode: String,
        defaultLanguage: String,
        maxResults: Int
    ): List<Track> {
        return try {
            val resp = youtubeApi.getTrendingMusicVideos(
                regionCode = regionCode,
                maxResults = maxResults,
                apiKey = youtubeApiKey
            )
            resp.items.mapNotNull { item ->
                item.toDomainTrack(
                    defaultLanguage = defaultLanguage,
                    forceTrending = true
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "YouTube Data API v3 trending ($regionCode) unavailable: ${e.message}")
            emptyList()
        }
    }

    private suspend fun searchYouTubeFullTracks(
        query: String,
        defaultLanguage: String,
        regionCode: String = "IN",
        maxResults: Int = 15,
        forceDevotional: Boolean = false,
        forcePhonk: Boolean = false
    ): List<Track> {
        return try {
            val searchResp = youtubeApi.searchMusicVideos(
                query = query,
                regionCode = regionCode,
                maxResults = maxResults,
                apiKey = youtubeApiKey
            )
            val ids = searchResp.items
                .mapNotNull { it.id?.videoId }
                .filter { YouTubeParsingUtils.isValidVideoId(it) }
                .distinct()
            if (ids.isEmpty()) return emptyList()

            val detailsResp = youtubeApi.getVideosByIds(
                ids = ids.joinToString(","),
                apiKey = youtubeApiKey
            )
            detailsResp.items.mapNotNull { item ->
                item.toDomainTrack(
                    defaultLanguage = defaultLanguage,
                    forceDevotional = forceDevotional,
                    forcePhonk = forcePhonk
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "YouTube Data API v3 search failed for '$query': ${e.message}")
            emptyList()
        }
    }

    private suspend fun tryResolveYouTubeVideoForTrack(
        track: Track,
        cleanTitle: String,
        primaryArtist: String,
        cleanAlbum: String,
        excludeIds: Set<String> = emptySet(),
        preferAudioLyrical: Boolean = false
    ): Track? {
        return try {
            val albumPart = cleanAlbum.takeIf { it.isNotBlank() && !isGenericAlbumName(it) && !it.equals(cleanTitle, ignoreCase = true) }.orEmpty()
            val queries = buildList {
                if (preferAudioLyrical) {
                    add(listOf(cleanTitle, primaryArtist, "lyrical full song audio").filter { it.isNotBlank() }.joinToString(" "))
                    add(listOf(cleanTitle, albumPart.ifBlank { primaryArtist }, "official audio").filter { it.isNotBlank() }.joinToString(" "))
                } else {
                    add(listOf(cleanTitle, primaryArtist, albumPart, "official audio").filter { it.isNotBlank() }.joinToString(" "))
                    if (track.isRegionalHit) {
                        add(listOf(cleanTitle, albumPart.ifBlank { primaryArtist }, track.language, "full song").filter { it.isNotBlank() }.joinToString(" "))
                    }
                }
            }.distinct()

            var bestItem: YouTubeVideoItemDto? = null
            var bestScore = 0
            for (query in queries) {
                val searchResp = youtubeApi.searchMusicVideos(
                    query = query,
                    regionCode = if (track.isRegionalHit) "IN" else "US",
                    maxResults = 10,
                    apiKey = youtubeApiKey
                )
                val ids = searchResp.items
                    .mapNotNull { it.id?.videoId }
                    .filter { YouTubeParsingUtils.isValidVideoId(it) && it !in excludeIds }
                    .distinct()
                if (ids.isEmpty()) continue

                val details = youtubeApi.getVideosByIds(
                    ids = ids.joinToString(","),
                    apiKey = youtubeApiKey
                ).items

                for (item in details) {
                    val durMs = YouTubeParsingUtils.parseIso8601DurationMs(item.contentDetails?.duration)
                    if (!YouTubeParsingUtils.isValidVideoId(item.id) || item.id in excludeIds || durMs !in 60_000L..1_200_000L) continue
                    val rawTitle = YouTubeParsingUtils.decodeHtmlEntities(item.snippet?.title.orEmpty())
                    val rawChannel = YouTubeParsingUtils.decodeHtmlEntities(item.snippet?.channelTitle.orEmpty())
                    val lowerTitle = rawTitle.lowercase()
                    if (isRejectedAudioVariant(lowerTitle)) continue

                    val score = scoreCandidateMatch(
                        target = track,
                        cleanTargetTitle = cleanTitle,
                        cleanTargetAlbum = cleanAlbum,
                        candRawTitle = rawTitle,
                        candRawCreator = rawChannel,
                        isYouTube = true
                    )
                    if (score > bestScore && score >= 135) {
                        bestScore = score
                        bestItem = item
                    }
                }
                if (bestScore >= 180) break
            }

            val best = bestItem ?: return null
            val durMs = YouTubeParsingUtils.parseIso8601DurationMs(best.contentDetails?.duration)
            track.copy(
                youtubeVideoId = best.id,
                previewUrl = null,
                coverUrl = track.coverUrl ?: best.snippet?.thumbnails?.bestUrl(),
                durationMs = if (durMs >= 60_000L) durMs else track.durationMs,
                isFullLengthStream = true
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "YouTube track resolve skipped for '${track.title}': ${e.message}")
            null
        }
    }

    private fun YouTubeVideoItemDto.toDomainTrack(
        defaultLanguage: String,
        forceTrending: Boolean = false,
        forceDevotional: Boolean = false,
        forcePhonk: Boolean = false
    ): Track? {
        val videoId = id?.trim()
        if (!YouTubeParsingUtils.isValidVideoId(videoId)) return null

        val rawTitle = YouTubeParsingUtils.decodeHtmlEntities(snippet?.title.orEmpty())
        if (rawTitle.isBlank()) return null
        val lowerTitle = rawTitle.lowercase()
        if (lowerTitle.contains("#shorts") || lowerTitle.contains("ringtone") || lowerTitle.contains("status video")) {
            return null
        }

        val durMs = YouTubeParsingUtils.parseIso8601DurationMs(contentDetails?.duration)
        if (durMs < 60_000L || durMs > 1_200_000L) return null

        val rawArtist = YouTubeParsingUtils.cleanChannelAsArtist(snippet?.channelTitle)
        val phonk = forcePhonk || isPhonkText(rawTitle, rawArtist)
        val devotional = !phonk && (forceDevotional || isDevotionalText(rawTitle, rawArtist))
        val detectedLang = detectLanguage(
            genre = "",
            album = "",
            title = rawTitle,
            artist = rawArtist,
            fallback = defaultLanguage
        )
        val langMeta = SupportedLanguages.byName(detectedLang)
        val year = snippet?.publishedAt?.take(4)?.toIntOrNull()?.coerceIn(1960, 2026) ?: 2026

        return Track(
            id = "yt_$videoId",
            title = cleanTrackTitle(rawTitle).take(120),
            artist = rawArtist.take(120),
            album = when {
                phonk -> "Phonk & Drift Bass"
                devotional -> "Devotional & Bhakti"
                forceTrending -> "YouTube Trending Charts"
                else -> "${langMeta.name} Full Audio"
            },
            language = langMeta.name,
            durationMs = durMs,
            accentHex = when {
                phonk -> 0xFFAA00FF
                devotional -> 0xFFFFB300
                else -> langMeta.accentHex
            },
            coverUrl = snippet?.thumbnails?.bestUrl(),
            previewUrl = null,
            localCoverRes = if (devotional) R.drawable.img_devotional_cover_1797078917191 else null,
            tempoBpm = when {
                phonk -> 132
                devotional -> 86
                else -> 114
            },
            scaleType = when {
                phonk -> "SYNTH"
                devotional -> "RAGA"
                langMeta.isIndianRegional -> "MELODY"
                else -> "POP"
            },
            isRegionalHit = langMeta.isIndianRegional,
            releaseYear = year,
            era = if (forceTrending || phonk) MusicEra.TRENDING else eraForYear(year),
            isFullLengthStream = true,
            isDevotional = devotional,
            isPhonk = phonk,
            youtubeVideoId = videoId
        )
    }

    private suspend fun searchArchiveFullTracks(
        query: String,
        defaultLanguage: String,
        forceDevotional: Boolean = false
    ): List<Track> {
        if (query.length < 3) return emptyList()
        return try {
            val safe = query.replace("\"", "").take(90)
            val resp = archiveApi.searchAudio(
                query = "mediatype:audio AND ($safe)",
                rows = 8
            )
            val docs = resp.response?.docs.orEmpty().take(6)
            coroutineScope {
                docs.map { doc ->
                    async {
                        val id = doc.identifier ?: return@async null
                        val meta = runCatching { archiveApi.getMetadata(id) }.getOrNull() ?: return@async null
                        val mp3 = meta.files.firstOrNull { file ->
                            val name = file.name.orEmpty()
                            val durSec = file.length?.toDoubleOrNull() ?: 180.0
                            name.endsWith(".mp3", ignoreCase = true) &&
                                !name.contains("_64kb", ignoreCase = true) &&
                                durSec >= 60.0 && durSec <= 1200.0
                        } ?: return@async null

                        val encodedName = URLEncoder.encode(mp3.name, "UTF-8").replace("+", "%20")
                        val durMs = ((mp3.length?.toDoubleOrNull() ?: 210.0) * 1000.0).toLong().coerceIn(60_000L, 1_200_000L)
                        val title = doc.title?.trim().takeUnless { it.isNullOrBlank() }
                            ?: mp3.name.orEmpty().substringBeforeLast('.')
                        val devotional = forceDevotional || isDevotionalText(title, "")
                        val langName = detectLanguage("", "", title, "", defaultLanguage)
                        val langMeta = SupportedLanguages.byName(langName)

                        Track(
                            id = "ia_${id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(42)}",
                            title = title.take(120),
                            artist = if (devotional) "Sacred Devotional Archive" else "Open Audio Archive",
                            album = if (devotional) "Devotional & Bhakti" else "Full Recording",
                            language = langMeta.name,
                            durationMs = durMs,
                            accentHex = if (devotional) 0xFFFFB300 else langMeta.accentHex,
                            coverUrl = "https://archive.org/services/img/$id",
                            previewUrl = "https://archive.org/download/$id/$encodedName",
                            localCoverRes = if (devotional) R.drawable.img_devotional_cover_1797078917191 else null,
                            isRegionalHit = langMeta.isIndianRegional,
                            releaseYear = 1995,
                            era = MusicEra.CLASSIC,
                            isFullLengthStream = true,
                            isDevotional = devotional
                        )
                    }
                }.awaitAll().filterNotNull()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "Archive search failed: ${e.message}")
            emptyList()
        }
    }

    private fun isEligibleFullAudiusTrack(dto: AudiusTrackDto): Boolean {
        if (dto.id.isNullOrBlank() || dto.title.isNullOrBlank()) return false
        if (dto.isStreamable == false || dto.isStreamGated == true) return false
        val dur = dto.duration ?: 0
        if (dur < 60 || dur > 1200) return false
        val lower = dto.title.lowercase()
        if (lower.contains("ringtone") || lower.contains("karaoke")) return false
        return true
    }

    private fun scoreSearchRelevance(track: Track, query: String, preferredSet: Set<String>): Int {
        val q = query.lowercase()
        val title = track.title.lowercase()
        val artist = track.artist.lowercase()
        val album = track.album.lowercase()
        var score = 0
        if (title == q) score += 200
        else if (title.startsWith(q)) score += 140
        else if (title.contains(q)) score += 90
        if (artist.contains(q)) score += 70
        if (album.contains(q)) score += 40
        if (track.id.startsWith("js_")) score += 95
        if (track.id.startsWith("au_")) score += 55
        if (track.id.startsWith("yt_")) score += 45
        if (track.language.lowercase() in preferredSet) score += 25
        return score
    }

    private fun pickBestFullAudiusMatch(
        results: List<AudiusTrackDto>,
        target: Track,
        primaryArtist: String
    ): AudiusTrackDto? {
        val cleanTargetTitle = cleanTrackTitle(target.title)
        val cleanTargetAlbum = cleanTrackTitle(target.album)
        if (normalizeKey(cleanTargetTitle).length < 3) return null

        var bestDto: AudiusTrackDto? = null
        var bestScore = 0
        for (dto in results) {
            if (!isEligibleFullAudiusTrack(dto)) continue
            val rawTitle = dto.title.orEmpty()
            if (isRejectedAudioVariant(rawTitle.lowercase())) continue
            val creatorText = listOfNotNull(dto.user?.name, dto.user?.handle).joinToString(" ")

            val score = scoreCandidateMatch(
                target = target,
                cleanTargetTitle = cleanTargetTitle,
                cleanTargetAlbum = cleanTargetAlbum,
                candRawTitle = rawTitle,
                candRawCreator = creatorText,
                isYouTube = false
            )
            // Require BOTH a strict title match AND a verified artist/album match so random DJs never hijack songs
            if (score > bestScore && score >= 155) {
                bestScore = score
                bestDto = dto
            }
        }
        return bestDto
    }

    private suspend fun tryResolveArchiveFullMp3(
        track: Track,
        cleanTitle: String,
        primaryArtist: String,
        cleanAlbum: String
    ): String? {
        val targetTitleNorm = normalizeKey(cleanTitle)
        if (targetTitleNorm.length < 3) return null
        if (targetTitleNorm.length == 3 && primaryArtist.isBlank()) return null

        return try {
            val safeTitle = cleanTitle.replace("\"", "").take(60)
            val safeArtist = primaryArtist.replace("\"", "").take(50)
            val safeAlbum = cleanAlbum
                .takeIf { it.isNotBlank() && !isGenericAlbumName(it) && !it.equals(cleanTitle, ignoreCase = true) }
                ?.replace("\"", "")
                ?.take(50)
                .orEmpty()

            val query = when {
                safeArtist.isNotBlank() && safeAlbum.isNotBlank() ->
                    "mediatype:audio AND title:\"$safeTitle\" AND (\"$safeArtist\" OR \"$safeAlbum\")"
                safeArtist.isNotBlank() ->
                    "mediatype:audio AND title:\"$safeTitle\" AND \"$safeArtist\""
                else ->
                    "mediatype:audio AND title:\"$safeTitle\""
            }
            val searchResp = archiveApi.searchAudio(query = query, rows = 6)
            val docs = searchResp.response?.docs.orEmpty()

            for (doc in docs) {
                val identifier = doc.identifier?.takeIf { it.isNotBlank() } ?: continue
                val docTitle = doc.title.orEmpty()
                if (isRejectedAudioVariant(docTitle.lowercase())) continue

                val meta = runCatching { archiveApi.getMetadata(identifier) }.getOrNull() ?: continue
                val validMp3s = meta.files.filter { file ->
                    val name = file.name.orEmpty()
                    val durSec = file.length?.toDoubleOrNull() ?: 120.0
                    name.endsWith(".mp3", ignoreCase = true) &&
                        !name.contains("_64kb", ignoreCase = true) &&
                        durSec in 60.0..1200.0
                }
                if (validMp3s.isEmpty()) continue

                // Score every individual MP3 file inside the item so multi-track compilations never play Track 01 by mistake
                var bestFile: com.example.data.music.ArchiveFileDto? = null
                var bestFileScore = 0
                for (file in validMp3s) {
                    val fileLabel = listOfNotNull(
                        file.title,
                        file.name?.substringBeforeLast('.')?.replace('_', ' ')?.replace('-', ' ')
                    ).joinToString(" ")
                    val candTitle = if (validMp3s.size == 1) "$fileLabel $docTitle" else fileLabel
                    val candCreator = listOfNotNull(file.artist, docTitle, identifier).joinToString(" ")
                    if (isRejectedAudioVariant(candTitle.lowercase())) continue

                    val score = scoreCandidateMatch(
                        target = track,
                        cleanTargetTitle = cleanTitle,
                        cleanTargetAlbum = cleanAlbum,
                        candRawTitle = candTitle,
                        candRawCreator = candCreator,
                        isYouTube = false
                    )
                    if (score > bestFileScore && score >= 155) {
                        bestFileScore = score
                        bestFile = file
                    }
                }

                if (bestFile != null && !bestFile.name.isNullOrBlank()) {
                    val encodedName = URLEncoder.encode(bestFile.name, "UTF-8").replace("+", "%20")
                    return "https://archive.org/download/$identifier/$encodedName"
                }
            }
            null
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(MUSIC_API_TAG, "Archive.org resolve skipped for '$cleanTitle': ${e.message}")
            null
        }
    }

    private fun scoreCandidateMatch(
        target: Track,
        cleanTargetTitle: String,
        cleanTargetAlbum: String,
        candRawTitle: String,
        candRawCreator: String,
        isYouTube: Boolean
    ): Int {
        val targetTitleNorm = normalizeKey(cleanTargetTitle)
        if (targetTitleNorm.length < 3) return 0

        val candTitleLower = candRawTitle.lowercase()
        val candTitleNorm = normalizeKey(cleanTrackTitle(candRawTitle))
        val candFullNorm = normalizeKey("$candRawTitle $candRawCreator")
        val candCreatorNorm = normalizeKey(candRawCreator)

        // 1. Strict Title Verification (NEVER match tiny substrings of a long song title)
        val titleScore = when {
            candTitleNorm == targetTitleNorm -> 130
            targetTitleNorm.length == 3 -> {
                val wordMatch = Regex("\\b${Regex.escape(targetTitleNorm)}\\b").containsMatchIn(candTitleLower)
                if (wordMatch) 110 else 0
            }
            candTitleNorm.contains(targetTitleNorm) -> 110
            else -> {
                val targetWords = extractMeaningfulWords(cleanTargetTitle)
                if (targetWords.size >= 2) {
                    val matchedWords = targetWords.count { w ->
                        candTitleLower.contains(w) || candTitleNorm.contains(normalizeKey(w))
                    }
                    if (matchedWords == targetWords.size) 105
                    else if (targetWords.size >= 3 && matchedWords.toFloat() / targetWords.size >= 0.75f) 95
                    else 0
                } else {
                    0
                }
            }
        }
        if (titleScore == 0) return 0

        // 2. Strict Artist / Film-Album Verification (MANDATORY to prevent homonym wrong songs)
        val artistMatchTokens = buildArtistMatchTokens(target.artist)
        val artistMatches = artistMatchTokens.any { token ->
            candCreatorNorm.contains(token) || candFullNorm.contains(token)
        }

        val albumNorm = normalizeKey(cleanTargetAlbum)
        val albumMatches = !isGenericAlbumName(cleanTargetAlbum) &&
            albumNorm.length >= 4 &&
            albumNorm != targetTitleNorm &&
            candFullNorm.contains(albumNorm)

        if (!artistMatches && !albumMatches) {
            return 0
        }

        var total = titleScore
        if (artistMatches) total += 60
        if (albumMatches) total += 45

        if (isYouTube) {
            val lowerAll = "$candRawTitle $candRawCreator".lowercase()
            if (lowerAll.contains(" - topic") || lowerAll.contains("official audio") || lowerAll.contains("lyrical") || lowerAll.contains("full song")) {
                total += 25
            }
            val officialLabels = listOf(
                "t-series", "sony music", "think music", "lahari", "saregama", "zee music",
                "aditya music", "junglee music", "tips", "sun tv", "yrf", "dharma",
                "kalamkaar", "speed records", "white hill", "anand audio", "muzik247",
                "manorama music", "silly monks", "universal music", "warner music"
            )
            if (officialLabels.any { lowerAll.contains(it) }) {
                total += 20
            }
        }
        return total
    }

    private fun buildArtistMatchTokens(artistField: String): List<String> {
        val parts = artistField.split(",", "&", "feat.", "ft.", ignoreCase = true)
            .map { it.trim() }
            .filter { it.isNotBlank() }
        val tokens = mutableListOf<String>()
        for (part in parts) {
            val fullNorm = normalizeKey(part)
            if (fullNorm.length >= 4) tokens.add(fullNorm)
            val words = extractMeaningfulWords(part)
            for (w in words) {
                val wn = normalizeKey(w)
                if (wn.length >= 4) tokens.add(wn)
            }
            // Common Indian legend aliases
            if (fullNorm.contains("balasubrahmanyam")) tokens.add("spb")
            if (fullNorm.contains("arrahman")) tokens.add("rahman")
            if (fullNorm.contains("ilaiyaraaja")) tokens.add("ilayaraja")
            if (fullNorm.contains("sidhumoosewala")) tokens.add("moosewala")
        }
        return tokens.distinct()
    }

    private fun extractMeaningfulWords(raw: String): List<String> {
        val stopWords = setOf(
            "the", "and", "for", "from", "with", "feat", "official", "audio", "video",
            "full", "song", "songs", "music", "single", "version", "original", "hits",
            "trending", "viral", "classic", "classics", "indian", "regional", "remix",
            "hindi", "tamil", "telugu", "kannada", "malayalam", "punjabi", "marathi",
            "bengali", "gujarati", "odia", "assamese", "bhojpuri", "rajasthani", "haryanvi",
            "urdu", "sanskrit", "english", "2024", "2025", "2026"
        )
        return raw.lowercase()
            .replace("$", "s")
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length >= 3 && it !in stopWords }
    }

    private fun isGenericAlbumName(album: String): Boolean {
        val lower = album.lowercase().trim()
        if (lower.length < 3) return true
        val genericMarkers = listOf(
            "single", "think indie", "hits", "viral", "trending", "classics", "gold",
            "legacy", "party", "wedding", "club", "folk", "bass", "romance", "indie",
            "bhakti", "devotional", "bhajan", "mantra", "chants", "phonk", "drift",
            "full recording", "full track", "full audio", "charts"
        )
        return genericMarkers.any { lower.contains(it) }
    }

    private fun isRejectedAudioVariant(lowerTitle: String): Boolean {
        val blocked = listOf(
            "#shorts", "status video", "ringtone", "karaoke", "instrumental",
            "8d audio", "8d ", "slowed", "reverb", "nightcore", "sped up",
            "reaction", "interview", "trailer", "teaser", "making of",
            "piano cover", "guitar cover", "flute cover", "violin cover",
            "type beat", "podcast", "audiobook", "jukebox", "mashup", "nonstop"
        )
        return blocked.any { lowerTitle.contains(it) }
    }

    private fun AudiusTrackDto.toDomainTrack(
        defaultLanguage: String,
        forceDevotional: Boolean = false,
        forcePhonk: Boolean = false
    ): Track {
        val rawTitle = title?.trim().orEmpty().ifBlank { "Untitled" }
        val rawArtist = user?.name?.trim().orEmpty().ifBlank { "Artist" }
        val phonk = forcePhonk || isPhonkText("$rawTitle ${genre.orEmpty()} ${mood.orEmpty()}", rawArtist)
        val devotional = !phonk && (forceDevotional || isDevotionalText("$rawTitle ${genre.orEmpty()} ${mood.orEmpty()}", rawArtist))
        val detectedLang = detectLanguage(
            genre = genre.orEmpty(),
            album = mood.orEmpty(),
            title = rawTitle,
            artist = rawArtist,
            fallback = defaultLanguage
        )
        val langMeta = SupportedLanguages.byName(detectedLang)
        val year = releaseDate?.take(4)?.toIntOrNull()?.coerceIn(1960, 2026) ?: 2024
        val trackIdSafe = id?.replace(Regex("[^a-zA-Z0-9_\\-]"), "") ?: abs(rawTitle.hashCode()).toString()
        val cover = artwork?.large ?: artwork?.medium ?: trackImage?.large ?: trackImage?.medium

        return Track(
            id = "au_$trackIdSafe",
            title = rawTitle.take(120),
            artist = rawArtist.take(120),
            album = when {
                phonk -> "Phonk & Drift Bass"
                devotional -> "Devotional & Bhakti"
                else -> genre?.takeIf { it.isNotBlank() } ?: "Full Track"
            },
            language = langMeta.name,
            durationMs = ((duration ?: 210) * 1000L).coerceIn(60_000L, 1_200_000L),
            accentHex = when {
                phonk -> 0xFFAA00FF
                devotional -> 0xFFFFB300
                else -> langMeta.accentHex
            },
            coverUrl = cover,
            previewUrl = "https://api.audius.co/v1/tracks/$id/stream?app_name=SoundWave",
            localCoverRes = if (devotional) R.drawable.img_devotional_cover_1797078917191 else null,
            tempoBpm = when {
                phonk -> 132
                devotional -> 86
                else -> 110
            },
            scaleType = when {
                phonk -> "SYNTH"
                devotional -> "RAGA"
                langMeta.isIndianRegional -> "MELODY"
                else -> "POP"
            },
            isRegionalHit = langMeta.isIndianRegional,
            releaseYear = year,
            era = if (phonk) MusicEra.TRENDING else eraForYear(year),
            isFullLengthStream = true,
            isDevotional = devotional,
            isPhonk = phonk
        )
    }

    private fun isPhonkText(titleAndGenre: String, artist: String): Boolean {
        val s = "$titleAndGenre $artist".lowercase()
        val keywords = listOf(
            "phonk", "drift", "montagem", "cowbell", "brazilian funk",
            "funk", "kordhell", "dvrst", "interworld", "moondeity",
            "hensonn", "eternxlkz", "dxrk", "atlxs", "automotivo"
        )
        return keywords.any { s.contains(it) }
    }

    private fun isDevotionalText(titleAndGenre: String, artist: String): Boolean {
        val s = "$titleAndGenre $artist".lowercase()
        val keywords = listOf(
            "bhajan", "mantra", "chalisa", "aarti", "arti", "stotram", "stotra",
            "devotional", "bhakti", "kirtan", "shabad", "gurbani", "gayatri",
            "shiva", "shiv ", "parvati", "parvathi", "shankar", "krishna", "govind",
            "hanuman", "ganesh", "ganpati", "ganaraya", "lakshmi", "durga", "devi ",
            "ram ", "rama", "siya ram", "vishnu",
            "suprabhatam", "sahasranam", "harivarasanam", "kavasam", "abhang",
            "annamayya", "ayyappa", "murugan", "venkatesa", "raghavendra",
            "gospel", "hymn", "worship", "praise", "qawwali", "naat", "sufi"
        )
        return keywords.any { s.contains(it) }
    }

    private fun cleanTrackTitle(raw: String): String =
        raw.replace(Regex("\\s*\\([^)]*\\)"), "")
            .replace(Regex("\\s*\\[[^]]*]"), "")
            .replace(Regex("\\s*\\|.*$"), "")
            .replace(Regex("\\s*-\\s*From.*$", RegexOption.IGNORE_CASE), "")
            .trim()
            .ifBlank { raw.trim() }

    private fun normalizeKey(raw: String): String =
        raw.lowercase().replace("$", "s").replace(Regex("[^a-z0-9]"), "")

    private fun eraForYear(year: Int): MusicEra = when {
        year <= 1999 -> MusicEra.CLASSIC
        year <= 2019 -> MusicEra.EVERGREEN
        year <= 2022 -> MusicEra.NEW_RELEASE
        else -> MusicEra.TRENDING
    }

    private fun inferLanguageFromQuery(query: String, fallback: String): String {
        val q = query.lowercase()
        SupportedLanguages.ALL.forEach { lang ->
            if (q.contains(lang.name.lowercase())) return lang.name
        }
        return when {
            q.contains("sanskrit") || q.contains("mantra") || q.contains("stotram") || q.contains("suprabhatam") -> "Sanskrit"
            q.contains("bollywood") || q.contains("bhajan") || q.contains("chalisa") || q.contains("aarti") -> "Hindi"
            q.contains("sandalwood") -> "Kannada"
            q.contains("mollywood") || q.contains("harivarasanam") -> "Malayalam"
            q.contains("kollywood") || q.contains("kavasam") -> "Tamil"
            q.contains("tollywood") || q.contains("annamayya") -> "Telugu"
            q.contains("bhangra") || q.contains("gurbani") || q.contains("shabad") -> "Punjabi"
            q.contains("garba") -> "Gujarati"
            q.contains("abhang") -> "Marathi"
            q.contains("ghazal") || q.contains("qawwali") -> "Urdu"
            q.contains("kpop") || q.contains("k-pop") || q.contains("korea") || q.contains("bts") || q.contains("blackpink") -> "Korean"
            q.contains("jpop") || q.contains("j-pop") || q.contains("japan") || q.contains("anime") || q.contains("yoasobi") -> "Japanese"
            q.contains("mandopop") || q.contains("cpop") || q.contains("china") || q.contains("taiwan") || q.contains("cantopop") -> "Chinese"
            q.contains("latin") || q.contains("reggaeton") || q.contains("mexico") || q.contains("spain") || q.contains("colombia") -> "Spanish"
            q.contains("brazil") || q.contains("sertanejo") || q.contains("mpb") || q.contains("anitta") -> "Portuguese"
            q.contains("france") || q.contains("chanson") || q.contains("stromae") || q.contains("indila") -> "French"
            q.contains("germany") || q.contains("deutsch") || q.contains("rammstein") -> "German"
            q.contains("italy") || q.contains("sanremo") || q.contains("maneskin") -> "Italian"
            q.contains("russia") || q.contains("ukraine") || q.contains("slavic") -> "Russian"
            q.contains("sweden") || q.contains("norway") || q.contains("denmark") || q.contains("finland") || q.contains("scandi") -> "Nordic"
            q.contains("egypt") || q.contains("lebanon") || q.contains("morocco") || q.contains("dubai") || q.contains("khaleeji") -> "Arabic"
            q.contains("turkey") || q.contains("tarkan") || q.contains("anatolian") -> "Turkish"
            q.contains("iran") || q.contains("farsi") -> "Persian"
            q.contains("africa") || q.contains("nigeria") || q.contains("amapiano") || q.contains("ghana") || q.contains("kenya") || q.contains("burna") -> "Afrobeats"
            q.contains("jamaica") || q.contains("reggae") || q.contains("dancehall") || q.contains("soca") || q.contains("marley") -> "Caribbean"
            q.contains("philippines") || q.contains("indonesia") || q.contains("vietnam") || q.contains("thailand") || q.contains("malaysia") || q.contains("opm") -> "Southeast Asian"
            q.contains("australia") || q.contains("new zealand") || q.contains("aussie") -> "Australian"
            q.contains("usa") || q.contains("america") || q.contains("canada") || q.contains("country") -> "American"
            else -> fallback
        }
    }

    private fun detectLanguage(
        genre: String,
        album: String,
        title: String,
        artist: String,
        fallback: String
    ): String {
        val combined = "$genre $album $title $artist".lowercase()
        return when {
            combined.contains("sanskrit") || combined.contains("gayatri") || combined.contains("stotram") || combined.contains("suprabhatam") || combined.contains("sahasranam") -> "Sanskrit"
            combined.contains("kannada") || combined.contains("sandalwood") -> "Kannada"
            combined.contains("malayalam") || combined.contains("mollywood") || combined.contains("harivarasanam") -> "Malayalam"
            combined.contains("tamil") || combined.contains("kollywood") || combined.contains("kavasam") -> "Tamil"
            combined.contains("telugu") || combined.contains("tollywood") || combined.contains("annamayya") -> "Telugu"
            combined.contains("punjabi") || combined.contains("bhangra") || combined.contains("gurbani") || combined.contains("shabad") || combined.contains("sidhu moose") || combined.contains("moosetape") -> "Punjabi"
            combined.contains("marathi") || combined.contains("abhang") -> "Marathi"
            combined.contains("bengali") || combined.contains("bangla") -> "Bengali"
            combined.contains("gujarati") || combined.contains("garba") -> "Gujarati"
            combined.contains("bhojpuri") -> "Bhojpuri"
            combined.contains("odia") || combined.contains("oriya") -> "Odia"
            combined.contains("assamese") -> "Assamese"
            combined.contains("rajasthani") -> "Rajasthani"
            combined.contains("haryanvi") -> "Haryanvi"
            combined.contains("urdu") || combined.contains("ghazal") || combined.contains("qawwali") || combined.contains("sufi") -> "Urdu"
            combined.contains("korean") || combined.contains("k-pop") || combined.contains("kpop") || combined.contains("bts") || combined.contains("blackpink") || combined.contains("jungkook") || combined.contains("newjeans") || combined.contains("stray kids") -> "Korean"
            combined.contains("japanese") || combined.contains("j-pop") || combined.contains("jpop") || combined.contains("yoasobi") || combined.contains("fujii kaze") || combined.contains("kenshi yonezu") || combined.contains("creepy nuts") -> "Japanese"
            combined.contains("chinese") || combined.contains("mandopop") || combined.contains("cantopop") || combined.contains("jay chou") || combined.contains("g.e.m.") -> "Chinese"
            combined.contains("spanish") || combined.contains("reggaeton") || combined.contains("latin") || combined.contains("bad bunny") || combined.contains("karol g") || combined.contains("peso pluma") || combined.contains("feid") || combined.contains("shakira") -> "Spanish"
            combined.contains("portuguese") || combined.contains("brazil") || combined.contains("sertanejo") || combined.contains("anitta") || combined.contains("alok") || combined.contains("gusttavo lima") -> "Portuguese"
            combined.contains("french") || combined.contains("stromae") || combined.contains("indila") || combined.contains("aya nakamura") || combined.contains("gims") -> "French"
            combined.contains("german") || combined.contains("deutsch") || combined.contains("rammstein") || combined.contains("apache 207") || combined.contains("robin schulz") -> "German"
            combined.contains("italian") || combined.contains("maneskin") || combined.contains("måneskin") || combined.contains("mahmood") || combined.contains("laura pausini") -> "Italian"
            combined.contains("russian") || combined.contains("miyagi") || combined.contains("rauf & faik") -> "Russian"
            combined.contains("nordic") || combined.contains("swedish") || combined.contains("norwegian") || combined.contains("alan walker") || combined.contains("zara larsson") || combined.contains("avicii") -> "Nordic"
            combined.contains("arabic") || combined.contains("amr diab") || combined.contains("saad lamjarred") || combined.contains("nancy ajram") || combined.contains("elyanna") -> "Arabic"
            combined.contains("turkish") || combined.contains("tarkan") || combined.contains("mabel matiz") || combined.contains("sezen aksu") -> "Turkish"
            combined.contains("persian") || combined.contains("farsi") || combined.contains("mohsen yeganeh") || combined.contains("shadmehr") -> "Persian"
            combined.contains("afrobeats") || combined.contains("amapiano") || combined.contains("burna boy") || combined.contains("rema") || combined.contains("tyla") || combined.contains("wizkid") || combined.contains("davido") || combined.contains("asake") -> "Afrobeats"
            combined.contains("caribbean") || combined.contains("reggae") || combined.contains("dancehall") || combined.contains("bob marley") || combined.contains("sean paul") || combined.contains("shenseea") -> "Caribbean"
            combined.contains("southeast asian") || combined.contains("sb19") || combined.contains("tulus") || combined.contains("son tung") || combined.contains("jeff satur") -> "Southeast Asian"
            combined.contains("australian") || combined.contains("tame impala") || combined.contains("kid laroi") || combined.contains("troye sivan") -> "Australian"
            combined.contains("bollywood") || combined.contains("hindi") || combined.contains("desi") || combined.contains("indian") || combined.contains("bhajan") || combined.contains("chalisa") -> "Hindi"
            else -> fallback
        }
    }
}
