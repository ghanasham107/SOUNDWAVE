package com.example.data.music

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Full-Length Music Search API (320kbps / 160kbps / 96kbps full AAC/MP4 streams).
 * Streams full songs natively via Android MediaPlayer with zero API keys bundled in the app,
 * zero login prompts, and zero external redirects.
 */
interface SaavnMusicApi {
    @GET("api/search/songs")
    suspend fun searchSongs(
        @Query("query") query: String,
        @Query("page") page: Int = 0,
        @Query("limit") limit: Int = 12
    ): SaavnSearchResponse

    @GET("api/search/playlists")
    suspend fun searchPlaylists(
        @Query("query") query: String,
        @Query("page") page: Int = 0,
        @Query("limit") limit: Int = 5
    ): SaavnPlaylistSearchResponse

    @GET("api/playlists")
    suspend fun getPlaylistById(
        @Query("id") id: String,
        @Query("limit") limit: Int = 25
    ): SaavnPlaylistDetailResponse
}

data class SaavnSearchResponse(
    val success: Boolean = false,
    val data: SaavnSearchDataDto? = null
)

data class SaavnSearchDataDto(
    val total: Int = 0,
    val results: List<SaavnSongDto> = emptyList()
)

data class SaavnPlaylistSearchResponse(
    val success: Boolean = false,
    val data: SaavnPlaylistSearchDataDto? = null
)

data class SaavnPlaylistSearchDataDto(
    val total: Int = 0,
    val results: List<SaavnPlaylistSummaryDto> = emptyList()
)

data class SaavnPlaylistSummaryDto(
    val id: String? = null,
    val name: String? = null,
    val songCount: Int? = null
)

data class SaavnPlaylistDetailResponse(
    val success: Boolean = false,
    val data: SaavnPlaylistDetailDto? = null
)

data class SaavnPlaylistDetailDto(
    val id: String? = null,
    val name: String? = null,
    val songs: List<SaavnSongDto> = emptyList()
)

data class SaavnSongDto(
    val id: String? = null,
    val name: String? = null,
    val year: String? = null,
    val duration: Int? = null,
    val language: String? = null,
    val label: String? = null,
    val album: SaavnAlbumDto? = null,
    val artists: SaavnArtistsWrapperDto? = null,
    val primaryArtists: String? = null,
    val image: List<SaavnQualityUrlDto> = emptyList(),
    val downloadUrl: List<SaavnQualityUrlDto> = emptyList()
) {
    fun bestArtistNames(): String {
        val structured = artists?.primary.orEmpty()
            .plus(artists?.featured.orEmpty())
            .ifEmpty { artists?.all.orEmpty() }
            .mapNotNull { it.name?.trim()?.takeIf { n -> n.isNotBlank() } }
            .distinct()
        if (structured.isNotEmpty()) return structured.joinToString(", ")
        return primaryArtists?.trim().orEmpty()
    }

    fun bestCoverUrl(): String? =
        image.firstOrNull { it.quality?.contains("500") == true }?.resolvedUrl()
            ?: image.lastOrNull()?.resolvedUrl()

    fun bestAudioUrl(): String? =
        downloadUrl.firstOrNull { it.quality?.contains("320") == true }?.resolvedUrl()
            ?: downloadUrl.firstOrNull { it.quality?.contains("160") == true }?.resolvedUrl()
            ?: downloadUrl.firstOrNull { it.quality?.contains("96") == true }?.resolvedUrl()
            ?: downloadUrl.lastOrNull()?.resolvedUrl()
}

data class SaavnAlbumDto(
    val id: String? = null,
    val name: String? = null
)

data class SaavnArtistsWrapperDto(
    val primary: List<SaavnArtistDto> = emptyList(),
    val featured: List<SaavnArtistDto> = emptyList(),
    val all: List<SaavnArtistDto> = emptyList()
)

data class SaavnArtistDto(
    val id: String? = null,
    val name: String? = null,
    val role: String? = null
)

