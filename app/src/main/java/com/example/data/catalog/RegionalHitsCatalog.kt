package com.example.data.catalog

import com.example.R
import com.example.model.EditorialPlaylist
import com.example.model.MusicEra
import com.example.model.Track

object RegionalHitsCatalog {

    val ALL_TRACKS: List<Track> = listOf(
        // ==================== KANNADA (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("kn_old_01", "Huttidare Kannada Nadalli", "Dr. Rajkumar, Hamsalekha", "Aakasmika", "Kannada", 295_000L, 0xFFFFB300, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "FOLK", releaseYear = 1993, era = MusicEra.CLASSIC),
        Track("kn_old_02", "Jotheyali Jothe Jotheyali", "S. P. Balasubrahmanyam, S. Janaki, Ilaiyaraaja", "Geetha", "Kannada", 274_000L, 0xFFFFA000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "CARNATIC", releaseYear = 1981, era = MusicEra.CLASSIC),
        Track("kn_old_03", "Naguva Nayana Madhura Mouna", "S. P. Balasubrahmanyam, S. Janaki", "Pallavi Anupallavi", "Kannada", 268_000L, 0xFFFFC107, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "MELODY", releaseYear = 1983, era = MusicEra.CLASSIC),
        Track("kn_ev_01", "Anisuthide Yaako Indu", "Sonu Nigam, Mano Murthy", "Mungaru Male", "Kannada", 278_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2006, era = MusicEra.EVERGREEN),
        Track("kn_01", "Belageddu", "Vijay Prakash, Ajaneesh Loknath", "Kirik Party", "Kannada", 215_200L, 0xFFFFC107, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "CARNATIC", releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("kn_04", "Salaam Rocky Bhai", "Vijay Prakash, Ravi Basrur", "K.G.F Chapter 1", "Kannada", 245_000L, 0xFFF9A825, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "MASS", releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("kn_02", "Singara Siriye", "Vijay Prakash, Ananya Bhat", "Kantara", "Kannada", 282_100L, 0xFFFF6F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 102, scaleType = "FOLK", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("kn_03", "Varaha Roopam", "Sai Vignesh, Ajaneesh Loknath", "Kantara", "Kannada", 276_500L, 0xFFD84315, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "RAGA", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("kn_05", "Sapta Sagaradaache Ello", "Kapil Kapilan, Charan Raj", "Sapta Sagaradaache Ello", "Kannada", 238_400L, 0xFF00897B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "MELODY", releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("kn_06", "Dwapara", "Jaskaran Singh, Arjun Janya", "Krishnam Pranaya Sakhi", "Kannada", 249_800L, 0xFF43A047, coverUrl = "https://img.youtube.com/vi/M8iZ5W6TZpA/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 100, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "M8iZ5W6TZpA"),
        Track("kn_07", "Maximum Mass", "Chethan Gandharva, Ajaneesh Loknath", "Max", "Kannada", 218_400L, 0xFFFFAB00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("kn_08", "Kaavaliga", "Vijay Prakash, Ravi Basrur", "Bhairathi Ranagal", "Kannada", 232_000L, 0xFFFF9100, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "FOLK", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("kn_09", "Cotton Candy", "Chandan Shetty, Sanjith Hegde", "Sandalwood Indie 2025", "Kannada", 198_500L, 0xFFFFC400, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 116, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("kn_10", "Brahmakalasha", "Abby V, B. Ajaneesh Loknath", "Kantara: Chapter 1", "Kannada", 274_000L, 0xFFFF8F00, coverUrl = "https://img.youtube.com/vi/palMj0iq-3g/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "RAGA", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "palMj0iq-3g"),
        Track("kn_11", "Rebel Song", "B. Ajaneesh Loknath", "Kantara: Chapter 1", "Kannada", 238_000L, 0xFFD84315, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("kn_12", "Madana Mana Mohini", "B. Ajaneesh Loknath", "Kantara: Chapter 1", "Kannada", 256_000L, 0xFFFFB300, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "CARNATIC", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("kn_13", "Bangle Bangari", "Anthony Daasan, Charan Raj", "Ekka", "Kannada", 224_000L, 0xFFFFC107, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("kn_14", "Toxic Theme", "Ravi Basrur", "Toxic", "Kannada", 212_000L, 0xFFF9A825, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 130, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),

        // ==================== MALAYALAM (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("ml_old_01", "Harimuraleeravam", "K. J. Yesudas, Raveendran", "Aaraam Thampuran", "Malayalam", 336_000L, 0xFF00796B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 1997, era = MusicEra.CLASSIC),
        Track("ml_old_02", "Pramadavanam Veendum", "K. J. Yesudas, Raveendran", "His Highness Abdullah", "Malayalam", 308_000L, 0xFF00897B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 86, scaleType = "RAGA", releaseYear = 1990, era = MusicEra.CLASSIC),
        Track("ml_old_03", "Oru Rathri Koodi", "K. J. Yesudas, Johnson", "Summer in Bethlehem", "Malayalam", 284_000L, 0xFF009688, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 1998, era = MusicEra.CLASSIC),
        Track("ml_02", "Malare", "Vijay Yesudas, Rajesh Murugesan", "Premam", "Malayalam", 314_000L, 0xFF00838F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("ml_05", "Jeevamshamayi", "K. S. Harisankar, Shreya Ghoshal", "Theevandi", "Malayalam", 254_100L, 0xFF1DB954, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("ml_03", "Darshana", "Hesham Abdul Wahab, Darshana", "Hridayam", "Malayalam", 232_500L, 0xFF26A69A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "CARNATIC", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("ml_01", "Illuminati", "Sushin Shyam, Dabzee", "Aavesham", "Malayalam", 212_600L, 0xFF00BFA5, coverUrl = "https://img.youtube.com/vi/S1jo8K4kDJc/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "S1jo8K4kDJc"),
        Track("ml_04", "Kuthanthram", "Sushin Shyam, Vedan", "Manjummel Boys", "Malayalam", 198_400L, 0xFF00695C, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 116, scaleType = "SYNTH", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ml_06", "Armadham", "Pranavam Sasi, Sushin Shyam", "Aavesham", "Malayalam", 204_800L, 0xFF00E676, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ml_07", "Periyone", "Jithin Raj, A. R. Rahman", "Aadujeevitham", "Malayalam", 268_000L, 0xFF00796B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "RAGA", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ml_08", "Angu Vaana Konilu", "Vaikom Vijayalakshmi, Dhibu Ninan Thomas", "A.R.M", "Malayalam", 242_000L, 0xFF26A69A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ml_09", "Blood", "Dabzee, Ravi Basrur", "Marco", "Malayalam", 196_000L, 0xFF004D40, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 130, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ml_10", "Empuraane", "Anand Sreeraj, Alankrita Menon Prithviraj, Deepak Dev", "L2: Empuraan", "Malayalam", 248_000L, 0xFF00BFA5, coverUrl = "https://img.youtube.com/vi/75UARAvy_zI/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "75UARAvy_zI"),
        Track("ml_11", "Kaavalaai Chekavar", "Job Kurian, Deepak Dev", "L2: Empuraan", "Malayalam", 232_000L, 0xFF00897B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "RAGA", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ml_12", "Azrael", "Usha Uthup, Deepak Dev", "L2: Empuraan", "Malayalam", 214_000L, 0xFF00695C, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "SYNTH", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ml_13", "Sancharame", "Jakes Bejoy, Deepak Dev", "L2: Empuraan", "Malayalam", 226_000L, 0xFF26A69A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 102, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ml_14", "Kanmanipoove", "M. G. Sreekumar, Jakes Bejoy", "Thudarum", "Malayalam", 252_000L, 0xFF00796B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ml_15", "Brahmakalasha (Malayalam)", "K. S. Harisankar, B. Ajaneesh Loknath", "Kantara: Chapter 1", "Malayalam", 274_000L, 0xFF00E676, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "CARNATIC", releaseYear = 2025, era = MusicEra.TRENDING),

        // ==================== TAMIL (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("ta_old_01", "Mandram Vandha Thendralukku", "S. P. Balasubrahmanyam, Ilaiyaraaja", "Mouna Ragam", "Tamil", 302_000L, 0xFFAD1457, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 1986, era = MusicEra.CLASSIC),
        Track("ta_old_02", "Pudhu Vellai Mazhai", "Sujatha, Unni Menon, A. R. Rahman", "Roja", "Tamil", 315_000L, 0xFFC2185B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 1992, era = MusicEra.CLASSIC),
        Track("ta_old_03", "Thenpandi Cheemayile", "Kamal Haasan, Ilaiyaraaja", "Nayakan", "Tamil", 272_000L, 0xFF880E4F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 84, scaleType = "RAGA", releaseYear = 1987, era = MusicEra.CLASSIC),
        Track("ta_03", "Munbe Vaa", "Shreya Ghoshal, Naresh Iyer, A.R. Rahman", "Sillunu Oru Kaadhal", "Tamil", 358_000L, 0xFFC2185B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 2006, era = MusicEra.EVERGREEN),
        Track("ta_ev_01", "Vaseegara", "Bombay Jayashri, Harris Jayaraj", "Minnale", "Tamil", 299_000L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "MELODY", releaseYear = 2001, era = MusicEra.EVERGREEN),
        Track("ta_04", "Why This Kolaveri Di", "Dhanush, Anirudh Ravichander", "3", "Tamil", 249_500L, 0xFFFF4081, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "FOLK", releaseYear = 2011, era = MusicEra.EVERGREEN),
        Track("ta_01", "Hukum - Thalaivar Alappara", "Anirudh Ravichander, Super Subu", "Jailer", "Tamil", 207_400L, 0xFFE91E63, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "MASS", releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("ta_02", "Naa Ready", "Thalapathy Vijay, Anirudh Ravichander", "Leo", "Tamil", 248_200L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 130, scaleType = "MASS", releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("ta_05", "Kaavaalaa", "Shilpa Rao, Anirudh Ravichander", "Jailer", "Tamil", 190_300L, 0xFFF50057, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "DISCO", releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("ta_06", "Katchi Sera", "Sai Abhyankkar", "Think Indie", "Tamil", 181_900L, 0xFFAD1457, coverUrl = "https://img.youtube.com/vi/VU23OPQ1Pmc/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "POP", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "VU23OPQ1Pmc"),
        Track("ta_07", "Aasa Kooda", "Sai Abhyankkar, Sai Smriti", "Think Indie", "Tamil", 215_000L, 0xFFF06292, coverUrl = "https://img.youtube.com/vi/a3Ue-LN5B9U/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "POP", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "a3Ue-LN5B9U"),
        Track("ta_08", "Manasilaayo", "Malaysia Vasudevan, Anirudh Ravichander", "Vettaiyan", "Tamil", 235_000L, 0xFFE91E63, coverUrl = "https://img.youtube.com/vi/5WsUIeNAtbM/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "5WsUIeNAtbM"),
        Track("ta_09", "Hey Minnale", "Haricharan, Shweta Mohan, G. V. Prakash", "Amaran", "Tamil", 229_000L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ta_10", "Golden Sparrow", "Sublahshini, G. V. Prakash Kumar", "Nilavuku En Mel Ennadi Kobam", "Tamil", 218_000L, 0xFFFF4081, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "DISCO", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ta_11", "Vazhithunaiye", "Sid Sriram, Sanjana Kalmanje, Leon James", "Dragon", "Tamil", 224_000L, 0xFFC2185B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_12", "Powerhouse", "Anirudh Ravichander, Arivu", "Coolie", "Tamil", 218_000L, 0xFFE91E63, coverUrl = "https://img.youtube.com/vi/ydOmIefN1Og/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "ydOmIefN1Og"),
        Track("ta_13", "Chikitu", "T. Rajendar, Anirudh Ravichander, Arivu", "Coolie", "Tamil", 210_000L, 0xFFF50057, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_14", "Uyirnaadi Nanbane", "Sai Smriti, Anirudh Ravichander", "Coolie", "Tamil", 236_000L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_15", "OG Sambavam", "G. V. Prakash Kumar, Adhik Ravichandran", "Good Bad Ugly", "Tamil", 206_000L, 0xFFAD1457, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 130, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_16", "God Bless U", "Anirudh Ravichander, Paal Dabba, G. V. Prakash Kumar", "Good Bad Ugly", "Tamil", 198_000L, 0xFFFF4081, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "SYNTH", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_17", "Pathikichu", "Anirudh Ravichander, Amogh Balaji", "Vidaamuyarchi", "Tamil", 212_000L, 0xFFE91E63, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "SYNTH", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_18", "Sawadeeka", "Anthony Daasan, Arivu, Anirudh Ravichander", "Vidaamuyarchi", "Tamil", 204_000L, 0xFFF06292, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_19", "Muththa Mazhai", "Dhee, Chinmayi Sripada, A. R. Rahman", "Thug Life", "Tamil", 268_000L, 0xFFC2185B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_20", "Jinguchaa", "Vaishali Samant, Shakthisree Gopalan, A. R. Rahman", "Thug Life", "Tamil", 232_000L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_21", "Vinveli Nayaga", "Shruti Haasan, A. R. Rahman", "Thug Life", "Tamil", 254_000L, 0xFF880E4F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "RAGA", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_22", "Poyivaa Nanba", "Dhanush, Devi Sri Prasad", "Kuberaa", "Tamil", 242_000L, 0xFFE91E63, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        // Sai Abhyankkar — Featured Music Creator & FA FA FA (Funk Sir)
        Track("ta_23", "FA FA FA (Funk Sir)", "Sai Abhyankkar, Thamizh Adhavan", "OM – Chapter 1: Udhiram", "Tamil", 214_000L, 0xFFFF1744, coverUrl = "https://img.youtube.com/vi/AZ3U1PkKpYo/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "AZ3U1PkKpYo", fallbackYoutubeVideoId = "nKU-h8Qj468"),
        Track("ta_24", "Sithira Puthiri", "Sai Abhyankkar", "Think Indie", "Tamil", 204_000L, 0xFFE91E63, coverUrl = "https://img.youtube.com/vi/PqVvrF7pwDQ/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "PqVvrF7pwDQ"),
        Track("ta_25", "Vizhi Veekura", "Sai Abhyankkar, Sai Smriti, Adesh Krishna", "Think Indie", "Tamil", 228_000L, 0xFFF06292, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_26", "Pavazha Malli", "Sai Abhyankkar, Shruti Haasan", "Think Indie", "Tamil", 218_000L, 0xFFD81B60, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 106, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_27", "Oorum Blood", "Sai Abhyankkar", "Dude", "Tamil", 208_000L, 0xFFFF1744, coverUrl = "https://img.youtube.com/vi/4Bsc2uI_LsM/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "4Bsc2uI_LsM"),
        Track("ta_28", "Nallaru Po", "Sai Abhyankkar", "Dude", "Tamil", 222_000L, 0xFFC2185B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 110, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_29", "Kannukulla", "Sai Abhyankkar", "Dude", "Tamil", 236_000L, 0xFFAD1457, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ta_30", "Veezha Veera", "Sai Abhyankkar", "OM – Chapter 1: Udhiram", "Tamil", 226_000L, 0xFFD50000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("ta_31", "Alaakaa Loova", "Sai Abhyankkar", "OM – Chapter 1: Udhiram", "Tamil", 212_000L, 0xFFF50057, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "DISCO", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("ta_32", "God Mode", "Sai Abhyankkar", "Karuppu", "Tamil", 206_000L, 0xFFAA00FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("ta_33", "Magale", "Sai Abhyankkar", "Baththa", "Tamil", 242_000L, 0xFFE91E63, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2026, era = MusicEra.TRENDING),

        // ==================== TELUGU (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("te_old_01", "Maate Mantramu", "S. P. Balasubrahmanyam, Ilaiyaraaja", "Seethakoka Chiluka", "Telugu", 268_000L, 0xFF0D47A1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "CARNATIC", releaseYear = 1981, era = MusicEra.CLASSIC),
        Track("te_old_02", "Vennelave Vennelave", "Hariharan, Sadhana Sargam, A.R. Rahman", "Merupu Kalalu", "Telugu", 322_000L, 0xFF1565C0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "MELODY", releaseYear = 1997, era = MusicEra.CLASSIC),
        Track("te_05", "Inkem Inkem Inkem Kaavaale", "Sid Sriram, Gopi Sundar", "Geetha Govindam", "Telugu", 266_800L, 0xFF1976D2, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "CARNATIC", releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("te_03", "Butta Bomma", "Armaan Malik, Thaman S", "Ala Vaikunthapurramuloo", "Telugu", 198_200L, 0xFF448AFF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 110, scaleType = "POP", releaseYear = 2020, era = MusicEra.EVERGREEN),
        Track("te_02", "Srivalli", "Sid Sriram, Devi Sri Prasad", "Pushpa: The Rise", "Telugu", 221_700L, 0xFF1565C0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 102, scaleType = "MELODY", releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("te_01", "Naatu Naatu", "Rahul Sipligunj, Kaala Bhairava, M.M. Keeravaani", "RRR", "Telugu", 214_500L, 0xFF2979FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "FOLK", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("te_04", "Chuttamalle", "Shilpa Rao, Anirudh Ravichander", "Devara", "Telugu", 222_100L, 0xFF0288D1, coverUrl = "https://img.youtube.com/vi/Y4EgCh81ZWE/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "Y4EgCh81ZWE"),
        Track("te_06", "Kurchi Madathapetti", "Sahithi Chaganti, Sri Krishna, Thaman S", "Guntur Kaaram", "Telugu", 215_900L, 0xFF2962FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("te_07", "Sooseki", "Shreya Ghoshal, Devi Sri Prasad", "Pushpa 2: The Rule", "Telugu", 260_000L, 0xFF1E88E5, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("te_08", "Kissik", "Sublahshini, Lothika, Devi Sri Prasad", "Pushpa 2: The Rule", "Telugu", 248_000L, 0xFF2979FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("te_09", "Godari Gattu", "Ramana Gogula, Madhu Priya, Bheems Ceciroleo", "Sankranthiki Vasthunam", "Telugu", 245_000L, 0xFF0277BD, coverUrl = "https://img.youtube.com/vi/L_dta_oBKpc/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "L_dta_oBKpc"),
        Track("te_10", "Bujji Thalli", "Javed Ali, Devi Sri Prasad", "Thandel", "Telugu", 269_000L, 0xFF1565C0, coverUrl = "https://img.youtube.com/vi/DDBUrQ8bdlc/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "DDBUrQ8bdlc"),
        Track("te_11", "Viral Vayyari", "Devi Sri Prasad", "Junior", "Telugu", 222_000L, 0xFF2979FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "DISCO", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("te_12", "Jajikaya", "Shreya Ghoshal, Brijesh Sandilya, Thaman S", "Akhanda 2: Thaandavam", "Telugu", 246_000L, 0xFF0D47A1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("te_13", "Dabidi Dibidi", "Vagdevi, Thaman S", "Daaku Maharaaj", "Telugu", 216_000L, 0xFF2962FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("te_14", "Poyiraa Mama", "Dhanush, Devi Sri Prasad", "Kuberaa", "Telugu", 242_000L, 0xFF1E88E5, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 110, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("te_15", "Trance of Kuberaa", "Dhanush, Deepak Blue, Devi Sri Prasad", "Kuberaa", "Telugu", 208_000L, 0xFF0288D1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "SYNTH", releaseYear = 2025, era = MusicEra.TRENDING),

        // ==================== HINDI (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("hi_old_01", "Lag Jaa Gale", "Lata Mangeshkar, Madan Mohan", "Woh Kaun Thi?", "Hindi", 258_000L, 0xFFBF360C, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 84, scaleType = "RAGA", releaseYear = 1964, era = MusicEra.CLASSIC),
        Track("hi_old_02", "Pehla Nasha", "Udit Narayan, Sadhana Sargam, Jatin-Lalit", "Jo Jeeta Wohi Sikandar", "Hindi", 292_000L, 0xFFD84315, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 1992, era = MusicEra.CLASSIC),
        Track("hi_old_03", "Chaiyya Chaiyya", "Sukhwinder Singh, Sapna Awasthi, A.R. Rahman", "Dil Se..", "Hindi", 412_000L, 0xFFE64A19, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "FOLK", releaseYear = 1998, era = MusicEra.CLASSIC),
        Track("hi_ev_01", "Kal Ho Naa Ho", "Sonu Nigam, Shankar-Ehsaan-Loy", "Kal Ho Naa Ho", "Hindi", 321_000L, 0xFFF4511E, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 2003, era = MusicEra.EVERGREEN),
        Track("hi_ev_02", "Kun Faya Kun", "A.R. Rahman, Javed Ali, Mohit Chauhan", "Rockstar", "Hindi", 473_000L, 0xFFFF7043, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2011, era = MusicEra.EVERGREEN),
        Track("hi_03", "Tum Hi Ho", "Arijit Singh, Mithoon", "Aashiqui 2", "Hindi", 262_100L, 0xFFE65100, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "RAGA", releaseYear = 2013, era = MusicEra.EVERGREEN),
        Track("hi_01", "Kesariya", "Arijit Singh, Pritam", "Brahmastra", "Hindi", 268_300L, 0xFFFF6D00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("hi_04", "Apna Bana Le", "Arijit Singh, Sachin-Jigar", "Bhediya", "Hindi", 261_700L, 0xFFF4511E, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("hi_02", "Chaleya", "Arijit Singh, Shilpa Rao, Anirudh", "Jawan", "Hindi", 200_400L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "POP", releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("hi_05", "Aaj Ki Raat", "Madhubanti Bagchi, Divya Kumar, Sachin-Jigar", "Stree 2", "Hindi", 228_500L, 0xFFEF6C00, coverUrl = "https://img.youtube.com/vi/roz9sXFkTuE/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "DISCO", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "roz9sXFkTuE"),
        Track("hi_06", "Husn", "Anuv Jain", "Husn - Single", "Hindi", 217_900L, 0xFFFFA726, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "DREAM", releaseYear = 2023, era = MusicEra.TRENDING),
        Track("hi_07", "Sajni", "Arijit Singh, Ram Sampath", "Laapataa Ladies", "Hindi", 170_400L, 0xFFFF6D00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("hi_08", "Jo Tum Mere Ho", "Anuv Jain", "Single", "Hindi", 251_800L, 0xFFFF8A65, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "DREAM", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("hi_09", "Raanjhan", "Parampara Tandon, Sachet-Parampara", "Do Patti", "Hindi", 240_200L, 0xFFE65100, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("hi_10", "Jaane Tu", "Arijit Singh, A. R. Rahman", "Chhaava", "Hindi", 284_000L, 0xFFD84315, coverUrl = "https://img.youtube.com/vi/_QZUuG3l0xE/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "_QZUuG3l0xE"),
        Track("hi_11", "Saiyaara", "Faheem Abdullah, Tanishk Bagchi", "Saiyaara", "Hindi", 252_000L, 0xFFFF7043, coverUrl = "https://img.youtube.com/vi/BSJa1UytM8w/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "BSJa1UytM8w"),
        Track("hi_12", "Ji Ji Re Ji (Eetha)", "Ajay Gogavale, Shreya Ghoshal, Ajay-Atul", "Eetha", "Hindi", 248_000L, 0xFFFF5252, coverUrl = "https://img.youtube.com/vi/aV60k6BTYZs/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2026, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "aV60k6BTYZs"),
        Track("hi_13", "Ganaraya (Eetha)", "Ajay Gogavale, Ajay-Atul", "Eetha", "Hindi", 236_000L, 0xFFFFB300, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 112, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("hi_14", "Gehra Hua", "Arijit Singh", "Dhurandhar", "Hindi", 258_000L, 0xFFFF6D00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hi_15", "Tu Hain Toh Main Hoon", "Arijit Singh, Afsana Khan, Tanishk Bagchi", "Sky Force", "Hindi", 244_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hi_16", "Nasha", "Jasmine Sandlas, Sachet Tandon, Jaani", "Raid 2", "Hindi", 214_000L, 0xFFE65100, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "DISCO", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hi_17", "Koi Naa", "Harnoor, Shreya Ghoshal, Tanishk Bagchi", "Bhool Chuk Maaf", "Hindi", 230_000L, 0xFFFF7043, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hi_18", "Bairan", "Banjaare", "India Viral Charts 2026", "Hindi", 206_000L, 0xFFEF6C00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "FOLK", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("hi_19", "Boom Shaka", "KR\$NA, Dhanda Nyoliwala", "Boom Shaka", "Hindi", 194_000L, 0xFFFF5252, coverUrl = "https://img.youtube.com/vi/KxCr-ie_v1s/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "KxCr-ie_v1s", fallbackYoutubeVideoId = "0zmIgxfZz0M"),

        // ==================== ENGLISH (Classic Oldies -> Evergreen -> New -> Latest Trending) ====================
        Track("en_old_01", "Hotel California", "Eagles", "Hotel California", "English", 390_000L, 0xFF00897B, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 88, scaleType = "DREAM", isRegionalHit = false, releaseYear = 1976, era = MusicEra.CLASSIC),
        Track("en_old_02", "Billie Jean", "Michael Jackson", "Thriller", "English", 294_000L, 0xFF1DB954, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 117, scaleType = "DISCO", isRegionalHit = false, releaseYear = 1982, era = MusicEra.CLASSIC),
        Track("en_old_03", "Take On Me", "a-ha", "Hunting High and Low", "English", 225_000L, 0xFF00ACC1, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 132, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 1985, era = MusicEra.CLASSIC),
        Track("en_05", "Shape of You", "Ed Sheeran", "Divide", "English", 233_710L, 0xFF00ACC1, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 98, scaleType = "POP", isRegionalHit = false, releaseYear = 2017, era = MusicEra.EVERGREEN),
        Track("en_03", "Starboy", "The Weeknd, Daft Punk", "Starboy", "English", 230_450L, 0xFF1DB954, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 104, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("en_01", "Blinding Lights", "The Weeknd", "After Hours", "English", 200_040L, 0xFFE53935, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 128, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("en_02", "Levitating", "Dua Lipa", "Future Nostalgia", "English", 203_060L, 0xFF8E24AA, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 108, scaleType = "DISCO", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("en_04", "As It Was", "Harry Styles", "Harry's House", "English", 167_300L, 0xFF00B8D4, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 124, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("en_06", "Cruel Summer", "Taylor Swift", "Lover", "English", 178_420L, 0xFFEC407A, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 118, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2023, era = MusicEra.NEW_RELEASE),
        Track("en_07", "Birds of a Feather", "Billie Eilish", "HIT ME HARD AND SOFT", "English", 210_370L, 0xFF1E88E5, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 105, scaleType = "DREAM", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("en_08", "Espresso", "Sabrina Carpenter", "Short n' Sweet", "English", 175_450L, 0xFFFFB300, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 104, scaleType = "DISCO", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("en_09", "Die With A Smile", "Lady Gaga, Bruno Mars", "Single", "English", 251_600L, 0xFFD81B60, coverUrl = "https://img.youtube.com/vi/kPa7bsKwL-c/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 96, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "kPa7bsKwL-c"),
        Track("en_10", "APT.", "ROSÉ, Bruno Mars", "rosie", "English", 169_900L, 0xFFEC407A, coverUrl = "https://img.youtube.com/vi/ekr2nIex040/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 149, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "ekr2nIex040"),
        Track("en_11", "Timeless", "The Weeknd, Playboi Carti", "Hurry Up Tomorrow", "English", 256_000L, 0xFF7C4DFF, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 120, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("en_12", "Luther", "Kendrick Lamar, SZA", "GNX", "English", 177_600L, 0xFF00ACC1, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 112, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("en_13", "Ordinary", "Alex Warren", "Single", "English", 186_900L, 0xFF1DB954, coverUrl = "https://img.youtube.com/vi/LIY7F-ld8bU/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 104, scaleType = "DREAM", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "LIY7F-ld8bU"),
        Track("en_14", "Abracadabra", "Lady Gaga", "Mayhem", "English", 223_400L, 0xFFE53935, coverUrl = "https://img.youtube.com/vi/0gJ-dKRoC1s/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 126, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "0gJ-dKRoC1s"),
        Track("en_15", "Golden", "HUNTR/X, EJAE, AUDREY NUNA, REI AMI", "KPop Demon Hunters", "English", 198_000L, 0xFFFFB300, coverUrl = "https://img.youtube.com/vi/yebNIHKAC4A/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 122, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "yebNIHKAC4A"),
        Track("en_16", "Manchild", "Sabrina Carpenter", "Man's Best Friend", "English", 213_000L, 0xFFEC407A, coverUrl = "https://img.youtube.com/vi/TAZkHYyio-M/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 114, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "TAZkHYyio-M"),
        Track("en_17", "The Fate of Ophelia", "Taylor Swift", "The Life of a Showgirl", "English", 226_000L, 0xFF00ACC1, coverUrl = "https://img.youtube.com/vi/7nVctvQVz0U/hqdefault.jpg", localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 118, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "7nVctvQVz0U"),
        Track("en_18", "Choosin' Texas", "Ella Langley", "Choosin' Texas", "English", 204_000L, 0xFFFF7043, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 108, scaleType = "POP", isRegionalHit = false, releaseYear = 2026, era = MusicEra.TRENDING),
        Track("en_19", "I Just Might", "Bruno Mars", "The Romantic", "English", 218_000L, 0xFFD81B60, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 112, scaleType = "DISCO", isRegionalHit = false, releaseYear = 2026, era = MusicEra.TRENDING),
        Track("en_20", "Man I Need", "Olivia Dean", "The Art of Loving", "English", 196_000L, 0xFF1DB954, localCoverRes = R.drawable.img_english_hits_cover_1797069498584, tempoBpm = 106, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2026, era = MusicEra.TRENDING),

        // ==================== PUNJABI (Classic -> Evergreen -> Latest Trending) ====================
        Track("pa_old_01", "Gur Nalon Ishq Mitha", "Malkit Singh, Bally Sagoo", "Bhangra Gold", "Punjabi", 290_000L, 0xFF5E35B1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 1998, era = MusicEra.CLASSIC),
        Track("pa_04", "Excuses", "AP Dhillon, Gurinder Gill, Intense", "Excuses", "Punjabi", 176_500L, 0xFF673AB7, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "SYNTH", releaseYear = 2020, era = MusicEra.EVERGREEN),
        Track("pa_01", "Lover", "Diljit Dosanjh", "MoonChild Era", "Punjabi", 190_600L, 0xFF7C4DFF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "POP", releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("pa_03", "Softly", "Karan Aujla, Ikky", "Making Memories", "Punjabi", 155_300L, 0xFF9C27B0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "SYNTH", releaseYear = 2023, era = MusicEra.TRENDING),
        Track("pa_02", "Tauba Tauba", "Karan Aujla", "Bad Newz", "Punjabi", 207_100L, 0xFF651FFF, coverUrl = "https://img.youtube.com/vi/4V2_Th0S9uc/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "DISCO", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "4V2_Th0S9uc"),
        Track("pa_05", "Wavy", "Karan Aujla, Jay Trak", "Wavy - Single", "Punjabi", 161_000L, 0xFF7E57C2, coverUrl = "https://img.youtube.com/vi/qlOwSBYKD6g/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 116, scaleType = "POP", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "qlOwSBYKD6g"),
        Track("pa_06", "Jhol", "Maanu, Annural Khalid", "Coke Studio Pakistan", "Punjabi", 265_000L, 0xFF512DA8, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("pa_07", "Naina", "Diljit Dosanjh, Badshah", "Crew", "Punjabi", 180_500L, 0xFF673AB7, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 110, scaleType = "DISCO", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("pa_08", "Low Fade", "Karan Aujla", "Punjabi Hits 2025", "Punjabi", 184_000L, 0xFF7C4DFF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 116, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("pa_09", "Ashke", "Karan Aujla", "Punjabi Hits 2026", "Punjabi", 192_000L, 0xFF651FFF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "SYNTH", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("pa_10", "Aadat", "Yo Yo Honey Singh, AP Dhillon", "Punjabi Hits 2025", "Punjabi", 204_000L, 0xFF9C27B0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("pa_11", "Barota", "Sidhu Moose Wala", "Punjabi Legacy 2025", "Punjabi", 218_000L, 0xFF5E35B1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 110, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("pa_12", "0008", "Sidhu Moose Wala", "Punjabi Legacy 2026", "Punjabi", 208_000L, 0xFF512DA8, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 112, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("pa_13", "295", "Sidhu Moose Wala", "Moosetape", "Punjabi", 270_000L, 0xFF512DA8, coverUrl = "https://img.youtube.com/vi/hRHwUcJe3KQ/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 106, scaleType = "MASS", releaseYear = 2021, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "hRHwUcJe3KQ"),

        // ==================== MARATHI (Classic -> Evergreen -> Latest Trending) ====================
        Track("mr_old_01", "Shukratara Mand Wara", "Arun Date, Sudha Malhotra", "Marathi Bhavgeet", "Marathi", 264_000L, 0xFFC62828, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "MELODY", releaseYear = 1978, era = MusicEra.CLASSIC),
        Track("mr_07", "Apsara Aali", "Bela Shende, Ajay-Atul", "Natarang", "Marathi", 238_000L, 0xFFE91E63, coverUrl = "https://img.youtube.com/vi/a6iA2HgamOE/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "FOLK", releaseYear = 2010, era = MusicEra.EVERGREEN, isFullLengthStream = true, youtubeVideoId = "a6iA2HgamOE"),
        Track("mr_01", "Zingaat", "Ajay-Atul", "Sairat", "Marathi", 226_400L, 0xFFFF5252, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 132, scaleType = "FOLK", releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("mr_02", "Yad Lagla", "Ajay Gogavale, Ajay-Atul", "Sairat", "Marathi", 314_200L, 0xFFE53935, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("mr_03", "Chandra", "Shreya Ghoshal, Ajay-Atul", "Chandramukhi", "Marathi", 252_800L, 0xFFD32F2F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "RAGA", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("mr_04", "Gulabi Sadi", "Sanju Rathod", "Marathi Viral", "Marathi", 224_000L, 0xFFFF1744, coverUrl = "https://img.youtube.com/vi/B_6d3RBiEN0/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "B_6d3RBiEN0"),
        Track("mr_05", "Taambdi Chaamdi", "Kratex, Shreyas", "Marathi Club", "Marathi", 168_000L, 0xFFD50000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "SYNTH", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("mr_06", "Shaky", "Sanju Rathod, G-Spark", "Marathi Hits 2025", "Marathi", 174_000L, 0xFFFF5252, coverUrl = "https://img.youtube.com/vi/sUf2PtEZris/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "POP", releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "sUf2PtEZris"),
        Track("mr_08", "Marathi Thekaa", "Prashant Nakti, Sanju Rathod", "Marathi Party 2025", "Marathi", 202_000L, 0xFFFF1744, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("mr_09", "Nawri Distes Ga", "Sanju Rathod, Vaishali Samant", "Marathi Wedding Hits 2025", "Marathi", 218_000L, 0xFFE53935, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("mr_10", "Raja Shivaji Anthem", "Ajay-Atul", "Raja Shivaji", "Marathi", 254_000L, 0xFFD50000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),

        // ==================== BENGALI (Classic -> Evergreen -> Latest Trending) ====================
        Track("bn_old_01", "Ei Path Jodi Na Sesh Hoy", "Hemanta Mukherjee, Sandhya Mukherjee", "Saptapadi", "Bengali", 218_000L, 0xFF006064, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 1961, era = MusicEra.CLASSIC),
        Track("bn_01", "Amake Amar Moto Thakte Dao", "Anupam Roy", "Autograph", "Bengali", 285_600L, 0xFF00ACC1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "DREAM", releaseYear = 2010, era = MusicEra.EVERGREEN),
        Track("bn_02", "Bojhena Shey Bojhena", "Arijit Singh, Indraadip Dasgupta", "Bojhena Shey Bojhena", "Bengali", 294_100L, 0xFF0097A7, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 90, scaleType = "MELODY", releaseYear = 2012, era = MusicEra.EVERGREEN),
        Track("bn_03", "Tumi Jaake Bhalobasho", "Iman Chakraborty, Anupam Roy", "Praktan", "Bengali", 258_900L, 0xFF00838F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "RAGA", releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("bn_04", "Kishori", "Rathijit Bhattacharjee, Antara Mitra", "Khadaan", "Bengali", 232_000L, 0xFF00BCD4, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "MELODY", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("bn_05", "Dakatiya Banshi", "Shrestha Das, Nanichora Das Baul, Bonnie Chakraborty", "Bohurupi", "Bengali", 244_000L, 0xFF00ACC1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("bn_06", "Aj Shara Bela", "Shreya Ghoshal, Anupam Roy", "Bohurupi", "Bengali", 262_000L, 0xFF0097A7, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("bn_07", "Rajar Raja", "Rathijit Bhattacharjee, Savvy", "Khadaan", "Bengali", 218_000L, 0xFF00838F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),

        // ==================== GUJARATI (Classic -> Evergreen -> Latest Trending) ====================
        Track("gu_old_01", "Nayan Ne Bandh Rakhine", "Manhar Udhas", "Gujarati Ghazal Gold", "Gujarati", 312_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 86, scaleType = "RAGA", releaseYear = 1989, era = MusicEra.CLASSIC),
        Track("gu_02", "Vhalam Aavo Ne", "Jigardan Gadhavi, Sachin-Jigar", "Love Ni Bhavai", "Gujarati", 319_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2017, era = MusicEra.EVERGREEN),
        Track("gu_03", "Dakla", "Kirtidan Gadhvi", "Gujarati Folk Gold", "Gujarati", 232_500L, 0xFFFFA000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("gu_01", "Khalasi", "Aditya Gadhvi, Achint", "Coke Studio Bharat", "Gujarati", 254_300L, 0xFFFFAB00, coverUrl = "https://img.youtube.com/vi/t7wSjy9Lv-o/hqdefault.jpg", localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "FOLK", releaseYear = 2023, era = MusicEra.TRENDING, isFullLengthStream = true, youtubeVideoId = "t7wSjy9Lv-o"),
        Track("gu_04", "Moti Veraana", "Osman Mir, Amit Trivedi", "Gujarati Folk 2024", "Gujarati", 244_000L, 0xFFFFB300, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 116, scaleType = "FOLK", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("gu_05", "Haan Re Daan Maange", "Aditya Gadhvi", "Gujarati Folk 2025", "Gujarati", 236_000L, 0xFFFFAB00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("gu_06", "Latke Halo", "Aditya Gadhvi", "Gujarati Viral 2026", "Gujarati", 222_000L, 0xFFFFA000, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("gu_07", "Ghumar Ramva Aavo Ne", "Jigardan Gadhavi, Aishwarya Majmudar", "Gujarati Garba 2025", "Gujarati", 248_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),

        // ==================== BHOJPURI, ODIA, ASSAMESE, RAJASTHANI, HARYANVI, URDU (Classic -> 2025-2026 Hits) ====================
        Track("bh_01", "Lollipop Lagelu", "Pawan Singh", "Bhojpuri Classics", "Bhojpuri", 243_200L, 0xFFD500F9, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 130, scaleType = "FOLK", releaseYear = 2008, era = MusicEra.EVERGREEN),
        Track("bh_02", "Raja Ji Ke Dilwa", "Pawan Singh, Shivani Singh", "Bhojpuri Chartbusters", "Bhojpuri", 210_400L, 0xFFAA00FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "MASS", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("bh_03", "Kala Odhani", "Pawan Singh, Shilpi Raj", "Bhojpuri Viral 2025", "Bhojpuri", 204_000L, 0xFFD500F9, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("bh_04", "Maroon Color Sadiya", "Neelkamal Singh, Kalpana Patowary", "Bhojpuri Chartbusters 2025", "Bhojpuri", 228_000L, 0xFFAA00FF, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 120, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("bh_05", "Aaj Ki Raat (Bhojpuri Mix)", "Pawan Singh, Shilpi Raj", "Bhojpuri Hits 2025", "Bhojpuri", 212_000L, 0xFFE040FB, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),

        Track("or_01", "Rangabati", "Jitendra Haripal, Krishna Patel", "Odia Folk Heritage", "Odia", 268_000L, 0xFF26A69A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 1978, era = MusicEra.CLASSIC),
        Track("or_02", "Hai To Prema", "Humane Sagar, Diptirekha", "Ollywood Romance", "Odia", 246_300L, 0xFF00897B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2023, era = MusicEra.TRENDING),
        Track("or_03", "Akhi Palake Mo Tu", "Humane Sagar", "Odia Romance 2025", "Odia", 254_000L, 0xFF26A69A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("or_04", "Hajare Thara", "Humane Sagar, Aseema Panda", "Odia Hits 2025", "Odia", 242_000L, 0xFF00796B, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 98, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("or_05", "Lal Gulabi", "Mantu Chhuria, Asima Panda", "Odia Folk Hits", "Odia", 218_000L, 0xFF00BFA5, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),

        Track("as_old_01", "Bistirno Parore", "Dr. Bhupen Hazarika", "Assamese Timeless", "Assamese", 296_000L, 0xFF2E7D32, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 88, scaleType = "FOLK", releaseYear = 1972, era = MusicEra.CLASSIC),
        Track("as_01", "Mayabini Ratir Bukut", "Zubeen Garg", "Daag", "Assamese", 295_400L, 0xFF66BB6A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "DREAM", releaseYear = 2001, era = MusicEra.EVERGREEN),
        Track("as_02", "Jaanmoni", "Zubeen Garg, Vitali Das", "Assamese Bihu Gold", "Assamese", 238_100L, 0xFF43A047, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "FOLK", releaseYear = 2022, era = MusicEra.TRENDING),
        Track("as_03", "Jaan Oi", "Dikshu", "Assamese Bihu 2025", "Assamese", 224_000L, 0xFF66BB6A, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("as_04", "Mitha Mitha Abeli", "Neel Akash, Deepshikha Bora", "Assamese Indie 2025", "Assamese", 246_000L, 0xFF43A047, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("as_05", "O Maya", "Zubeen Garg", "Assamese Hits", "Assamese", 230_000L, 0xFF2E7D32, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),

        Track("rj_02", "Kesariya Balam", "Mame Khan, Manganiyar Ensemble", "Desert Echoes", "Rajasthani", 274_500L, 0xFFF4511E, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "FOLK", releaseYear = 1995, era = MusicEra.CLASSIC),
        Track("rj_01", "Chaudhary", "Mame Khan, Amit Trivedi", "Coke Studio", "Rajasthani", 298_700L, 0xFFFF7043, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 108, scaleType = "RAGA", releaseYear = 2012, era = MusicEra.EVERGREEN),
        Track("rj_03", "Panghat Ri Rani", "Bablu Ankiya, Sonu Kanwar", "Rajasthani Folk 2025", "Rajasthani", 238_000L, 0xFFFF7043, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 118, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("rj_04", "Pardeshi Bata Itri", "Rashmi Nishad, Swaroop Khan", "Rajasthani Viral 2026", "Rajasthani", 244_000L, 0xFFF4511E, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 114, scaleType = "FOLK", releaseYear = 2026, era = MusicEra.TRENDING),

        Track("hr_02", "Solid Body", "Raju Punjabi, Sheenam Katholic", "Haryanvi Bass", "Haryanvi", 214_800L, 0xFF3F51B5, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("hr_01", "52 Gaj Ka Daman", "Renuka Panwar", "Haryanvi Hits", "Haryanvi", 196_300L, 0xFF5C6BC0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "MASS", releaseYear = 2020, era = MusicEra.TRENDING),
        Track("hr_03", "Knife Brows", "Dhanda Nyoliwala", "Haryanvi Viral 2025", "Haryanvi", 188_000L, 0xFF5C6BC0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 122, scaleType = "MASS", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hr_04", "No Fluke", "Dhanda Nyoliwala", "Haryanvi Hits 2026", "Haryanvi", 192_000L, 0xFF3F51B5, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),
        Track("hr_05", "3 Sube", "Masoom Sharma, KP Kundu", "Haryanvi Bass 2025", "Haryanvi", 206_000L, 0xFF536DFE, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 126, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hr_06", "Rola Yaara Kaa", "Masoom Sharma, Manisha Sharma", "Haryanvi Hits 2025", "Haryanvi", 214_000L, 0xFF5C6BC0, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 124, scaleType = "FOLK", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("hr_07", "Sarpanch", "Masoom Sharma, Shiva Choudhary", "Haryanvi Hits 2026", "Haryanvi", 204_000L, 0xFF3949AB, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 128, scaleType = "MASS", releaseYear = 2026, era = MusicEra.TRENDING),

        Track("ur_old_01", "Chupke Chupke Raat Din", "Ghulam Ali", "Nikaah", "Urdu", 346_000L, 0xFF00838F, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 84, scaleType = "RAGA", releaseYear = 1982, era = MusicEra.CLASSIC),
        Track("ur_02", "Afreen Afreen", "Rahat Fateh Ali Khan, Momina Mustehsan", "Coke Studio", "Urdu", 398_200L, 0xFF00ACC1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "RAGA", releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("ur_01", "Pasoori", "Ali Sethi, Shae Gill", "Coke Studio Season 14", "Urdu", 224_300L, 0xFF26C6DA, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 104, scaleType = "RAGA", releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("ur_03", "Ishq", "Faheem Abdullah, Rauhan Malik", "Lost;Found", "Urdu", 228_000L, 0xFF00B8D4, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2024, era = MusicEra.TRENDING),
        Track("ur_04", "Pal Pal", "Afusic, AliSoomroMusic", "Indie Sufi 2025", "Urdu", 196_000L, 0xFF26C6DA, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 96, scaleType = "MELODY", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ur_05", "Ishq-e-Haqiqi", "Rahat Fateh Ali Khan", "Sufi Revival 2025", "Urdu", 312_000L, 0xFF00ACC1, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2025, era = MusicEra.TRENDING),
        Track("ur_06", "Raat Bhar", "Atif Aslam", "Urdu Indie 2026", "Urdu", 234_000L, 0xFF0097A7, localCoverRes = R.drawable.img_indian_hits_cover_1797069496177, tempoBpm = 94, scaleType = "MELODY", releaseYear = 2026, era = MusicEra.TRENDING),

        // ==================== DEVOTIONAL & BHAKTI (Sanskrit, Hindi, Kannada, Tamil, Telugu, Malayalam, Marathi, Punjabi, Gujarati, Urdu, English) ====================
        Track("dev_sa_01", "Gayatri Mantra (108 Chants)", "Anuradha Paudwal, Vedic Choir", "Sacred Morning Mantras", "Sanskrit", 420_000L, 0xFFFFB300, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 72, scaleType = "RAGA", releaseYear = 1995, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_sa_02", "Om Namah Shivaya (Dhyana Chant)", "Pt. Jasraj, Sacred Chants", "Shiva Meditation", "Sanskrit", 390_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 74, scaleType = "RAGA", releaseYear = 2002, era = MusicEra.EVERGREEN, isDevotional = true),
        Track("dev_sa_03", "Aigiri Nandini (Mahishasura Mardini)", "Rajalakshmee Sanjay, Traditional", "Devi Stotram", "Sanskrit", 435_000L, 0xFFFF6F00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 104, scaleType = "CARNATIC", releaseYear = 2012, era = MusicEra.EVERGREEN, isDevotional = true),
        Track("dev_sa_04", "Shiv Tandav Stotram", "Shankar Mahadevan", "Shiva Bhakti", "Sanskrit", 365_000L, 0xFFE65100, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 114, scaleType = "RAGA", releaseYear = 2016, era = MusicEra.TRENDING, isDevotional = true),
        Track("dev_sa_05", "Venkateswara Suprabhatam", "M. S. Subbulakshmi", "Tirumala Morning Chants", "Sanskrit", 540_000L, 0xFFFFC107, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 70, scaleType = "CARNATIC", releaseYear = 1978, era = MusicEra.CLASSIC, isDevotional = true),

        Track("dev_hi_01", "Shree Hanuman Chalisa", "Hariharan, Lalit Sen", "Hanuman Bhakti", "Hindi", 582_000L, 0xFFFF6D00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 90, scaleType = "RAGA", releaseYear = 1998, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_hi_02", "Achyutam Keshavam Krishna Damodaram", "Shreya Ghoshal, Vikram Hazra", "Krishna Bhajans", "Hindi", 318_000L, 0xFFFF9100, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "MELODY", releaseYear = 2010, era = MusicEra.EVERGREEN, isDevotional = true),
        Track("dev_hi_03", "Om Jai Jagdish Hare (Aarti)", "Anuradha Paudwal, Chorus", "Evening Aarti Sangrah", "Hindi", 304_000L, 0xFFFFA000, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 86, scaleType = "RAGA", releaseYear = 1994, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_hi_04", "Ram Siya Ram", "Sachet Tandon, Parampara Tandon", "Bhakti Hits", "Hindi", 230_000L, 0xFFFF7043, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 92, scaleType = "MELODY", releaseYear = 2023, era = MusicEra.TRENDING, isDevotional = true),
        Track("dev_hi_05", "Payoji Maine Ram Ratan Dhan Payo", "Lata Mangeshkar, Meera Bhajan", "Bhakti Classics", "Hindi", 288_000L, 0xFFEF6C00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 84, scaleType = "RAGA", releaseYear = 1984, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_hi_06", "Parvati Boli Shankar Se", "Hansraj Raghuwanshi, Bharat Kamal", "Shiv Parvati Bhakti", "Hindi", 274_000L, 0xFFFFB300, coverUrl = "https://img.youtube.com/vi/66lTHLk0O6g/hqdefault.jpg", localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 94, scaleType = "RAGA", releaseYear = 2024, era = MusicEra.TRENDING, isFullLengthStream = true, isDevotional = true, youtubeVideoId = "66lTHLk0O6g"),
        // Hanuman Ansh (2026 Original Motion Picture Soundtrack — Neem Karoli Baba / Times Music Spiritual)
        Track("ha_01", "Parvati (Jab Zid Pe Aa Gayi Parvati)", "Sadhu S. Tiwari", "Hanuman Ansh", "Hindi", 242_000L, 0xFFFF6D00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 102, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_02", "Maine Tere Hi Bharose", "Suneel Lodhi", "Hanuman Ansh", "Hindi", 256_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_03", "Aavagaman", "Sadhu Tiwari", "Hanuman Ansh", "Hindi", 234_000L, 0xFFFF5722, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 96, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_04", "Bajrang Baanka", "Sadhu S. Tiwari", "Hanuman Ansh", "Hindi", 218_000L, 0xFFFF3D00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 114, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_05", "Jai Hanuman", "Shreyas Dharmadhikari, Rishi Pathak", "Hanuman Ansh", "Hindi", 248_000L, 0xFFFFAB00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 108, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_06", "Hey Kharari", "Shreyas Dharmadhikari, Rishi Pathak", "Hanuman Ansh", "Hindi", 226_000L, 0xFFFF6D00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 104, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_07", "Saasa Haale", "Sadhu Tiwari, Guru Goraksh Nath", "Hanuman Ansh", "Hindi", 230_000L, 0xFFFF9100, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 98, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_08", "Raam Bhajan Ki Or", "Nivedita Padmanabhan, Rishi Pathak", "Hanuman Ansh", "Hindi", 244_000L, 0xFFFFA000, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 90, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_09", "Siyavar Ramchandra Ki Jai", "Sadhu Tiwari, Hanuman Ansh", "Hanuman Ansh", "Hindi", 215_000L, 0xFFFF6D00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 106, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_10", "Vaishnav Jan To", "Hanuman Ansh", "Hanuman Ansh", "Hindi", 238_000L, 0xFFFFB300, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),
        Track("ha_11", "Hriday Mein Jinke Sitaram", "Hanuman Ansh", "Hanuman Ansh", "Hindi", 246_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 92, scaleType = "RAGA", releaseYear = 2026, era = MusicEra.TRENDING, isDevotional = true),

        Track("dev_kn_01", "Bhagyada Lakshmi Baramma", "Pt. Bhimsen Joshi, Purandara Dasa", "Kannada Dasara Padagalu", "Kannada", 342_000L, 0xFFFFC107, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 1985, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_kn_05", "Parvathi Parashivana", "S. P. Balasubrahmanyam, B. R. Chaya", "Amrutha Ghalige", "Kannada", 268_000L, 0xFFFFA000, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 90, scaleType = "CARNATIC", releaseYear = 1984, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_kn_02", "Krishna Nee Begane Baro", "Dr. Rajkumar, Vyasatirtha", "Kannada Bhakti Geethe", "Kannada", 295_000L, 0xFFFFB300, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 90, scaleType = "CARNATIC", releaseYear = 1988, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_kn_03", "Gajavadana Beduve", "S. P. Balasubrahmanyam, Purandara Dasa", "Ganesha Bhakti", "Kannada", 276_000L, 0xFFFF8F00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 96, scaleType = "CARNATIC", releaseYear = 1996, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_kn_04", "Mantralaya Sri Raghavendra Stotra", "Dr. Rajkumar", "Raghavendra Bhakti", "Kannada", 332_000L, 0xFFF9A825, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 84, scaleType = "RAGA", releaseYear = 1991, era = MusicEra.CLASSIC, isDevotional = true),

        Track("dev_ml_01", "Harivarasanam Viswamohanam", "K. J. Yesudas, G. Devarajan", "Sabarimala Ayyappa", "Malayalam", 246_000L, 0xFF00BFA5, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 82, scaleType = "CARNATIC", releaseYear = 1975, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_ml_02", "Guruvayoorambala Nadayil", "K. J. Yesudas, Madhu Balakrishnan", "Krishna Bhakti Malayalam", "Malayalam", 298_000L, 0xFF00897B, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 1992, era = MusicEra.CLASSIC, isDevotional = true),

        Track("dev_ta_01", "Kanda Sashti Kavasam", "Soolamangalam Sisters", "Murugan Devotional", "Tamil", 620_000L, 0xFFE91E63, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 94, scaleType = "CARNATIC", releaseYear = 1978, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_ta_02", "Kurai Ondrum Illai", "M. S. Subbulakshmi, Rajaji", "Tamil Carnatic Bhakti", "Tamil", 328_000L, 0xFFC2185B, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 82, scaleType = "CARNATIC", releaseYear = 1974, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_ta_03", "Ullam Uruguthaiya", "T. M. Soundararajan", "Murugan Classics", "Tamil", 274_000L, 0xFFD81B60, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 1980, era = MusicEra.CLASSIC, isDevotional = true),

        Track("dev_te_01", "Brahmam Okate", "S. P. Balasubrahmanyam, Annamacharya", "Annamayya Keerthanalu", "Telugu", 294_000L, 0xFF2979FF, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 90, scaleType = "CARNATIC", releaseYear = 1997, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_te_02", "Namo Venkatesa", "K. J. Yesudas, M. M. Keeravaani", "Tirumala Bhakti", "Telugu", 310_000L, 0xFF1565C0, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 88, scaleType = "CARNATIC", releaseYear = 2004, era = MusicEra.EVERGREEN, isDevotional = true),

        Track("dev_mr_01", "Vithu Mauli Tu", "Sudhir Phadke, Sant Tukaram", "Pandharpur Abhang", "Marathi", 282_000L, 0xFFFF5252, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 94, scaleType = "FOLK", releaseYear = 1986, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_mr_02", "Sukhakarta Dukhaharta (Ganpati Aarti)", "Lata Mangeshkar, Hridaynath Mangeshkar", "Ganesh Utsav", "Marathi", 224_000L, 0xFFE53935, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 98, scaleType = "RAGA", releaseYear = 1990, era = MusicEra.CLASSIC, isDevotional = true),

        Track("dev_pa_01", "Lakh Khushiyan Patshahiyan", "Bhai Harjinder Singh Ji", "Gurbani Shabad Kirtan", "Punjabi", 386_000L, 0xFF7C4DFF, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 84, scaleType = "RAGA", releaseYear = 2005, era = MusicEra.EVERGREEN, isDevotional = true),
        Track("dev_gu_01", "Vaishnav Jan To", "Narsinh Mehta, Traditional", "Gujarati Bhakti Gold", "Gujarati", 262_000L, 0xFFFFAB00, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 86, scaleType = "RAGA", releaseYear = 1982, era = MusicEra.CLASSIC, isDevotional = true),
        Track("dev_ur_01", "Tajdar-e-Haram", "Atif Aslam, Sabri Brothers", "Sufi Devotional", "Urdu", 628_000L, 0xFF26C6DA, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 94, scaleType = "RAGA", releaseYear = 2015, era = MusicEra.EVERGREEN, isDevotional = true),
        Track("dev_en_01", "Amazing Grace", "Gospel Heritage Choir", "Peaceful Hymns", "English", 254_000L, 0xFF1DB954, localCoverRes = R.drawable.img_devotional_cover_1797078917191, tempoBpm = 78, scaleType = "DREAM", isRegionalHit = false, releaseYear = 1990, era = MusicEra.CLASSIC, isDevotional = true),

        // ==================== PHONK, DRIFT PHONK & BRAZILIAN FUNK PHONK (Trending) ====================
        Track("ph_01", "METAMORPHOSIS", "INTERWORLD", "Drift Phonk Anthems", "English", 143_000L, 0xFFAA00FF, tempoBpm = 132, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2022, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_02", "Murder In My Mind", "Kordhell", "Phonk House Essentials", "English", 145_000L, 0xFFD500F9, tempoBpm = 128, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2022, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_03", "CLOSE EYES", "DVRST", "Drift Phonk Classics", "English", 133_000L, 0xFF7C4DFF, tempoBpm = 130, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2021, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_04", "SLAY!", "Eternxlkz", "Viral Phonk 2024", "English", 112_000L, 0xFFE040FB, tempoBpm = 136, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_05", "RAVE", "Dxrk ダーク", "Drift Bass", "English", 169_000L, 0xFF651FFF, tempoBpm = 130, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2022, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_06", "NEON BLADE", "MoonDeity", "Gym Phonk Energy", "English", 264_000L, 0xFFAA00FF, tempoBpm = 134, scaleType = "MASS", isRegionalHit = false, releaseYear = 2022, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_07", "SAHARA", "Hensonn", "Night Drift Phonk", "English", 171_000L, 0xFF9C27B0, tempoBpm = 128, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2021, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_08", "PASSO BEM SOLTO", "ATLXS", "Brazilian Funk Phonk", "English", 118_000L, 0xFFFF1744, coverUrl = "https://img.youtube.com/vi/8yqGXFVkcnk/hqdefault.jpg", tempoBpm = 132, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isFullLengthStream = true, isPhonk = true, youtubeVideoId = "8yqGXFVkcnk"),
        Track("ph_09", "MANGO FUNK", "DJ FKU", "Brazilian Phonk Viral", "English", 124_000L, 0xFFFF4081, tempoBpm = 135, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_10", "MONTAGEM CORAL", "DJ Holanda, MC GW", "Brazilian Phonk 2025", "English", 148_000L, 0xFFD500F9, tempoBpm = 130, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_11", "FUNK UNIVERSO", "Irokz", "Gym Phonk 2025", "English", 136_000L, 0xFF7C4DFF, tempoBpm = 134, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isPhonk = true),
        Track("ph_12", "MONTAGEM TOMADA", "MXZI", "Brazilian Phonk 2025", "English", 118_000L, 0xFFFF1744, tempoBpm = 134, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING, isPhonk = true),

        // --- WORLD MUSIC: EVERY COUNTRY & REGION (2024–2026 HITS & GLOBAL ICONS) ---
        // South Korea (K-Pop)
        Track("kr_01", "APT.", "ROSÉ, Bruno Mars", "rosie", "Korean", 169_000L, 0xFFE040FB, tempoBpm = 149, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("kr_02", "Seven", "Jung Kook, Latto", "GOLDEN", "Korean", 184_000L, 0xFFE040FB, tempoBpm = 125, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("kr_03", "Dynamite", "BTS", "BE", "Korean", 199_000L, 0xFFBA68C8, tempoBpm = 114, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("kr_04", "How You Like That", "BLACKPINK", "THE ALBUM", "Korean", 181_000L, 0xFFFF4081, tempoBpm = 130, scaleType = "MASS", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("kr_05", "Super Shy", "NewJeans", "Get Up", "Korean", 154_000L, 0xFFCE93D8, tempoBpm = 150, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("kr_06", "Chk Chk Boom", "Stray Kids", "ATE", "Korean", 148_000L, 0xFFAB47BC, tempoBpm = 102, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Japan (J-Pop & Anime)
        Track("jp_01", "Idol", "YOASOBI", "THE BOOK 3", "Japanese", 213_000L, 0xFFFF4081, tempoBpm = 166, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("jp_02", "Shinunoga E-Wa", "Fujii Kaze", "HELP EVER HURT NEVER", "Japanese", 185_000L, 0xFFF06292, tempoBpm = 158, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("jp_03", "Bling-Bang-Bang-Born", "Creepy Nuts", "Mashle OST", "Japanese", 168_000L, 0xFFFF80AB, tempoBpm = 157, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("jp_04", "KICK BACK", "Kenshi Yonezu", "LOST CORNER", "Japanese", 193_000L, 0xFFE91E63, tempoBpm = 102, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("jp_05", "Yoru ni Kakeru", "YOASOBI", "THE BOOK", "Japanese", 261_000L, 0xFFFF4081, tempoBpm = 130, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),

        // China & Taiwan (Mandopop / C-Pop)
        Track("cn_01", "Mojito", "Jay Chou", "Greatest Works of Art", "Chinese", 185_000L, 0xFFFF5252, tempoBpm = 110, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("cn_02", "Light Years Away", "G.E.M.", "Heartbeat", "Chinese", 235_000L, 0xFFFF8A80, tempoBpm = 88, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("cn_03", "Qing Hua Ci", "Jay Chou", "On the Run", "Chinese", 239_000L, 0xFFEF5350, tempoBpm = 78, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2007, era = MusicEra.EVERGREEN),
        Track("cn_04", "Ke Meng", "Zhou Shen", "Mandopop 2025", "Chinese", 218_000L, 0xFFE53935, tempoBpm = 82, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Spain, Mexico, Colombia & Latin America (Spanish)
        Track("es_01", "DtMF", "Bad Bunny", "DeBÍ TiRAR MáS FOToS", "Spanish", 237_000L, 0xFFFF9100, tempoBpm = 136, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("es_02", "Si Antes Te Hubiera Conocido", "KAROL G", "Latin Summer 2025", "Spanish", 195_000L, 0xFFFFAB40, tempoBpm = 128, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("es_03", "Gata Only", "FloyyMenor, Cris Mj", "El Comienzo", "Spanish", 222_000L, 0xFFFF6D00, tempoBpm = 100, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("es_04", "Ella Baila Sola", "Eslabon Armado, Peso Pluma", "DESVELADO", "Spanish", 165_000L, 0xFFFF9E80, tempoBpm = 148, scaleType = "FOLK", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("es_05", "Luna", "Feid, ATL Jacob", "FERXXOCALIPSIS", "Spanish", 196_000L, 0xFFFF8F00, tempoBpm = 100, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("es_06", "Despacito", "Luis Fonsi, Daddy Yankee", "Vida", "Spanish", 229_000L, 0xFFFFB74D, tempoBpm = 89, scaleType = "POP", isRegionalHit = false, releaseYear = 2017, era = MusicEra.EVERGREEN),

        // Brazil & Portugal (Portuguese)
        Track("pt_01", "Envolver", "Anitta", "Versions of Me", "Portuguese", 193_000L, 0xFF00E676, tempoBpm = 92, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("pt_02", "Hear Me Now", "Alok, Bruno Martini, Zeeba", "Brazilian Electronic", "Portuguese", 194_000L, 0xFF00C853, tempoBpm = 122, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("pt_03", "Balada", "Gusttavo Lima", "Sertanejo Hits", "Portuguese", 201_000L, 0xFF69F0AE, tempoBpm = 128, scaleType = "POP", isRegionalHit = false, releaseYear = 2011, era = MusicEra.EVERGREEN),
        Track("pt_04", "São Paulo", "The Weeknd, Anitta", "Hurry Up Tomorrow", "Portuguese", 301_000L, 0xFF00E676, tempoBpm = 126, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // France & Belgium (French)
        Track("fr_01", "Dernière Danse", "Indila", "Mini World", "French", 213_000L, 0xFF448AFF, tempoBpm = 115, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2014, era = MusicEra.EVERGREEN),
        Track("fr_02", "Alors On Danse", "Stromae", "Cheese", "French", 206_000L, 0xFF2979FF, tempoBpm = 120, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2010, era = MusicEra.EVERGREEN),
        Track("fr_03", "Djadja", "Aya Nakamura", "NAKAMURA", "French", 171_000L, 0xFF82B1FF, tempoBpm = 98, scaleType = "POP", isRegionalHit = false, releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("fr_04", "Ma Meilleure Ennemie", "Stromae, Pomme", "Arcane Season 2", "French", 148_000L, 0xFF448AFF, tempoBpm = 104, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Germany & Austria (German)
        Track("de_01", "Roller", "Apache 207", "Platte", "German", 157_000L, 0xFFFFD740, tempoBpm = 120, scaleType = "POP", isRegionalHit = false, releaseYear = 2019, era = MusicEra.EVERGREEN),
        Track("de_02", "Sugar", "Robin Schulz, Francesco Yates", "Sugar", "German", 219_000L, 0xFFFFC400, tempoBpm = 123, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("de_03", "Du Hast", "Rammstein", "Sehnsucht", "German", 234_000L, 0xFFFFAB00, tempoBpm = 125, scaleType = "MASS", isRegionalHit = false, releaseYear = 1997, era = MusicEra.CLASSIC),
        Track("de_04", "Komet", "Udo Lindenberg, Apache 207", "Deutschpop Hits", "German", 167_000L, 0xFFFFD740, tempoBpm = 122, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),

        // Italy (Italian)
        Track("it_01", "ZITTI E BUONI", "Måneskin", "Teatro d'ira", "Italian", 194_000L, 0xFF69F0AE, tempoBpm = 103, scaleType = "MASS", isRegionalHit = false, releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("it_02", "Soldi", "Mahmood", "Gioventù Bruciata", "Italian", 195_000L, 0xFF00E676, tempoBpm = 95, scaleType = "POP", isRegionalHit = false, releaseYear = 2019, era = MusicEra.EVERGREEN),
        Track("it_03", "TUTA GOLD", "Mahmood", "NEI LETTI DEGLI ALTRI", "Italian", 177_000L, 0xFF69F0AE, tempoBpm = 110, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("it_04", "La Solitudine", "Laura Pausini", "Laura Pausini", "Italian", 240_000L, 0xFF00C853, tempoBpm = 72, scaleType = "MELODY", isRegionalHit = false, releaseYear = 1993, era = MusicEra.CLASSIC),

        // Russia & Eastern Europe (Russian)
        Track("ru_01", "Minor", "Miyagi & Andy Panda", "YAMAKASI", "Russian", 175_000L, 0xFF40C4FF, tempoBpm = 95, scaleType = "POP", isRegionalHit = false, releaseYear = 2020, era = MusicEra.NEW_RELEASE),
        Track("ru_02", "Childhood", "Rauf & Faik", "Я люблю тебя", "Russian", 181_000L, 0xFF00B0FF, tempoBpm = 92, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2018, era = MusicEra.EVERGREEN),
        Track("ru_03", "Kukushka", "Polina Gagarina", "Eastern European Hits", "Russian", 232_000L, 0xFF80D8FF, tempoBpm = 80, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),

        // Nordics: Sweden, Norway, Denmark & Finland
        Track("no_01", "Faded", "Alan Walker", "Different World", "Nordic", 212_000L, 0xFF18FFFF, tempoBpm = 90, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("no_02", "Wake Me Up", "Avicii", "True", "Nordic", 247_000L, 0xFF00E5FF, tempoBpm = 124, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2013, era = MusicEra.EVERGREEN),
        Track("no_03", "Lush Life", "Zara Larsson", "So Good", "Nordic", 201_000L, 0xFF84FFFF, tempoBpm = 98, scaleType = "POP", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("no_04", "Dancing Queen", "ABBA", "Arrival", "Nordic", 230_000L, 0xFF00B8D4, tempoBpm = 101, scaleType = "POP", isRegionalHit = false, releaseYear = 1976, era = MusicEra.CLASSIC),

        // Middle East & North Africa (Arabic)
        Track("ar_01", "Tamally Maak", "Amr Diab", "Tamally Maak", "Arabic", 268_000L, 0xFFFFAB40, tempoBpm = 98, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2000, era = MusicEra.EVERGREEN),
        Track("ar_02", "Lm3allem", "Saad Lamjarred", "Morocco Pop Hits", "Arabic", 247_000L, 0xFFFF9100, tempoBpm = 104, scaleType = "POP", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("ar_03", "Ah W Noss", "Nancy Ajram", "Ah W Noss", "Arabic", 274_000L, 0xFFFFB74D, tempoBpm = 112, scaleType = "POP", isRegionalHit = false, releaseYear = 2004, era = MusicEra.EVERGREEN),
        Track("ar_04", "Ganeni", "Elyanna", "WOLEDTO", "Arabic", 175_000L, 0xFFFFAB40, tempoBpm = 115, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Turkey (Turkish)
        Track("tr_01", "Şımarık", "Tarkan", "Ölürüm Sana", "Turkish", 235_000L, 0xFFFF1744, tempoBpm = 114, scaleType = "POP", isRegionalHit = false, releaseYear = 1997, era = MusicEra.CLASSIC),
        Track("tr_02", "Antidepresan", "Mert Demir, Mabel Matiz", "Turkish Chartbusters", "Turkish", 204_000L, 0xFFFF5252, tempoBpm = 102, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("tr_03", "Gülümse", "Sezen Aksu", "Gülümse", "Turkish", 302_000L, 0xFFFF8A80, tempoBpm = 82, scaleType = "MELODY", isRegionalHit = false, releaseYear = 1991, era = MusicEra.CLASSIC),

        // Iran (Persian)
        Track("fa_01", "Behet Ghol Midam", "Mohsen Yeganeh", "Negah", "Persian", 229_000L, 0xFF26A69A, tempoBpm = 96, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2016, era = MusicEra.EVERGREEN),
        Track("fa_02", "Taghdir", "Shadmehr Aghili", "Taghdir", "Persian", 285_000L, 0xFF4DB6AC, tempoBpm = 88, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2009, era = MusicEra.EVERGREEN),

        // Africa: Nigeria, South Africa, Ghana & Kenya (Afrobeats & Amapiano)
        Track("af_01", "Calm Down", "Rema", "Rave & Roses", "Afrobeats", 219_000L, 0xFF76FF03, tempoBpm = 107, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("af_02", "Water", "Tyla", "TYLA", "Afrobeats", 200_000L, 0xFFB2FF59, tempoBpm = 117, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("af_03", "Last Last", "Burna Boy", "Love, Damini", "Afrobeats", 172_000L, 0xFF64DD17, tempoBpm = 88, scaleType = "POP", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("af_04", "Essence", "Wizkid, Tems", "Made in Lagos", "Afrobeats", 248_000L, 0xFF76FF03, tempoBpm = 104, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("af_05", "Unavailable", "Davido, Musa Keys", "Timeless", "Afrobeats", 169_000L, 0xFFAEEA00, tempoBpm = 115, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("af_06", "Active", "Asake, Travis Scott", "Lungu Boy", "Afrobeats", 172_000L, 0xFF76FF03, tempoBpm = 116, scaleType = "MASS", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Caribbean: Jamaica, Trinidad & Barbados
        Track("cb_01", "Three Little Birds", "Bob Marley & The Wailers", "Exodus", "Caribbean", 180_000L, 0xFFFFEE58, tempoBpm = 74, scaleType = "FOLK", isRegionalHit = false, releaseYear = 1977, era = MusicEra.CLASSIC),
        Track("cb_02", "Temperature", "Sean Paul", "The Trinity", "Caribbean", 218_000L, 0xFFFFD600, tempoBpm = 125, scaleType = "POP", isRegionalHit = false, releaseYear = 2006, era = MusicEra.EVERGREEN),
        Track("cb_03", "Hit & Run", "Shenseea, Masicka", "Never Gets Late Here", "Caribbean", 188_000L, 0xFFFFF176, tempoBpm = 102, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Southeast Asia: Philippines, Indonesia, Vietnam & Thailand
        Track("sea_01", "GENTO", "SB19", "PAGTATAG!", "Southeast Asian", 232_000L, 0xFFAB47BC, tempoBpm = 120, scaleType = "MASS", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("sea_02", "Hati-Hati di Jalan", "Tulus", "Manusia", "Southeast Asian", 242_000L, 0xFFCE93D8, tempoBpm = 82, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2022, era = MusicEra.NEW_RELEASE),
        Track("sea_03", "Hãy Trao Cho Anh", "Sơn Tùng M-TP, Snoop Dogg", "V-Pop Hits", "Southeast Asian", 246_000L, 0xFFBA68C8, tempoBpm = 102, scaleType = "POP", isRegionalHit = false, releaseYear = 2019, era = MusicEra.EVERGREEN),
        Track("sea_04", "Fade", "Jeff Satur", "Space Shuttle No.8", "Southeast Asian", 224_000L, 0xFFAB47BC, tempoBpm = 90, scaleType = "MELODY", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),

        // Australia & New Zealand
        Track("au_nz_01", "The Less I Know The Better", "Tame Impala", "Currents", "Australian", 216_000L, 0xFF00B0FF, tempoBpm = 117, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2015, era = MusicEra.EVERGREEN),
        Track("au_nz_02", "STAY", "The Kid LAROI, Justin Bieber", "F*CK LOVE 3", "Australian", 141_000L, 0xFF40C4FF, tempoBpm = 170, scaleType = "POP", isRegionalHit = false, releaseYear = 2021, era = MusicEra.NEW_RELEASE),
        Track("au_nz_03", "Rush", "Troye Sivan", "Something To Give Each Other", "Australian", 156_000L, 0xFF0091EA, tempoBpm = 126, scaleType = "POP", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("au_nz_04", "Somebody That I Used To Know", "Gotye, Kimbra", "Making Mirrors", "Australian", 244_000L, 0xFF80D8FF, tempoBpm = 129, scaleType = "POP", isRegionalHit = false, releaseYear = 2011, era = MusicEra.EVERGREEN),

        // USA & Canada (American)
        Track("us_01", "Timeless", "The Weeknd, Playboi Carti", "Hurry Up Tomorrow", "American", 256_000L, 0xFF536DFE, tempoBpm = 120, scaleType = "SYNTH", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("us_02", "Luther", "Kendrick Lamar, SZA", "GNX", "American", 177_000L, 0xFF3D5AFE, tempoBpm = 138, scaleType = "POP", isRegionalHit = false, releaseYear = 2025, era = MusicEra.TRENDING),
        Track("us_03", "Last Night", "Morgan Wallen", "One Thing At A Time", "American", 163_000L, 0xFF8C9EFF, tempoBpm = 102, scaleType = "FOLK", isRegionalHit = false, releaseYear = 2024, era = MusicEra.TRENDING),
        Track("us_04", "Kill Bill", "SZA", "SOS", "American", 153_000L, 0xFF536DFE, tempoBpm = 89, scaleType = "POP", isRegionalHit = false, releaseYear = 2023, era = MusicEra.TRENDING)
    ) + WorldCountriesCatalog.COUNTRY_TRACKS + IndianCreatorsCatalog.CREATOR_TRACKS + SpotifyMusicAppPlaylistsCatalog.CHART_TRACKS

    val EDITORIAL_PLAYLISTS: List<EditorialPlaylist> = listOf(
        EditorialPlaylist(
            id = "pl_every_music_2025_2026",
            title = "Every Music 2025–2026",
            subtitle = "Complete 2025 & 2026 master mix: Boom Shaka, FA FA FA (Funk Sir), Kantara Ch. 1, Coolie, Empuraan, Choosin' Texas, I Just Might & Phonk",
            language = "2025–2026",
            accentHex = 0xFF1DB954,
            secondaryHex = 0xFFFF6D00,
            trackIds = (
                listOf(
                    "hi_19", "ta_23", "hi_12", "hi_11", "hi_10",
                    "kn_10", "ml_10", "ta_12", "ta_24", "ta_27",
                    "te_09", "te_10", "mr_06", "ph_08",
                    "en_15", "en_13", "en_14", "en_16", "en_17"
                ) +
                    ALL_TRACKS
                        .filter { it.releaseYear in 2025..2026 }
                        .sortedWith(
                            compareByDescending<Track> { it.isFullLengthStream || !it.youtubeVideoId.isNullOrBlank() }
                                .thenByDescending { it.releaseYear }
                        )
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_new_regional_2025_2026",
            title = "New Indian Regional 2025–2026",
            subtitle = "Every fresh 2025 & 2026 hit across all 15 Indian languages: Boom Shaka, FA FA FA (Funk Sir), Eetha, Kantara Ch. 1, Coolie & Empuraan",
            language = "2025–2026",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFFE91E63,
            trackIds = (
                listOf(
                    "hi_19", "ta_23", "hi_12", "hi_11", "hi_10",
                    "kn_10", "ml_10", "ta_12", "ta_24", "ta_27",
                    "te_09", "te_10", "mr_06"
                ) +
                    ALL_TRACKS
                        .filter { it.isRegionalHit && !it.isPhonk && !it.isDevotional && it.releaseYear in 2025..2026 }
                        .sortedWith(
                            compareByDescending<Track> { it.isFullLengthStream || !it.youtubeVideoId.isNullOrBlank() }
                                .thenByDescending { it.releaseYear }
                        )
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_trending_now",
            title = "Trending 2025–2026: India & Global",
            subtitle = "Biggest 2025–2026 viral chartbusters across India, Global Pop, Desi Hip-Hop & Punjabi (feat. Boom Shaka, 295 & FA FA FA)",
            language = "2025–2026",
            accentHex = 0xFF00BFA5,
            secondaryHex = 0xFF1DB954,
            trackIds = (
                listOf(
                    "hi_19", "pa_13", "ta_23", "hi_12", "hi_11",
                    "en_15", "en_13", "en_14", "en_16", "en_17",
                    "kn_10", "ml_10", "ta_12", "te_09", "mr_06", "ph_08"
                ) +
                    ALL_TRACKS
                        .filter { !it.isDevotional && it.releaseYear in 2025..2026 }
                        .sortedWith(
                            compareByDescending<Track> { it.isFullLengthStream || !it.youtubeVideoId.isNullOrBlank() }
                                .thenByDescending { it.releaseYear }
                        )
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_phonk_drift",
            title = "Phonk & Drift Bass 2025–2026",
            subtitle = "2025–2026 Drift Phonk, FA FA FA (Funk Sir), DESI PHONK DRIFT, PASSO BEM SOLTO, MANGO FUNK & Gym Phonk drops",
            language = "Phonk",
            accentHex = 0xFFAA00FF,
            secondaryHex = 0xFF310066,
            trackIds = (
                listOf("ta_23", "ph_08") +
                    ALL_TRACKS
                        .filter { it.isPhonk }
                        .sortedWith(
                            compareByDescending<Track> { it.isFullLengthStream || !it.youtubeVideoId.isNullOrBlank() }
                                .thenByDescending { it.releaseYear }
                        )
                        .map { it.id }
                ).distinct()
        ),
        EditorialPlaylist(
            id = "pl_brazilian_phonk",
            title = "Brazilian & Gym Phonk 2025–2026",
            subtitle = "Heavy 2025–2026 Montagem, PASSO BEM SOLTO, MANGO FUNK, FUNK UNIVERSO & non-stop workout bass",
            language = "Phonk",
            accentHex = 0xFFFF1744,
            secondaryHex = 0xFF4A001F,
            trackIds = listOf("ph_08", "ph_12", "ph_09", "ph_11", "ph_10", "ph_04", "ph_01", "ph_02", "ph_06")
        ),
        EditorialPlaylist(
            id = "pl_hanuman_ansh",
            title = "Hanuman Ansh (2026 OST)",
            subtitle = "Official Devotional Soundtrack • Parvati, Maine Tere Hi Bharose, Aavagaman, Bajrang Baanka, Jai Hanuman & Hey Kharari",
            language = "2025–2026",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF7A2800,
            trackIds = listOf("ha_01", "ha_02", "ha_03", "ha_04", "ha_05", "ha_06", "ha_07", "ha_08", "ha_09", "ha_10", "ha_11"),
            coverRes = R.drawable.img_devotional_cover_1797078917191
        ),
        EditorialPlaylist(
            id = "pl_devotional_mega",
            title = "Devotional & Bhakti: All India",
            subtitle = "Bhajans, Mantras, Stotrams, Aartis, Abhangs, Shabad, Sufi & Gospel across languages (feat. Hanuman Ansh, Ganaraya & Parvati)",
            language = "Devotional",
            accentHex = 0xFFFFB300,
            secondaryHex = 0xFF6B3A00,
            trackIds = ALL_TRACKS
                .filter { it.isDevotional }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_devotional_cover_1797078917191
        ),
        EditorialPlaylist(
            id = "pl_morning_mantras",
            title = "Morning Mantras & Peaceful Chants",
            subtitle = "Gayatri Mantra, Suprabhatam, Hanuman Chalisa, Om Namah Shivaya, Ganaraya & Harivarasanam",
            language = "Devotional",
            accentHex = 0xFFFF8F00,
            secondaryHex = 0xFF4E2600,
            trackIds = listOf("hi_13", "dev_sa_01", "dev_sa_05", "dev_hi_01", "dev_sa_02", "dev_ml_01", "dev_sa_03", "dev_sa_04", "dev_hi_03", "dev_hi_02"),
            coverRes = R.drawable.img_devotional_cover_1797078917191
        ),
        EditorialPlaylist(
            id = "pl_south_devotional",
            title = "South Indian Bhakti & Keerthanas",
            subtitle = "Kannada Dasara Padagalu, Parvathi Parashivana, Tamil Kavasam, Malayalam Harivarasanam & Telugu Annamayya",
            language = "Devotional",
            accentHex = 0xFFFFA000,
            secondaryHex = 0xFF5D2906,
            trackIds = listOf("dev_kn_01", "dev_kn_05", "dev_kn_02", "dev_kn_03", "dev_kn_04", "dev_ml_01", "dev_ml_02", "dev_ta_01", "dev_ta_02", "dev_ta_03", "dev_te_01", "dev_te_02"),
            coverRes = R.drawable.img_devotional_cover_1797078917191
        ),
        EditorialPlaylist(
            id = "pl_sai_abhyankkar",
            title = "This Is Sai Abhyankkar",
            subtitle = "FA FA FA (Funk Sir), Veezha Veera, God Mode, Katchi Sera, Aasa Kooda, Sithira Puthiri & Oorum Blood",
            language = "Creator",
            accentHex = 0xFFFF1744,
            secondaryHex = 0xFF6A0F30,
            trackIds = listOf("ta_23", "ta_24", "ta_27", "ta_06", "ta_07", "ta_30", "ta_31", "ta_32", "ta_33", "ta_25", "ta_26", "ta_28", "ta_29"),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_indian_regional_mega",
            title = "Indian Regional Hits: Old to 2026",
            subtitle = "Every Indian regional favorite including Boom Shaka, 295, FA FA FA (Funk Sir), Eetha, Apsara Aali, Parvati & Kantara Ch. 1",
            language = "Indian Regional",
            accentHex = 0xFFFF8F00,
            secondaryHex = 0xFF1DB954,
            trackIds = listOf("hi_19", "pa_13", "ta_23", "hi_12", "kn_10", "ml_10", "ta_12", "te_09", "te_10", "hi_11", "hi_10", "mr_07", "mr_06", "mr_04", "dev_hi_06", "kn_06", "ml_01", "ta_08", "ta_06", "ta_07", "te_04", "hi_05", "pa_02", "pa_05", "gu_01", "kn_14", "ta_19", "te_12", "te_11", "hi_14", "hi_18", "pa_09", "mr_10", "bn_05", "gu_06", "bh_03", "or_03", "as_03", "rj_04", "hr_04", "ur_06", "pa_08", "kn_old_01", "ml_old_01", "ta_old_02", "hi_old_01"),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_golden_oldies",
            title = "Golden Oldies (60s–90s Classics)",
            subtitle = "Dr. Rajkumar, Yesudas, SPB, Ilaiyaraaja, Lata Mangeshkar, A.R. Rahman & global legends",
            language = "Classics",
            accentHex = 0xFFFFB300,
            secondaryHex = 0xFF6D4C41,
            trackIds = ALL_TRACKS.filter { it.era == MusicEra.CLASSIC }.map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_evergreen_2000s",
            title = "2000s & 2010s Evergreen Favorites",
            subtitle = "Beloved regional & English nostalgia that never gets old",
            language = "Evergreen",
            accentHex = 0xFF7C4DFF,
            secondaryHex = 0xFF283593,
            trackIds = ALL_TRACKS.filter { it.era == MusicEra.EVERGREEN }.map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_english_global",
            title = "English Hits: 2025–2026 & Classics",
            subtitle = "Choosin' Texas, I Just Might, Man I Need, Golden, Ordinary, Abracadabra & timeless global icons",
            language = "English",
            accentHex = 0xFF1DB954,
            secondaryHex = 0xFF00B8D4,
            trackIds = ALL_TRACKS
                .filter { it.language == "English" && !it.isPhonk && !it.isDevotional }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_kannada_hits",
            title = "Kannada Hits 2025–2026 & Classics",
            subtitle = "Toxic, Kantara: Chapter 1, Ekka, Cotton Candy, Dwapara, Max to Dr. Rajkumar & Ilaiyaraaja",
            language = "Kannada",
            accentHex = 0xFFFFC107,
            secondaryHex = 0xFF7A4F00,
            trackIds = ALL_TRACKS
                .filter { it.language == "Kannada" && !it.isDevotional }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_malayalam_hits",
            title = "Malayalam Hits 2025–2026 & Classics",
            subtitle = "L2: Empuraan, Thudarum, Marco, Kantara Ch. 1, Aavesham & Yesudas classics",
            language = "Malayalam",
            accentHex = 0xFF00BFA5,
            secondaryHex = 0xFF004D40,
            trackIds = ALL_TRACKS
                .filter { it.language == "Malayalam" && !it.isDevotional }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_tamil_hits",
            title = "Tamil Hits 2025–2026 & Classics",
            subtitle = "FA FA FA (Funk Sir), Coolie, Thug Life, Good Bad Ugly, Vidaamuyarchi, Dragon & Ilaiyaraaja",
            language = "Tamil",
            accentHex = 0xFFE91E63,
            secondaryHex = 0xFF6A0F30,
            trackIds = (
                listOf("ta_23") +
                    ALL_TRACKS
                        .filter { it.language == "Tamil" && !it.isDevotional }
                        .sortedByDescending { it.releaseYear }
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_telugu_hits",
            title = "Telugu Hits 2025–2026 & Classics",
            subtitle = "Akhanda 2, Kuberaa, Daaku Maharaaj, Thandel, Junior, Sankranthiki Vasthunam & Pushpa 2",
            language = "Telugu",
            accentHex = 0xFF2979FF,
            secondaryHex = 0xFF0C2E6B,
            trackIds = ALL_TRACKS
                .filter { it.language == "Telugu" && !it.isDevotional }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_hindi_hits",
            title = "Hindi Hits 2025–2026 & Classics",
            subtitle = "Boom Shaka, Eetha, Bairan, Saiyaara, Chhaava, Dhurandhar, Sky Force, Raid 2 & Golden Era",
            language = "Hindi",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF6B2A00,
            trackIds = (
                listOf("hi_19", "hi_12") +
                    ALL_TRACKS
                        .filter { it.language == "Hindi" && !it.isDevotional && !it.isPhonk }
                        .sortedByDescending { it.releaseYear }
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_punjabi_hits",
            title = "Punjabi Hits 2025–2026 & Classics",
            subtitle = "Sidhu Moose Wala (295, 0008, Barota), Karan Aujla (Ashke, Low Fade), Diljit Dosanjh & AP Dhillon",
            language = "Punjabi",
            accentHex = 0xFF7C4DFF,
            secondaryHex = 0xFF311B92,
            trackIds = (
                listOf("pa_13", "pa_12", "pa_09") +
                    ALL_TRACKS
                        .filter { it.language == "Punjabi" && !it.isDevotional }
                        .sortedByDescending { it.releaseYear }
                        .map { it.id }
                ).distinct()
        ),
        EditorialPlaylist(
            id = "pl_marathi_bengali",
            title = "Marathi & Bengali 2025–2026 Hits",
            subtitle = "Raja Shivaji, Marathi Thekaa, Shaky, Apsara Aali, Bohurupi & Khadaan to timeless gems",
            language = "Marathi",
            accentHex = 0xFFFF5252,
            secondaryHex = 0xFF00ACC1,
            trackIds = (
                listOf("mr_10", "mr_07", "bn_05") +
                    ALL_TRACKS
                        .filter { (it.language == "Marathi" || it.language == "Bengali") && !it.isDevotional }
                        .sortedByDescending { it.releaseYear }
                        .map { it.id }
                ).distinct()
        ),
        EditorialPlaylist(
            id = "pl_gujarati_folk_sufi",
            title = "Folk, Garba, Sufi & Regional 2025–26",
            subtitle = "Gujarati, Haryanvi, Bhojpuri, Odia, Assamese, Rajasthani & Urdu 2025–2026 hits & classics",
            language = "Gujarati",
            accentHex = 0xFFFFAB00,
            secondaryHex = 0xFF26C6DA,
            trackIds = ALL_TRACKS
                .filter {
                    it.language in setOf("Gujarati", "Rajasthani", "Urdu", "Odia", "Assamese", "Bhojpuri", "Haryanvi") &&
                        !it.isDevotional
                }
                .sortedByDescending { it.releaseYear }
                .map { it.id }
        ),
        // --- WORLD MUSIC EDITORIAL PLAYLISTS (STARTING WITH INDIA & EVERY COUNTRY) ---
        EditorialPlaylist(
            id = "pl_world_every_country",
            title = "🇮🇳 India & Every Country: World Hits",
            subtitle = "Starting with India, then USA, UK, Korea, Japan, China, Brazil, Mexico, Spain, France, Germany, Italy, Nigeria, Jamaica, Egypt, Turkey & 40+ nations",
            language = "World",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF138808,
            trackIds = listOf(
                // Starting off with India!
                "hi_19", "ta_23", "hi_12", "kn_10", "ml_10", "pa_13",
                // Followed by every major country worldwide
                "us_01", "gb_01", "kr_01", "jp_01", "cn_04", "pt_04", "mx_01",
                "es_sp_01", "co_01", "ar_ag_01", "fr_04", "de_04", "it_03",
                "af_01", "af_02", "za_01", "cb_01", "eg_01", "lb_01", "ma_01",
                "tr_02", "fa_01", "pk_01", "ru_01", "no_02", "no_01", "ca_01",
                "au_nz_01", "nz_01", "ph_opm_01", "id_01", "vn_01", "th_01",
                "gr_01", "ie_01", "nl_01", "pt_eu_02", "ke_01", "gh_01", "ua_01", "pl_01"
            ),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_east_asia_hits",
            title = "East Asia: K-Pop, J-Pop & C-Pop",
            subtitle = "South Korea, Japan, China & Taiwan — ROSÉ, BTS, BLACKPINK, YOASOBI, Fujii Kaze & Jay Chou",
            language = "World",
            accentHex = 0xFFE040FB,
            secondaryHex = 0xFFFF4081,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("Korean", "Japanese", "Chinese") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_latin_brazil_hits",
            title = "Latin America, Spain & Brazil",
            subtitle = "Mexico, Colombia, Puerto Rico, Spain & Brazil — Bad Bunny, KAROL G, Peso Pluma, Anitta & Alok",
            language = "World",
            accentHex = 0xFFFF9100,
            secondaryHex = 0xFF00E676,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("Spanish", "Portuguese") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_europe_hits",
            title = "Europe: France, Germany, Italy & Nordics",
            subtitle = "France, Germany, Italy, Russia, Sweden & Norway — Stromae, Indila, Måneskin, Alan Walker & Avicii",
            language = "World",
            accentHex = 0xFF448AFF,
            secondaryHex = 0xFF18FFFF,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("French", "German", "Italian", "Russian", "Nordic") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_middle_east_hits",
            title = "Middle East: Arabic, Turkish & Persian",
            subtitle = "Egypt, Lebanon, Morocco, UAE, Turkey & Iran — Amr Diab, Saad Lamjarred, Tarkan & Mohsen Yeganeh",
            language = "World",
            accentHex = 0xFFFFAB40,
            secondaryHex = 0xFFFF1744,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("Arabic", "Turkish", "Persian") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_africa_caribbean_hits",
            title = "Africa & Caribbean: Afrobeats & Reggae",
            subtitle = "Nigeria, South Africa, Ghana, Jamaica & Islands — Rema, Tyla, Burna Boy, Wizkid & Bob Marley",
            language = "World",
            accentHex = 0xFF76FF03,
            secondaryHex = 0xFFFFEE58,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("Afrobeats", "Caribbean") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_se_asia_oceania_hits",
            title = "SE Asia, Australia, NZ & Americas",
            subtitle = "Philippines, Indonesia, Vietnam, Thailand, Australia & USA — SB19, Tulus, Tame Impala, The Weeknd & SZA",
            language = "World",
            accentHex = 0xFF00B0FF,
            secondaryHex = 0xFF536DFE,
            trackIds = ALL_TRACKS
                .filter { it.language in setOf("Southeast Asian", "Australian", "American") }
                .sortedByDescending { it.releaseYear }
                .map { it.id },
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        // --- CURATED MOOD, VIBE & ACTIVITY PLAYLISTS ---
        EditorialPlaylist(
            id = "pl_mood_late_night",
            title = "Late Night Chill & Lo-Fi",
            subtitle = "Smooth midnight melodies, lo-fi vibes, indie pop & soulful regional tracks to unwind",
            language = "Moods",
            accentHex = 0xFF3949AB,
            secondaryHex = 0xFF1A237E,
            trackIds = (
                listOf("hi_12", "en_15", "kr_01", "jp_01", "kn_06", "ml_01", "ta_06", "te_04", "hi_05", "en_13") +
                    ALL_TRACKS
                        .filter { !it.isPhonk && !it.isDevotional && it.era != MusicEra.CLASSIC }
                        .filterIndexed { index, _ -> index % 4 == 0 }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_mood_gym_workout",
            title = "Gym & Beast Mode Workout",
            subtitle = "High-energy Punjabi bangers, Phonk drift drops, South mass beats & non-stop hype anthems",
            language = "Moods",
            accentHex = 0xFFFF1744,
            secondaryHex = 0xFF4A001F,
            trackIds = (
                listOf("hi_19", "pa_13", "ta_23", "ph_08", "ph_12", "ph_09", "pa_12", "pa_09", "kn_10", "te_09", "ta_12", "mr_10") +
                    ALL_TRACKS
                        .filter { it.isPhonk || it.language == "Punjabi" || it.releaseYear in 2025..2026 }
                        .filter { !it.isDevotional }
                        .take(26)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_mood_long_drive",
            title = "Highway Long Drive",
            subtitle = "Cruising anthems across Hindi, Kannada, Tamil, Telugu, Malayalam, Punjabi & global pop",
            language = "Moods",
            accentHex = 0xFF00ACC1,
            secondaryHex = 0xFF004D40,
            trackIds = (
                listOf("hi_19", "kn_10", "ml_10", "ta_23", "te_10", "pa_02", "en_14", "en_16", "hi_11", "us_01", "gb_01") +
                    ALL_TRACKS
                        .filter { !it.isPhonk && !it.isDevotional }
                        .filterIndexed { index, _ -> index % 3 == 1 }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_mood_romantic_vibes",
            title = "Romantic & Soulful Melodies",
            subtitle = "Heartfelt Indian & global love songs from timeless classics to 2025–2026 favorites",
            language = "Moods",
            accentHex = 0xFFE91E63,
            secondaryHex = 0xFF6A0F30,
            trackIds = (
                listOf("hi_12", "ta_06", "ta_07", "kn_06", "ml_01", "te_04", "hi_05", "hi_14", "mr_07", "bn_05") +
                    ALL_TRACKS
                        .filter {
                            !it.isPhonk && !it.isDevotional &&
                                it.language in setOf("Hindi", "Tamil", "Kannada", "Telugu", "Malayalam", "English")
                        }
                        .filterIndexed { index, _ -> index % 3 == 2 }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_mood_party_bangers",
            title = "Party & Dance Floor 2025–26",
            subtitle = "Weekend dance hits mixing Bollywood, Punjabi, Latin, Afrobeats & global club chartbusters",
            language = "Moods",
            accentHex = 0xFFD500F9,
            secondaryHex = 0xFF311B92,
            trackIds = (
                listOf("hi_19", "ta_23", "pa_13", "pa_05", "pt_04", "mx_01", "es_sp_01", "af_01", "af_02", "kr_01", "en_17", "mr_06") +
                    ALL_TRACKS
                        .filter { !it.isDevotional && it.releaseYear in 2024..2026 }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_mood_south_mass",
            title = "South Indian Mass & Kuthu",
            subtitle = "Theatre-shaking Kannada, Tamil, Telugu & Malayalam mass beats & hero intros",
            language = "Moods",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF5D1F00,
            trackIds = (
                listOf("ta_23", "ta_24", "ta_27", "kn_10", "kn_14", "ml_10", "ta_12", "ta_19", "te_09", "te_10", "te_11", "te_12") +
                    ALL_TRACKS
                        .filter {
                            !it.isDevotional &&
                                it.language in setOf("Kannada", "Tamil", "Telugu", "Malayalam")
                        }
                        .sortedByDescending { it.releaseYear }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_mood_desi_hiphop",
            title = "Desi Hip-Hop & Punjabi Rap",
            subtitle = "Sidhu Moose Wala, Karan Aujla, Diljit Dosanjh, AP Dhillon & hard-hitting Desi rap beats",
            language = "Moods",
            accentHex = 0xFFFFAB00,
            secondaryHex = 0xFF4E342E,
            trackIds = (
                listOf("pa_13", "pa_12", "pa_09", "pa_08", "pa_05", "pa_02", "hi_19", "hi_11", "hr_04") +
                    ALL_TRACKS
                        .filter { it.language in setOf("Punjabi", "Haryanvi", "Hindi") && !it.isDevotional }
                        .sortedByDescending { it.releaseYear }
                        .take(22)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        ),
        EditorialPlaylist(
            id = "pl_mood_focus_study",
            title = "Focus, Study & Calm",
            subtitle = "Peaceful chants, serene melodies & soothing world instrumentals for deep concentration",
            language = "Moods",
            accentHex = 0xFF26A69A,
            secondaryHex = 0xFF00363A,
            trackIds = (
                listOf("dev_sa_01", "dev_sa_05", "dev_ml_01", "dev_kn_01", "jp_01", "fr_04", "no_01", "kn_old_01", "ml_old_01", "hi_old_01") +
                    ALL_TRACKS
                        .filter { it.isDevotional || it.era == MusicEra.CLASSIC }
                        .take(20)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_devotional_cover_1797078917191
        ),
        EditorialPlaylist(
            id = "pl_mood_morning_boost",
            title = "Feel-Good Morning Boost",
            subtitle = "Fresh upbeat pop, sunny regional songs & feel-good energy to start your day right",
            language = "Moods",
            accentHex = 0xFF66BB6A,
            secondaryHex = 0xFF1B5E20,
            trackIds = (
                listOf("en_15", "en_14", "en_13", "hi_10", "gu_01", "gu_06", "ta_06", "kn_06", "kr_01", "us_01", "au_nz_01") +
                    ALL_TRACKS
                        .filter { !it.isPhonk && !it.isDevotional && it.releaseYear >= 2020 }
                        .filterIndexed { index, _ -> index % 5 == 0 }
                        .take(22)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_english_hits_cover_1797069498584
        ),
        EditorialPlaylist(
            id = "pl_mood_rainy_day",
            title = "Monsoon & Rainy Day Classics",
            subtitle = "Timeless evergreen favorites & nostalgic melodies crafted for cozy rainy evenings",
            language = "Moods",
            accentHex = 0xFF5C6BC0,
            secondaryHex = 0xFF1E2761,
            trackIds = (
                listOf("kn_old_01", "ml_old_01", "ta_old_02", "hi_old_01", "hi_14", "hi_18", "mr_07", "bn_05", "ur_06") +
                    ALL_TRACKS
                        .filter { it.era == MusicEra.CLASSIC || it.era == MusicEra.EVERGREEN }
                        .take(24)
                        .map { it.id }
                ).distinct(),
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        )
    )

    fun tracksByLanguage(language: String): List<Track> =
        ALL_TRACKS.filter { it.language.equals(language, ignoreCase = true) }

    fun tracksByEra(era: MusicEra): List<Track> =
        ALL_TRACKS.filter { it.era == era }

    fun findTrackById(id: String): Track? =
        ALL_TRACKS.firstOrNull { it.id == id }
}
