package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.local.DownloadedTrackEntity
import com.example.model.Track
import com.example.player.PlaybackState
import com.example.ui.components.TrackArtwork
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.SoundWaveGreen
import com.example.ui.theme.SurfaceDark2
import com.example.ui.theme.SurfaceDark3
import com.example.ui.theme.SurfaceOutline
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.viewmodel.toTrack

@Composable
fun DownloadsScreen(
    downloads: List<DownloadedTrackEntity>,
    offlineModeEnabled: Boolean,
    recommendedOfflinePack: List<Track>,
    playbackState: PlaybackState,
    onToggleOfflineMode: (Boolean) -> Unit,
    onDownloadRecommendedPack: () -> Unit,
    onImportDeviceSongs: (List<Uri>) -> Unit,
    onPlayOfflineTrack: (Track, List<Track>) -> Unit,
    onRemoveDownload: (String, String) -> Unit,
    bottomPadding: Dp
) {
    val totalMb = downloads.sumOf { it.fileSizeBytes } / (1024.0 * 1024.0)
    val offlineTracks = downloads.map { it.toTrack() }
    val audioPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments()
    ) { uris ->
        if (uris.isNotEmpty()) onImportDeviceSongs(uris)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = bottomPadding)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = "Offline Downloads",
                    style = MaterialTheme.typography.headlineLarge,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Ad-Free Premium • ${downloads.size} songs • ${"%.1f".format(totalMb)} MB stored locally",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Offline Mode Toggle Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SurfaceDark2,
                    border = BorderStroke(1.dp, if (offlineModeEnabled) SoundWaveGreen else SurfaceOutline.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.WifiOff,
                            contentDescription = null,
                            tint = if (offlineModeEnabled) SoundWaveGreen else TextSecondary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Offline Mode",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "Play downloaded songs anywhere with zero data usage",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                        Switch(
                            checked = offlineModeEnabled,
                            onCheckedChange = onToggleOfflineMode,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = AmoledBlack,
                                checkedTrackColor = SoundWaveGreen
                            ),
                            modifier = Modifier.testTag("offline_mode_switch")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Action Row: Play All Offline + Download Language Starter Pack
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (offlineTracks.isNotEmpty()) {
                        Button(
                            onClick = { onPlayOfflineTrack(offlineTracks.first(), offlineTracks) },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SoundWaveGreen,
                                contentColor = AmoledBlack
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("play_all_offline_button")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Play Offline", fontWeight = FontWeight.Bold)
                        }
                    }

                    Button(
                        onClick = onDownloadRecommendedPack,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (offlineTracks.isEmpty()) SoundWaveGreen else SurfaceDark3,
                            contentColor = if (offlineTracks.isEmpty()) AmoledBlack else TextPrimary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("download_language_pack_button")
                    ) {
                        Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (offlineTracks.isEmpty()) "Download Top Hits" else "Sync More Hits",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Zero-permission Device Full-Song Importer (plays MP3/FLAC/M4A/WAV full length 0:00 to end offline)
                Button(
                    onClick = { audioPickerLauncher.launch(arrayOf("audio/*")) },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SurfaceDark3,
                        contentColor = TextPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("import_device_songs_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AudioFile,
                        contentDescription = null,
                        tint = SoundWaveGreen,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Import Full Songs from Device",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        if (downloads.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SurfaceDark2,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DownloadDone,
                            contentDescription = null,
                            tint = SoundWaveGreen,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No downloaded songs yet",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Tap \"Download Top Hits\" above or press the download icon next to any English or Indian regional song for instant ad-free offline listening.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        } else {
            items(downloads, key = { it.trackId }) { entity ->
                val track = entity.toTrack()
                val isCurrent = playbackState.currentTrack?.id == entity.trackId
                Surface(
                    onClick = { onPlayOfflineTrack(track, offlineTracks) },
                    color = AmoledBlack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("offline_track_${entity.trackId}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TrackArtwork(
                            title = entity.title,
                            accentHex = entity.accentHex,
                            coverUrl = entity.coverUrl,
                            size = 52.dp,
                            cornerRadius = 6.dp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = entity.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCurrent) SoundWaveGreen else TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.DownloadDone,
                                    contentDescription = null,
                                    tint = SoundWaveGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${entity.language} • ${entity.artist} • ${entity.qualityLabel}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        IconButton(
                            onClick = { onRemoveDownload(entity.trackId, entity.title) },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DeleteOutline,
                                contentDescription = "Delete offline download",
                                tint = TextTertiary
                            )
                        }
                    }
                }
            }
        }
    }
}
