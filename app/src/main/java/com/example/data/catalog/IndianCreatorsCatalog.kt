package com.example.data.catalog

import com.example.R
import com.example.model.EditorialPlaylist
import com.example.model.MusicEra
import com.example.model.Track

data class IndianCreator(
    val id: String,
    val name: String,
    val role: String,
    val region: String,
    val language: String,
    val searchQuery: String,
    val matchKeywords: List<String>,
    val accentHex: Long,
    val secondaryHex: Long,
    val badge: String = "LIVE"
)

/**
 * Curated catalog of India's biggest music creators, composers, rappers & singers
 * paired with live internet sync queries (JioSaavn 320kbps + Audius 320kbps)
 * so every creator's banger playlist updates automatically from the internet.
 */
object IndianCreatorsCatalog {

    val CREATORS: List<IndianCreator> = listOf(
        IndianCreator(
            id = "anirudh",
            name = "Anirudh Ravichander",
            role = "Mass Beats & Pan-India",
            region = "Tamil • Pan-India",
            language = "Tamil",
            searchQuery = "Anirudh Ravichander latest hit songs 2025 2026 Coolie Jailer Leo",
            matchKeywords = listOf("anirudh", "ravichander"),
            accentHex = 0xFFE91E63,
            secondaryHex = 0xFF560027,
            badge = "ROCKSTAR"
        ),
        IndianCreator(
            id = "ar_rahman",
            name = "A.R. Rahman",
            role = "Oscar Maestro & Classics",
            region = "Pan-India",
            language = "Hindi",
            searchQuery = "A R Rahman hit songs Thug Life Chhaava Chaiyya Chaiyya Kun Faya Kun",
            matchKeywords = listOf("a.r. rahman", "ar rahman", "a r rahman", "rahman"),
            accentHex = 0xFFFFB300,
            secondaryHex = 0xFF4E342E,
            badge = "LEGEND"
        ),
        IndianCreator(
            id = "arijit_singh",
            name = "Arijit Singh",
            role = "King of Melodies",
            region = "Bollywood • Hindi",
            language = "Hindi",
            searchQuery = "Arijit Singh latest hit songs 2025 2026 Sajni Chaleya Satranga",
            matchKeywords = listOf("arijit singh", "arijit"),
            accentHex = 0xFF2979FF,
            secondaryHex = 0xFF0D2559,
            badge = "#1 INDIA"
        ),
        IndianCreator(
            id = "hanumankind",
            name = "Hanumankind",
            role = "Global Indian Hip-Hop",
            region = "Kerala • Global",
            language = "English",
            searchQuery = "Hanumankind Big Dawgs Run It Up Ez Ez Go To Sleep",
            matchKeywords = listOf("hanumankind", "kalmi"),
            accentHex = 0xFFFF3D00,
            secondaryHex = 0xFF4A0E00,
            badge = "VIRAL"
        ),
        IndianCreator(
            id = "karan_aujla",
            name = "Karan Aujla",
            role = "Punjabi Global Bangers",
            region = "Punjab • Global",
            language = "Punjabi",
            searchQuery = "Karan Aujla latest songs 2025 2026 Tauba Tauba Wavy Winning Speech Softly",
            matchKeywords = listOf("karan aujla", "aujla"),
            accentHex = 0xFF7C4DFF,
            secondaryHex = 0xFF260E69,
            badge = "HOT"
        ),
        IndianCreator(
            id = "sidhu_moose_wala",
            name = "Sidhu Moose Wala",
            role = "Immortal Punjabi Anthems",
            region = "Punjab",
            language = "Punjabi",
            searchQuery = "Sidhu Moose Wala hit songs 295 0008 Barota The Last Ride So High Levels",
            matchKeywords = listOf("sidhu moose wala", "moose wala", "sidhu"),
            accentHex = 0xFFD50000,
            secondaryHex = 0xFF3E0000,
            badge = "ICON"
        ),
        IndianCreator(
            id = "diljit_dosanjh",
            name = "Diljit Dosanjh",
            role = "Stadium Pop & Bhangra",
            region = "Punjab • Bollywood",
            language = "Punjabi",
            searchQuery = "Diljit Dosanjh latest hit songs 2025 2026 Lover Naina Born To Shine GOAT",
            matchKeywords = listOf("diljit dosanjh", "diljit"),
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFF5D1F00,
            badge = "STADIUM"
        ),
        IndianCreator(
            id = "honey_singh",
            name = "Yo Yo Honey Singh",
            role = "Party & Comeback Bangers",
            region = "Delhi • Bollywood",
            language = "Hindi",
            searchQuery = "Yo Yo Honey Singh latest songs 2025 2026 Millionaire Laal Pari Payal Kalaastar",
            matchKeywords = listOf("honey singh", "yo yo"),
            accentHex = 0xFFFFAB00,
            secondaryHex = 0xFF4E2A00,
            badge = "PARTY"
        ),
        IndianCreator(
            id = "sai_abhyankkar",
            name = "Sai Abhyankkar",
            role = "Viral Indie & Kollywood",
            region = "Tamil • Indie",
            language = "Tamil",
            searchQuery = "Sai Abhyankkar FA FA FA Katchi Sera Aasa Kooda Sithira Puthiri Oorum Blood",
            matchKeywords = listOf("sai abhyankkar", "abhyankkar"),
            accentHex = 0xFFFF1744,
            secondaryHex = 0xFF6A0F30,
            badge = "2026"
        ),
        IndianCreator(
            id = "badshah",
            name = "Badshah",
            role = "Club & Commercial Rap",
            region = "Bollywood • Rap",
            language = "Hindi",
            searchQuery = "Badshah hit songs 2025 Soulmate Daaku Jugnu Genda Phool Kar Gayi Chull",
            matchKeywords = listOf("badshah"),
            accentHex = 0xFFD500F9,
            secondaryHex = 0xFF38006B,
            badge = "CLUB"
        ),
        IndianCreator(
            id = "desi_hiphop",
            name = "DIVINE, KR\$NA & Seedhe Maut",
            role = "Desi Hip-Hop Heavyweights",
            region = "Mumbai • Delhi",
            language = "Hindi",
            searchQuery = "DIVINE KRSNA Seedhe Maut Raftaar Boom Shaka 359 AM Mirchi Khatta Flow",
            matchKeywords = listOf("divine", "kr\$na", "krsna", "seedhe maut", "raftaar", "mc stan", "dhanda nyoliwala"),
            accentHex = 0xFF00E5FF,
            secondaryHex = 0xFF004D61,
            badge = "DHH"
        ),
        IndianCreator(
            id = "shubh_ap_dhillon",
            name = "Shubh, AP Dhillon & Talwiinder",
            role = "New-Wave Punjabi & R&B",
            region = "Punjab • Global",
            language = "Punjabi",
            searchQuery = "Shubh AP Dhillon Talwiinder Cheques Still Rollin Brown Munde Excuses Haseen",
            matchKeywords = listOf("shubh", "ap dhillon", "talwiinder", "gurinder gill"),
            accentHex = 0xFF00C853,
            secondaryHex = 0xFF003D1A,
            badge = "WAVE"
        ),
        IndianCreator(
            id = "dsp_thaman",
            name = "DSP & Thaman S",
            role = "Telugu Mass Blockbusters",
            region = "Telugu • Pan-India",
            language = "Telugu",
            searchQuery = "Devi Sri Prasad Thaman S Pushpa 2 Kissik Oo Antava Srivalli Daaku Maharaaj",
            matchKeywords = listOf("devi sri prasad", "dsp", "thaman", "s. thaman", "mm keeravani"),
            accentHex = 0xFF2962FF,
            secondaryHex = 0xFF001970,
            badge = "MASS"
        ),
        IndianCreator(
            id = "kannada_creators",
            name = "Ravi Basrur & Ajaneesh Loknath",
            role = "KGF & Kantara Powerhouses",
            region = "Karnataka • Kannada",
            language = "Kannada",
            searchQuery = "Ravi Basrur Ajaneesh Loknath Arjun Janya KGF Kantara Varaha Roopam Toofan Dwapara",
            matchKeywords = listOf("ravi basrur", "ajaneesh", "arjun janya", "charan raj", "sanjith hegde"),
            accentHex = 0xFFFFC107,
            secondaryHex = 0xFF664400,
            badge = "KANNADA"
        ),
        IndianCreator(
            id = "malayalam_creators",
            name = "Sushin Shyam & Jakes Bejoy",
            role = "Mollywood Groove Masters",
            region = "Kerala • Malayalam",
            language = "Malayalam",
            searchQuery = "Sushin Shyam Jakes Bejoy Hesham Abdul Wahab Illuminati Kuthanthram Kalapakkaara",
            matchKeywords = listOf("sushin shyam", "jakes bejoy", "hesham abdul wahab", "dabzee", "vedan"),
            accentHex = 0xFF00BFA5,
            secondaryHex = 0xFF004D40,
            badge = "MOLLYWOOD"
        ),
        IndianCreator(
            id = "shreya_sunidhi_sonu",
            name = "Shreya Ghoshal, Sunidhi & Sonu",
            role = "Vocal Powerhouse Legends",
            region = "Bollywood • Multi-Language",
            language = "Hindi",
            searchQuery = "Shreya Ghoshal Sunidhi Chauhan Sonu Nigam Mere Dholna Deewani Mastani Kamli",
            matchKeywords = listOf("shreya ghoshal", "sunidhi chauhan", "sonu nigam", "shreya", "sunidhi"),
            accentHex = 0xFFFF4081,
            secondaryHex = 0xFF6A0028,
            badge = "VOCALS"
        ),
        IndianCreator(
            id = "pritam_ajay_atul",
            name = "Pritam, Vishal-Shekhar & Ajay-Atul",
            role = "Bollywood & Marathi Hitmakers",
            region = "Mumbai • Maharashtra",
            language = "Hindi",
            searchQuery = "Pritam Vishal Shekhar Ajay Atul Zingaat Apsara Aali Badtameez Dil Ghungroo",
            matchKeywords = listOf("pritam", "vishal-shekhar", "vishal dadlani", "ajay-atul", "ajay atul", "shankar ehsaan"),
            accentHex = 0xFFFF5252,
            secondaryHex = 0xFF5D0000,
            badge = "HITMAKERS"
        ),
        IndianCreator(
            id = "indian_indie",
            name = "Anuv Jain, King & Aditya Rikhari",
            role = "Indian Indie & Acoustic Stars",
            region = "India • Indie",
            language = "Hindi",
            searchQuery = "Anuv Jain King Aditya Rikhari Prateek Kuhad Husn Jo Tum Mere Ho Maan Meri Jaan Sahiba",
            matchKeywords = listOf("anuv jain", "king", "aditya rikhari", "prateek kuhad", "ritviz"),
            accentHex = 0xFF40C4FF,
            secondaryHex = 0xFF004C70,
            badge = "INDIE"
        )
    )

