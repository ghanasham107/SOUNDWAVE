package com.example.model

import android.content.Context

enum class PlayerBackgroundStyle(val label: String, val description: String) {
    ALBUM_GLOW("Dynamic Glow", "Rich gradient tinted by album art"),
    AURORA_MESH("Aurora Mesh", "Glowing dual-orb ambient backdrop"),
    AMOLED_PURE("AMOLED Pure", "Ultra-minimal pure pitch black"),
    GLASS_CARD("Frosted Studio", "Elevated translucent studio deck"),
    VINYL_STAGE("Spotlight Stage", "Warm studio spotlight radial glow")
}

enum class PlayerArtworkStyle(val label: String) {
    FULL_BLEED("Full Bleed"),
    ROUNDED("Rounded"),
    VINYL_DISC("Vinyl Spin"),
    CIRCLE_GLOW("Aura Circle"),
    SHARP_EDITORIAL("Editorial")
}

enum class PlayerAccentPreset(val label: String, val colorHex: Long?) {
    PERIWINKLE_BLUE("Echo Blue", 0xFFA8C7FA),
    DYNAMIC("Auto Song", null),
    SOUNDWAVE_GREEN("Neon Green", 0xFF1DB954),
    ELECTRIC_CYAN("Cyan Glow", 0xFF00E5FF),
    SAFFRON_GOLD("Saffron Gold", 0xFFFF6D00),
    ROYAL_VIOLET("Royal Violet", 0xFFB388FF),
    CRIMSON_PULSE("Crimson", 0xFFFF1744),
    PURE_WHITE("Pure White", 0xFFFFFFFF)
}

enum class PlayerControlStyle(val label: String) {
    CLASSIC_CIRCLE("Circle"),
    SQUIRCLE("Squircle"),
    NEON_OUTLINE("Neon Ring"),
    PILL_WIDE("Wide Pill")
}

enum class PlayerSeekbarStyle(val label: String) {
    CLASSIC_SLIDER("Minimal"),
    WAVEFORM("Waveform"),
    THICK_PILL("Bold Bar")
}

data class PlayerUiConfig(
    val backgroundStyle: PlayerBackgroundStyle = PlayerBackgroundStyle.ALBUM_GLOW,
    val artworkStyle: PlayerArtworkStyle = PlayerArtworkStyle.FULL_BLEED,
    val accentPreset: PlayerAccentPreset = PlayerAccentPreset.PERIWINKLE_BLUE,
    val controlStyle: PlayerControlStyle = PlayerControlStyle.CLASSIC_CIRCLE,
    val seekbarStyle: PlayerSeekbarStyle = PlayerSeekbarStyle.CLASSIC_SLIDER,
    val showLiveVisualizer: Boolean = false,
    val centerTrackInfo: Boolean = false
)

object PlayerUiPreferences {
    private const val PREFS_NAME = "soundwave_player_ui_config_v2"
    private const val KEY_BG = "bg_style"
    private const val KEY_ART = "art_style"
    private const val KEY_ACCENT = "accent_preset"
    private const val KEY_CONTROLS = "control_style"
    private const val KEY_SEEKBAR = "seekbar_style"
    private const val KEY_VISUALIZER = "show_visualizer"
    private const val KEY_CENTER_INFO = "center_track_info"

    fun load(context: Context): PlayerUiConfig {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return PlayerUiConfig(
            backgroundStyle = PlayerBackgroundStyle.entries.firstOrNull {
                it.name == prefs.getString(KEY_BG, null)
            } ?: PlayerBackgroundStyle.ALBUM_GLOW,
            artworkStyle = PlayerArtworkStyle.entries.firstOrNull {
                it.name == prefs.getString(KEY_ART, null)
            } ?: PlayerArtworkStyle.FULL_BLEED,
            accentPreset = PlayerAccentPreset.entries.firstOrNull {
                it.name == prefs.getString(KEY_ACCENT, null)
            } ?: PlayerAccentPreset.PERIWINKLE_BLUE,
            controlStyle = PlayerControlStyle.entries.firstOrNull {
                it.name == prefs.getString(KEY_CONTROLS, null)
            } ?: PlayerControlStyle.CLASSIC_CIRCLE,
            seekbarStyle = PlayerSeekbarStyle.entries.firstOrNull {
                it.name == prefs.getString(KEY_SEEKBAR, null)
            } ?: PlayerSeekbarStyle.CLASSIC_SLIDER,
            showLiveVisualizer = prefs.getBoolean(KEY_VISUALIZER, false),
            centerTrackInfo = prefs.getBoolean(KEY_CENTER_INFO, false)
        )
    }

    fun save(context: Context, config: PlayerUiConfig) {
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_BG, config.backgroundStyle.name)
            .putString(KEY_ART, config.artworkStyle.name)
            .putString(KEY_ACCENT, config.accentPreset.name)
            .putString(KEY_CONTROLS, config.controlStyle.name)
            .putString(KEY_SEEKBAR, config.seekbarStyle.name)
            .putBoolean(KEY_VISUALIZER, config.showLiveVisualizer)
            .putBoolean(KEY_CENTER_INFO, config.centerTrackInfo)
            .apply()
    }
}
