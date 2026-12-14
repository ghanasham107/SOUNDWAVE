package com.example.model

import androidx.annotation.DrawableRes
import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

data class MusicLanguage(
    val id: String,
    val name: String,
    val nativeLabel: String,
    val tagline: String,
    val accentHex: Long,
    val secondaryHex: Long,
    val spotifyQuery: String,
    val isIndianRegional: Boolean = true
)

object SupportedLanguages {
    val ALL: List<MusicLanguage> = listOf(
        MusicLanguage("English", "English", "English", "Global Pop, Hip-Hop & Indie", 0xFF1DB954, 0xFF0A4D23, "top english hits 2025 pop", isIndianRegional = false),
        MusicLanguage("Hindi", "Hindi", "हिन्दी", "Bollywood & Desi Indie", 0xFFFF6D00, 0xFF6B2A00, "top hindi bollywood hits india"),
        MusicLanguage("Kannada", "Kannada", "ಕನ್ನಡ", "Sandalwood Chartbusters", 0xFFFFC107, 0xFF6A4800, "top kannada hits sandalwood"),
        MusicLanguage("Malayalam", "Malayalam", "മലയാളം", "Mollywood Melodies & Beats", 0xFF00BFA5, 0xFF004D40, "top malayalam hits mollywood"),
        MusicLanguage("Tamil", "Tamil", "தமிழ்", "Kollywood Mass & Melodies", 0xFFE91E63, 0xFF68092C, "top tamil hits kollywood"),
        MusicLanguage("Telugu", "Telugu", "తెలుగు", "Tollywood Blockbusters", 0xFF2979FF, 0xFF0D2E73, "top telugu hits tollywood"),
        MusicLanguage("Punjabi", "Punjabi", "ਪੰਜਾਬੀ", "Punjabi Pop & Bhangra", 0xFF7C4DFF, 0xFF2D1273, "top punjabi hits india"),
        MusicLanguage("Marathi", "Marathi", "मराठी", "Marathi Cinema & Folk", 0xFFFF5252, 0xFF691212, "top marathi hits"),
        MusicLanguage("Bengali", "Bengali", "বাংলা", "Bangla Rock & Cinema", 0xFF00ACC1, 0xFF00454F, "top bengali songs hits"),
        MusicLanguage("Gujarati", "Gujarati", "ગુજરાતી", "Garba, Folk & Urban Beats", 0xFFFFAB00, 0xFF664200, "top gujarati hits"),
        MusicLanguage("Bhojpuri", "Bhojpuri", "भोजपुरी", "Bhojpuri Party Anthems", 0xFFD500F9, 0xFF530066, "top bhojpuri hits"),
        MusicLanguage("Odia", "Odia", "ଓଡ଼ିଆ", "Ollywood Romantic & Folk", 0xFF26A69A, 0xFF0D4742, "top odia hits"),
        MusicLanguage("Assamese", "Assamese", "অসমীয়া", "Assamese Indie & Bihu", 0xFF66BB6A, 0xFF1F4E22, "top assamese hits"),
        MusicLanguage("Rajasthani", "Rajasthani", "राजस्थानी", "Desert Folk & Fusion", 0xFFFF7043, 0xFF6E2510, "top rajasthani folk hits"),
        MusicLanguage("Haryanvi", "Haryanvi", "हरियाणवी", "Haryanvi High-Bass Hits", 0xFF5C6BC0, 0xFF1F275C, "top haryanvi hits"),
        MusicLanguage("Urdu", "Urdu", "اردو", "Sufi, Qawwali & Ghazal", 0xFF26C6DA, 0xFF0C4D57, "top urdu sufi ghazal hits"),
        MusicLanguage("Sanskrit", "Sanskrit", "संस्कृतम्", "Vedic Mantras, Stotrams & Chants", 0xFFFFB300, 0xFF5D3A00, "sanskrit mantra stotram devotional"),
        // --- Every World Country & Region ---
        MusicLanguage("Korean", "Korean", "한국어 • Korea", "K-Pop, K-R&B & Seoul Hits", 0xFFE040FB, 0xFF4A148C, "top kpop BTS BLACKPINK Jungkook", isIndianRegional = false),
        MusicLanguage("Japanese", "Japanese", "日本語 • Japan", "J-Pop, Anime OST & City Pop", 0xFFFF4081, 0xFF6A1B4D, "top jpop anime YOASOBI Fujii Kaze", isIndianRegional = false),
        MusicLanguage("Chinese", "Chinese", "中文 • China/Taiwan", "Mandopop, C-Pop & Cantopop", 0xFFFF5252, 0xFF7F1D1D, "mandopop Jay Chou G.E.M. hits", isIndianRegional = false),
        MusicLanguage("Spanish", "Spanish", "Español • Spain/LatAm", "Reggaeton, Mexico, Colombia & Spain", 0xFFFF9100, 0xFF6E3200, "latin reggaeton Bad Bunny Karol G", isIndianRegional = false),
        MusicLanguage("Portuguese", "Portuguese", "Português • Brazil", "Brazil Funk, Sertanejo & MPB", 0xFF00E676, 0xFF004D25, "brazilian pop funk Anitta Alok", isIndianRegional = false),
        MusicLanguage("French", "French", "Français • France", "French Pop, Rap & Chanson", 0xFF448AFF, 0xFF102A66, "french pop Stromae Indila Aya Nakamura", isIndianRegional = false),
        MusicLanguage("German", "German", "Deutsch • Germany", "Deutschpop, Rock & Electronic", 0xFFFFD740, 0xFF5D4600, "german pop electronic Robin Schulz", isIndianRegional = false),
        MusicLanguage("Italian", "Italian", "Italiano • Italy", "Italian Pop, Rock & Sanremo", 0xFF69F0AE, 0xFF145235, "italian pop rock Maneskin Mahmood", isIndianRegional = false),
        MusicLanguage("Russian", "Russian", "Русский • E. Europe", "Russian & Eastern European Hits", 0xFF40C4FF, 0xFF0D4463, "russian pop hip hop Miyagi Rauf Faik", isIndianRegional = false),
        MusicLanguage("Nordic", "Nordic", "Nordisk • Scandi", "Sweden, Norway & Denmark EDM/Pop", 0xFF18FFFF, 0xFF005B63, "nordic pop edm Alan Walker Avicii", isIndianRegional = false),
        MusicLanguage("Arabic", "Arabic", "العربية • MENA", "Egypt, UAE, Lebanon & Morocco", 0xFFFFAB40, 0xFF663B00, "arabic pop hits Amr Diab Saad Lamjarred", isIndianRegional = false),
        MusicLanguage("Turkish", "Turkish", "Türkçe • Turkey", "Turkish Pop & Anatolian Beats", 0xFFFF1744, 0xFF6A0019, "turkish pop Tarkan Mabel Matiz", isIndianRegional = false),
        MusicLanguage("Persian", "Persian", "فارسی • Iran", "Persian Pop & Classical Melodies", 0xFF26A69A, 0xFF0A4741, "persian pop Mohsen Yeganeh Shadmehr", isIndianRegional = false),
        MusicLanguage("Afrobeats", "Afrobeats", "Africa • Nigeria/SA", "Nigeria, South Africa, Ghana & Kenya", 0xFF76FF03, 0xFF265C00, "afrobeats amapiano Burna Boy Rema Tyla", isIndianRegional = false),
        MusicLanguage("Caribbean", "Caribbean", "Jamaica • Islands", "Reggae, Dancehall & Soca", 0xFFFFEE58, 0xFF665C00, "reggae dancehall Bob Marley Sean Paul", isIndianRegional = false),
        MusicLanguage("Southeast Asian", "Southeast Asian", "SE Asia • PH/ID/VN/TH", "Philippines, Indonesia, Vietnam & Thailand", 0xFFAB47BC, 0xFF3E1047, "SB19 Tulus Son Tung Jeff Satur", isIndianRegional = false),
        MusicLanguage("Australian", "Australian", "Australia & NZ", "Aussie & Kiwi Indie, Pop & Dance", 0xFF00B0FF, 0xFF003E5C, "Tame Impala The Kid LAROI Troye Sivan", isIndianRegional = false),
        MusicLanguage("American", "American", "USA & Canada", "US Hip-Hop, R&B, Country & Pop", 0xFF536DFE, 0xFF192466, "The Weeknd Drake SZA Morgan Wallen", isIndianRegional = false)
    )

