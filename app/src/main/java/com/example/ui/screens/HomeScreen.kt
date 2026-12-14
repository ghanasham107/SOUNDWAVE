package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.catalog.IndianCreatorsCatalog
import com.example.data.catalog.SpotifyMusicAppPlaylistsCatalog
import com.example.data.catalog.StreamingSource
import com.example.data.catalog.WorldCountriesCatalog
import com.example.data.spotify.SpotifyConnectionStatus
import com.example.model.EditorialPlaylist
import com.example.model.MusicEra
import com.example.model.RecentPlayEntry
import com.example.model.SupportedLanguages
import com.example.model.Track
import com.example.player.PlaybackState
import com.example.ui.components.TrackArtwork
import com.example.ui.components.TrackRow
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.EchoAccentBlue
import com.example.ui.theme.EchoBorderSubtle
import com.example.ui.theme.EchoCardSurface
import com.example.ui.theme.EchoPillSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary

@Composable
fun HomeScreen(
    displayName: String,
    photoUrl: String?,
    preferredLanguages: List<String>,
    spotifyStatus: SpotifyConnectionStatus,
    isRefreshingTrends: Boolean,
    lastUpdatedLabel: String,
    editorialPlaylists: List<EditorialPlaylist>,
    allTracks: List<Track>,
    likedTrackIds: Set<String>,
    downloadedTrackIds: Set<String>,
    downloadingProgress: Map<String, Float>,
    recentlyPlayed: List<RecentPlayEntry>,
    playbackState: PlaybackState,
    onOpenProfile: () -> Unit,
    onOpenLanguagePicker: () -> Unit,
    onRefreshMusic: () -> Unit,
    onOpenLikedSongs: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenPlaylist: (EditorialPlaylist) -> Unit,
    onOpenLanguagePlaylist: (String) -> Unit,
    onOpenCountryPlaylist: (String) -> Unit,
    onOpenCreatorPlaylist: (String) -> Unit = {},
    onOpenChartPlaylist: (String) -> Unit = {},
    onPlayTrack: (Track, List<Track>, String) -> Unit,
    onToggleLike: (Track) -> Unit,
    onDownloadTrack: (Track) -> Unit,
    onAddToPlaylist: (Track) -> Unit,
    bottomPadding: Dp
) {
    val filters = listOf(
        "All",
        "India #1",
        "Spotify & Charts",
        "Indian Creators",
        "World",
        "2025–2026",
        "Regional",
        "Energize",
        "Phonk",
        "Devotional",
        "Oldies",
        "Offline"
    )
    var selectedFilter by remember { mutableStateOf("All") }
    var selectedChartSource by remember { mutableStateOf<StreamingSource?>(null) }

    val filteredTracks = remember(selectedFilter, allTracks, preferredLanguages, downloadedTrackIds) {
        val preferred = allTracks.filter { t -> preferredLanguages.any { it.equals(t.language, ignoreCase = true) } }
        val rest = allTracks.filterNot { it in preferred }
        val ranked = (preferred + rest).sortedWith(
            compareByDescending<Track> { it.releaseYear in 2025..2026 }
                .thenByDescending { it.releaseYear }
                .thenByDescending { it.isFullLengthStream || it.id in downloadedTrackIds }
        )
        when (selectedFilter) {
            "India #1" -> allTracks
                .filter { it.isRegionalHit || it.id.startsWith("wc_in_") }
                .sortedWith(
                    compareByDescending<Track> { it.id.startsWith("wc_in_") }
                        .thenByDescending { it.releaseYear }
                )
            "Spotify & Charts" -> allTracks
                .filter { it.id.startsWith("sp_") || it.releaseYear in 2024..2026 }
                .sortedWith(
                    compareByDescending<Track> { it.id.startsWith("sp_") }
                        .thenByDescending { it.isFullLengthStream || it.id in downloadedTrackIds }
                        .thenByDescending { it.releaseYear }
                )
            "Indian Creators" -> allTracks
                .filter { t -> IndianCreatorsCatalog.CREATORS.any { IndianCreatorsCatalog.matchesCreator(t, it) } }
                .sortedWith(
                    compareByDescending<Track> { it.releaseYear in 2025..2026 }
                        .thenByDescending { it.isFullLengthStream || it.id in downloadedTrackIds }
                        .thenByDescending { it.releaseYear }
                )
            "World" -> allTracks
                .filter { !it.isRegionalHit && !it.isPhonk && !it.isDevotional }
                .sortedWith(
                    compareByDescending<Track> { it.id.startsWith("wc_") }
                        .thenByDescending { it.releaseYear }
                )
            "2025–2026" -> ranked.filter { it.releaseYear in 2025..2026 }
            "Regional" -> (preferred + rest)
                .filter { it.isRegionalHit && !it.isPhonk && !it.isDevotional }
                .sortedByDescending { it.releaseYear }
            "Energize" -> ranked.filter { it.isPhonk || it.releaseYear in 2025..2026 }
            "Phonk" -> allTracks.filter { it.isPhonk }.sortedByDescending { it.releaseYear }
            "Devotional" -> allTracks.filter { it.isDevotional }.sortedByDescending { it.releaseYear }
            "Oldies" -> ranked.filter { it.era == MusicEra.CLASSIC || it.era == MusicEra.EVERGREEN }
            "Offline" -> ranked.filter { it.id in downloadedTrackIds }
            else -> ranked
        }
    }

    // Curated hero carousel tracks (tall peeking cards matching reference 00:00–00:04)
    val heroTracks = remember(filteredTracks, allTracks) {
        val base = filteredTracks.ifEmpty { allTracks }
        base.distinctBy { it.title.lowercase() }.take(10)
    }

    val songMixesPreview = remember(filteredTracks) {
        filteredTracks.drop(4).take(4).ifEmpty { filteredTracks.take(4) }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = bottomPadding)
    ) {
        // 1. Clean Echo-Style Top Bar: Bold Title + 3 Right Icon Actions
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 18.dp, end = 8.dp, top = 12.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "SoundWave",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary,
                        letterSpacing = (-0.5).sp
                    )
                    Text(
                        text = when {
                            spotifyStatus == SpotifyConnectionStatus.OFFLINE -> "Offline Mode • Local Vault"
                            isRefreshingTrends -> "Syncing live global charts…"
                            else -> "Ad-Free Full Songs • 41 Countries • $lastUpdatedLabel"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onRefreshMusic,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("home_refresh_music_button")
                    ) {
                        if (isRefreshingTrends) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = EchoAccentBlue,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Refresh music charts",
                                tint = TextPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = onOpenLanguagePicker,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("home_edit_languages_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Translate,
                            contentDescription = "Choose music languages",
                            tint = TextPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenProfile,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("home_profile_avatar")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(EchoPillSurface)
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (!photoUrl.isNullOrBlank()) {
                                AsyncImage(
                                    model = photoUrl,
                                    contentDescription = "Account & settings",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Settings,
                                    contentDescription = "Settings",
                                    tint = EchoAccentBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2. Reference Bordered Shuffle Button + Rounded-Rectangle Mood Filter Strip
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(1.dp, EchoBorderSubtle),
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                val randomTrack = filteredTracks.randomOrNull() ?: allTracks.randomOrNull()
                                if (randomTrack != null) {
                                    onPlayTrack(randomTrack, filteredTracks.shuffled(), "Instant Shuffle Mix")
                                }
                            }
                            .testTag("home_shuffle_mix_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Shuffle,
                                contentDescription = "Shuffle play",
                                tint = TextPrimary,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                }

                items(filters) { filter ->
                    val isSelected = selectedFilter == filter
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) EchoAccentBlue else EchoCardSurface,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) EchoAccentBlue else EchoBorderSubtle
                        ),
                        modifier = Modifier
                            .height(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedFilter = filter }
                            .testTag("home_filter_${filter.lowercase().replace(" ", "_")}")
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = filter,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) AmoledBlack else TextPrimary
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        // 3. Tall Peeking Hero Carousel (Signature Reference Centerpiece)
        if (heroTracks.isNotEmpty()) {
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(heroTracks, key = { "hero_${it.id}" }) { track ->
                        HeroCarouselCard(
                            track = track,
                            isCurrent = playbackState.currentTrack?.id == track.id,
                            isPlaying = playbackState.isPlaying,
                            onClick = { onPlayTrack(track, heroTracks, "Featured Spotlight") }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(26.dp))
            }
        }

        // 3b. Spotify & Apple Music / Music App Flagship Playlists
        item {
            val visibleChartDefs = remember(selectedChartSource) {
                val allDefs = SpotifyMusicAppPlaylistsCatalog.PLAYLISTS
                if (selectedChartSource == null) allDefs else allDefs.filter { it.source == selectedChartSource }
            }
            ReferenceEditorialHeader(
                overline = "SPOTIFY • APPLE MUSIC • LIVE CHARTS",
                title = "Spotify & Music App Playlists",
                accentHex = 0xFF1DB954,
                icon = Icons.Filled.MusicNote,
                onActionClick = { onOpenChartPlaylist("sp_chart_top50_india") }
            )
            // Compact source switcher pills (All / Spotify / Apple Music / Charts)
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val sourceOptions: List<Pair<String, StreamingSource?>> = listOf(
                    "All (${SpotifyMusicAppPlaylistsCatalog.PLAYLISTS.size})" to null,
                    "Spotify" to StreamingSource.SPOTIFY,
                    "Apple Music" to StreamingSource.APPLE_MUSIC,
                    "Music Charts" to StreamingSource.MUSIC_APP
                )
                items(sourceOptions) { (label, source) ->
                    val active = selectedChartSource == source
                    val activeColor = source?.let { Color(it.badgeColorHex) } ?: Color(0xFF1DB954)
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (active) activeColor else EchoCardSurface,
                        border = BorderStroke(1.dp, if (active) activeColor else EchoBorderSubtle),
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { selectedChartSource = source }
                            .testTag("home_chart_source_${label.lowercase().replace(" ", "_")}")
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                                color = if (active) Color.White else TextPrimary
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(visibleChartDefs, key = { it.id }) { def ->
                    val accent = Color(def.accentHex)
                    val secondary = Color(def.secondaryHex)
                    val sourceColor = Color(def.source.badgeColorHex)
                    val trackCount = remember(def.id, allTracks) {
                        SpotifyMusicAppPlaylistsCatalog.tracksForPlaylist(def.id, allTracks).size
                    }
                    Surface(
                        modifier = Modifier
                            .width(172.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenChartPlaylist(def.id) }
                            .testTag("home_chart_playlist_${def.id}"),
                        shape = RoundedCornerShape(18.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.50f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            accent.copy(alpha = 0.36f),
                                            secondary.copy(alpha = 0.28f),
                                            EchoCardSurface
                                        )
                                    )
                                )
                                .padding(14.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = sourceColor
                                    ) {
                                        Text(
                                            text = def.source.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (def.source == StreamingSource.SPOTIFY) AmoledBlack else Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = AmoledBlack.copy(alpha = 0.58f),
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Filled.PlayArrow,
                                                contentDescription = "Open ${def.title}",
                                                tint = TextPrimary,
                                                modifier = Modifier.size(17.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = def.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.ExtraBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = def.regionLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "$trackCount live songs",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = sourceColor,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
        }

        // 4. Songs From Every Country — Starting Off With India (#1)
        item {
            ReferenceEditorialHeader(
                overline = "STARTING WITH INDIA • 41 NATIONS",
                title = "Songs From Every Country",
                accentHex = 0xFFFF9933,
                icon = Icons.Filled.Public,
                onActionClick = { onOpenCountryPlaylist("IN") }
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(WorldCountriesCatalog.COUNTRIES, key = { it.code }) { country ->
                    val isIndia = country.code == "IN"
                    Surface(
                        modifier = Modifier
                            .width(146.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenCountryPlaylist(country.code) }
                            .testTag("home_country_card_${country.code.lowercase()}"),
                        shape = RoundedCornerShape(16.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(
                            width = if (isIndia) 1.5.dp else 1.dp,
                            color = if (isIndia) EchoAccentBlue else EchoBorderSubtle
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            Color(country.accentHex).copy(alpha = 0.28f),
                                            Color(country.secondaryHex).copy(alpha = 0.16f),
                                            EchoCardSurface
                                        )
                                    )
                                )
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = country.flag,
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isIndia) EchoAccentBlue else AmoledBlack.copy(alpha = 0.55f)
                                    ) {
                                        Text(
                                            text = if (isIndia) "#1 INDIA" else country.code,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isIndia) AmoledBlack else TextSecondary,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = country.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = country.tagline,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
        }

        // 4b. Indian Creators & Hitmakers — Live Internet-Synced Bangers
        item {
            val megaCreatorPlaylist = editorialPlaylists.firstOrNull {
                it.id == "pl_indian_creators_bangers_mega"
            }
            ReferenceEditorialHeader(
                overline = "LIVE INTERNET SYNC • 18 HITMAKERS",
                title = "Indian Creators & Bangers",
                accentHex = 0xFFE91E63,
                coverRes = R.drawable.img_indian_hits_cover_1797069496177,
                icon = Icons.Filled.LocalFireDepartment,
                onActionClick = {
                    if (megaCreatorPlaylist != null) {
                        onOpenPlaylist(megaCreatorPlaylist)
                    } else {
                        selectedFilter = "Indian Creators"
                    }
                }
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (megaCreatorPlaylist != null) {
                    item(key = "creator_mega_card") {
                        Surface(
                            modifier = Modifier
                                .width(172.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onOpenPlaylist(megaCreatorPlaylist) }
                                .testTag("home_indian_creators_mega_card"),
                            shape = RoundedCornerShape(18.dp),
                            color = EchoCardSurface,
                            border = BorderStroke(1.5.dp, Color(0xFFFF6D00).copy(alpha = 0.8f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(
                                                Color(0xFFFF6D00).copy(alpha = 0.40f),
                                                Color(0xFFE91E63).copy(alpha = 0.28f),
                                                EchoCardSurface
                                            )
                                        )
                                    )
                                    .padding(14.dp)
                            ) {
                                Column {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = Color(0xFFFF6D00)
                                        ) {
                                            Text(
                                                text = "🇮🇳 ALL 18",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = AmoledBlack,
                                                fontWeight = FontWeight.ExtraBold,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.Filled.LocalFireDepartment,
                                            contentDescription = null,
                                            tint = Color(0xFFFFAB40),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = "Ultimate Bangers",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.ExtraBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "Every Indian Hitmaker",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "${megaCreatorPlaylist.trackIds.size} live bangers",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = EchoAccentBlue,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }

                items(IndianCreatorsCatalog.CREATORS, key = { "creator_${it.id}" }) { creator ->
                    val accent = Color(creator.accentHex)
                    val secondary = Color(creator.secondaryHex)
                    Surface(
                        modifier = Modifier
                            .width(162.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenCreatorPlaylist(creator.id) }
                            .testTag("home_creator_card_${creator.id}"),
                        shape = RoundedCornerShape(18.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            accent.copy(alpha = 0.34f),
                                            secondary.copy(alpha = 0.24f),
                                            EchoCardSurface
                                        )
                                    )
                                )
                                .padding(14.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = accent.copy(alpha = 0.90f)
                                    ) {
                                        Text(
                                            text = creator.badge,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = AmoledBlack.copy(alpha = 0.55f),
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Filled.PlayArrow,
                                                contentDescription = "Play ${creator.name}",
                                                tint = TextPrimary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = creator.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = creator.role,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = creator.region,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
        }

        // 5. 2025–2026 Playlists (Editorial Shelf with Thumbnail Overline Header)
        val playlists20252026 = editorialPlaylists.filter {
            it.language == "2025–2026" || it.id == "pl_sai_abhyankkar"
        }
        if (playlists20252026.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "FRESHEST FULL-LENGTH DROPS",
                    title = "2025–2026 Playlists",
                    accentHex = 0xFFE91E63,
                    coverRes = playlists20252026.firstOrNull()?.coverRes,
                    icon = Icons.Filled.LocalFireDepartment,
                    onActionClick = { selectedFilter = "2025–2026" }
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(playlists20252026, key = { it.id }) { playlist ->
                        EditorialSquareCard(
                            playlist = playlist,
                            onClick = { onOpenPlaylist(playlist) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }

        // 5b. Curated Mood, Vibe & Activity Playlists
        val curatedMoodPlaylists = editorialPlaylists.filter {
            it.language.equals("Moods", ignoreCase = true)
        }
        if (curatedMoodPlaylists.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "MATCH EVERY MOMENT • CURATED MIXES",
                    title = "Mood & Vibe Playlists",
                    accentHex = 0xFF7C4DFF,
                    coverRes = curatedMoodPlaylists.firstOrNull()?.coverRes,
                    icon = Icons.Filled.MusicNote,
                    onActionClick = {
                        curatedMoodPlaylists.firstOrNull()?.let(onOpenPlaylist)
                    }
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(curatedMoodPlaylists, key = { it.id }) { playlist ->
                        EditorialSquareCard(
                            playlist = playlist,
                            onClick = { onOpenPlaylist(playlist) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }

        // 6. Song Mixes Compact Stack (Matches Reference 00:05 "Song Mixes")
        if (songMixesPreview.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "PICKED FOR YOUR CURRENT VIBE",
                    title = "Song Mixes",
                    accentHex = 0xFF7C4DFF,
                    icon = Icons.Filled.MusicNote,
                    onActionClick = {
                        songMixesPreview.firstOrNull()?.let {
                            onPlayTrack(it, filteredTracks, "Song Mixes")
                        }
                    }
                )
            }
            items(songMixesPreview, key = { "mix_${it.id}" }) { track ->
                TrackRow(
                    track = track,
                    isCurrentTrack = playbackState.currentTrack?.id == track.id,
                    isPlaying = playbackState.isPlaying,
                    isLiked = track.id in likedTrackIds,
                    isDownloaded = track.id in downloadedTrackIds,
                    downloadProgress = downloadingProgress[track.id],
                    onPlayClick = { onPlayTrack(track, filteredTracks, "Song Mixes") },
                    onLikeClick = { onToggleLike(track) },
                    onDownloadClick = { onDownloadTrack(track) },
                    onAddToPlaylistClick = { onAddToPlaylist(track) }
                )
            }
            item { Spacer(modifier = Modifier.height(26.dp)) }
        }

        // 7. Music Around the World Playlists
        val worldPlaylists = editorialPlaylists.filter { it.language.equals("World", ignoreCase = true) }
        if (worldPlaylists.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "ACROSS EVERY CONTINENT",
                    title = "Music Around the World",
                    accentHex = 0xFF00B8D4,
                    coverRes = worldPlaylists.firstOrNull()?.coverRes,
                    icon = Icons.Filled.Explore,
                    onActionClick = { selectedFilter = "World" }
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(worldPlaylists, key = { it.id }) { playlist ->
                        EditorialSquareCard(
                            playlist = playlist,
                            onClick = { onOpenPlaylist(playlist) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }

        // 8. Made For Your Languages (Indian Regional & Global)
        item {
            ReferenceEditorialHeader(
                overline = "PERSONALIZED BY LANGUAGE",
                title = "Made For Your Languages",
                accentHex = 0xFFFF8F00,
                coverRes = R.drawable.img_indian_hits_cover_1797069496177,
                icon = Icons.Filled.Translate,
                onActionClick = onOpenLanguagePicker
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(
                    preferredLanguages.ifEmpty { listOf("Hindi", "Kannada", "Tamil", "Telugu", "Malayalam", "English") }
                ) { langName ->
                    val lang = SupportedLanguages.byName(langName)
                    LanguageSpotlightCard(
                        title = if (lang.name.equals("Sanskrit", ignoreCase = true)) "Sanskrit Chants" else "${lang.name} Hits",
                        nativeLabel = lang.nativeLabel,
                        subtitle = lang.tagline,
                        accentHex = lang.accentHex,
                        secondaryHex = lang.secondaryHex,
                        coverRes = when {
                            lang.name.equals("Sanskrit", ignoreCase = true) -> R.drawable.img_devotional_cover_1797078917191
                            lang.isIndianRegional -> R.drawable.img_indian_hits_cover_1797069496177
                            else -> R.drawable.img_english_hits_cover_1797069498584
                        },
                        onClick = { onOpenLanguagePlaylist(lang.name) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
        }

        // 9. Phonk, Devotional & Indian Regional Editorial Shelves
        val moodPlaylists = editorialPlaylists.filterNot {
            it.language.equals("World", ignoreCase = true) ||
                it.language.equals("Moods", ignoreCase = true) ||
                it.language.equals("Indian Creators", ignoreCase = true) ||
                it.language.equals(SpotifyMusicAppPlaylistsCatalog.EDITORIAL_LANGUAGE_KEY, ignoreCase = true) ||
                it.language == "2025–2026" ||
                it.id == "pl_sai_abhyankkar"
        }
        if (moodPlaylists.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "PHONK • DEVOTIONAL • REGIONAL",
                    title = "Moods & Regional Gems",
                    accentHex = 0xFFB388FF,
                    coverRes = moodPlaylists.firstOrNull()?.coverRes,
                    onActionClick = { selectedFilter = "Regional" }
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(moodPlaylists, key = { it.id }) { playlist ->
                        EditorialSquareCard(
                            playlist = playlist,
                            onClick = { onOpenPlaylist(playlist) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }

        // 10. Jump Back In (Recently Played)
        if (recentlyPlayed.isNotEmpty()) {
            item {
                ReferenceEditorialHeader(
                    overline = "CONTINUE LISTENING",
                    title = "Jump Back In",
                    accentHex = 0xFFA8C7FA
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(recentlyPlayed, key = { it.id.ifBlank { it.trackId } }) { recent ->
                        val matchedTrack = allTracks.firstOrNull { it.id == recent.trackId }
                            ?: Track(
                                id = recent.trackId,
                                title = recent.title,
                                artist = recent.artist,
                                album = recent.language,
                                language = recent.language,
                                durationMs = 200_000L,
                                accentHex = recent.accentHex,
                                coverUrl = recent.coverUrl
                            )
                        Column(
                            modifier = Modifier
                                .width(130.dp)
                                .clickable { onPlayTrack(matchedTrack, allTracks, "Recently Played") }
                        ) {
                            TrackArtwork(
                                title = recent.title,
                                accentHex = recent.accentHex,
                                coverUrl = recent.coverUrl,
                                localCoverRes = matchedTrack.localCoverRes,
                                size = 130.dp,
                                cornerRadius = 14.dp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = recent.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = recent.artist,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(26.dp))
            }
        }

        // 11. Full-Length Tracks Catalog (Filtered)
        item {
            ReferenceEditorialHeader(
                overline = "FULL-LENGTH STREAMING",
                title = when (selectedFilter) {
                    "All" -> "Chartbusters & Classics"
                    "India #1" -> "India Top Hits & Regional"
                    "Spotify & Charts" -> "Spotify & Music App Chartbusters"
                    "Indian Creators" -> "Indian Creators • Live Bangers"
                    "World" -> "Global Hits Across 41 Nations"
                    "2025–2026" -> "2025–2026 Master Hits"
                    "Regional" -> "Indian Regional Favorites"
                    "Energize" -> "High-Energy & Workout"
                    "Phonk" -> "Phonk & Drift Bass"
                    "Devotional" -> "Devotional & Sacred Chants"
                    "Oldies" -> "Golden Oldies & Classics"
                    "Offline" -> "Saved Offline Vault"
                    else -> selectedFilter
                },
                accentHex = 0xFFA8C7FA
            )
        }

        if (filteredTracks.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = EchoCardSurface,
                    border = BorderStroke(1.dp, EchoBorderSubtle),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (selectedFilter == "Offline") "No offline tracks yet" else "No matching tracks",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (selectedFilter == "Offline") {
                                "Tap the download icon on any song to save it for offline playback."
                            } else {
                                "Try selecting another filter or refreshing charts."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        } else {
            val visibleCount = if (selectedFilter == "2025–2026") 100 else 50
            items(filteredTracks.take(visibleCount), key = { it.id }) { track ->
                TrackRow(
                    track = track,
                    isCurrentTrack = playbackState.currentTrack?.id == track.id,
                    isPlaying = playbackState.isPlaying,
                    isLiked = track.id in likedTrackIds,
                    isDownloaded = track.id in downloadedTrackIds,
                    downloadProgress = downloadingProgress[track.id],
                    onPlayClick = { onPlayTrack(track, filteredTracks, "$selectedFilter Mix") },
                    onLikeClick = { onToggleLike(track) },
                    onDownloadClick = { onDownloadTrack(track) },
                    onAddToPlaylistClick = { onAddToPlaylist(track) }
                )
            }
        }
    }
}

/**
 * Tall rounded peeking hero card matching the reference home screen centerpiece (00:00–00:04).
 */
@Composable
private fun HeroCarouselCard(
    track: Track,
    isCurrent: Boolean,
    isPlaying: Boolean,
    onClick: () -> Unit
) {
    val accent = Color(track.accentHex)
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = EchoCardSurface,
        border = BorderStroke(
            width = 1.dp,
            color = if (isCurrent) EchoAccentBlue.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.12f)
        ),
        modifier = Modifier
            .width(284.dp)
            .height(332.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .testTag("home_hero_card_${track.id}")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            TrackArtwork(
                title = track.title,
                accentHex = track.accentHex,
                coverUrl = track.coverUrl,
                localCoverRes = track.localCoverRes,
                size = 332.dp,
                cornerRadius = 0.dp,
                modifier = Modifier.fillMaxSize()
            )
            // Atmospheric bottom gradient scrim so typography stays crisp on any cover art
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.42f to AmoledBlack.copy(alpha = 0.12f),
                            0.74f to AmoledBlack.copy(alpha = 0.72f),
                            1.0f to AmoledBlack.copy(alpha = 0.94f)
                        )
                    )
            )
            // Subtle top-left badge
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = AmoledBlack.copy(alpha = 0.56f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp)
            ) {
                Text(
                    text = "${track.language.uppercase()} • ${track.releaseYear}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            // Bottom title + artist + periwinkle play button
            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = track.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = track.artist,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.80f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Surface(
                    shape = CircleShape,
                    color = if (isCurrent && isPlaying) accent else EchoAccentBlue,
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = "Play ${track.title}",
                            tint = AmoledBlack,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Editorial section header with small rounded left thumbnail, tracked uppercase overline,
 * bold title, and trailing arrow — directly matching reference 00:01–00:05.
 */
@Composable
private fun ReferenceEditorialHeader(
    overline: String,
    title: String,
    accentHex: Long,
    @DrawableRes coverRes: Int? = null,
    icon: ImageVector? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onActionClick != null) Modifier.clickable(onClick = onActionClick) else Modifier)
            .padding(horizontal = 16.dp)
            .padding(bottom = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val accent = Color(accentHex)
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    Brush.linearGradient(listOf(accent.copy(alpha = 0.7f), EchoCardSurface))
                ),
            contentAlignment = Alignment.Center
        ) {
            when {
                coverRes != null -> {
                    Image(
                        painter = painterResource(id = coverRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                icon != null -> {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                else -> {
                    Icon(
                        imageVector = Icons.Filled.MusicNote,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = overline,
                style = MaterialTheme.typography.labelSmall,
                color = TextTertiary,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.9.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (onActionClick != null) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Explore $title",
                tint = TextSecondary,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun EditorialSquareCard(
    playlist: EditorialPlaylist,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(156.dp)
            .clickable(onClick = onClick)
            .testTag("editorial_playlist_${playlist.id}")
    ) {
        Box(
            modifier = Modifier
                .size(156.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(playlist.accentHex).copy(alpha = 0.85f), EchoCardSurface)
                    )
                )
        ) {
            TrackArtwork(
                title = playlist.title,
                accentHex = playlist.accentHex,
                localCoverRes = playlist.coverRes,
                size = 156.dp,
                cornerRadius = 16.dp,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.55f to AmoledBlack.copy(alpha = 0.18f),
                            1.0f to AmoledBlack.copy(alpha = 0.80f)
                        )
                    )
            )
            Surface(
                shape = CircleShape,
                color = EchoAccentBlue,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp)
                    .size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Open ${playlist.title}",
                        tint = AmoledBlack,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = playlist.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = playlist.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun LanguageSpotlightCard(
    title: String,
    nativeLabel: String,
    subtitle: String,
    accentHex: Long,
    secondaryHex: Long,
    coverRes: Int,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(152.dp)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(152.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.linearGradient(listOf(Color(accentHex), Color(secondaryHex), AmoledBlack))
                )
        ) {
            Image(
                painter = painterResource(id = coverRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(accentHex).copy(alpha = 0.42f),
                                AmoledBlack.copy(alpha = 0.30f),
                                AmoledBlack.copy(alpha = 0.85f)
                            )
                        )
                    )
            )
            Text(
                text = nativeLabel,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            )
            Surface(
                shape = CircleShape,
                color = EchoAccentBlue,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp)
                    .size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Play $title",
                        tint = AmoledBlack,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                maxLines = 2,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 12.dp, end = 50.dp, bottom = 12.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}
