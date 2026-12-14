package com.example.player

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.media.AudioManager
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

private const val SERVICE_TAG = "SoundWavePlaybackSvc"

/**
 * Foreground Media Playback Service enabling uninterrupted background play when the user
 * leaves the app or locks the screen, complete with lock-screen & shade media controls
 * and automatic pause when headphones disconnect.
 */
class SoundWavePlaybackService : Service() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var stateObserverJob: Job? = null
    private var noisyReceiverRegistered = false

    private val noisyAudioReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == AudioManager.ACTION_AUDIO_BECOMING_NOISY) {
                SoundWavePlaybackRegistry.peekPlayerEngine()?.pausePlayback()
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        ensureNotificationChannel()
        registerNoisyReceiver()
        observePlaybackState()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val engine = SoundWavePlaybackRegistry.getPlayerEngine(applicationContext)
        when (intent?.action) {
            ACTION_TOGGLE -> engine.togglePlayPause()
            ACTION_NEXT -> engine.playNext()
            ACTION_PREV -> engine.playPrevious()
            ACTION_STOP -> {
                engine.stopPlayback()
                stopForegroundAndSelf()
                return START_NOT_STICKY
            }
        }

        val state = engine.playbackState.value
        val notification = buildMediaNotification(state)
        startInForeground(notification)
        return START_STICKY
    }

    private fun observePlaybackState() {
        stateObserverJob?.cancel()
        val engine = SoundWavePlaybackRegistry.getPlayerEngine(applicationContext)
        stateObserverJob = serviceScope.launch {
            engine.playbackState.collectLatest { state ->
                if (state.currentTrack == null) {
                    stopForegroundAndSelf()
                } else {
                    val notification = buildMediaNotification(state)
                    val manager = getSystemService(NotificationManager::class.java)
                    manager?.notify(NOTIFICATION_ID, notification)
                }
            }
        }
    }

    private fun startInForeground(notification: Notification) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ServiceCompat.startForeground(
                    this,
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
        } catch (e: Exception) {
            Log.w(SERVICE_TAG, "Unable to elevate foreground notification: ${e.message}")
        }
    }

    private fun stopForegroundAndSelf() {
        runCatching {
            ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        }
        stopSelf()
    }

    private fun buildMediaNotification(state: PlaybackState): Notification {
        val track = state.currentTrack
        val title = track?.title ?: "SoundWave"
        val subtitle = if (track != null) {
            "${track.artist} • ${track.language} • Full Song"
        } else {
            "Ad-Free Full Music"
        }

        val contentIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val prevIntent = serviceActionIntent(ACTION_PREV, 101)
        val toggleIntent = serviceActionIntent(ACTION_TOGGLE, 102)
        val nextIntent = serviceActionIntent(ACTION_NEXT, 103)
        val stopIntent = serviceActionIntent(ACTION_STOP, 104)

        val playPauseIcon = if (state.isPlaying) {
            android.R.drawable.ic_media_pause
        } else {
            android.R.drawable.ic_media_play
        }
        val playPauseLabel = if (state.isPlaying) "Pause" else "Play"

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(subtitle)
            .setSubText("SoundWave")
            .setContentIntent(contentIntent)
            .setOngoing(state.isPlaying || state.isBuffering)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setCategory(NotificationCompat.CATEGORY_TRANSPORT)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .addAction(android.R.drawable.ic_media_previous, "Previous", prevIntent)
            .addAction(playPauseIcon, playPauseLabel, toggleIntent)
            .addAction(android.R.drawable.ic_media_next, "Next", nextIntent)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopIntent)
            .build()
    }

    private fun serviceActionIntent(action: String, requestCode: Int): PendingIntent {
        val intent = Intent(this, SoundWavePlaybackService::class.java).apply {
            this.action = action
        }
        return PendingIntent.getService(
            this,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "SoundWave Background Playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Media playback controls while listening in the background"
                setShowBadge(false)
                setSound(null, null)
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }

    private fun registerNoisyReceiver() {
        if (noisyReceiverRegistered) return
        val filter = IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY)
        runCatching {
            ContextCompat.registerReceiver(
                this,
                noisyAudioReceiver,
                filter,
                ContextCompat.RECEIVER_NOT_EXPORTED
            )
            noisyReceiverRegistered = true
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        val playing = SoundWavePlaybackRegistry.peekPlayerEngine()?.playbackState?.value?.isPlaying == true
        if (!playing) {
            stopForegroundAndSelf()
        }
    }

    override fun onDestroy() {
        if (noisyReceiverRegistered) {
            runCatching { unregisterReceiver(noisyAudioReceiver) }
            noisyReceiverRegistered = false
        }
        stateObserverJob?.cancel()
        serviceScope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val CHANNEL_ID = "soundwave_playback_channel"
        private const val NOTIFICATION_ID = 7001

        const val ACTION_START = "com.example.soundwave.ACTION_START"
        const val ACTION_TOGGLE = "com.example.soundwave.ACTION_TOGGLE"
        const val ACTION_NEXT = "com.example.soundwave.ACTION_NEXT"
        const val ACTION_PREV = "com.example.soundwave.ACTION_PREV"
        const val ACTION_STOP = "com.example.soundwave.ACTION_STOP"

        fun startService(context: Context) {
            val intent = Intent(context.applicationContext, SoundWavePlaybackService::class.java).apply {
                action = ACTION_START
            }
            runCatching {
                ContextCompat.startForegroundService(context.applicationContext, intent)
            }.onFailure { err ->
                Log.w(SERVICE_TAG, "Foreground service start deferred: ${err.message}")
            }
        }

        fun stopService(context: Context) {
            val intent = Intent(context.applicationContext, SoundWavePlaybackService::class.java).apply {
                action = ACTION_STOP
            }
            runCatching {
                context.applicationContext.startService(intent)
            }
        }
    }
}
