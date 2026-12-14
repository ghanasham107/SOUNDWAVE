package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.PlayerAccentPreset
import com.example.model.PlayerArtworkStyle
import com.example.model.PlayerBackgroundStyle
import com.example.model.PlayerControlStyle
import com.example.model.PlayerSeekbarStyle
import com.example.model.PlayerUiConfig
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.SoundWaveGreen
import com.example.ui.theme.SurfaceDark2
import com.example.ui.theme.SurfaceDark3
import com.example.ui.theme.SurfaceOutline
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerCustomizeSheet(
    config: PlayerUiConfig,
    trackAccentColor: Color,
    onUpdateConfig: (PlayerUiConfig) -> Unit,
    onDismiss: () -> Unit
) {
    val activeAccent = config.accentPreset.colorHex?.let { Color(it) } ?: trackAccentColor

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = SurfaceDark2,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = activeAccent,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Customize Player UI",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
                TextButton(
                    onClick = { onUpdateConfig(PlayerUiConfig()) },
                    modifier = Modifier.testTag("player_customize_reset")
                ) {
                    Icon(
                        imageVector = Icons.Filled.RestartAlt,
                        contentDescription = "Reset player theme",
                        tint = TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset", color = TextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 1. Background Theme
            SectionHeader("Background Theme")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(PlayerBackgroundStyle.entries) { style ->
                    val selected = config.backgroundStyle == style
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) activeAccent.copy(alpha = 0.18f) else SurfaceDark3,
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) activeAccent else SurfaceOutline
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onUpdateConfig(config.copy(backgroundStyle = style)) }
                            .testTag("player_bg_${style.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = style.label,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (selected) activeAccent else TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = style.description,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. Accent Color Swatches
            SectionHeader("Accent Color")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(PlayerAccentPreset.entries) { preset ->
                    val selected = config.accentPreset == preset
                    val swatchColor = preset.colorHex?.let { Color(it) } ?: trackAccentColor
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onUpdateConfig(config.copy(accentPreset = preset)) }
                            .padding(4.dp)
                            .testTag("player_accent_${preset.name.lowercase()}")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(
                                    if (preset == PlayerAccentPreset.DYNAMIC) {
                                        Brush.sweepGradient(
                                            listOf(
                                                SoundWaveGreen,
                                                Color(0xFF00E5FF),
                                                Color(0xFFFF6D00),
                                                Color(0xFFE040FB),
                                                SoundWaveGreen
                                            )
                                        )
                                    } else {
                                        Brush.linearGradient(listOf(swatchColor, swatchColor.copy(alpha = 0.78f)))
                                    }
                                )
                                .border(
                                    width = if (selected) 3.dp else 1.dp,
                                    color = if (selected) Color.White else SurfaceOutline,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "${preset.label} selected",
                                    tint = if (preset == PlayerAccentPreset.PURE_WHITE || preset == PlayerAccentPreset.PERIWINKLE_BLUE) AmoledBlack else Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = preset.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) activeAccent else TextSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Artwork Style
            SectionHeader("Artwork Frame")
            OptionPillRow(
                options = PlayerArtworkStyle.entries.map { it to it.label },
                selected = config.artworkStyle,
                accentColor = activeAccent,
                tagPrefix = "player_art_",
                onSelect = { onUpdateConfig(config.copy(artworkStyle = it)) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 4. Play Button Style
            SectionHeader("Play Button Shape")
            OptionPillRow(
                options = PlayerControlStyle.entries.map { it to it.label },
                selected = config.controlStyle,
                accentColor = activeAccent,
                tagPrefix = "player_ctrl_",
                onSelect = { onUpdateConfig(config.copy(controlStyle = it)) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 5. Progress Bar / Seekbar Style
            SectionHeader("Seekbar Style")
            OptionPillRow(
                options = PlayerSeekbarStyle.entries.map { it to it.label },
                selected = config.seekbarStyle,
                accentColor = activeAccent,
                tagPrefix = "player_seek_",
                onSelect = { onUpdateConfig(config.copy(seekbarStyle = it)) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 6. Toggles
            ToggleRow(
                title = "Live Audio Visualizer",
                subtitle = "Reactive neon frequency bars synced to playback",
                checked = config.showLiveVisualizer,
                accentColor = activeAccent,
                testTag = "player_toggle_visualizer",
                onCheckedChange = { onUpdateConfig(config.copy(showLiveVisualizer = it)) }
            )
            Spacer(modifier = Modifier.height(8.dp))
            ToggleRow(
                title = "Center Track Title & Artist",
                subtitle = "Switch between editorial centered or left-aligned",
                checked = config.centerTrackInfo,
                accentColor = activeAccent,
                testTag = "player_toggle_center_info",
                onCheckedChange = { onUpdateConfig(config.copy(centerTrackInfo = it)) }
            )
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = TextPrimary,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun <T : Enum<T>> OptionPillRow(
    options: List<Pair<T, String>>,
    selected: T,
    accentColor: Color,
    tagPrefix: String,
    onSelect: (T) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(options) { (item, label) ->
            val isSelected = item == selected
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) accentColor.copy(alpha = 0.2f) else SurfaceDark3,
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) accentColor else SurfaceOutline
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onSelect(item) }
                    .testTag("${tagPrefix}${item.name.lowercase()}")
            ) {
                Box(
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) accentColor else TextPrimary,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    accentColor: Color,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = AmoledBlack,
                checkedTrackColor = accentColor
            ),
            modifier = Modifier.testTag(testTag)
        )
    }
}