    val CREATOR_TRACKS: List<Track> = listOf(
        // --- ANIRUDH RAVICHANDER ---
        cTrack("ic_ani_01", "The True Leader", "Anirudh Ravichander, Hanumankind", "Jana Nayagan", "Tamil", 2026, 208_000L, 0xFFE91E63),
        cTrack("ic_ani_02", "Powerhouse", "Anirudh Ravichander", "Coolie", "Tamil", 2025, 214_000L, 0xFFE91E63),
        cTrack("ic_ani_03", "Monica", "Anirudh Ravichander, Sublahshini", "Coolie", "Tamil", 2025, 218_000L, 0xFFE91E63),
        cTrack("ic_ani_04", "Hukum - Thalaivar Alappara", "Anirudh Ravichander", "Jailer", "Tamil", 2023, 207_000L, 0xFFE91E63),
        cTrack("ic_ani_05", "Chuttamalle", "Anirudh Ravichander, Shilpa Rao", "Devara", "Telugu", 2024, 222_000L, 0xFFE91E63),
        cTrack("ic_ani_06", "Badass", "Anirudh Ravichander", "Leo", "Tamil", 2023, 229_000L, 0xFFE91E63),
        cTrack("ic_ani_07", "Arabic Kuthu", "Anirudh Ravichander, Jonita Gandhi", "Beast", "Tamil", 2022, 280_000L, 0xFFE91E63),
        cTrack("ic_ani_08", "Vaathi Coming", "Anirudh Ravichander", "Master", "Tamil", 2020, 228_000L, 0xFFE91E63),

        // --- A.R. RAHMAN ---
        cTrack("ic_arr_01", "Jinguchaa", "A.R. Rahman, Vaishali Samant", "Thug Life", "Tamil", 2025, 236_000L, 0xFFFFB300),
        cTrack("ic_arr_02", "Jaane Tu", "A.R. Rahman, Arijit Singh", "Chhaava", "Hindi", 2025, 264_000L, 0xFFFFB300),
        cTrack("ic_arr_03", "Kun Faya Kun", "A.R. Rahman, Javed Ali, Mohit Chauhan", "Rockstar", "Hindi", 2011, 473_000L, 0xFFFFB300),
        cTrack("ic_arr_04", "Chaiyya Chaiyya", "A.R. Rahman, Sukhwinder Singh", "Dil Se", "Hindi", 1998, 412_000L, 0xFFFFB300),
        cTrack("ic_arr_05", "Tere Bina", "A.R. Rahman, Chinmayi", "Guru", "Hindi", 2007, 309_000L, 0xFFFFB300),
        cTrack("ic_arr_06", "Munbe Vaa", "A.R. Rahman, Shreya Ghoshal", "Sillunu Oru Kaadhal", "Tamil", 2006, 358_000L, 0xFFFFB300),
        cTrack("ic_arr_07", "Jai Ho", "A.R. Rahman, Sukhwinder Singh", "Slumdog Millionaire", "Hindi", 2008, 319_000L, 0xFFFFB300),

        // --- ARIJIT SINGH ---
        cTrack("ic_ari_01", "Sajni", "Arijit Singh, Ram Sampath", "Laapataa Ladies", "Hindi", 2024, 170_000L, 0xFF2979FF),
        cTrack("ic_ari_02", "Chaleya", "Arijit Singh, Shilpa Rao, Anirudh", "Jawan", "Hindi", 2023, 200_000L, 0xFF2979FF),
        cTrack("ic_ari_03", "Satranga", "Arijit Singh, Shreyas Puranik", "Animal", "Hindi", 2023, 271_000L, 0xFF2979FF),
        cTrack("ic_ari_04", "Heeriye", "Arijit Singh, Jasleen Royal", "Heeriye", "Hindi", 2023, 194_000L, 0xFF2979FF),
        cTrack("ic_ari_05", "Apna Bana Le", "Arijit Singh, Sachin-Jigar", "Bhediya", "Hindi", 2022, 261_000L, 0xFF2979FF),
        cTrack("ic_ari_06", "Kesariya", "Arijit Singh, Pritam", "Brahmastra", "Hindi", 2022, 268_000L, 0xFF2979FF),
        cTrack("ic_ari_07", "Tum Hi Ho", "Arijit Singh, Mithoon", "Aashiqui 2", "Hindi", 2013, 262_000L, 0xFF2979FF),
        cTrack("ic_ari_08", "Channa Mereya", "Arijit Singh, Pritam", "Ae Dil Hai Mushkil", "Hindi", 2016, 289_000L, 0xFF2979FF),

        // --- HANUMANKIND ---
        cTrack("ic_hmk_01", "Big Dawgs", "Hanumankind, Kalmi", "Big Dawgs", "English", 2024, 190_000L, 0xFFFF3D00),
        cTrack("ic_hmk_02", "Run It Up", "Hanumankind, Kalmi", "Run It Up", "English", 2025, 194_000L, 0xFFFF3D00),
        cTrack("ic_hmk_03", "Ez-Ez", "Hanumankind, Diljit Dosanjh", "Dhurandhar", "Hindi", 2025, 205_000L, 0xFFFF3D00),
        cTrack("ic_hmk_04", "Go To Sleep", "Hanumankind", "Go To Sleep", "English", 2023, 168_000L, 0xFFFF3D00),
        cTrack("ic_hmk_05", "Genghis", "Hanumankind", "Surface Level", "English", 2020, 184_000L, 0xFFFF3D00),

        // --- KARAN AUJLA ---
        cTrack("ic_ka_01", "Tauba Tauba", "Karan Aujla", "Bad Newz", "Punjabi", 2024, 207_000L, 0xFF7C4DFF),
        cTrack("ic_ka_02", "Wavy", "Karan Aujla", "Wavy", "Punjabi", 2024, 161_000L, 0xFF7C4DFF),
        cTrack("ic_ka_03", "Winning Speech", "Karan Aujla, Mxrci", "Winning Speech", "Punjabi", 2024, 227_000L, 0xFF7C4DFF),
        cTrack("ic_ka_04", "Softly", "Karan Aujla, Ikky", "Making Memories", "Punjabi", 2023, 155_000L, 0xFF7C4DFF),
        cTrack("ic_ka_05", "Admiring You", "Karan Aujla, Ikky", "Making Memories", "Punjabi", 2023, 214_000L, 0xFF7C4DFF),
        cTrack("ic_ka_06", "52 Bars", "Karan Aujla, Ikky", "Four You", "Punjabi", 2023, 214_000L, 0xFF7C4DFF),

        // --- SIDHU MOOSE WALA ---
        cTrack("ic_smw_01", "The Last Ride", "Sidhu Moose Wala", "The Last Ride", "Punjabi", 2022, 262_000L, 0xFFD50000),
        cTrack("ic_smw_02", "So High", "Sidhu Moose Wala, Byg Byrd", "So High", "Punjabi", 2017, 234_000L, 0xFFD50000),
        cTrack("ic_smw_03", "Levels", "Sidhu Moose Wala, Sunny Malton", "Levels", "Punjabi", 2022, 232_000L, 0xFFD50000),
        cTrack("ic_smw_04", "Same Beef", "Sidhu Moose Wala, Bohemia", "Same Beef", "Punjabi", 2019, 261_000L, 0xFFD50000),
        cTrack("ic_smw_05", "Legend", "Sidhu Moose Wala", "Legend", "Punjabi", 2019, 240_000L, 0xFFD50000),

        // --- DILJIT DOSANJH ---
        cTrack("ic_dd_01", "Lover", "Diljit Dosanjh", "MoonChild Era", "Punjabi", 2021, 190_000L, 0xFFFF6D00),
        cTrack("ic_dd_02", "Naina", "Diljit Dosanjh, Badshah", "Crew", "Hindi", 2024, 180_000L, 0xFFFF6D00),
        cTrack("ic_dd_03", "Born To Shine", "Diljit Dosanjh", "G.O.A.T.", "Punjabi", 2020, 213_000L, 0xFFFF6D00),
        cTrack("ic_dd_04", "G.O.A.T.", "Diljit Dosanjh", "G.O.A.T.", "Punjabi", 2020, 223_000L, 0xFFFF6D00),
        cTrack("ic_dd_05", "Kinni Kinni", "Diljit Dosanjh", "Ghost", "Punjabi", 2023, 213_000L, 0xFFFF6D00),
        cTrack("ic_dd_06", "Hass Hass", "Diljit Dosanjh, Sia", "Hass Hass", "Punjabi", 2023, 153_000L, 0xFFFF6D00),

        // --- YO YO HONEY SINGH ---
        cTrack("ic_yyhs_01", "Millionaire", "Yo Yo Honey Singh", "Glory", "Hindi", 2024, 199_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_02", "Laal Pari", "Yo Yo Honey Singh, Simar Kaur", "Housefull 5", "Hindi", 2025, 196_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_03", "Payal", "Yo Yo Honey Singh, Paradox", "Glory", "Hindi", 2024, 225_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_04", "Kalaastar", "Yo Yo Honey Singh", "Honey 3.0", "Hindi", 2023, 180_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_05", "Blue Eyes", "Yo Yo Honey Singh", "Blue Eyes", "Hindi", 2013, 220_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_06", "Brown Rang", "Yo Yo Honey Singh", "International Villager", "Punjabi", 2011, 179_000L, 0xFFFFAB00),
        cTrack("ic_yyhs_07", "Desi Kalakaar", "Yo Yo Honey Singh", "Desi Kalakaar", "Hindi", 2014, 258_000L, 0xFFFFAB00),

        // --- BADSHAH ---
        cTrack("ic_bad_01", "Soulmate", "Badshah, Arijit Singh", "Ek Tha Raja", "Hindi", 2024, 213_000L, 0xFFD500F9),
        cTrack("ic_bad_02", "Daaku", "Badshah, Sharvi Yadav", "Ek Tha Raja", "Hindi", 2024, 172_000L, 0xFFD500F9),
        cTrack("ic_bad_03", "Jugnu", "Badshah, Nikhita Gandhi", "Jugnu", "Hindi", 2021, 230_000L, 0xFFD500F9),
        cTrack("ic_bad_04", "Genda Phool", "Badshah, Payal Dev", "Genda Phool", "Hindi", 2020, 170_000L, 0xFFD500F9),
        cTrack("ic_bad_05", "Kar Gayi Chull", "Badshah, Fazilpuria, Neha Kakkar", "Kapoor & Sons", "Hindi", 2016, 187_000L, 0xFFD500F9),
        cTrack("ic_bad_06", "DJ Waley Babu", "Badshah, Aastha Gill", "DJ Waley Babu", "Hindi", 2015, 170_000L, 0xFFD500F9),

        // --- DESI HIP-HOP (DIVINE, KR$NA, SEEDHE MAUT, RAFTAAR) ---
        cTrack("ic_dhh_01", "3:59 AM", "DIVINE", "Punya Paap", "Hindi", 2020, 272_000L, 0xFF00E5FF),
        cTrack("ic_dhh_02", "Mirchi", "DIVINE, MC Altaf, Stylo G", "Punya Paap", "Hindi", 2020, 198_000L, 0xFF00E5FF),
        cTrack("ic_dhh_03", "Khatta Flow", "Seedhe Maut, KR\$NA", "Lunch Break", "Hindi", 2023, 183_000L, 0xFF00E5FF),
        cTrack("ic_dhh_04", "Luka Chuppi", "Seedhe Maut", "Lunch Break", "Hindi", 2023, 176_000L, 0xFF00E5FF),
        cTrack("ic_dhh_05", "No Cap", "KR\$NA", "No Cap", "Hindi", 2021, 188_000L, 0xFF00E5FF),
        cTrack("ic_dhh_06", "Basti Ka Hasti", "MC Stan", "Insaan", "Hindi", 2022, 192_000L, 0xFF00E5FF),

        // --- SHUBH, AP DHILLON & TALWIINDER ---
        cTrack("ic_sap_01", "Cheques", "Shubh", "Still Rollin", "Punjabi", 2023, 184_000L, 0xFF00C853),
        cTrack("ic_sap_02", "Still Rollin", "Shubh", "Still Rollin", "Punjabi", 2023, 175_000L, 0xFF00C853),
        cTrack("ic_sap_03", "King Shit", "Shubh", "Leo EP", "Punjabi", 2024, 226_000L, 0xFF00C853),
        cTrack("ic_sap_04", "Brown Munde", "AP Dhillon, Gurinder Gill, Shinda Kahlon", "Brown Munde", "Punjabi", 2020, 267_000L, 0xFF00C853),
        cTrack("ic_sap_05", "Excuses", "AP Dhillon, Gurinder Gill", "Excuses", "Punjabi", 2020, 176_000L, 0xFF00C853),
        cTrack("ic_sap_06", "With You", "AP Dhillon", "With You", "Punjabi", 2023, 154_000L, 0xFF00C853),
        cTrack("ic_sap_07", "Haseen", "Talwiinder", "Haseen", "Punjabi", 2025, 174_000L, 0xFF00C853),

        // --- DSP & THAMAN S ---
        cTrack("ic_dsp_01", "Kissik", "Devi Sri Prasad, Sublahshini", "Pushpa 2: The Rule", "Telugu", 2024, 248_000L, 0xFF2962FF),
        cTrack("ic_dsp_02", "Pushpa Pushpa", "Devi Sri Prasad, Nakash Aziz", "Pushpa 2: The Rule", "Telugu", 2024, 256_000L, 0xFF2962FF),
        cTrack("ic_dsp_03", "Oo Antava", "Devi Sri Prasad, Indravathi Chauhan", "Pushpa: The Rise", "Telugu", 2021, 223_000L, 0xFF2962FF),
        cTrack("ic_dsp_04", "Srivalli", "Devi Sri Prasad, Sid Sriram", "Pushpa: The Rise", "Telugu", 2021, 221_000L, 0xFF2962FF),
        cTrack("ic_dsp_05", "Butta Bomma", "Thaman S, Armaan Malik", "Ala Vaikunthapurramuloo", "Telugu", 2020, 198_000L, 0xFF2962FF),
        cTrack("ic_dsp_06", "Kalaavathi", "Thaman S, Sid Sriram", "Sarkaru Vaari Paata", "Telugu", 2022, 244_000L, 0xFF2962FF),

        // --- KANNADA POWERHOUSES (RAVI BASRUR & AJANEESH LOKNATH) ---
        cTrack("ic_kan_01", "Toofan", "Ravi Basrur, Sandesh Datta Naik", "KGF Chapter 2", "Kannada", 2022, 213_000L, 0xFFFFC107),
        cTrack("ic_kan_02", "Sulthana", "Ravi Basrur", "KGF Chapter 2", "Kannada", 2022, 217_000L, 0xFFFFC107),
        cTrack("ic_kan_03", "Salaam Rocky Bhai", "Ravi Basrur, Vijay Prakash", "KGF Chapter 1", "Kannada", 2018, 244_000L, 0xFFFFC107),
        cTrack("ic_kan_04", "Varaha Roopam", "B. Ajaneesh Loknath, Sai Vignesh", "Kantara", "Kannada", 2022, 276_000L, 0xFFFFC107),
        cTrack("ic_kan_05", "Singara Siriye", "B. Ajaneesh Loknath, Vijay Prakash", "Kantara", "Kannada", 2022, 282_000L, 0xFFFFC107),

        // --- MALAYALAM HITMAKERS (SUSHIN SHYAM & JAKES BEJOY) ---
        cTrack("ic_mal_01", "Illuminati", "Sushin Shyam, Dabzee", "Aavesham", "Malayalam", 2024, 212_000L, 0xFF00BFA5),
        cTrack("ic_mal_02", "Kuthanthram", "Sushin Shyam, Vedan", "Manjummel Boys", "Malayalam", 2024, 189_000L, 0xFF00BFA5),
        cTrack("ic_mal_03", "Jaada", "Sushin Shyam, Sreenath Bhasi", "Aavesham", "Malayalam", 2024, 198_000L, 0xFF00BFA5),
        cTrack("ic_mal_04", "Kalapakkaara", "Jakes Bejoy, Shreya Ghoshal", "King of Kotha", "Malayalam", 2023, 232_000L, 0xFF00BFA5),
        cTrack("ic_mal_05", "Darshana", "Hesham Abdul Wahab, Darshana Rajendran", "Hridayam", "Malayalam", 2021, 229_000L, 0xFF00BFA5),

        // --- SHREYA GHOSHAL, SUNIDHI CHAUHAN & SONU NIGAM ---
        cTrack("ic_voc_01", "Mere Dholna 3.0", "Sonu Nigam, Amaal Mallik", "Bhool Bhulaiyaa 3", "Hindi", 2024, 342_000L, 0xFFFF4081),
        cTrack("ic_voc_02", "Ami Je Tomar 3.0", "Shreya Ghoshal, Amaal Mallik", "Bhool Bhulaiyaa 3", "Hindi", 2024, 308_000L, 0xFFFF4081),
        cTrack("ic_voc_03", "Deewani Mastani", "Shreya Ghoshal, Sanjay Leela Bhansali", "Bajirao Mastani", "Hindi", 2015, 340_000L, 0xFFFF4081),
        cTrack("ic_voc_04", "Kamli", "Sunidhi Chauhan, Pritam", "Dhoom 3", "Hindi", 2013, 234_000L, 0xFFFF4081),
        cTrack("ic_voc_05", "Sheila Ki Jawani", "Sunidhi Chauhan, Vishal-Shekhar", "Tees Maar Khan", "Hindi", 2010, 262_000L, 0xFFFF4081),
        cTrack("ic_voc_06", "Abhi Mujh Mein Kahin", "Sonu Nigam, Ajay-Atul", "Agneepath", "Hindi", 2012, 364_000L, 0xFFFF4081),

        // --- PRITAM, VISHAL-SHEKHAR & AJAY-ATUL ---
        cTrack("ic_hit_01", "Badtameez Dil", "Pritam, Benny Dayal", "Yeh Jawaani Hai Deewani", "Hindi", 2013, 252_000L, 0xFFFF5252),
        cTrack("ic_hit_02", "Ghungroo", "Vishal-Shekhar, Arijit Singh, Shilpa Rao", "War", "Hindi", 2019, 302_000L, 0xFFFF5252),
        cTrack("ic_hit_03", "Zingaat", "Ajay-Atul", "Sairat", "Marathi", 2016, 227_000L, 0xFFFF5252),
        cTrack("ic_hit_04", "Deva Shree Ganesha", "Ajay-Atul, Ajay Gogavale", "Agneepath", "Hindi", 2012, 356_000L, 0xFFFF5252),
        cTrack("ic_hit_05", "Besharam Rang", "Vishal-Shekhar, Shilpa Rao", "Pathaan", "Hindi", 2022, 258_000L, 0xFFFF5252),

        // --- INDIAN INDIE (ANUV JAIN, KING, ADITYA RIKHARI) ---
        cTrack("ic_ind_01", "Jo Tum Mere Ho", "Anuv Jain", "Jo Tum Mere Ho", "Hindi", 2024, 251_000L, 0xFF40C4FF),
        cTrack("ic_ind_02", "Husn", "Anuv Jain", "Husn", "Hindi", 2023, 217_000L, 0xFF40C4FF),
        cTrack("ic_ind_03", "Maan Meri Jaan", "King", "Champagne Talk", "Hindi", 2022, 194_000L, 0xFF40C4FF),
        cTrack("ic_ind_04", "Sahiba", "Aditya Rikhari", "Sahiba", "Hindi", 2024, 190_000L, 0xFF40C4FF),
        cTrack("ic_ind_05", "Baarishein", "Anuv Jain", "Baarishein", "Hindi", 2018, 207_000L, 0xFF40C4FF)
    )

    fun byId(creatorId: String): IndianCreator =
        CREATORS.firstOrNull { it.id.equals(creatorId, ignoreCase = true) } ?: CREATORS.first()

    fun matchesCreator(track: Track, creator: IndianCreator): Boolean {
        val haystack = "${track.artist} ${track.title} ${track.album}".lowercase()
        if (creator.id == "sai_abhyankkar" && track.id in setOf("ta_23", "ta_24", "ta_27", "ta_06", "ta_07", "ta_30", "ta_31", "ta_32", "ta_33")) {
            return true
        }
        return creator.matchKeywords.any { kw -> haystack.contains(kw) }
    }

    fun tracksForCreator(creatorId: String, allTracks: List<Track>): List<Track> {
        val creator = byId(creatorId)
        val matched = allTracks.filter { matchesCreator(it, creator) }
        val seenKeys = mutableSetOf<String>()
        return matched
            .sortedWith(
                compareByDescending<Track> { it.isFullLengthStream && !it.previewUrl.isNullOrBlank() }
                    .thenByDescending { it.releaseYear }
                    .thenByDescending { it.id.startsWith("js_") }
            )
            .filter { t ->
                val norm = t.title.lowercase().replace(Regex("\\([^)]*\\)"), "").replace(Regex("[^a-z0-9]"), "")
                norm.isBlank() || seenKeys.add(norm)
            }
    }

    fun buildCreatorPlaylist(creatorId: String, allTracks: List<Track>): EditorialPlaylist {
        val creator = byId(creatorId)
        val tracks = tracksForCreator(creator.id, allTracks)
        return EditorialPlaylist(
            id = "creator_${creator.id}",
            title = "${creator.name} — Bangers",
            subtitle = "${creator.role} • ${creator.region} • Live Internet Updated",
            language = "Indian Creators",
            accentHex = creator.accentHex,
            secondaryHex = creator.secondaryHex,
            trackIds = tracks.map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        )
    }

    fun buildAllCreatorPlaylists(allTracks: List<Track>): List<EditorialPlaylist> =
        CREATORS.map { buildCreatorPlaylist(it.id, allTracks) }

    fun buildAllIndianCreatorsMegaPlaylist(allTracks: List<Track>): EditorialPlaylist {
        val topFromEach = CREATORS.flatMap { creator ->
            tracksForCreator(creator.id, allTracks).take(3)
        }.distinctBy { it.id }
        return EditorialPlaylist(
            id = "pl_indian_creators_bangers_mega",
            title = "🇮🇳 All Indian Creators: Ultimate Bangers",
            subtitle = "Live-updated hits from Anirudh, A.R. Rahman, Arijit, Hanumankind, Karan Aujla, Sidhu, Diljit, Honey Singh, Sai Abhyankkar, DIVINE, DSP, Ravi Basrur & Sushin Shyam",
            language = "Indian Creators",
            accentHex = 0xFFFF6D00,
            secondaryHex = 0xFFE91E63,
            trackIds = topFromEach.map { it.id },
            coverRes = R.drawable.img_indian_hits_cover_1797069496177
        )
    }

    private fun cTrack(
        id: String,
        title: String,
        artist: String,
        album: String,
        language: String,
        year: Int,
        durationMs: Long,
        accentHex: Long
    ): Track = Track(
        id = id,
        title = title,
        artist = artist,
        album = album,
        language = language,
        durationMs = durationMs,
        accentHex = accentHex,
        localCoverRes = R.drawable.img_indian_hits_cover_1797069496177,
        tempoBpm = 122,
        scaleType = if (language.equals("English", ignoreCase = true)) "POP" else "MELODY",
        isRegionalHit = !language.equals("English", ignoreCase = true),
        releaseYear = year,
        era = when {
            year >= 2024 -> MusicEra.TRENDING
            year <= 1999 -> MusicEra.CLASSIC
            else -> MusicEra.EVERGREEN
        },
        isFullLengthStream = false
    )
}
