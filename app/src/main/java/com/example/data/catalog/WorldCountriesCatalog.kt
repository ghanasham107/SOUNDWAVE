package com.example.data.catalog

import com.example.R
import com.example.model.EditorialPlaylist
import com.example.model.MusicEra
import com.example.model.Track

data class CountryMusicEntry(
    val code: String,
    val name: String,
    val flag: String,
    val continent: String,
    val language: String,
    val searchQuery: String,
    val tagline: String,
    val accentHex: Long,
    val secondaryHex: Long,
    val coverRes: Int = R.drawable.img_english_hits_cover_1797069498584
)

/**
 * Curated Country-by-Country World Music Catalog — starting off with India (#1)
 * and spanning 40 countries across every continent on Earth.
 */
object WorldCountriesCatalog {

    val COUNTRIES: List<CountryMusicEntry> = listOf(
        // #1 Starting off with India!
        CountryMusicEntry(
            code = "IN",
            name = "India",
            flag = "🇮🇳",
            continent = "Asia",
            language = "Hindi",
            searchQuery = "top indian bollywood kannada tamil telugu punjabi hits 2025 2026",
            tagline = "Bollywood, South, Punjabi & Regional",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF138808,
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        CountryMusicEntry("US", "United States", "🇺🇸", "North America", "American", "top usa billboard pop hip hop hits 2025", "Pop, Hip-Hop, R&B & Country", 0xFF3D5AFE, 0xFF1A237E),
        CountryMusicEntry("GB", "United Kingdom", "🇬🇧", "Europe", "English", "top uk british pop indie hits", "UK Pop, Indie, Rock & Drill", 0xFF2979FF, 0xFF0D47A1),
        CountryMusicEntry("KR", "South Korea", "🇰🇷", "Asia", "Korean", "top kpop BTS BLACKPINK Jungkook ROSÉ", "K-Pop, K-R&B & Seoul Hits", 0xFFE040FB, 0xFF4A148C),
        CountryMusicEntry("JP", "Japan", "🇯🇵", "Asia", "Japanese", "top jpop anime YOASOBI Fujii Kaze", "J-Pop, Anime OST & City Pop", 0xFFFF4081, 0xFF880E4F),
        CountryMusicEntry("CN", "China", "🇨🇳", "Asia", "Chinese", "mandopop cpop Jay Chou Zhou Shen", "Mandopop, C-Pop & Ballads", 0xFFFF5252, 0xFF7F1D1D),
        CountryMusicEntry("BR", "Brazil", "🇧🇷", "South America", "Portuguese", "brazilian funk pop Anitta Alok Gusttavo Lima", "Brazilian Funk, Sertanejo & MPB", 0xFF00E676, 0xFF004D25),
        CountryMusicEntry("MX", "Mexico", "🇲🇽", "North America", "Spanish", "mexico corridos latin pop Peso Pluma Luis Miguel", "Regional Mexican & Latin Pop", 0xFF00C853, 0xFFB71C1C),
        CountryMusicEntry("ES", "Spain", "🇪🇸", "Europe", "Spanish", "spain pop flamenco Rosalia Quevedo Enrique", "Spanish Pop, Flamenco & Urbano", 0xFFFF9100, 0xFFB71C1C),
        CountryMusicEntry("CO", "Colombia", "🇨🇴", "South America", "Spanish", "colombia reggaeton KAROL G Shakira Feid J Balvin", "Reggaeton, Vallenato & Pop", 0xFFFFD600, 0xFF0D47A1),
        CountryMusicEntry("AR", "Argentina", "🇦🇷", "South America", "Spanish", "argentina trap pop Bizarrap Maria Becerra Duki", "Argentine Trap, Cumbia & Rock", 0xFF40C4FF, 0xFF01579B),
        CountryMusicEntry("FR", "France", "🇫🇷", "Europe", "French", "french pop Stromae Indila Aya Nakamura GIMS", "French Pop, Chanson & Rap", 0xFF448AFF, 0xFF102A66),
        CountryMusicEntry("DE", "Germany", "🇩🇪", "Europe", "German", "german pop rock electronic Apache 207 Robin Schulz", "Deutschpop, Electronic & Rock", 0xFFFFD740, 0xFF5D4600),
        CountryMusicEntry("IT", "Italy", "🇮🇹", "Europe", "Italian", "italian pop rock Maneskin Mahmood Laura Pausini", "Italian Pop, Rock & Sanremo", 0xFF69F0AE, 0xFF145235),
        CountryMusicEntry("NG", "Nigeria", "🇳🇬", "Africa", "Afrobeats", "nigeria afrobeats Burna Boy Rema Wizkid Davido", "Afrobeats & Afro-Fusion", 0xFF00E676, 0xFF1B5E20),
        CountryMusicEntry("ZA", "South Africa", "🇿🇦", "Africa", "Afrobeats", "south africa amapiano Tyla Master KG Kabza", "Amapiano, Afro-House & Pop", 0xFF76FF03, 0xFF265C00),
        CountryMusicEntry("JM", "Jamaica", "🇯🇲", "Caribbean", "Caribbean", "jamaica reggae dancehall Bob Marley Sean Paul Shenseea", "Reggae, Roots & Dancehall", 0xFFFFEE58, 0xFF1B5E20),
        CountryMusicEntry("EG", "Egypt", "🇪🇬", "Middle East", "Arabic", "egypt arabic pop Amr Diab Mohamed Ramadan", "Egyptian Pop, Classical & Shaabi", 0xFFFFAB40, 0xFF663B00),
        CountryMusicEntry("LB", "Lebanon", "🇱🇧", "Middle East", "Arabic", "lebanon arabic pop Nancy Ajram Fairuz Elissa", "Levantine Pop & Classic Arabic", 0xFFFF5252, 0xFF1B5E20),
        CountryMusicEntry("MA", "Morocco", "🇲🇦", "Africa", "Arabic", "morocco pop Saad Lamjarred ElGrandeToto", "Maghreb Pop, Raï & Fusion", 0xFFFF1744, 0xFF1B5E20),
        CountryMusicEntry("TR", "Turkey", "🇹🇷", "Middle East", "Turkish", "turkey pop Tarkan Mabel Matiz Sezen Aksu", "Turkish Pop & Anatolian Beats", 0xFFFF1744, 0xFF6A0019),
        CountryMusicEntry("IR", "Iran", "🇮🇷", "Middle East", "Persian", "iran persian pop Mohsen Yeganeh Shadmehr", "Persian Pop & Traditional", 0xFF26A69A, 0xFF0A4741),
        CountryMusicEntry("PK", "Pakistan", "🇵🇰", "Asia", "Urdu", "pakistan coke studio Atif Aslam Ali Sethi Pasoori", "Coke Studio, Sufi & Urdu Pop", 0xFF00C853, 0xFF004D25, R.drawable.img_indian_hits_cover_1797069496177),
        CountryMusicEntry("RU", "Russia", "🇷🇺", "Europe", "Russian", "russian pop hip hop Miyagi Rauf Faik", "Russian Pop, Rap & Classics", 0xFF40C4FF, 0xFF0D4463),
        CountryMusicEntry("SE", "Sweden", "🇸🇪", "Europe", "Nordic", "sweden pop edm Avicii Zara Larsson ABBA", "Swedish Pop & Arena EDM", 0xFF00B0FF, 0xFF004D73),
        CountryMusicEntry("NO", "Norway", "🇳🇴", "Europe", "Nordic", "norway electronic pop Alan Walker Kygo Aurora", "Nordic EDM, Indie & Pop", 0xFF18FFFF, 0xFF005B63),
        CountryMusicEntry("CA", "Canada", "🇨🇦", "North America", "American", "canada pop rnb The Weeknd Drake Justin Bieber Tate McRae", "Canadian Pop, R&B & Hip-Hop", 0xFFFF5252, 0xFF691212),
        CountryMusicEntry("AU", "Australia", "🇦🇺", "Oceania", "Australian", "australia indie pop Tame Impala The Kid LAROI Troye Sivan", "Aussie Indie, Dance & Pop", 0xFF00B0FF, 0xFF003E5C),
        CountryMusicEntry("NZ", "New Zealand", "🇳🇿", "Oceania", "Australian", "new zealand pop indie Lorde BENEE Crowded House", "Kiwi Indie, Pop & Alternative", 0xFF26C6DA, 0xFF004D57),
        CountryMusicEntry("PH", "Philippines", "🇵🇭", "Asia", "Southeast Asian", "philippines opm ppop SB19 BINI Zack Tabudlo", "OPM, P-Pop & Acoustic", 0xFFAB47BC, 0xFF3E1047),
        CountryMusicEntry("ID", "Indonesia", "🇮🇩", "Asia", "Southeast Asian", "indonesia pop indie Tulus Tiara Andini Mahalini", "Indo Pop, Indie & Ballads", 0xFFFF5252, 0xFF5D1212),
        CountryMusicEntry("VN", "Vietnam", "🇻🇳", "Asia", "Southeast Asian", "vietnam vpop Son Tung MTP Hoang Thuy Linh", "V-Pop, Dance & Ballads", 0xFFFF7043, 0xFF6E2510),
        CountryMusicEntry("TH", "Thailand", "🇹🇭", "Asia", "Southeast Asian", "thailand tpop Jeff Satur Bowkylion", "T-Pop, R&B & Indie", 0xFF7C4DFF, 0xFF2D1273),
        CountryMusicEntry("GR", "Greece", "🇬🇷", "Europe", "Greek", "greece pop Konstantinos Argiros Eleni Foureira", "Greek Pop & Mediterranean", 0xFF29B6F6, 0xFF01579B),
        CountryMusicEntry("IE", "Ireland", "🇮🇪", "Europe", "English", "ireland rock indie Hozier U2 Cranberries", "Irish Rock, Soul & Indie", 0xFF66BB6A, 0xFF1B5E20),
        CountryMusicEntry("NL", "Netherlands", "🇳🇱", "Europe", "Dutch", "netherlands edm dance Martin Garrix Tiesto Armin", "Dutch EDM, House & Pop", 0xFFFF9100, 0xFF6E3200),
        CountryMusicEntry("PT", "Portugal", "🇵🇹", "Europe", "Portuguese", "portugal pop fado Mariza Barbara Bandeira", "Fado, Indie & Portuguese Pop", 0xFFEF5350, 0xFF1B5E20),
        CountryMusicEntry("KE", "Kenya", "🇰🇪", "Africa", "Afrobeats", "kenya afropop Sauti Sol Bien Otile Brown", "East African Afropop & Soul", 0xFFFF5252, 0xFF1B5E20),
        CountryMusicEntry("GH", "Ghana", "🇬🇭", "Africa", "Afrobeats", "ghana afrobeats highlife Black Sherif Sarkodie", "Highlife, Hiplife & Afrobeats", 0xFFFFD600, 0xFF1B5E20),
        CountryMusicEntry("UA", "Ukraine", "🇺🇦", "Europe", "Ukrainian", "ukraine pop folk Kalush Orchestra Okean Elzy", "Ukrainian Pop & Folk-Electro", 0xFFFFD600, 0xFF0D47A1),
        CountryMusicEntry("PL", "Poland", "🇵🇱", "Europe", "Polish", "poland pop Dawid Podsiadlo Sanah", "Polish Pop, Indie & Rap", 0xFFFF5252, 0xFF7F1D1D)
    )

    /**
     * Additional iconic & 2024–2026 hit songs from countries worldwide so every single
     * country in [COUNTRIES] has real playable tracks right out of the box.
     */
    val COUNTRY_TRACKS: List<Track> = listOf(
        // United Kingdom (GB)
        Track("gb_01", "Levitating", "Dua Lipa", "Future Nostalgia", "English", 203_000L, 0xFF2979FF, tempoBpm = 103, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("gb_02", "Shape of You", "Ed Sheeran", "Divide", "English", 233_000L, 0xFF2979FF, tempoBpm = 96, scaleType = "POP", isRegionalHit = false, releaseYear = 2017, era = MusicEra.EVERGREEN),
        Track("gb_03", "Rolling in the Deep", "Adele", "21", "English", 228_000L, 0xFF448AFF, tempoBpm = 105, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2011, era = MusicEra.EVERGREEN),
        Track("gb_04", "Viva La Vida", "Coldplay", "Viva La Vida", "English", 242_000L, 0xFF00B0FF, tempoBpm = 138, scaleType = "POP", isRegionalHit = false, releaseYear = 2008, era = MusicEra.EVERGREEN),
        Track("gb_05", "Sprinter", "Dave, Central Cee", "Split Decision", "English", 229_000L, 0xFF2979FF, tempoBpm = 141, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),

        // Canada (CA)
        Track("ca_01", "Blinding Lights", "The Weeknd", "After Hours", "American", 200_000L, 0xFFFF5252, tempoBpm = 171, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("ca_02", "One Dance", "Drake, Wizkid, Kyla", "Views", "American", 173_000L, 0xFFFF5252, tempoBpm = 104, scaleType = "POP", isRegionalHit = false, releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("ca_03", "Greedy", "Tate McRae", "THINK LATER", "American", 131_000L, 0xFFFF8A80, tempoBpm = 111, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ca_04", "Peaches", "Justin Bieber, Daniel Caesar, Giveon", "Justice", "American", 198_000L, 0xFFFF5252, tempoBpm = 90, scaleType = "POP", isRegionalHit = false, releaseYear = 2021, era = MusicEra.NEW_RELEASE),

        // Spain (ES)
        Track("es_sp_01", "DESPECHÁ", "ROSALÍA", "MOTOMAMI+", "Spanish", 157_000L, 0xFFFF9100, tempoBpm = 130, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("es_sp_02", "Quevedo: Bzrp Music Sessions, Vol. 52", "Bizarrap, Quevedo", "Spain #1 Hits", "Spanish", 198_000L, 0xFFFF6D00, tempoBpm = 128, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("es_sp_03", "Bailando", "Enrique Iglesias, Descemer Bueno", "Sex and Love", "Spanish", 243_000L, 0xFFFFAB40, tempoBpm = 91, scaleType = "POP", isRegionalHit = false, releaseYear = 2014, era = MusicEra.EVERGREEN),

        // Mexico (MX)
        Track("mx_01", "PRC", "Peso Pluma, Natanael Cano", "GÉNESIS", "Spanish", 184_000L, 0xFF00C853, tempoBpm = 138, scaleType = "FOLK", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("mx_02", "Ahora Te Puedes Marchar", "Luis Miguel", "Soy Como Quiero Ser", "Spanish", 192_000L, 0xFF00E676, tempoBpm = 120, scaleType = "POP", isRegionalHit = false, releaseYear = 1987, era = MusicEra.CLASSIC),

        // Colombia (CO)
        Track("co_01", "Hips Don't Lie", "Shakira, Wyclef Jean", "Oral Fixation Vol. 2", "Spanish", 218_000L, 0xFFFFD600, tempoBpm = 100, scaleType = "POP", isRegionalHit = false, releaseYear = 2006, era = MusicEra.EVERGREEN),
        Track("co_02", "Mi Gente", "J Balvin, Willy William", "Vibras", "Spanish", 189_000L, 0xFFFFEA00, tempoBpm = 105, scaleType = "MASS", isRegionalHit = false, releaseYear = 2017, era = MusicEra.EVERGREEN),

        // Argentina (AR)
        Track("ar_ag_01", "Shakira: Bzrp Music Sessions, Vol. 53", "Bizarrap, Shakira", "BZRP Sessions", "Spanish", 213_000L, 0xFF40C4FF, tempoBpm = 122, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2023, era = MusicEra.TRENDING),
        Track("ar_ag_02", "Automático", "Maria Becerra", "LA NENA DE ARGENTINA", "Spanish", 175_000L, 0xFF80D8FF, tempoBpm = 100, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("ar_ag_03", "Givenchy", "Duki", "Argentine Trap Hits", "Spanish", 182_000L, 0xFF00B0FF, tempoBpm = 136, scaleType = "MASS", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),

        // Pakistan (PK)
        Track("pk_01", "Pasoori", "Ali Sethi, Shae Gill", "Coke Studio Season 14", "Urdu", 224_000L, 0xFF00C853, tempoBpm = 90, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("pk_02", "Kahani Suno 2.0", "Kaifi Khalil", "Pakistan Chartbusters", "Urdu", 173_000L, 0xFF00E676, tempoBpm = 136, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2023, era = MusicEra.TRENDING),
        Track("pk_03", "Tera Hone Laga Hoon", "Atif Aslam, Alisha Chinai", "Ajab Prem Ki Ghazab Kahani", "Urdu", 299_000L, 0xFF69F0AE, tempoBpm = 114, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2009, era = MusicEra.EVERGREEN),
        Track("pk_04", "Jhol", "Maanu, Annural Khalid", "Coke Studio Season 15", "Urdu", 265_000L, 0xFF00C853, tempoBpm = 94, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // South Africa (ZA)
        Track("za_01", "Jerusalema", "Master KG, Nomcebo Zikode", "Jerusalema", "Afrobeats", 254_000L, 0xFF76FF03, tempoBpm = 124, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("za_02", "Imithandazo", "Kabza De Small, Mthunzi", "Amapiano 2025", "Afrobeats", 312_000L, 0xFFB2FF59, tempoBpm = 113, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),

        // Egypt (EG) & Lebanon (LB) & Morocco (MA)
        Track("eg_01", "Nour El Ein", "Amr Diab", "Nour El Ein", "Arabic", 308_000L, 0xFFFFAB40, tempoBpm = 112, scaleType = "POP", isRegionalHit = false, releaseYear = 1996, era = MusicEra.CLASSIC),
        Track("eg_02", "Bum Bum", "Mohamed Ramadan", "Cairo Beats", "Arabic", 185_000L, 0xFFFF9100, tempoBpm = 118, scaleType = "MASS", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("lb_01", "Ya Tabtab Wa Dallaa", "Nancy Ajram", "Ya Tabtab", "Arabic", 260_000L, 0xFFFF5252, tempoBpm = 115, scaleType = "POP", isRegionalHit = false, releaseYear = 2006, era = MusicEra.EVERGREEN),
        Track("ma_01", "El Ghalia", "ElGrandeToto", "27", "Arabic", 195_000L, 0xFFFF1744, tempoBpm = 122, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),

        // Norway (NO)
        Track("no_ky_01", "Firestone", "Kygo, Conrad Sewell", "Cloud Nine", "Nordic", 273_000L, 0xFF18FFFF, tempoBpm = 114, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2014, era = MusicEra.EVERGREEN),
        Track("no_au_01", "Runaway", "AURORA", "All My Demons Greeting Me", "Nordic", 248_000L, 0xFF84FFFF, tempoBpm = 114, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),

        // New Zealand (NZ)
        Track("nz_01", "Royals", "Lorde", "Pure Heroine", "Australian", 190_000L, 0xFF26C6DA, tempoBpm = 85, scaleType = "POP", isRegionalHit = false, releaseYear = 2013, era = MusicEra.EVERGREEN),
        Track("nz_02", "Supalonely", "BENEE, Gus Dapperton", "Hey u x", "Australian", 223_000L, 0xFF4DD0E1, tempoBpm = 129, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),

        // Philippines (PH)
        Track("ph_opm_01", "Pantropiko", "BINI", "Talaarawan", "Southeast Asian", 225_000L, 0xFFAB47BC, tempoBpm = 118, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ph_opm_02", "Pano", "Zack Tabudlo", "Episode", "Southeast Asian", 254_000L, 0xFFCE93D8, tempoBpm = 88, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),

        // Indonesia (ID), Vietnam (VN), Thailand (TH)
        Track("id_01", "Sial", "Mahalini", "Fabula", "Southeast Asian", 243_000L, 0xFFFF5252, tempoBpm = 120, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2023, era = MusicEra.TRENDING),
        Track("vn_01", "See Tình", "Hoàng Thùy Linh", "LINK", "Southeast Asian", 185_000L, 0xFFFF7043, tempoBpm = 122, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("th_01", "Dum Dum", "Jeff Satur", "Space Shuttle No.8", "Southeast Asian", 198_000L, 0xFF7C4DFF, tempoBpm = 110, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),

        // Greece (GR)
        Track("gr_01", "Athina Mou", "Konstantinos Argiros", "Greek Hits", "Greek", 221_000L, 0xFF29B6F6, tempoBpm = 104, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("gr_02", "Fuego", "Eleni Foureira", "Eurovision Hits", "Greek", 183_000L, 0xFF4FC3F7, tempoBpm = 103, scaleType = "POP", isRegionalHit = false, releaseYear = 2018, era = MusicEra.EVERGREEN),

        // Ireland (IE)
        Track("ie_01", "Too Sweet", "Hozier", "Unheard", "English", 251_000L, 0xFF66BB6A, tempoBpm = 117, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ie_02", "Take Me to Church", "Hozier", "Hozier", "English", 241_000L, 0xFF81C784, tempoBpm = 129, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2014, era = MusicEra.EVERGREEN),
        Track("ie_03", "Zombie", "The Cranberries", "No Need to Argue", "English", 306_000L, 0xFF4CAF50, tempoBpm = 84, scaleType = "MASS", isRegionalHit = false, releaseYear = 1994, era = MusicEra.CLASSIC),

        // Netherlands (NL)
        Track("nl_01", "Animals", "Martin Garrix", "Dutch EDM Classics", "Dutch", 184_000L, 0xFFFF9100, tempoBpm = 128, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2013, era = MusicEra.EVERGREEN),
        Track("nl_02", "The Business", "Tiësto", "DRIVE", "Dutch", 164_000L, 0xFFFFAB40, tempoBpm = 120, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),

        // Portugal (PT)
        Track("pt_eu_01", "Ó Gente da Minha Terra", "Mariza", "Fado em Mim", "Portuguese", 242_000L, 0xFFEF5350, tempoBpm = 76, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2001, era = MusicEra.EVERGREEN),
        Track("pt_eu_02", "Como Tu", "Bárbara Bandeira, Ivandro", "Finda", "Portuguese", 191_000L, 0xFFE57373, tempoBpm = 94, scaleType = "POP", isRegionalHit = false, releaseYear = 2023, era = MusicEra.TRENDING),

        // Kenya (KE) & Ghana (GH)
        Track("ke_01", "Suzanna", "Sauti Sol", "Midnight Train", "Afrobeats", 229_000L, 0xFFFF5252, tempoBpm = 108, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("ke_02", "Inauma", "Bien", "Alusa Why Are You Topless?", "Afrobeats", 192_000L, 0xFFFF8A80, tempoBpm = 102, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("gh_01", "Kwaku the Traveller", "Black Sherif", "The Villain I Never Was", "Afrobeats", 185_000L, 0xFFFFD600, tempoBpm = 106, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("gh_02", "Adonai", "Sarkodie, Castro", "Sarkology", "Afrobeats", 268_000L, 0xFFFFEA00, tempoBpm = 114, scaleType = "POP", isRegionalHit = false, releaseYear = 2014, era = MusicEra.EVERGREEN),

        // Ukraine (UA) & Poland (PL)
        Track("ua_01", "Stefania", "Kalush Orchestra", "Eurovision Winner", "Ukrainian", 179_000L, 0xFFFFD600, tempoBpm = 105, scaleType = "FOLK", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("ua_02", "Obiymy", "Okean Elzy", "Zemlya", "Ukrainian", 224_000L, 0xFF448AFF, tempoBpm = 92, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2013, era = MusicEra.EVERGREEN),
        Track("pl_01", "Małomiasteczkowy", "Dawid Podsiadło", "Małomiasteczkowy", "Polish", 204_000L, 0xFFFF5252, tempoBpm = 116, scaleType = "POP", isRegionalHit = false, releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("pl_02", "Szampan", "sanah", "Królowa dram", "Polish", 199_000L, 0xFFFF8A80, tempoBpm = 122, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE)
    )

    private val countryTrackIdPrefixes: Map<String, Set<String>> = mapOf(
        "GB" to setOf("gb_"),
        "US" to setOf("us_", "en_"),
        "CA" to setOf("ca_"),
        "KR" to setOf("kr_"),
        "JP" to setOf("jp_"),
        "CN" to setOf("cn_"),
        "BR" to setOf("pt_0"),
        "MX" to setOf("mx_", "es_04"),
        "ES" to setOf("es_sp_", "es_01", "es_06"),
        "CO" to setOf("co_", "es_02", "es_05"),
        "AR" to setOf("ar_ag_", "es_03"),
        "FR" to setOf("fr_"),
        "DE" to setOf("de_"),
        "IT" to setOf("it_"),
        "NG" to setOf("af_01", "af_03", "af_04", "af_05", "af_06"),
        "ZA" to setOf("za_", "af_02"),
        "JM" to setOf("cb_"),
        "EG" to setOf("eg_", "ar_01"),
        "LB" to setOf("lb_", "ar_03", "ar_04"),
        "MA" to setOf("ma_", "ar_02"),
        "TR" to setOf("tr_"),
        "IR" to setOf("fa_"),
        "PK" to setOf("pk_"),
        "RU" to setOf("ru_"),
        "SE" to setOf("no_02", "no_03", "no_04"),
        "NO" to setOf("no_01", "no_ky_", "no_au_"),
        "AU" to setOf("au_nz_"),
        "NZ" to setOf("nz_"),
        "PH" to setOf("ph_opm_", "sea_01"),
        "ID" to setOf("id_", "sea_02"),
        "VN" to setOf("vn_", "sea_03"),
        "TH" to setOf("th_", "sea_04"),
        "GR" to setOf("gr_"),
        "IE" to setOf("ie_"),
        "NL" to setOf("nl_"),
        "PT" to setOf("pt_eu_"),
        "KE" to setOf("ke_"),
        "GH" to setOf("gh_"),
        "UA" to setOf("ua_"),
        "PL" to setOf("pl_")
    )

    fun byCode(code: String): CountryMusicEntry =
        COUNTRIES.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: COUNTRIES.first()

    /**
     * Returns all matching songs for a specific country, starting off with India's mega catalog.
     */
    fun tracksForCountry(code: String, catalog: List<Track>): List<Track> {
        val entry = byCode(code)
        if (entry.code == "IN") {
            return catalog
                .filter { it.isRegionalHit }
                .sortedWith(
                    compareByDescending<Track> { it.releaseYear in 2025..2026 }
                        .thenByDescending { it.releaseYear }
                )
        }
        val prefixes = countryTrackIdPrefixes[entry.code].orEmpty()
        val exactById = catalog.filter { t ->
            prefixes.any { prefix -> t.id.startsWith(prefix) || t.id == prefix }
        }
        val byLanguage = catalog.filter { t ->
            t.language.equals(entry.language, ignoreCase = true) && !t.isPhonk && !t.isDevotional
        }
        val merged = (exactById + byLanguage).distinctBy { it.id }
        return merged.sortedWith(
            compareByDescending<Track> { t -> prefixes.any { p -> t.id.startsWith(p) || t.id == p } }
                .thenByDescending { it.releaseYear }
        )
    }

    fun buildCountryPlaylist(code: String, catalog: List<Track>): EditorialPlaylist {
        val entry = byCode(code)
        val tracks = tracksForCountry(entry.code, catalog)
        return EditorialPlaylist(
            id = "country_${entry.code.lowercase()}",
            title = "${entry.flag} ${entry.name} Top Music",
            subtitle = "${entry.tagline} • ${entry.continent} (${tracks.size} songs)",
            language = entry.language,
            accentHex = entry.accentHex,
            secondaryHex = entry.secondaryHex,
            trackIds = tracks.map { it.id },
            coverRes = entry.coverRes
        )
    }
}
