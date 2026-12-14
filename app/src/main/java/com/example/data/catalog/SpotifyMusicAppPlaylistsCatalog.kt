package com.example.data.catalog

import androidx.annotation.DrawableRes
import com.example.R
import com.example.model.EditorialPlaylist
import com.example.model.MusicEra
import com.example.model.Track

enum class StreamingSource(
    val label: String,
    val badgeColorHex: Long
) {
    SPOTIFY("SPOTIFY", 0xFF1DB954),
    APPLE_MUSIC("APPLE MUSIC", 0xFFFA243C),
    MUSIC_APP("MUSIC CHARTS", 0xFF00B8D4)
}

data class ChartPlaylistDefinition(
    val id: String,
    val title: String,
    val subtitle: String,
    val source: StreamingSource,
    val regionLabel: String,
    val language: String,
    val playlistSearchQuery: String,
    val songSearchQuery: String,
    val accentHex: Long,
    val secondaryHex: Long,
    @DrawableRes val coverRes: Int,
    val seedTrackIds: List<String>,
    val matcher: (Track) -> Boolean
)

/**
 * Curated Spotify & Apple Music / Music App flagship editorial playlists backed by
 * real chart-topping tracks and live internet playlist/track sync (JioSaavn 320kbps + Audius 320kbps).
 */
object SpotifyMusicAppPlaylistsCatalog {

    const val EDITORIAL_LANGUAGE_KEY = "Spotify & Music App"

