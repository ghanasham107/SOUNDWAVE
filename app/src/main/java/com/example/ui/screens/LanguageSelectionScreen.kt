package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.MusicLanguage
import com.example.model.SupportedLanguages
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.SoundWaveGreen
import com.example.ui.theme.SurfaceDark2
import com.example.ui.theme.SurfaceDark3
import com.example.ui.theme.SurfaceOutline
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LanguageSelectionScreen(
    initialSelection: List<String>,
    isOnboarding: Boolean,
    onConfirmSelection: (List<String>) -> Unit,
    onBack: (() -> Unit)? = null
) {
    if (!isOnboarding && onBack != null) {
        BackHandler(onBack = onBack)
    }

    val selected = remember(initialSelection) {
        mutableStateListOf<String>().apply {
            addAll(initialSelection.ifEmpty { listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu") })
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isOnboarding && onBack != null) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("language_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.choose_languages_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.choose_languages_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            // Quick preset chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                item {
                    PresetChip(
                        label = "All World & India (${SupportedLanguages.ALL.size})",
                        selected = selected.size == SupportedLanguages.ALL.size,
                        onClick = {
                            selected.clear()
                            selected.addAll(SupportedLanguages.ALL.map { it.name })
                        }
                    )
                }
                item {
                    PresetChip(
                        label = "World Countries",
                        selected = false,
                        onClick = {
                            selected.clear()
                            selected.addAll(SupportedLanguages.ALL.filter { !it.isIndianRegional }.map { it.name })
                        }
                    )
                }
                item {
                    PresetChip(
                        label = "South India + English",
                        selected = false,
                        onClick = {
                            selected.clear()
                            selected.addAll(listOf("Kannada", "Malayalam", "Tamil", "Telugu", "English", "Hindi"))
                        }
                    )
                }
                item {
                    PresetChip(
                        label = "All Indian Regional",
                        selected = false,
                        onClick = {
                            selected.clear()
                            selected.addAll(SupportedLanguages.ALL.filter { it.isIndianRegional }.map { it.name })
                        }
                    )
                }
            }

            // 2-Column Spotify-style colorful language cards
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 156.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 4.dp,
                    bottom = 112.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(SupportedLanguages.ALL, key = { it.id }) { lang ->
                    val isSelected = selected.any { it.equals(lang.name, ignoreCase = true) }
                    LanguageCard(
                        language = lang,
                        isSelected = isSelected,
                        onClick = {
                            if (isSelected) {
                                if (selected.size > 1) {
                                    selected.removeAll { it.equals(lang.name, ignoreCase = true) }
                                }
                            } else {
                                selected.add(lang.name)
                            }
                        }
                    )
                }
            }
        }

        // Bottom AMOLED gradient confirm bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, AmoledBlack.copy(alpha = 0.94f), AmoledBlack)
                    )
                )
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Button(
                onClick = { onConfirmSelection(selected.toList()) },
                enabled = selected.isNotEmpty(),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SoundWaveGreen,
                    contentColor = AmoledBlack
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("confirm_languages_button")
            ) {
                Text(
                    text = if (isOnboarding) {
                        "Start Listening (${selected.size} selected)"
                    } else {
                        "Save ${selected.size} Languages"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun PresetChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
        },
        shape = CircleShape,
        colors = FilterChipDefaults.filterChipColors(
            containerColor = SurfaceDark3,
            labelColor = TextPrimary,
            selectedContainerColor = SoundWaveGreen,
            selectedLabelColor = AmoledBlack
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = SurfaceOutline
        )
    )
}

@Composable
private fun LanguageCard(
    language: MusicLanguage,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val primary = Color(language.accentHex)
    val secondary = Color(language.secondaryHex)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("language_tile_${language.id.lowercase()}"),
        shape = RoundedCornerShape(14.dp),
        color = SurfaceDark2,
        border = if (isSelected) BorderStroke(2.dp, SoundWaveGreen) else BorderStroke(1.dp, SurfaceOutline.copy(alpha = 0.5f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            primary.copy(alpha = if (isSelected) 0.48f else 0.25f),
                            secondary.copy(alpha = 0.35f),
                            SurfaceDark2
                        )
                    )
                )
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Text(
                    text = language.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = language.nativeLabel,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.85f),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                text = language.tagline,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomStart)
            )

            if (isSelected) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "${language.name} selected",
                    tint = SoundWaveGreen,
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.TopEnd)
                )
            }
        }
    }
}
