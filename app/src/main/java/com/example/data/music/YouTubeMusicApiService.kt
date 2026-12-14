package com.example.data.music

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Official Google YouTube Data API v3 Retrofit service (`https://www.googleapis.com/youtube/v3/`).
 * Authenticated via `BuildConfig.YOUTUBE_PREMIUM_API_KEY` from the AI Studio Secrets panel.
 * Used strictly for compliant metadata, live trending music charts, and full-length track discovery.
 */
interface YouTubeDataApi {

    @GET("search")
    suspend fun searchMusicVideos(
        @Query("part") part: String = "snippet",
        @Query("type") type: String = "video",
        @Query("videoCategoryId") videoCategoryId: String = "10",
        @Query("videoEmbeddable") videoEmbeddable: String = "true",
        @Query("q") query: String,
        @Query("regionCode") regionCode: String = "IN",
        @Query("maxResults") maxResults: Int = 18,
        @Query("key") apiKey: String
    ): YouTubeSearchResponse

    @GET("videos")
    suspend fun getTrendingMusicVideos(
        @Query("part") part: String = "snippet,contentDetails,statistics",
        @Query("chart") chart: String = "mostPopular",
        @Query("videoCategoryId") videoCategoryId: String = "10",
        @Query("regionCode") regionCode: String = "IN",
        @Query("maxResults") maxResults: Int = 25,
        @Query("key") apiKey: String
    ): YouTubeVideosResponse

    @GET("videos")
    suspend fun getVideosByIds(
        @Query("part") part: String = "snippet,contentDetails",
        @Query("id") ids: String,
        @Query("key") apiKey: String
    ): YouTubeVideosResponse
}

@JsonClass(generateAdapter = true)
data class YouTubeSearchResponse(
    @Json(name = "items") val items: List<YouTubeSearchItemDto> = emptyList()
)

@JsonClass(generateAdapter = true)
data class YouTubeSearchItemDto(
    @Json(name = "id") val id: YouTubeVideoIdDto? = null,
    @Json(name = "snippet") val snippet: YouTubeSnippetDto? = null
)

@JsonClass(generateAdapter = true)
data class YouTubeVideoIdDto(
    @Json(name = "videoId") val videoId: String? = null
)

@JsonClass(generateAdapter = true)
data class YouTubeVideosResponse(
    @Json(name = "items") val items: List<YouTubeVideoItemDto> = emptyList()
)

@JsonClass(generateAdapter = true)
data class YouTubeVideoItemDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "snippet") val snippet: YouTubeSnippetDto? = null,
    @Json(name = "contentDetails") val contentDetails: YouTubeContentDetailsDto? = null
)

@JsonClass(generateAdapter = true)
data class YouTubeSnippetDto(
    @Json(name = "title") val title: String? = null,
    @Json(name = "channelTitle") val channelTitle: String? = null,
    @Json(name = "publishedAt") val publishedAt: String? = null,
    @Json(name = "thumbnails") val thumbnails: YouTubeThumbnailsDto? = null
)

@JsonClass(generateAdapter = true)
data class YouTubeThumbnailsDto(
    @Json(name = "maxres") val maxres: YouTubeThumbnailDto? = null,
    @Json(name = "standard") val standard: YouTubeThumbnailDto? = null,
    @Json(name = "high") val high: YouTubeThumbnailDto? = null,
    @Json(name = "medium") val medium: YouTubeThumbnailDto? = null
) {
    fun bestUrl(): String? = high?.url ?: standard?.url ?: maxres?.url ?: medium?.url
}

@JsonClass(generateAdapter = true)
data class YouTubeThumbnailDto(
    @Json(name = "url") val url: String? = null
)

@JsonClass(generateAdapter = true)
data class YouTubeContentDetailsDto(
    @Json(name = "duration") val duration: String? = null
)

object YouTubeParsingUtils {
    private val VALID_VIDEO_ID = Regex("^[A-Za-z0-9_-]{11}$")
    private val ISO_DURATION = Regex("^PT(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?$")

    fun isValidVideoId(id: String?): Boolean = !id.isNullOrBlank() && VALID_VIDEO_ID.matches(id)

    fun parseIso8601DurationMs(raw: String?): Long {
        if (raw.isNullOrBlank()) return 0L
        val match = ISO_DURATION.matchEntire(raw.trim()) ?: return 0L
        val hours = match.groupValues[1].toLongOrNull() ?: 0L
        val minutes = match.groupValues[2].toLongOrNull() ?: 0L
        val seconds = match.groupValues[3].toLongOrNull() ?: 0L
        return ((hours * 3600L) + (minutes * 60L) + seconds) * 1000L
    }

    fun decodeHtmlEntities(raw: String): String {
        return raw
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&apos;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .trim()
    }

    fun cleanChannelAsArtist(channelTitle: String?): String {
        val decoded = decodeHtmlEntities(channelTitle.orEmpty())
        return decoded
            .removeSuffix(" - Topic")
            .removeSuffix("VEVO")
            .trim()
            .ifBlank { "Artist" }
    }
}
