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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.catalog.SpotifyMusicAppPlaylistsCatalog
import com.example.model.EditorialPlaylist
import com.example.model.UserPlaylist
import com.example.ui.components.TrackArtwork
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.EchoAccentBlue
import com.example.ui.theme.EchoBorderSubtle
import com.example.ui.theme.EchoCardSurface
import com.example.ui.theme.EchoPillSurface
import com.example.ui.theme.SurfaceOutline
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary

@Composable
fun LibraryScreen(
    displayName: String,
    photoUrl: String?,
    likedCount: Int,
    downloadedCount: Int,
    preferredLanguages: List<String>,
    userPlaylists: List<UserPlaylist>,
    curatedPlaylists: List<EditorialPlaylist> = emptyList(),
    onOpenProfile: () -> Unit,
    onOpenLikedSongs: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenLanguagePicker: () -> Unit,
    onOpenUserPlaylist: (UserPlaylist) -> Unit,
    onOpenEditorialPlaylist: (EditorialPlaylist) -> Unit = {},
    onCreatePlaylist: (String, String) -> Unit,
    onDeletePlaylist: (UserPlaylist) -> Unit,
    onOpenCountryPlaylist: (String) -> Unit = {},
    onCustomizePlayer: () -> Unit = {},
    onOpenHitsPlaylist: () -> Unit = {},
    bottomPadding: Dp
) {
    var selectedFilter by remember { mutableStateOf("All") }
    var sortAlphabetical by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }

    val displayedPlaylists = remember(userPlaylists, sortAlphabetical) {
        if (sortAlphabetical) userPlaylists.sortedBy { it.name.lowercase() } else userPlaylists
    }
    val displayedCurated = remember(curatedPlaylists, sortAlphabetical, selectedFilter) {
        val baseList = if (selectedFilter == "Spotify & Charts") {
            curatedPlaylists.filter {
                it.language.equals(SpotifyMusicAppPlaylistsCatalog.EDITORIAL_LANGUAGE_KEY, ignoreCase = true)
            }
        } else {
            curatedPlaylists
        }
        if (sortAlphabetical) baseList.sortedBy { it.title.lowercase() } else baseList
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(bottom = bottomPadding + 68.dp)
        ) {
            // Reference Library Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 18.dp, end = 10.dp, top = 12.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Library",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onOpenProfile,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("library_profile_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(EchoPillSurface),
                            contentAlignment = Alignment.Center
                        ) {
                            if (!photoUrl.isNullOrBlank()) {
                                AsyncImage(
                                    model = photoUrl,
                                    contentDescription = "Profile",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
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

            // Top Rounded-Rectangle Filter Pills (Reference 00:18)
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(listOf("All", "Spotify & Charts", "Playlists", "Downloaded", "Countries")) { filter ->
                        val isSelected = selectedFilter == filter
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) EchoAccentBlue else EchoCardSurface,
                            border = BorderStroke(1.dp, if (isSelected) EchoAccentBlue else EchoBorderSubtle),
                            modifier = Modifier
                                .height(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { selectedFilter = filter }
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

            // Reference 2-Column Dark Bordered Pill Quick Grid (00:18)
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        LibraryPillTile(
                            label = "Liked",
                            countBadge = if (likedCount > 0) "$likedCount" else null,
                            icon = Icons.Filled.Favorite,
                            iconTint = Color(0xFFFF6B9D),
                            onClick = onOpenLikedSongs,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_liked_songs_row")
                        )
                        LibraryPillTile(
                            label = "Downloaded",
                            countBadge = if (downloadedCount > 0) "$downloadedCount" else null,
                            icon = Icons.Filled.DownloadDone,
                            iconTint = EchoAccentBlue,
                            onClick = onOpenDownloads,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_downloads_row")
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        LibraryPillTile(
                            label = "India #1",
                            countBadge = "41",
                            icon = Icons.Filled.Public,
                            iconTint = Color(0xFFFF9933),
                            onClick = { onOpenCountryPlaylist("IN") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_india_world_row")
                        )
                        LibraryPillTile(
                            label = "Languages",
                            countBadge = "${preferredLanguages.size}",
                            icon = Icons.Filled.Translate,
                            iconTint = Color(0xFF4DD0E1),
                            onClick = onOpenLanguagePicker,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_languages_row")
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        LibraryPillTile(
                            label = "Player Style",
                            countBadge = null,
                            icon = Icons.Filled.Palette,
                            iconTint = Color(0xFFB388FF),
                            onClick = onCustomizePlayer,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_player_style_row")
                        )
                        LibraryPillTile(
                            label = "2025–26 Hits",
                            countBadge = null,
                            icon = Icons.Filled.LocalFireDepartment,
                            iconTint = Color(0xFFFF7043),
                            onClick = onOpenHitsPlaylist,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("library_hits_2025_row")
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Playlists Section Header + Sort Pill (Reference 00:18 "Playlists" + "Date added ^")
            if (selectedFilter == "All" || selectedFilter == "Playlists" || selectedFilter == "Spotify & Charts") {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Playlists",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = EchoCardSurface,
                            border = BorderStroke(1.dp, EchoBorderSubtle),
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { sortAlphabetical = !sortAlphabetical }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (sortAlphabetical) "A–Z" else "Date added",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = if (sortAlphabetical) Icons.Filled.KeyboardArrowDown else Icons.Filled.KeyboardArrowUp,
                                    contentDescription = "Sort playlists",
                                    tint = TextSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                if (displayedPlaylists.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = EchoCardSurface,
                            border = BorderStroke(1.dp, EchoBorderSubtle),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { showCreateDialog = true }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(EchoAccentBlue),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = null,
                                        tint = AmoledBlack,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Create custom playlist",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = "Mix songs from India & 40 other countries",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                } else {
                    items(displayedPlaylists, key = { it.id }) { playlist ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenUserPlaylist(playlist) }
                                .padding(horizontal = 16.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TrackArtwork(
                                title = playlist.name,
                                accentHex = playlist.coverColorHex,
                                size = 56.dp,
                                cornerRadius = 12.dp
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = playlist.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Your Playlist • ${playlist.trackIds.size} songs",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                            IconButton(
                                onClick = { onDeletePlaylist(playlist) },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Delete playlist",
                                    tint = TextTertiary
                                )
                            }
                        }
                    }
                }

                if (displayedCurated.isNotEmpty()) {
                    item {
                        Text(
                            text = "Curated Playlists (${displayedCurated.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 6.dp)
                        )
                    }
                    items(displayedCurated, key = { "lib_cur_${it.id}" }) { playlist ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenEditorialPlaylist(playlist) }
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                                .testTag("library_curated_${playlist.id}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TrackArtwork(
                                title = playlist.title,
                                accentHex = playlist.accentHex,
                                localCoverRes = playlist.coverRes,
                                size = 56.dp,
                                cornerRadius = 12.dp
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = playlist.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${playlist.language} • ${playlist.trackIds.size} songs",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Reference Rounded-Square Floating '+' FAB positioned neatly above the bottom floating dock
        FloatingActionButton(
            onClick = { showCreateDialog = true },
            shape = RoundedCornerShape(18.dp),
            containerColor = EchoAccentBlue,
            contentColor = AmoledBlack,
            elevation = FloatingActionButtonDefaults.elevation(8.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = bottomPadding + 10.dp)
                .size(56.dp)
                .testTag("library_create_playlist_button")
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Create new playlist",
                modifier = Modifier.size(26.dp)
            )
        }
    }

    if (showCreateDialog) {
        CreatePlaylistDialog(
            onConfirm = { name, desc ->
                onCreatePlaylist(name, desc)
                showCreateDialog = false
            },
            onDismiss = { showCreateDialog = false }
        )
    }
}

@Composable
private fun LibraryPillTile(
    label: String,
    countBadge: String?,
    icon: ImageVector,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = EchoCardSurface,
        border = BorderStroke(1.dp, EchoBorderSubtle),
        modifier = modifier
            .height(58.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(21.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (countBadge != null) {
                Text(
                    text = countBadge,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun CreatePlaylistDialog(
    onConfirm: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = EchoPillSurface,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Text(
                text = "Give your playlist a name",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(80) },
                    label = { Text("Playlist name") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = EchoAccentBlue,
                        unfocusedBorderColor = SurfaceOutline,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("playlist_name_input")
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it.take(200) },
                    label = { Text("Description (optional)") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = EchoAccentBlue,
                        unfocusedBorderColor = SurfaceOutline,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(name.trim(), description.trim()) },
                enabled = name.trim().isNotEmpty(),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = EchoAccentBlue,
                    contentColor = AmoledBlack
                ),
                modifier = Modifier.testTag("confirm_create_playlist_button")
            ) {
                Text("Create", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = TextSecondary)
            }
        }
    )
}
