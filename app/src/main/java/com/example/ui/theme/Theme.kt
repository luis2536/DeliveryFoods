package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CintropeCyberColorScheme = darkColorScheme(
    primary = NeonGreen,
    onPrimary = TextOnNeon,
    primaryContainer = NeonGreenContainer,
    onPrimaryContainer = NeonGreenOnContainer,
    secondary = CyberCyan,
    onSecondary = TextOnNeon,
    secondaryContainer = CyberCyanContainer,
    onSecondaryContainer = CyberCyan,
    tertiary = CyberPurple,
    onTertiary = TextPrimary,
    tertiaryContainer = CyberPurpleContainer,
    onTertiaryContainer = CyberPurple,
    background = CyberNight,
    onBackground = TextPrimary,
    surface = CyberSurface,
    onSurface = TextPrimary,
    surfaceVariant = CyberSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = CyberBorder,
    outlineVariant = CyberCard,
    error = CyberCrimson,
    onError = TextPrimary,
    errorContainer = CyberCrimsonContainer,
    onErrorContainer = CyberCrimson
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CintropeCyberColorScheme,
        typography = Typography,
        content = content
    )
}