    val CHART_TRACKS: List<Track> = listOf(
        // Global Pop & Chart Megahits (Spotify Today's Top Hits / Top 50 Global / Apple Music Top 100)
        spTrack("sp_01", "Die With A Smile", "Lady Gaga, Bruno Mars", "Die With A Smile", "English", 2024, 251_000L, 0xFF1DB954),
        spTrack("sp_02", "APT.", "ROSÉ, Bruno Mars", "rosie", "English", 2024, 170_000L, 0xFFFF4081),
        spTrack("sp_03", "BIRDS OF A FEATHER", "Billie Eilish", "HIT ME HARD AND SOFT", "English", 2024, 210_000L, 0xFF2979FF),
        spTrack("sp_04", "Espresso", "Sabrina Carpenter", "Short n' Sweet", "English", 2024, 175_000L, 0xFFFFB300),
        spTrack("sp_05", "Ordinary", "Alex Warren", "Ordinary", "English", 2025, 186_000L, 0xFF00B8D4),
        spTrack("sp_06", "Not Like Us", "Kendrick Lamar", "Not Like Us", "English", 2024, 274_000L, 0xFFE53935),
        spTrack("sp_07", "Beautiful Things", "Benson Boone", "Fireworks & Rollerblades", "English", 2024, 180_000L, 0xFF7C4DFF),
        spTrack("sp_08", "Lose Control", "Teddy Swims", "I've Tried Everything But Therapy", "English", 2024, 210_000L, 0xFFFF6D00),
        spTrack("sp_09", "Good Luck, Babe!", "Chappell Roan", "Good Luck, Babe!", "English", 2024, 218_000L, 0xFFE91E63),
        spTrack("sp_10", "That's So True", "Gracie Abrams", "The Secret of Us", "English", 2024, 166_000L, 0xFFAB47BC),
        spTrack("sp_11", "Too Sweet", "Hozier", "Unheard", "English", 2024, 251_000L, 0xFF26A69A),
        spTrack("sp_12", "DtMF", "Bad Bunny", "DeBÍ TiRAR MáS FOToS", "Spanish", 2025, 237_000L, 0xFFFF7043),
        spTrack("sp_13", "Abracadabra", "Lady Gaga", "MAYHEM", "English", 2025, 223_000L, 0xFFEC407A),
        spTrack("sp_14", "Messy", "Lola Young", "This Wasn't Meant For You Anyway", "English", 2025, 284_000L, 0xFF5C6BC0),

        // India Top 50 / Viral 50 / Hot Hits Hindi & I-Pop Icons
        spTrack("sp_15", "Aaj Ki Raat", "Madhubanti Bagchi, Divya Kumar, Sachin-Jigar", "Stree 2", "Hindi", 2024, 228_000L, 0xFFFF1744),
        spTrack("sp_16", "Raanjhan", "Sachet-Parampara, Parampara Tandon", "Do Patti", "Hindi", 2024, 240_000L, 0xFF7C4DFF),
        spTrack("sp_17", "Ishq", "Faheem Abdullah, Rauhan Malik, Amir Ameer", "Lost;Found", "Hindi", 2024, 224_000L, 0xFF00BFA5),
        spTrack("sp_18", "Qatal", "Guru Randhawa", "Without Prejudice", "Punjabi", 2025, 173_000L, 0xFFFF6D00),
        spTrack("sp_19", "Supreme", "Shubh", "Sicario", "Punjabi", 2025, 178_000L, 0xFFFF3D00),
        spTrack("sp_20", "Pal Pal", "Afusic, AliSoomroMusic", "Pal Pal", "Hindi", 2025, 148_000L, 0xFF42A5F5),
        spTrack("sp_21", "Finding Her", "Kushagra, Bharath, Saaheal", "Finding Her", "Hindi", 2025, 207_000L, 0xFFAB47BC),
        spTrack("sp_22", "Aayi Nai", "Pawan Singh, Simran Choudhary, Divya Kumar, Sachin-Jigar", "Stree 2", "Hindi", 2024, 178_000L, 0xFFFF9100),
        spTrack("sp_23", "Taras", "Jasmine Sandlas, Sachin-Jigar", "Munjya", "Hindi", 2024, 188_000L, 0xFFE91E63),
        spTrack("sp_24", "Sajni", "Arijit Singh, Ram Sampath", "Laapataa Ladies", "Hindi", 2024, 170_000L, 0xFF2979FF),
        spTrack("sp_25", "Husn", "Anuv Jain", "Husn", "Hindi", 2024, 217_000L, 0xFF26C6DA),
        spTrack("sp_26", "Tu Hai Kahan", "AUR", "Tu Hai Kahan", "Urdu", 2024, 263_000L, 0xFF536DFE),
        spTrack("sp_27", "Maan Meri Jaan", "King", "Champagne Talk", "Hindi", 2023, 194_000L, 0xFFFF4081),
        spTrack("sp_28", "Vazhithunaiye", "Sid Sriram, Leon James", "Dragon", "Tamil", 2025, 219_000L, 0xFFE91E63),
        spTrack("sp_29", "Golden Sparrow", "G.V. Prakash Kumar, Sublahshini, Dhanush", "Nilavuku En Mel Ennadi Kobam", "Tamil", 2025, 212_000L, 0xFFFFB300),
        spTrack("sp_30", "Bujji Thalli", "Javed Ali, Devi Sri Prasad", "Thandel", "Telugu", 2025, 265_000L, 0xFF00E5FF),
        spTrack("sp_31", "Godari Gattu", "Ramana Gogula, Madhu Priya, Bheems Ceciroleo", "Sankranthiki Vasthunam", "Telugu", 2025, 244_000L, 0xFFFF6D00),
        spTrack("sp_32", "Dwapara", "Jaskaran Singh, Arjun Janya", "Krishnam Pranaya Sakhi", "Kannada", 2024, 241_000L, 0xFFFFC107),
        spTrack("sp_33", "Katchi Sera", "Sai Abhyankkar", "Katchi Sera", "Tamil", 2024, 182_000L, 0xFF1DB954),
        spTrack("sp_34", "Aasa Kooda", "Sai Abhyankkar, Sai Smriti", "Aasa Kooda", "Tamil", 2024, 215_000L, 0xFF7C4DFF),
        spTrack("sp_35", "Kuthanthram", "Vedan, Sushin Shyam", "Manjummel Boys", "Malayalam", 2024, 198_000L, 0xFF00BFA5),
        spTrack("sp_36", "Aavesham - Armadham", "Pranavam Sasi, Sushin Shyam", "Aavesham", "Malayalam", 2024, 212_000L, 0xFFFF5722),

        // RapCaviar & Global Hip-Hop / Throwback All Out 2000s & 2010s / K-Pop & J-Pop
        spTrack("sp_37", "FE!N", "Travis Scott, Playboi Carti", "UTOPIA", "English", 2023, 191_000L, 0xFFFF1744),
        spTrack("sp_38", "Squabble Up", "Kendrick Lamar", "GNX", "English", 2025, 158_000L, 0xFFD50000),
        spTrack("sp_39", "Blinding Lights", "The Weeknd", "After Hours", "English", 2020, 200_000L, 0xFFFF1744),
        spTrack("sp_40", "Starboy", "The Weeknd, Daft Punk", "Starboy", "English", 2016, 230_000L, 0xFF7C4DFF),
        spTrack("sp_41", "Levitating", "Dua Lipa", "Future Nostalgia", "English", 2020, 203_000L, 0xFFE040FB),
        spTrack("sp_42", "As It Was", "Harry Styles", "Harry's House", "English", 2022, 167_000L, 0xFF29B6F6),
        spTrack("sp_43", "Cruel Summer", "Taylor Swift", "Lover", "English", 2019, 178_000L, 0xFFFF4081),
        spTrack("sp_44", "Heat Waves", "Glass Animals", "Dreamland", "English", 2020, 238_000L, 0xFFFF6D00),
        spTrack("sp_45", "Sunflower", "Post Malone, Swae Lee", "Spider-Man: Into the Spider-Verse", "English", 2018, 158_000L, 0xFFFFD600),
        spTrack("sp_46", "Shape of You", "Ed Sheeran", "Divide", "English", 2017, 233_000L, 0xFF00BFA5),
        spTrack("sp_47", "Believer", "Imagine Dragons", "Evolve", "English", 2017, 204_000L, 0xFFFF3D00),
        spTrack("sp_48", "Who", "Jimin", "MUSE", "Korean", 2024, 170_000L, 0xFFE040FB),
        spTrack("sp_49", "Magnetic", "ILLIT", "SUPER REAL ME", "Korean", 2024, 160_000L, 0xFFFF80AB),
        spTrack("sp_50", "Bling-Bang-Bang-Born", "Creepy Nuts", "MASHLE", "Japanese", 2024, 168_000L, 0xFF00E5FF)
    )

