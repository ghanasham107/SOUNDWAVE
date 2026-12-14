package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.DownloadForOffline
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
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

@Composable
fun PlaylistDetailScreen(
    title: String,
    subtitle: String,
    accentHex: Long,
    @DrawableRes coverRes: Int? = null,
    tracks: List<Track>,
    likedTrackIds: Set<String>,
    downloadedTrackIds: Set<String>,
    downloadingProgress: Map<String, Float>,
    playbackState: PlaybackState,
    onBack: () -> Unit,
    onPlayAll: (Boolean) -> Unit,
    onPausePlayback: () -> Unit = {},
    onDownloadAll: () -> Unit,
    onPlayTrack: (Track) -> Unit,
    onToggleLike: (Track) -> Unit,
    onDownloadTrack: (Track) -> Unit,
    onAddToPlaylist: (Track) -> Unit,
    bottomPadding: Dp
) {
    BackHandler(onBack = onBack)

    val accent = Color(accentHex)
    val isPlayingFromThisList = playbackState.isPlaying &&
        playbackState.queueTitle == title
    val allDownloaded = tracks.isNotEmpty() && tracks.all { it.id in downloadedTrackIds }

    val totalDurationLabel = remember(tracks) {
        val totalMinutes = (tracks.sumOf { it.durationMs } / 60_000L).coerceAtLeast(1L)
        val hours = totalMinutes / 60L
        val mins = totalMinutes % 60L
        if (hours > 0L) "${hours}h ${mins}m" else "${mins}m"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack),
        contentPadding = PaddingValues(bottom = bottomPadding)
    ) {
        // Atmospheric Gradient Header Fading Into Pure AMOLED Black (Reference 00:07 & 00:25)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to accent.copy(alpha = 0.58f),
                            0.55f to accent.copy(alpha = 0.20f),
                            1.0f to AmoledBlack
                        )
                    )
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Floating circular translucent back button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = AmoledBlack.copy(alpha = 0.48f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .clickable(onClick = onBack)
                                .testTag("playlist_back_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Centered Square Rounded Artwork
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        shadowElevation = 20.dp,
                        color = EchoCardSurface
                    ) {
                        TrackArtwork(
                            title = title,
                            accentHex = accentHex,
                            coverUrl = tracks.firstOrNull()?.coverUrl,
                            localCoverRes = coverRes ?: tracks.firstOrNull()?.localCoverRes,
                            size = 216.dp,
                            cornerRadius = 20.dp
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Centered Bold Title
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Centered Dark Rounded Pill Metadata Badge
                    Surface(
                        shape = CircleShape,
                        color = EchoPillSurface.copy(alpha = 0.86f),
                        border = BorderStroke(1.dp, EchoBorderSubtle)
                    ) {
                        Text(
                            text = "${tracks.size} songs • $totalDurationLabel",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Reference Expressive Action Bar: Wide Periwinkle Blue Play Pill + Tonal Pill Utilities
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left Tonal Pill: Save / Download All
                        Surface(
                            shape = RoundedCornerShape(26.dp),
                            color = EchoPillSurface,
                            border = BorderStroke(1.dp, EchoBorderSubtle),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .clickable(onClick = onDownloadAll)
                                .testTag("playlist_download_all_button")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (allDownloaded) Icons.Filled.DownloadDone else Icons.Filled.DownloadForOffline,
                                    contentDescription = "Save offline",
                                    tint = if (allDownloaded) EchoAccentBlue else TextPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (allDownloaded) "Saved" else "Save",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                            }
                        }

                        // Center Wide Periwinkle-Blue Play / Pause Pill (Reference 00:07 Signature)
                        Surface(
                            shape = RoundedCornerShape(28.dp),
                            color = EchoAccentBlue,
                            modifier = Modifier
                                .weight(1.45f)
                                .height(54.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .clickable {
                                    if (isPlayingFromThisList) onPausePlayback() else onPlayAll(false)
                                }
                                .testTag("playlist_play_fab")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isPlayingFromThisList) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (isPlayingFromThisList) "Pause" else "Play",
                                    tint = AmoledBlack,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isPlayingFromThisList) "Pause" else "Play",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = AmoledBlack
                                )
                            }
                        }

                        // Right Tonal Pill: Shuffle
                        Surface(
                            shape = RoundedCornerShape(26.dp),
                            color = EchoPillSurface,
                            border = BorderStroke(1.dp, EchoBorderSubtle),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .clickable { onPlayAll(true) }
                                .testTag("playlist_shuffle_button")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Shuffle,
                                    contentDescription = "Shuffle play",
                                    tint = TextPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Shuffle",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }

        if (tracks.isEmpty()) {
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
                            text = "No songs here yet",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Tap the heart or add-to-playlist icon on any song to build this list.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(tracks, key = { it.id }) { track ->
                TrackRow(
                    track = track,
                    isCurrentTrack = playbackState.currentTrack?.id == track.id,
                    isPlaying = playbackState.isPlaying,
                    isLiked = track.id in likedTrackIds,
                    isDownloaded = track.id in downloadedTrackIds,
                    downloadProgress = downloadingProgress[track.id],
                    onPlayClick = { onPlayTrack(track) },
                    onLikeClick = { onToggleLike(track) },
                    onDownloadClick = { onDownloadTrack(track) },
                    onAddToPlaylistClick = { onAddToPlaylist(track) }
                )
            }
        }
    }
}
