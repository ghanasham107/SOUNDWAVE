package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.NorthWest
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.spotify.SpotifyConnectionStatus
import com.example.model.RecentPlayEntry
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

private data class BrowseCategoryTile(
    val title: String,
    val query: String,
    val startColor: Long,
    val endColor: Long,
    val icon: ImageVector
)

private val BROWSE_CATEGORIES = listOf(
    BrowseCategoryTile("India #1", "Hindi", 0xFFFF6D00, 0xFF8C1D40, Icons.Filled.Public),
    BrowseCategoryTile("Hits 2025–26", "2025", 0xFFE91E63, 0xFF6A1B9A, Icons.Filled.LocalFireDepartment),
    BrowseCategoryTile("K-Pop & Asia", "Korean", 0xFF00B8D4, 0xFF1A237E, Icons.Filled.Star),
    BrowseCategoryTile("Pop", "Pop", 0xFF1DB954, 0xFF004D40, Icons.Filled.MusicNote),
    BrowseCategoryTile("Hip-Hop & Rap", "Punjabi", 0xFFFF8F00, 0xFF4E342E, Icons.Filled.GraphicEq),
    BrowseCategoryTile("Phonk & Drift", "Phonk", 0xFF6200EA, 0xFF1B003A, Icons.Filled.Bolt),
    BrowseCategoryTile("Devotional", "Devotional", 0xFFD84315, 0xFF4A148C, Icons.Filled.SelfImprovement),
    BrowseCategoryTile("Latin & World", "Spanish", 0xFFD500F9, 0xFF311B92, Icons.Filled.Public),
    BrowseCategoryTile("South Indian", "Tamil", 0xFF00897B, 0xFF00251A, Icons.Filled.MusicNote),
    BrowseCategoryTile("Golden Oldies", "Classic", 0xFF3949AB, 0xFF1A237E, Icons.Filled.History)
)