    val PLAYLISTS: List<ChartPlaylistDefinition> = listOf(
        // --- SPOTIFY FLAGSHIP PLAYLISTS ---
        ChartPlaylistDefinition(
            id = "sp_chart_top50_india",
            title = "Top 50 - India",
            subtitle = "Spotify Charts • Your daily update of the most played tracks in India right now",
            source = StreamingSource.SPOTIFY,
            regionLabel = "India Daily #1",
            language = "Hindi",
            playlistSearchQuery = "Top 50 India trending hindi",
            songSearchQuery = "Top 50 India trending songs 2025 2026",
            accentHex = 0xFF1DB954,
            secondaryHex = 0xFF0B3D1D,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_15", "sp_16", "sp_17", "sp_18", "sp_19", "sp_20", "sp_21", "sp_24", "sp_28", "sp_30", "sp_32", "sp_33"),
            matcher = { t -> t.isRegionalHit && !t.isDevotional && !t.isPhonk && t.releaseYear >= 2024 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_top50_global",
            title = "Top 50 - Global",
            subtitle = "Spotify Charts • The most played songs worldwide updated live from the internet",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Global Daily #1",
            language = "English",
            playlistSearchQuery = "Top 50 Global english hits",
            songSearchQuery = "Top 50 Global hits 2025 Lady Gaga Bruno Mars Billie Eilish",
            accentHex = 0xFF1ED760,
            secondaryHex = 0xFF0D47A1,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_01", "sp_02", "sp_03", "sp_04", "sp_05", "sp_06", "sp_07", "sp_08", "sp_12", "sp_13", "us_01", "us_02"),
            matcher = { t -> !t.isRegionalHit && !t.isDevotional && !t.isPhonk && t.releaseYear >= 2024 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_viral50_india",
            title = "Viral 50 - India",
            subtitle = "Spotify Charts • Fastest-rising reels & viral tracks blowing up across India",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Viral Reels",
            language = "Hindi",
            playlistSearchQuery = "Viral 50 India trending reels",
            songSearchQuery = "Viral songs India 2025 2026 Hanumankind Sai Abhyankkar Karan Aujla",
            accentHex = 0xFF00E676,
            secondaryHex = 0xFF1B5E20,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_20", "sp_21", "sp_17", "sp_33", "sp_34", "sp_18", "sp_19", "sp_22", "sp_23", "sp_32", "sp_35", "sp_36"),
            matcher = { t ->
                val text = "${t.title} ${t.artist}".lowercase()
                t.releaseYear >= 2024 && (
                    text.contains("hanumankind") || text.contains("sai abhyankkar") ||
                        text.contains("karan aujla") || text.contains("shubh") ||
                        text.contains("afusic") || text.contains("faheem") || text.contains("sushin")
                    )
            }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_todays_top_hits",
            title = "Today's Top Hits",
            subtitle = "Spotify Flagship • The biggest pop, dance & hip-hop songs dominating the charts",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Global Pop",
            language = "English",
            playlistSearchQuery = "Today's Top Hits pop 2025",
            songSearchQuery = "Today's Top Hits 2025 Sabrina Carpenter Billie Eilish Weeknd",
            accentHex = 0xFFE91E63,
            secondaryHex = 0xFF4A148C,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_01", "sp_02", "sp_03", "sp_04", "sp_05", "sp_09", "sp_10", "sp_11", "sp_13", "sp_14", "sp_39", "sp_41"),
            matcher = { t -> t.language.equals("English", ignoreCase = true) && !t.isPhonk && !t.isDevotional && t.releaseYear >= 2023 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_hindi",
            title = "Hot Hits Hindi",
            subtitle = "Spotify Editorial • Hottest Bollywood blockbusters & Hindi chart-toppers",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Bollywood",
            language = "Hindi",
            playlistSearchQuery = "Hot Hits Hindi Bollywood",
            songSearchQuery = "Hot Hits Hindi 2025 2026 Arijit Singh Sachin Jigar Pritam",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF880E4F,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_15", "sp_16", "sp_17", "sp_22", "sp_23", "sp_24", "sp_20", "sp_21", "sp_25", "sp_27"),
            matcher = { t -> t.language.equals("Hindi", ignoreCase = true) && !t.isDevotional && !t.isPhonk && t.releaseYear >= 2023 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_punjabi",
            title = "Hot Hits Punjabi",
            subtitle = "Spotify Editorial • Catch the hottest Punjabi anthems from Chandigarh to Toronto",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Punjabi",
            language = "Punjabi",
            playlistSearchQuery = "Hot Hits Punjabi",
            songSearchQuery = "Hot Hits Punjabi 2025 Karan Aujla Diljit Dosanjh Shubh Sidhu",
            accentHex = 0xFF7C4DFF,
            secondaryHex = 0xFF311B92,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_18", "sp_19"),
            matcher = { t -> t.language.equals("Punjabi", ignoreCase = true) && !t.isDevotional }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_tamil",
            title = "Hot Hits Tamil",
            subtitle = "Spotify Editorial • Tune in to the hottest Kollywood & Tamil viral tracks",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Kollywood",
            language = "Tamil",
            playlistSearchQuery = "Hot Hits Tamil Kollywood",
            songSearchQuery = "Hot Hits Tamil 2025 2026 Anirudh Sai Abhyankkar GV Prakash",
            accentHex = 0xFFFF1744,
            secondaryHex = 0xFF4A0010,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_28", "sp_29", "sp_33", "sp_34"),
            matcher = { t -> t.language.equals("Tamil", ignoreCase = true) && !t.isDevotional }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_telugu",
            title = "Hot Hits Telugu",
            subtitle = "Spotify Editorial • Tollywood mass anthems, love ballads & viral chartbusters",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Tollywood",
            language = "Telugu",
            playlistSearchQuery = "Hot Hits Telugu Tollywood",
            songSearchQuery = "Hot Hits Telugu 2025 Devi Sri Prasad Thaman S Anirudh",
            accentHex = 0xFF00B8D4,
            secondaryHex = 0xFF004D40,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_30", "sp_31"),
            matcher = { t -> t.language.equals("Telugu", ignoreCase = true) && !t.isDevotional }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_kannada",
            title = "Hot Hits Kannada",
            subtitle = "Spotify Editorial • Bengaluru's favorite Sandalwood hits & soulful melodies",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Sandalwood",
            language = "Kannada",
            playlistSearchQuery = "Hot Hits Kannada Sandalwood",
            songSearchQuery = "Hot Hits Kannada 2025 Ravi Basrur Ajaneesh Loknath Arjun Janya",
            accentHex = 0xFFFFB300,
            secondaryHex = 0xFF4E342E,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_32"),
            matcher = { t -> t.language.equals("Kannada", ignoreCase = true) && !t.isDevotional }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_hot_hits_malayalam",
            title = "Hot Hits Malayalam",
            subtitle = "Spotify Editorial • Mollywood bangers, indie hits & feel-good Kerala vibes",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Mollywood",
            language = "Malayalam",
            playlistSearchQuery = "Hot Hits Malayalam Mollywood",
            songSearchQuery = "Hot Hits Malayalam 2025 Sushin Shyam Jakes Bejoy Vedan",
            accentHex = 0xFF00BFA5,
            secondaryHex = 0xFF003D33,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_35", "sp_36"),
            matcher = { t -> t.language.equals("Malayalam", ignoreCase = true) && !t.isDevotional }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_rapcaviar_desi",
            title = "RapCaviar & Desi Bars",
            subtitle = "Spotify Hip-Hop • Heavyweight global & Indian rap anthems with zero skips",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Hip-Hop & Rap",
            language = "English",
            playlistSearchQuery = "RapCaviar Desi Hip Hop",
            songSearchQuery = "Kendrick Lamar Travis Scott Hanumankind DIVINE KRSNA Seedhe Maut",
            accentHex = 0xFFD50000,
            secondaryHex = 0xFF212121,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_06", "sp_37", "sp_38", "us_02", "us_01"),
            matcher = { t ->
                val text = "${t.title} ${t.artist} ${t.album}".lowercase()
                listOf("kendrick", "travis scott", "playboi", "hanumankind", "divine", "kr\$na", "krsna", "seedhe maut", "raftaar", "badshah", "eminem", "drake", "future", "sidhu").any { text.contains(it) }
            }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_ipop_icons",
            title = "I-Pop Icons",
            subtitle = "Spotify India • Hottest Indian indie, pop & bedroom-producer hits",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Indian Pop",
            language = "Hindi",
            playlistSearchQuery = "I-Pop Icons indie India",
            songSearchQuery = "Anuv Jain King Aditya Rikhari Talwiinder AUR Kushagra",
            accentHex = 0xFFAB47BC,
            secondaryHex = 0xFF1A237E,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_17", "sp_20", "sp_21", "sp_25", "sp_26", "sp_27", "sp_33", "sp_34"),
            matcher = { t ->
                val text = "${t.title} ${t.artist}".lowercase()
                listOf("anuv jain", "king", "aditya rikhari", "aur", "talwiinder", "kushagra", "afusic", "faheem", "prateek kuhad", "zaeden", "darshan raval").any { text.contains(it) }
            }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_all_out_throwbacks",
            title = "All Out 2010s & 2020s",
            subtitle = "Spotify Classics • Massive pop & Bollywood sing-along anthems everyone knows",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Throwbacks",
            language = "English",
            playlistSearchQuery = "All Out 2010s hits pop",
            songSearchQuery = "Blinding Lights Starboy Shape of You Believer Levitating Sunflower",
            accentHex = 0xFF2979FF,
            secondaryHex = 0xFF1A237E,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_39", "sp_40", "sp_41", "sp_42", "sp_43", "sp_44", "sp_45", "sp_46", "sp_47"),
            matcher = { t -> t.releaseYear in 2010..2022 && !t.isDevotional && !t.isPhonk }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_beast_mode",
            title = "Beast Mode & Phonk",
            subtitle = "Spotify Workout • Max-adrenaline gym, PR & drift phonk energy",
            source = StreamingSource.SPOTIFY,
            regionLabel = "Workout PR",
            language = "English",
            playlistSearchQuery = "Beast Mode gym workout phonk",
            songSearchQuery = "phonk workout gym motivation bass boost 2025",
            accentHex = 0xFFFF3D00,
            secondaryHex = 0xFF3E2723,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_37", "sp_06", "sp_47", "sp_38"),
            matcher = { t -> t.isPhonk || t.tempoBpm >= 132 }
        ),

        // --- APPLE MUSIC & MUSIC APP FLAGSHIP PLAYLISTS ---
        ChartPlaylistDefinition(
            id = "sp_chart_apple_top100_india",
            title = "Top 100: India",
            subtitle = "Apple Music • The most-played songs in India, refreshed daily from live charts",
            source = StreamingSource.APPLE_MUSIC,
            regionLabel = "Apple Charts IN",
            language = "Hindi",
            playlistSearchQuery = "Top 100 India Hindi Tamil Punjabi",
            songSearchQuery = "India top songs 2025 2026 Arijit Anirudh Karan Aujla Diljit",
            accentHex = 0xFFFA243C,
            secondaryHex = 0xFF5C0A18,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_15", "sp_16", "sp_24", "sp_18", "sp_19", "sp_28", "sp_29", "sp_30", "sp_31", "sp_32", "sp_35", "sp_36"),
            matcher = { t -> t.isRegionalHit && !t.isDevotional && t.releaseYear >= 2024 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_apple_top100_global",
            title = "Top 100: Global",
            subtitle = "Apple Music • Worldwide daily Top 100 chart leaders across every genre",
            source = StreamingSource.APPLE_MUSIC,
            regionLabel = "Apple Charts Global",
            language = "English",
            playlistSearchQuery = "Global Top 100 hits pop",
            songSearchQuery = "Global Top 100 2025 Die With A Smile APT Birds of a Feather",
            accentHex = 0xFFFF2D55,
            secondaryHex = 0xFF4A0E2B,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_01", "sp_02", "sp_03", "sp_04", "sp_05", "sp_06", "sp_07", "sp_08", "sp_12", "sp_48", "sp_49", "sp_50"),
            matcher = { t -> !t.isRegionalHit && !t.isDevotional && t.releaseYear >= 2024 }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_apple_alist_pop",
            title = "A-List Pop & R&B",
            subtitle = "Apple Music • Today's essential pop hits & silky late-night R&B",
            source = StreamingSource.APPLE_MUSIC,
            regionLabel = "A-List Pop",
            language = "English",
            playlistSearchQuery = "A-List Pop R&B hits",
            songSearchQuery = "The Weeknd SZA Dua Lipa Sabrina Carpenter Billie Eilish Bruno Mars",
            accentHex = 0xFFFF5252,
            secondaryHex = 0xFF6A1B9A,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_01", "sp_03", "sp_04", "sp_09", "sp_10", "sp_13", "sp_39", "sp_40", "sp_41", "sp_42", "sp_43", "us_04"),
            matcher = { t ->
                val text = "${t.artist} ${t.album}".lowercase()
                listOf("weeknd", "sza", "dua lipa", "sabrina", "billie eilish", "bruno mars", "lady gaga", "taylor swift", "harry styles").any { text.contains(it) }
            }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_apple_bollywood_replay",
            title = "Bollywood & Desi Replay",
            subtitle = "Apple Music • Non-stop Bollywood romance, dance anthems & timeless favorites",
            source = StreamingSource.APPLE_MUSIC,
            regionLabel = "Desi Replay",
            language = "Hindi",
            playlistSearchQuery = "Bollywood Replay romantic hits",
            songSearchQuery = "Bollywood romantic dance hits Arijit Singh Shreya Ghoshal Pritam",
            accentHex = 0xFFEC407A,
            secondaryHex = 0xFF880E4F,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177,
            seedTrackIds = listOf("sp_15", "sp_16", "sp_17", "sp_22", "sp_23", "sp_24", "sp_25", "sp_27"),
            matcher = { t -> t.language.equals("Hindi", ignoreCase = true) && !t.isDevotional && !t.isPhonk }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_music_pure_chill",
            title = "Pure Focus & Chill",
            subtitle = "Music App Editorial • Soft acoustic, lo-fi indie & late-night calm flow",
            source = StreamingSource.MUSIC_APP,
            regionLabel = "Chill & Focus",
            language = "Hindi",
            playlistSearchQuery = "Pure Focus Chill lofi acoustic",
            songSearchQuery = "chill acoustic lofi songs Anuv Jain Billie Eilish Arijit Singh",
            accentHex = 0xFF00B8D4,
            secondaryHex = 0xFF004D40,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_03", "sp_10", "sp_11", "sp_17", "sp_20", "sp_21", "sp_24", "sp_25", "sp_26", "sp_44"),
            matcher = { t ->
                val text = "${t.title} ${t.artist} ${t.album}".lowercase()
                t.tempoBpm <= 104 || listOf("lofi", "chill", "acoustic", "anuv jain", "ishq", "sajni", "billie").any { text.contains(it) }
            }
        ),
        ChartPlaylistDefinition(
            id = "sp_chart_music_kpop_jpop",
            title = "K-Pop & J-Pop Essentials",
            subtitle = "Music Charts • Seoul & Tokyo's biggest chart-toppers, anime OP & idol anthems",
            source = StreamingSource.MUSIC_APP,
            regionLabel = "Seoul • Tokyo",
            language = "Korean",
            playlistSearchQuery = "K-Pop J-Pop hits BTS BLACKPINK YOASOBI",
            songSearchQuery = "BTS BLACKPINK ROSÉ Jimin ILLIT YOASOBI Creepy Nuts Fujii Kaze",
            accentHex = 0xFFE040FB,
            secondaryHex = 0xFF311B92,
            coverRes = R.drawable.img_english_hits_cover_1797069498584,
            seedTrackIds = listOf("sp_02", "sp_48", "sp_49", "sp_50"),
            matcher = { t ->
                t.language.equals("Korean", ignoreCase = true) ||
                    t.language.equals("Japanese", ignoreCase = true) ||
                    t.artist.contains("ROSÉ", ignoreCase = true)
            }
        )
    )

    fun byId(playlistId: String): ChartPlaylistDefinition =
        PLAYLISTS.firstOrNull { it.id == playlistId } ?: PLAYLISTS.first()

    fun tracksForPlaylist(playlistId: String, allTracks: List<Track>): List<Track> {
        val def = byId(playlistId)
        val byTrackId = allTracks.associateBy { it.id }
        val seedTracks = def.seedTrackIds.mapNotNull { byTrackId[it] }
        val dynamicMatches = allTracks.filter { t ->
            t.id !in def.seedTrackIds && def.matcher(t)
        }.sortedWith(
            compareByDescending<Track> { it.isFullLengthStream }
                .thenByDescending { it.releaseYear in 2025..2026 }
                .thenByDescending { it.releaseYear }
                .thenByDescending { it.id.startsWith("js_") }
        )

        val seenKeys = mutableSetOf<String>()
        return (seedTracks + dynamicMatches)
            .filter { t ->
                val norm = t.title.lowercase()
                    .replace(Regex("\\([^)]*\\)"), "")
                    .replace(Regex("[^a-z0-9]"), "")
                norm.isBlank() || seenKeys.add(norm)
            }
            .take(35)
    }

    fun buildEditorialPlaylist(playlistId: String, allTracks: List<Track>): EditorialPlaylist {
        val def = byId(playlistId)
        val tracks = tracksForPlaylist(def.id, allTracks)
        return EditorialPlaylist(
            id = def.id,
            title = def.title,
            subtitle = "${def.source.label} • ${def.subtitle.substringAfter("• ").trim()}",
            language = EDITORIAL_LANGUAGE_KEY,
            accentHex = def.accentHex,
            secondaryHex = def.secondaryHex,
            trackIds = tracks.map { it.id },
            coverRes = def.coverRes
        )
    }

    fun buildAllEditorialPlaylists(allTracks: List<Track>): List<EditorialPlaylist> =
        PLAYLISTS.map { buildEditorialPlaylist(it.id, allTracks) }

    private fun spTrack(
        id: String,
        title: String,
        artist: String,
        album: String,
        language: String,
        year: Int,
        durationMs: Long,
        accentHex: Long
    ): Track {
        val isIndian = language in setOf("Hindi", "Punjabi", "Tamil", "Telugu", "Kannada", "Malayalam", "Marathi", "Bengali", "Gujarati", "Urdu")
        return Track(
            id = id,
            title = title,
            artist = artist,
            album = album,
            language = language,
            durationMs = durationMs,
            accentHex = accentHex,
            localCoverRes = if (isIndian) R.drawable.img_indian_hits_cover_1797069496177 else R.drawable.img_english_hits_cover_1797069498584,
            tempoBpm = 118,
            scaleType = if (isIndian) "MELODY" else "POP",
            isRegionalHit = isIndian,
            releaseYear = year,
            era = when {
                year >= 2024 -> MusicEra.TRENDING
                year >= 2020 -> MusicEra.NEW_RELEASE
                else -> MusicEra.EVERGREEN
            },
            isFullLengthStream = false
        )
    }
}
