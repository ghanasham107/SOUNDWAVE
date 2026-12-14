package com.example.player

import android.content.Context
import com.example.data.local.SoundWaveDatabase
import com.example.data.spotify.SpotifyRepository

/**
 * Application-scoped holder so MainActivity, SoundWaveViewModel, and SoundWavePlaybackService
 * always share the exact same live MediaPlayer engine during background playback.
 */
object SoundWavePlaybackRegistry {
    @Volatile
    private var engineInstance: SoundWavePlayerEngine? = null

    @Volatile
    private var repoInstance: SpotifyRepository? = null

    fun getSpotifyRepository(): SpotifyRepository {
        return repoInstance ?: synchronized(this) {
            repoInstance ?: SpotifyRepository().also { repoInstance = it }
        }
    }

    fun getPlayerEngine(context: Context): SoundWavePlayerEngine {
        return engineInstance ?: synchronized(this) {
            engineInstance ?: SoundWavePlayerEngine(
                context = context.applicationContext,
                downloadDao = SoundWaveDatabase.getInstance(context.applicationContext).downloadedTrackDao(),
                spotifyRepository = getSpotifyRepository()
            ).also { engineInstance = it }
        }
    }

    fun peekPlayerEngine(): SoundWavePlayerEngine? = engineInstance
}
