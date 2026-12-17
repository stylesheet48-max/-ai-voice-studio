package com.stylesheet48.aivoicestudio.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PremiumLightColors = lightColorScheme(
    primary = Color(0xFF2563EB),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDBEAFE),
    onPrimaryContainer = Color(0xFF102A56),
    secondary = Color(0xFF0D9488),
    onSecondary = Color.White,
    tertiary = Color(0xFF7C3AED),
    background = Color(0xFFF5F8FF),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF172033),
    onSurfaceVariant = Color(0xFF64748B)
)

@Composable
fun AIVoiceStudioTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PremiumLightColors,
        content = content
    )
}
