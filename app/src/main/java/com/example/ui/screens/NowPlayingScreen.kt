package com.example.ui.screens

import android.content.Context
import android.media.AudioManager
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode as AnimRepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.automirrored.filled.VolumeDown
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.outlined.DownloadForOffline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.AudioQuality
import com.example.model.PlayerArtworkStyle
import com.example.model.PlayerBackgroundStyle
import com.example.model.PlayerControlStyle
import com.example.model.PlayerSeekbarStyle
import com.example.model.PlayerUiConfig
import com.example.model.RepeatMode
import com.example.model.Track
import com.example.player.PlaybackState
import com.example.ui.components.AnimatedEqualizerBars
import com.example.ui.components.PlayerCustomizeSheet
import com.example.ui.components.TrackArtwork
import com.example.ui.components.formatDuration
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.EchoBorderSubtle
import com.example.ui.theme.EchoCardSurface
import com.example.ui.theme.EchoPillSurface
import com.example.ui.theme.SurfaceDark2
import com.example.ui.theme.SurfaceDark3
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NowPlayingScreen(
    playbackState: PlaybackState,
    audioQuality: AudioQuality,
    playerUiConfig: PlayerUiConfig,
    isLiked: Boolean,
    isDownloaded: Boolean,
    downloadProgress: Float?,
    onUpdatePlayerUiConfig: (PlayerUiConfig) -> Unit,
    onDismiss: () -> Unit,
    onTogglePlayPause: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onSeekTo: (Long) -> Unit,
    onToggleShuffle: () -> Unit,
    onCycleRepeat: () -> Unit,
    onToggleLike: (Track) -> Unit,
    onDownloadTrack: (Track) -> Unit,
    onAddToPlaylist: (Track) -> Unit,
    onSelectQueueTrack: (Track) -> Unit
) {
    BackHandler(onBack = onDismiss)

    val context = LocalContext.current
    val track = playbackState.currentTrack ?: return
    val trackAccent = Color(track.accentHex)
    val accent = playerUiConfig.accentPreset.colorHex?.let { Color(it) } ?: trackAccent
    val deepTint = lerp(AmoledBlack, trackAccent, 0.26f)
    val midTint = lerp(AmoledBlack, trackAccent, 0.14f)
    val secondaryOrb = lerp(trackAccent, Color(0xFF7C4DFF), 0.45f)

    var showQueueSheet by remember { mutableStateOf(false) }
    var showCustomizeSheet by remember { mutableStateOf(false) }
    var showMoreOptionsSheet by remember { mutableStateOf(false) }

    var isScrubbing by remember { mutableStateOf(false) }
    var scrubPosition by remember { mutableFloatStateOf(0f) }

    // Real device media volume integration (matches reference 00:53–00:58 volume slider)
    val audioManager = remember(context) {
        context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    }
    val maxVolume = remember(audioManager) {
        audioManager?.getStreamMaxVolume(AudioManager.STREAM_MUSIC)?.coerceAtLeast(1) ?: 15
    }
    var volumeFraction by remember { mutableFloatStateOf(0.65f) }
    LaunchedEffect(track.id) {
        val currentVol = audioManager?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: (maxVolume / 2)
        volumeFraction = (currentVol.toFloat() / maxVolume.toFloat()).coerceIn(0f, 1f)
    }

    val durationMs = playbackState.durationMs.coerceAtLeast(1L)
    val currentSliderValue = if (isScrubbing) {
        scrubPosition
    } else {
        (playbackState.positionMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
    }

    val infiniteTransition = rememberInfiniteTransition(label = "player_fx")
    val vinylRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = LinearEasing),
            repeatMode = AnimRepeatMode.Restart
        ),
        label = "vinyl_spin"
    )
    val visualizerPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.283185f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = AnimRepeatMode.Restart
        ),
        label = "viz_phase"
    )

    val isFullBleed = playerUiConfig.artworkStyle == PlayerArtworkStyle.FULL_BLEED

    val backgroundModifier = when (playerUiConfig.backgroundStyle) {
        PlayerBackgroundStyle.AMOLED_PURE -> Modifier.background(AmoledBlack)
        PlayerBackgroundStyle.ALBUM_GLOW -> Modifier
            .background(AmoledBlack)
            .background(
                Brush.verticalGradient(
                    0.0f to deepTint,
                    0.50f to midTint,
                    0.88f to lerp(AmoledBlack, trackAccent, 0.08f),
                    1.0f to AmoledBlack
                )
            )
        PlayerBackgroundStyle.AURORA_MESH -> Modifier
            .background(AmoledBlack)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(accent.copy(alpha = 0.42f), Color.Transparent),
                        center = Offset(size.width * 0.18f, size.height * 0.22f),
                        radius = size.width * 0.85f
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(secondaryOrb.copy(alpha = 0.34f), Color.Transparent),
                        center = Offset(size.width * 0.85f, size.height * 0.56f),
                        radius = size.width * 0.78f
                    )
                )
            }
        PlayerBackgroundStyle.GLASS_CARD -> Modifier
            .background(AmoledBlack)
            .background(
                Brush.verticalGradient(
                    0.0f to lerp(AmoledBlack, accent, 0.28f),
                    0.55f to lerp(AmoledBlack, secondaryOrb, 0.14f),
                    1.0f to Color(0xFF0A0A0D)
                )
            )
        PlayerBackgroundStyle.VINYL_STAGE -> Modifier
            .background(Color(0xFF090707))
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.34f),
                            Color(0xFF1A120E).copy(alpha = 0.2f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.5f, size.height * 0.32f),
                        radius = size.width * 0.92f
                    )
                )
            }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .then(backgroundModifier)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = {}
            )
    ) {
        // Immersive Full-Bleed Upper Artwork Backdrop (Reference 00:53–01:08)
        if (isFullBleed) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.56f)
                    .align(Alignment.TopCenter)
            ) {
                when {
                    !track.coverUrl.isNullOrBlank() -> {
                        AsyncImage(
                            model = track.coverUrl,
                            contentDescription = "${track.title} full cover art",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    track.localCoverRes != null -> {
                        Image(
                            painter = painterResource(id = track.localCoverRes),
                            contentDescription = "${track.title} full cover art",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    else -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.linearGradient(
                                        listOf(trackAccent.copy(alpha = 0.85f), deepTint, AmoledBlack)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.MusicNote,
                                contentDescription = null,
                                tint = Color.White.copy(alpha = 0.28f),
                                modifier = Modifier.size(120.dp)
                            )
                        }
                    }
                }
                // Top scrim for clean status bar & pill contrast + bottom lush fade into control deck
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to AmoledBlack.copy(alpha = 0.55f),
                                0.24f to Color.Transparent,
                                0.62f to Color.Transparent,
                                0.86f to deepTint.copy(alpha = 0.78f),
                                1.0f to deepTint
                            )
                        )
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 22.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Reference Bar: Collapse | Translucent Segmented Pill (Song • Flow • Style) | More
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = CircleShape,
                    color = AmoledBlack.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onDismiss)
                        .testTag("now_playing_collapse_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Minimize player",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }

                // Reference Top Floating Segmented Pill
                Surface(
                    shape = CircleShape,
                    color = AmoledBlack.copy(alpha = 0.46f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f))
                ) {
                    Row(
                        modifier = Modifier.padding(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        TopModePillTab(
                            label = "Song",
                            icon = Icons.Filled.MusicNote,
                            selected = !playerUiConfig.showLiveVisualizer,
                            onClick = {
                                if (playerUiConfig.showLiveVisualizer) {
                                    onUpdatePlayerUiConfig(playerUiConfig.copy(showLiveVisualizer = false))
                                }
                            }
                        )
                        TopModePillTab(
                            label = "Flow",
                            icon = Icons.Filled.AutoAwesome,
                            selected = playerUiConfig.showLiveVisualizer,
                            onClick = {
                                onUpdatePlayerUiConfig(
                                    playerUiConfig.copy(showLiveVisualizer = !playerUiConfig.showLiveVisualizer)
                                )
                            }
                        )
                        TopModePillTab(
                            label = "Style",
                            icon = Icons.Filled.Palette,
                            selected = false,
                            onClick = { showCustomizeSheet = true },
                            testTagName = "now_playing_customize_button"
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = AmoledBlack.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .clickable { showMoreOptionsSheet = true }
                        .testTag("now_playing_more_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.MoreHoriz,
                            contentDescription = "Track options",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            if (isFullBleed) {
                Spacer(modifier = Modifier.weight(1f))
            } else {
                Spacer(modifier = Modifier.weight(0.45f))
                CustomizablePlayerArtwork(
                    track = track,
                    artworkStyle = playerUiConfig.artworkStyle,
                    accentColor = accent,
                    rotationDegrees = if (playbackState.isPlaying) vinylRotation else 0f
                )
                Spacer(modifier = Modifier.weight(0.45f))
            }

            // Optional Live Audio Visualizer (toggled via 'Flow' or Customize Sheet)
            if (playerUiConfig.showLiveVisualizer) {
                LivePlayerVisualizer(
                    isPlaying = playbackState.isPlaying,
                    phase = visualizerPhase,
                    accentColor = accent,
                    seed = track.id.hashCode(),
                    modifier = Modifier
                        .fillMaxWidth(0.84f)
                        .height(26.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            // Controls Deck (optionally wrapped in frosted studio card)
            val controlsContent: @Composable () -> Unit = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Track Title + Artist + Quick Like & Playlist Buttons
                    if (playerUiConfig.centerTrackInfo) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = track.title,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "${track.artist} • ${track.language}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.72f),
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = track.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "${track.artist} • ${track.language}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.White.copy(alpha = 0.72f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.10f),
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .clickable { onToggleLike(track) }
                                    .testTag("now_playing_like_button")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                        contentDescription = if (isLiked) "Unlike song" else "Like song",
                                        tint = if (isLiked) accent else Color.White,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Customizable Seekbar
                    CustomizableSeekbar(
                        style = playerUiConfig.seekbarStyle,
                        progress = currentSliderValue,
                        accentColor = accent,
                        trackSeed = track.id.hashCode(),
                        onScrub = { frac ->
                            isScrubbing = true
                            scrubPosition = frac
                        },
                        onScrubFinished = { frac ->
                            onSeekTo((frac * durationMs).toLong())
                            isScrubbing = false
                        }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = formatDuration((currentSliderValue * durationMs).toLong()),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.70f)
                        )
                        Text(
                            text = formatDuration(durationMs),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.70f)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Bold Expressive Transport Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = onToggleShuffle,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("now_playing_shuffle_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shuffle,
                                contentDescription = "Toggle shuffle",
                                tint = if (playbackState.shuffleEnabled) accent else Color.White.copy(alpha = 0.65f),
                                modifier = Modifier.size(23.dp)
                            )
                        }

                        IconButton(
                            onClick = onPrevious,
                            modifier = Modifier
                                .size(54.dp)
                                .testTag("now_playing_prev_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SkipPrevious,
                                contentDescription = "Previous song",
                                tint = Color.White,
                                modifier = Modifier.size(40.dp)
                            )
                        }

                        CustomizablePlayPauseButton(
                            style = playerUiConfig.controlStyle,
                            accentColor = accent,
                            isPlaying = playbackState.isPlaying,
                            isBuffering = playbackState.isBuffering,
                            onClick = onTogglePlayPause
                        )

                        IconButton(
                            onClick = onNext,
                            modifier = Modifier
                                .size(54.dp)
                                .testTag("now_playing_next_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SkipNext,
                                contentDescription = "Next song",
                                tint = Color.White,
                                modifier = Modifier.size(40.dp)
                            )
                        }

                        IconButton(
                            onClick = onCycleRepeat,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("now_playing_repeat_button")
                        ) {
                            val icon = if (playbackState.repeatMode == RepeatMode.ONE) {
                                Icons.Filled.RepeatOne
                            } else {
                                Icons.Filled.Repeat
                            }
                            val tint = if (playbackState.repeatMode == RepeatMode.OFF) {
                                Color.White.copy(alpha = 0.65f)
                            } else {
                                accent
                            }
                            Icon(
                                imageVector = icon,
                                contentDescription = "Cycle repeat mode",
                                tint = tint,
                                modifier = Modifier.size(23.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Reference Real Media Volume Slider (00:53–00:58)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeDown,
                            contentDescription = "Lower volume",
                            tint = Color.White.copy(alpha = 0.68f),
                            modifier = Modifier.size(20.dp)
                        )
                        Slider(
                            value = volumeFraction,
                            onValueChange = { newVal ->
                                volumeFraction = newVal
                                val target = (newVal * maxVolume).roundToInt().coerceIn(0, maxVolume)
                                audioManager?.setStreamVolume(AudioManager.STREAM_MUSIC, target, 0)
                            },
                            colors = SliderDefaults.colors(
                                thumbColor = Color.White,
                                activeTrackColor = Color.White.copy(alpha = 0.85f),
                                inactiveTrackColor = Color.White.copy(alpha = 0.22f)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 6.dp)
                                .testTag("now_playing_volume_slider")
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Raise volume",
                            tint = Color.White.copy(alpha = 0.68f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (playerUiConfig.backgroundStyle == PlayerBackgroundStyle.GLASS_CARD) {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = EchoPillSurface.copy(alpha = 0.88f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                        controlsContent()
                    }
                }
            } else {
                controlsContent()
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Reference Bottom Utility Bar: Queue | Quality & Style Center Pill | Download & Add Playlist
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = { showQueueSheet = true },
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("now_playing_queue_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.QueueMusic,
                        contentDescription = "Open queue",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { showCustomizeSheet = true }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (playbackState.isPlayingOfflineFile) Icons.Filled.DownloadDone else Icons.Filled.GraphicEq,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when {
                                playbackState.isPlayingOfflineFile -> "Offline • ${audioQuality.label}"
                                playbackState.isFullLength -> "Full Song • ${audioQuality.label}"
                                else -> "Studio • ${audioQuality.label}"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { onDownloadTrack(track) },
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("now_playing_download_button")
                    ) {
                        when {
                            downloadProgress != null -> {
                                CircularProgressIndicator(
                                    progress = { downloadProgress },
                                    modifier = Modifier.size(20.dp),
                                    color = accent,
                                    strokeWidth = 2.dp
                                )
                            }
                            isDownloaded -> {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Downloaded offline",
                                    tint = accent,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            else -> {
                                Icon(
                                    imageVector = Icons.Outlined.DownloadForOffline,
                                    contentDescription = "Download song offline",
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = { onAddToPlaylist(track) },
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("now_playing_add_playlist")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlaylistAdd,
                            contentDescription = "Add to playlist",
                            tint = Color.White,
                            modifier = Modifier.size(23.dp)
                        )
                    }
                }
            }
        }
    }

    if (showCustomizeSheet) {
        PlayerCustomizeSheet(
            config = playerUiConfig,
            trackAccentColor = trackAccent,
            onUpdateConfig = onUpdatePlayerUiConfig,
            onDismiss = { showCustomizeSheet = false }
        )
    }

    // Reference-Style Track More Options Bottom Sheet (00:58)
    if (showMoreOptionsSheet) {
        ModalBottomSheet(
            onDismissRequest = { showMoreOptionsSheet = false },
            containerColor = EchoPillSurface,
            contentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TrackArtwork(
                        title = track.title,
                        accentHex = track.accentHex,
                        coverUrl = track.coverUrl,
                        localCoverRes = track.localCoverRes,
                        size = 50.dp,
                        cornerRadius = 10.dp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = track.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${track.artist} • ${track.language}",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))

                PlayerActionSheetRow(
                    icon = Icons.Filled.Palette,
                    label = "Customize Player UI",
                    tint = accent,
                    onClick = {
                        showMoreOptionsSheet = false
                        showCustomizeSheet = true
                    }
                )
                PlayerActionSheetRow(
                    icon = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    label = if (isLiked) "Remove from Liked Songs" else "Add to Liked Songs",
                    tint = if (isLiked) accent else TextPrimary,
                    onClick = {
                        onToggleLike(track)
                        showMoreOptionsSheet = false
                    }
                )
                PlayerActionSheetRow(
                    icon = Icons.Filled.PlaylistAdd,
                    label = "Add to Playlist",
                    tint = TextPrimary,
                    onClick = {
                        showMoreOptionsSheet = false
                        onAddToPlaylist(track)
                    }
                )
                PlayerActionSheetRow(
                    icon = if (isDownloaded) Icons.Filled.CheckCircle else Icons.Outlined.DownloadForOffline,
                    label = if (isDownloaded) "Saved for Offline Playback" else "Download Offline",
                    tint = if (isDownloaded) accent else TextPrimary,
                    onClick = {
                        onDownloadTrack(track)
                        showMoreOptionsSheet = false
                    }
                )
                PlayerActionSheetRow(
                    icon = Icons.AutoMirrored.Filled.QueueMusic,
                    label = "View Queue (${playbackState.queue.size} songs)",
                    tint = TextPrimary,
                    onClick = {
                        showMoreOptionsSheet = false
                        showQueueSheet = true
                    }
                )
            }
        }
    }

    // Reference-Style Continue Playing / Queue Bottom Sheet (01:02)
    if (showQueueSheet) {
        ModalBottomSheet(
            onDismissRequest = { showQueueSheet = false },
            containerColor = EchoPillSurface,
            contentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp)
            ) {
                Text(
                    text = "Continue Playing",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = playbackState.queueTitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Quick Queue Action Pills (Shuffle / Repeat / Download) matching reference 01:02
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QueueQuickPill(
                        label = "Shuffle",
                        icon = Icons.Filled.Shuffle,
                        active = playbackState.shuffleEnabled,
                        accent = accent,
                        onClick = onToggleShuffle,
                        modifier = Modifier.weight(1f)
                    )
                    QueueQuickPill(
                        label = when (playbackState.repeatMode) {
                            RepeatMode.ONE -> "Repeat 1"
                            RepeatMode.ALL -> "Repeat All"
                            RepeatMode.OFF -> "Repeat"
                        },
                        icon = if (playbackState.repeatMode == RepeatMode.ONE) Icons.Filled.RepeatOne else Icons.Filled.Repeat,
                        active = playbackState.repeatMode != RepeatMode.OFF,
                        accent = accent,
                        onClick = onCycleRepeat,
                        modifier = Modifier.weight(1f)
                    )
                    QueueQuickPill(
                        label = if (isDownloaded) "Saved" else "Save",
                        icon = if (isDownloaded) Icons.Filled.DownloadDone else Icons.Outlined.DownloadForOffline,
                        active = isDownloaded,
                        accent = accent,
                        onClick = { onDownloadTrack(track) },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(playbackState.queue) { idx, qTrack ->
                        val active = idx == playbackState.currentIndex
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (active) SurfaceDark3 else Color.Transparent)
                                .clickable {
                                    onSelectQueueTrack(qTrack)
                                    showQueueSheet = false
                                }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TrackArtwork(
                                title = qTrack.title,
                                accentHex = qTrack.accentHex,
                                coverUrl = qTrack.coverUrl,
                                localCoverRes = qTrack.localCoverRes,
                                size = 44.dp,
                                cornerRadius = 10.dp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = qTrack.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (active) accent else TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${qTrack.artist} • ${qTrack.language}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (active) {
                                AnimatedEqualizerBars(isPlaying = playbackState.isPlaying, color = accent)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopModePillTab(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    testTagName: String? = null
) {
    Surface(
        shape = CircleShape,
        color = if (selected) Color.White.copy(alpha = 0.22f) else Color.Transparent,
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .then(if (testTagName != null) Modifier.testTag(testTagName) else Modifier)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = Color.White
            )
        }
    }
}

@Composable
private fun PlayerActionSheetRow(
    icon: ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = EchoCardSurface,
        border = BorderStroke(1.dp, EchoBorderSubtle),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun QueueQuickPill(
    label: String,
    icon: ImageVector,
    active: Boolean,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (active) accent.copy(alpha = 0.20f) else EchoCardSurface,
        border = BorderStroke(1.dp, if (active) accent else EchoBorderSubtle),
        modifier = modifier
            .height(44.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (active) accent else TextPrimary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (active) accent else TextPrimary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun CustomizablePlayerArtwork(
    track: Track,
    artworkStyle: PlayerArtworkStyle,
    accentColor: Color,
    rotationDegrees: Float
) {
    when (artworkStyle) {
        PlayerArtworkStyle.FULL_BLEED, PlayerArtworkStyle.ROUNDED -> {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.84f)
                    .aspectRatio(1f),
                shape = RoundedCornerShape(22.dp),
                shadowElevation = 24.dp,
                color = SurfaceDark2
            ) {
                TrackArtwork(
                    title = track.title,
                    accentHex = track.accentHex,
                    coverUrl = track.coverUrl,
                    localCoverRes = track.localCoverRes,
                    size = 320.dp,
                    cornerRadius = 22.dp,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        PlayerArtworkStyle.SHARP_EDITORIAL -> {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.84f)
                    .aspectRatio(1f),
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.65f)),
                shadowElevation = 20.dp,
                color = SurfaceDark2
            ) {
                TrackArtwork(
                    title = track.title,
                    accentHex = track.accentHex,
                    coverUrl = track.coverUrl,
                    localCoverRes = track.localCoverRes,
                    size = 320.dp,
                    cornerRadius = 6.dp,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        PlayerArtworkStyle.CIRCLE_GLOW -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.80f)
                    .aspectRatio(1f)
                    .drawBehind {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(accentColor.copy(alpha = 0.45f), Color.Transparent),
                                radius = size.minDimension * 0.60f
                            )
                        )
                    }
                    .padding(14.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .border(2.5.dp, accentColor, CircleShape)
                ) {
                    TrackArtwork(
                        title = track.title,
                        accentHex = track.accentHex,
                        coverUrl = track.coverUrl,
                        localCoverRes = track.localCoverRes,
                        size = 300.dp,
                        cornerRadius = 160.dp,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        PlayerArtworkStyle.VINYL_DISC -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.82f)
                    .aspectRatio(1f)
                    .graphicsLayer { rotationZ = rotationDegrees },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val radius = size.minDimension / 2f
                    drawCircle(color = Color(0xFF141416), radius = radius)
                    for (ring in 1..6) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.06f),
                            radius = radius * (0.94f - ring * 0.065f),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f)
                        )
                    }
                    drawCircle(
                        color = accentColor.copy(alpha = 0.45f),
                        radius = radius * 0.98f,
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f)
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize(0.62f)
                        .clip(CircleShape)
                        .border(2.dp, Color.Black, CircleShape)
                ) {
                    TrackArtwork(
                        title = track.title,
                        accentHex = track.accentHex,
                        coverUrl = track.coverUrl,
                        localCoverRes = track.localCoverRes,
                        size = 200.dp,
                        cornerRadius = 100.dp,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(AmoledBlack)
                        .border(2.dp, accentColor, CircleShape)
                )
            }
        }
    }
}

@Composable
private fun LivePlayerVisualizer(
    isPlaying: Boolean,
    phase: Float,
    accentColor: Color,
    seed: Int,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val barCount = 24
        val gap = size.width / (barCount * 2f)
        val barWidth = (size.width - gap * (barCount - 1)) / barCount
        for (i in 0 until barCount) {
            val baseHeight = if (isPlaying) {
                val wave = sin(phase + i * 0.55f + (seed % 7) * 0.3f) * 0.5f + 0.5f
                val secondary = sin(phase * 1.7f - i * 0.35f) * 0.5f + 0.5f
                (0.18f + 0.82f * (wave * 0.65f + secondary * 0.35f)).coerceIn(0.15f, 1f)
            } else {
                0.18f
            }
            val barH = size.height * baseHeight
            val x = i * (barWidth + gap)
            val y = (size.height - barH) / 2f
            drawRoundRect(
                color = accentColor.copy(alpha = if (isPlaying) 0.88f else 0.32f),
                topLeft = Offset(x, y),
                size = Size(barWidth, barH),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
        }
    }
}

@Composable
private fun CustomizableSeekbar(
    style: PlayerSeekbarStyle,
    progress: Float,
    accentColor: Color,
    trackSeed: Int,
    onScrub: (Float) -> Unit,
    onScrubFinished: (Float) -> Unit
) {
    when (style) {
        PlayerSeekbarStyle.CLASSIC_SLIDER -> {
            Slider(
                value = progress,
                onValueChange = onScrub,
                onValueChangeFinished = { onScrubFinished(progress) },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White,
                    inactiveTrackColor = Color.White.copy(alpha = 0.24f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("now_playing_seekbar")
            )
        }

        PlayerSeekbarStyle.THICK_PILL -> {
            var lastFrac by remember(progress) { mutableFloatStateOf(progress) }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp)
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            val frac = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                            lastFrac = frac
                            onScrub(frac)
                            onScrubFinished(frac)
                        }
                    }
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onHorizontalDrag = { change, _ ->
                                val frac = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                                lastFrac = frac
                                onScrub(frac)
                            },
                            onDragEnd = { onScrubFinished(lastFrac) }
                        )
                    }
                    .testTag("now_playing_seekbar"),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                ) {
                    val radius = CornerRadius(size.height / 2f, size.height / 2f)
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.22f),
                        size = size,
                        cornerRadius = radius
                    )
                    drawRoundRect(
                        color = accentColor,
                        size = Size(size.width * progress.coerceIn(0f, 1f), size.height),
                        cornerRadius = radius
                    )
                }
            }
        }

        PlayerSeekbarStyle.WAVEFORM -> {
            val barAmplitudes = remember(trackSeed) {
                List(42) { idx ->
                    val raw = abs(sin((idx + 1) * 0.62f + (trackSeed % 13) * 0.41f))
                    (0.24f + 0.76f * raw.toFloat()).coerceIn(0.22f, 1f)
                }
            }
            var lastFrac by remember(progress) { mutableFloatStateOf(progress) }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            val frac = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                            lastFrac = frac
                            onScrub(frac)
                            onScrubFinished(frac)
                        }
                    }
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onHorizontalDrag = { change, _ ->
                                val frac = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                                lastFrac = frac
                                onScrub(frac)
                            },
                            onDragEnd = { onScrubFinished(lastFrac) }
                        )
                    }
                    .testTag("now_playing_seekbar"),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp)
                ) {
                    val count = barAmplitudes.size
                    val spacing = 3.dp.toPx()
                    val barW = ((size.width - spacing * (count - 1)) / count).coerceAtLeast(2f)
                    val activeCutoff = (progress * count).toInt()
                    barAmplitudes.forEachIndexed { idx, amp ->
                        val h = size.height * amp
                        val x = idx * (barW + spacing)
                        val y = (size.height - h) / 2f
                        drawRoundRect(
                            color = if (idx <= activeCutoff) accentColor else Color.White.copy(alpha = 0.24f),
                            topLeft = Offset(x, y),
                            size = Size(barW, h),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomizablePlayPauseButton(
    style: PlayerControlStyle,
    accentColor: Color,
    isPlaying: Boolean,
    isBuffering: Boolean,
    onClick: () -> Unit
) {
    val shape = when (style) {
        PlayerControlStyle.CLASSIC_CIRCLE, PlayerControlStyle.NEON_OUTLINE -> CircleShape
        PlayerControlStyle.SQUIRCLE -> RoundedCornerShape(22.dp)
        PlayerControlStyle.PILL_WIDE -> CircleShape
    }
    val containerColor = when (style) {
        PlayerControlStyle.NEON_OUTLINE -> accentColor.copy(alpha = 0.16f)
        PlayerControlStyle.PILL_WIDE -> accentColor
        else -> Color.White
    }
    val iconTint = when (style) {
        PlayerControlStyle.NEON_OUTLINE -> accentColor
        else -> AmoledBlack
    }
    val border = if (style == PlayerControlStyle.NEON_OUTLINE) {
        BorderStroke(2.5.dp, accentColor)
    } else {
        null
    }
    val sizeModifier = if (style == PlayerControlStyle.PILL_WIDE) {
        Modifier.width(96.dp).height(64.dp)
    } else {
        Modifier.size(70.dp)
    }

    Surface(
        onClick = onClick,
        shape = shape,
        color = containerColor,
        border = border,
        modifier = sizeModifier.testTag("now_playing_play_pause_button")
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (isBuffering) {
                CircularProgressIndicator(
                    modifier = Modifier.size(28.dp),
                    color = iconTint,
                    strokeWidth = 3.dp
                )
            } else {
                Icon(
                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = iconTint,
                    modifier = Modifier.size(40.dp)
                )
            }
        }
    }
}