@Composable
fun SearchScreen(
    query: String,
    searchResults: List<Track>,
    isSearching: Boolean,
    spotifyStatus: SpotifyConnectionStatus,
    recentlyPlayed: List<RecentPlayEntry>,
    recentSearches: List<String>,
    likedTrackIds: Set<String>,
    downloadedTrackIds: Set<String>,
    downloadingProgress: Map<String, Float>,
    playbackState: PlaybackState,
    onQueryChange: (String) -> Unit,
    onCommitSearchQuery: (String) -> Unit,
    onRemoveSearchHistory: (String) -> Unit,
    onClearSearchHistory: () -> Unit,
    onPlayRecentEntry: (RecentPlayEntry) -> Unit,
    onRemoveRecentPlay: (RecentPlayEntry) -> Unit,
    onClearMusicHistory: () -> Unit,
    onPlayTrack: (Track, List<Track>, String) -> Unit,
    onToggleLike: (Track) -> Unit,
    onDownloadTrack: (Track) -> Unit,
    onAddToPlaylist: (Track) -> Unit,
    bottomPadding: Dp
) {
    val focusManager = LocalFocusManager.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = bottomPadding)
    ) {
        // Sleek Reference Dark Pill Search Bar
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Search",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(1.dp, EchoBorderSubtle)
                    ) {
                        Text(
                            text = spotifyStatus.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = EchoAccentBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = EchoPillSurface,
                    border = BorderStroke(1.dp, EchoBorderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextField(
                        value = query,
                        onValueChange = onQueryChange,
                        placeholder = {
                            Text(
                                text = "Artists, Songs, Countries & More",
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = TextPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { onQueryChange("") }) {
                                    Icon(
                                        imageVector = Icons.Filled.Clear,
                                        contentDescription = "Clear search",
                                        tint = TextSecondary
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                if (query.isNotBlank()) {
                                    onCommitSearchQuery(query.trim())
                                }
                                focusManager.clearFocus()
                            }
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            cursorColor = EchoAccentBlue,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_input_field")
                    )
                }
            }
        }

        if (isSearching) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 44.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(color = EchoAccentBlue)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Searching full-length songs across 41 countries…",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        } else if (query.isNotBlank()) {
            item {
                Text(
                    text = "Results for \"$query\"",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
            if (searchResults.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = EchoCardSurface,
                        border = BorderStroke(1.dp, EchoBorderSubtle),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No matching songs found",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Try another song title, artist, country, or genre.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(searchResults, key = { it.id }) { track ->
                    TrackRow(
                        track = track,
                        isCurrentTrack = playbackState.currentTrack?.id == track.id,
                        isPlaying = playbackState.isPlaying,
                        isLiked = track.id in likedTrackIds,
                        isDownloaded = track.id in downloadedTrackIds,
                        downloadProgress = downloadingProgress[track.id],
                        onPlayClick = {
                            onCommitSearchQuery(query.trim())
                            onPlayTrack(track, searchResults, "Search Results")
                        },
                        onLikeClick = { onToggleLike(track) },
                        onDownloadClick = { onDownloadTrack(track) },
                        onAddToPlaylistClick = { onAddToPlaylist(track) }
                    )
                }
            }
        } else {
            // Recent Searches (Reference 00:22 style with clock, delete X, autofill arrow)
            if (recentSearches.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 8.dp, top = 4.dp, bottom = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Recent searches",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary
                        )
                        TextButton(
                            onClick = onClearSearchHistory,
                            modifier = Modifier.testTag("clear_search_history_button")
                        ) {
                            Text(
                                text = "Clear",
                                style = MaterialTheme.typography.labelMedium,
                                color = EchoAccentBlue
                            )
                        }
                    }
                }
                items(recentSearches.take(5), key = { "sq_$it" }) { pastQuery ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onQueryChange(pastQuery) }
                            .padding(start = 16.dp, end = 6.dp, top = 4.dp, bottom = 4.dp)
                            .testTag("recent_search_${pastQuery.lowercase().replace(" ", "_")}"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.History,
                            contentDescription = null,
                            tint = TextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = pastQuery,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { onRemoveSearchHistory(pastQuery) },
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Remove search",
                                tint = TextTertiary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = { onQueryChange(pastQuery) },
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NorthWest,
                                contentDescription = "Fill search query",
                                tint = TextSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Reference 2-Column Vivid Gradient Browse Grid (00:20)
            item {
                Text(
                    text = "Browse All",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 12.dp)
                )
            }

            val rows = BROWSE_CATEGORIES.chunked(2)
            items(rows) { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { cat ->
                        BrowseCategoryCard(
                            tile = cat,
                            onClick = {
                                onQueryChange(cat.query)
                                onCommitSearchQuery(cat.title)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Recent Listening History
            if (recentlyPlayed.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 8.dp, top = 18.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Listening history",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(
                            onClick = onClearMusicHistory,
                            modifier = Modifier.testTag("clear_music_history_button")
                        ) {
                            Text(
                                text = "Clear all",
                                style = MaterialTheme.typography.labelMedium,
                                color = EchoAccentBlue
                            )
                        }
                    }
                }
                items(recentlyPlayed.take(10), key = { "hist_${it.id.ifBlank { it.trackId }}" }) { entry ->
                    val isCurrent = playbackState.currentTrack?.id == entry.trackId
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPlayRecentEntry(entry) }
                            .padding(start = 16.dp, end = 6.dp, top = 7.dp, bottom = 7.dp)
                            .testTag("history_item_${entry.trackId}"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TrackArtwork(
                            title = entry.title,
                            accentHex = entry.accentHex,
                            coverUrl = entry.coverUrl,
                            size = 48.dp,
                            cornerRadius = 10.dp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = entry.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isCurrent) EchoAccentBlue else TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${entry.artist} • ${entry.language}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(
                            onClick = { onRemoveRecentPlay(entry) },
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Remove from music history",
                                tint = TextTertiary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BrowseCategoryCard(
    tile: BrowseCategoryTile,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = EchoCardSurface,
        modifier = modifier
            .height(102.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("search_browse_${tile.title.lowercase().replace(" ", "_")}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(Color(tile.startColor), Color(tile.endColor))
                    )
                )
                .padding(14.dp)
        ) {
            Icon(
                imageVector = tile.icon,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.22f),
                modifier = Modifier
                    .size(56.dp)
                    .align(Alignment.TopEnd)
            )
            Text(
                text = tile.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                letterSpacing = (-0.2).sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
    }
}
