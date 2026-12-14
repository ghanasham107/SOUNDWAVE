package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SoundWaveAmoledColorScheme = darkColorScheme(
    primary = EchoAccentBlue,
    onPrimary = AmoledBlack,
    primaryContainer = EchoAccentBlueDark,
    onPrimaryContainer = TextPrimary,
    secondary = EchoAccentBlueDeep,
    onSecondary = AmoledBlack,
    secondaryContainer = EchoActivePill,
    onSecondaryContainer = TextPrimary,
    tertiary = SoundWaveGreen,
    onTertiary = AmoledBlack,
    background = AmoledBlack,
    onBackground = TextPrimary,
    surface = AmoledBlack,
    onSurface = TextPrimary,
    surfaceVariant = EchoCardSurface,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = AmoledBlack,
    surfaceContainerLow = SurfaceDark1,
    surfaceContainer = EchoCardSurface,
    surfaceContainerHigh = EchoPillSurface,
    surfaceContainerHighest = SurfaceDark4,
    outline = EchoBorderSubtle,
    outlineVariant = SurfaceDark3,
    error = ErrorRed,
    onError = TextPrimary
)

private val SoundWaveShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun SoundWaveTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SoundWaveAmoledColorScheme,
        typography = SoundWaveTypography,
        shapes = SoundWaveShapes,
        content = content
    )
}