data class SaavnQualityUrlDto(
    val quality: String? = null,
    val url: String? = null,
    val link: String? = null
) {
    fun resolvedUrl(): String? = (url ?: link)?.trim()?.takeIf { it.startsWith("https://", ignoreCase = true) }
}

/**
 * Public Audius API v1 (zero API key required).
 * Streams legal, open-licensed FULL-LENGTH 320kbps MP3 tracks from 0:00 to the exact end
 * via `https://api.audius.co/v1/tracks/{id}/stream?app_name=SoundWave`.
 */
interface AudiusSearchApi {
    @GET("v1/tracks/search")
    suspend fun searchTracks(
        @Query("query") query: String,
        @Query("app_name") appName: String = "SoundWave"
    ): AudiusSearchResponse

    @GET("v1/tracks/trending")
    suspend fun getTrendingTracks(
        @Query("time") time: String = "week",
        @Query("app_name") appName: String = "SoundWave"
    ): AudiusSearchResponse
}

data class AudiusSearchResponse(
    val data: List<AudiusTrackDto> = emptyList()
)

data class AudiusTrackDto(
    val id: String? = null,
    val title: String? = null,
    val genre: String? = null,
    val mood: String? = null,
    val duration: Int? = null,
    @Json(name = "release_date") val releaseDate: String? = null,
    val artwork: AudiusArtworkDto? = null,
    @Json(name = "track_image") val trackImage: AudiusArtworkDto? = null,
    @Json(name = "is_streamable") val isStreamable: Boolean? = true,
    @Json(name = "is_stream_gated") val isStreamGated: Boolean? = false,
    val user: AudiusUserDto? = null
)

data class AudiusArtworkDto(
    @Json(name = "150x150") val small: String? = null,
    @Json(name = "480x480") val medium: String? = null,
    @Json(name = "1000x1000") val large: String? = null
)

data class AudiusUserDto(
    val name: String? = null,
    val handle: String? = null
)

/**
 * Public Internet Archive Audio API (zero API key required).
 * Provides legal full-length MP3 audio streams for open/public-domain classical,
 * regional heritage, world folk, and vintage recordings.
 */
interface ArchiveOrgApi {
    @GET("advancedsearch.php")
    suspend fun searchAudio(
        @Query("q") query: String,
        @Query("fl[]") fields: List<String> = listOf("identifier", "title", "creator"),
        @Query("rows") rows: Int = 8,
        @Query("output") output: String = "json"
    ): ArchiveSearchResponse

    @GET("metadata/{identifier}")
    suspend fun getMetadata(
        @Path("identifier") identifier: String
    ): ArchiveMetadataResponse
}

data class ArchiveSearchResponse(
    val response: ArchiveDocsWrapper? = null
)

data class ArchiveDocsWrapper(
    val docs: List<ArchiveDocDto> = emptyList()
)

data class ArchiveDocDto(
    val identifier: String? = null,
    val title: String? = null
)

data class ArchiveMetadataResponse(
    val files: List<ArchiveFileDto> = emptyList()
)

data class ArchiveFileDto(
    val name: String? = null,
    val title: String? = null,
    val artist: String? = null,
    val format: String? = null,
    val length: String? = null
)

/**
 * Official Apple iTunes Search API (zero API key required).
 * Used strictly as a verified last-resort native AAC audio fallback when a song
 * is unavailable on JioSaavn, Audius, or Internet Archive full-length streams.
 */
interface ItunesSearchApi {
    @GET("search")
    suspend fun searchSongs(
        @Query("term") term: String,
        @Query("country") country: String = "IN",
        @Query("media") media: String = "music",
        @Query("entity") entity: String = "song",
        @Query("limit") limit: Int = 10
    ): ItunesSearchResponse
}

data class ItunesSearchResponse(
    val resultCount: Int = 0,
    val results: List<ItunesTrackDto> = emptyList()
)

data class ItunesTrackDto(
    val trackId: Long? = null,
    val trackName: String? = null,
    val artistName: String? = null,
    val collectionName: String? = null,
    val previewUrl: String? = null,
    val artworkUrl100: String? = null,
    val trackTimeMillis: Long? = null
)