    fun byName(name: String): MusicLanguage =
        ALL.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: ALL.first()
}

enum class AudioQuality(val label: String, val detail: String) {
    HIGH("High", "160 kbps • Data Saver"),
    VERY_HIGH("Very High", "320 kbps • Crisp Studio"),
    LOSSLESS("Lossless", "24-bit FLAC • Ad-Free Master");

    companion object {
        fun fromRaw(raw: String?): AudioQuality =
            entries.firstOrNull { it.name == raw } ?: LOSSLESS
    }
}

enum class RepeatMode {
    OFF, ALL, ONE
}

enum class MusicEra(val label: String) {
    CLASSIC("Classic Oldies"),
    EVERGREEN("2000s–2010s"),
    NEW_RELEASE("New"),
    TRENDING("Trending")
}

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val language: String,
    val durationMs: Long,
    val accentHex: Long,
    val coverUrl: String? = null,
    val previewUrl: String? = null,
    @DrawableRes val localCoverRes: Int? = null,
    val tempoBpm: Int = 112,
    val scaleType: String = "POP",
    val isRegionalHit: Boolean = true,
    val spotifyUri: String? = null,
    val releaseYear: Int = 2024,
    val era: MusicEra = MusicEra.TRENDING,
    val isFullLengthStream: Boolean = false,
    val isDevotional: Boolean = false,
    val isPhonk: Boolean = false,
    val youtubeVideoId: String? = null,
    val fallbackYoutubeVideoId: String? = null
)

data class EditorialPlaylist(
    val id: String,
    val title: String,
    val subtitle: String,
    val language: String,
    val accentHex: Long,
    val secondaryHex: Long,
    val trackIds: List<String>,
    @DrawableRes val coverRes: Int? = null,
    val coverUrl: String? = null,
    val isUserCreated: Boolean = false
)

// --- FIRESTORE DATA MODELS (@Keep + @IgnoreExtraProperties + Default Values + @DocumentId) ---

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val photoUrl: String? = null,
    val preferredLanguages: List<String> = emptyList(),
    val onboardingCompleted: Boolean = false,
    val audioQuality: String = AudioQuality.LOSSLESS.name,
    val offlineMode: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LikedTrack(
    @DocumentId val id: String = "",
    val userId: String = "",
    val trackId: String = "",
    val title: String = "",
    val artist: String = "",
    val album: String = "",
    val language: String = "",
    val durationMs: Long = 200_000L,
    val coverUrl: String? = null,
    val previewUrl: String? = null,
    val accentHex: Long = 0xFF1DB954L,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UserPlaylist(
    @DocumentId val id: String = "",
    val userId: String = "",
    val name: String = "",
    val description: String = "",
    val trackIds: List<String> = emptyList(),
    val coverColorHex: Long = 0xFF1DB954L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class RecentPlayEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val trackId: String = "",
    val title: String = "",
    val artist: String = "",
    val language: String = "",
    val coverUrl: String? = null,
    val accentHex: Long = 0xFF1DB954L,
    @ServerTimestamp val playedAt: Timestamp? = null
)
