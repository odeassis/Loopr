package com.nulltri.patient.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

private val LightColors = lightColorScheme(
    primary = Color(0xFF285440),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE3EECF),
    onPrimaryContainer = Color(0xFF263E2A),
    background = Color(0xFFF8F7F0),
    onBackground = Color(0xFF232B23),
    surface = Color(0xFFF8F7F0),
    onSurface = Color(0xFF232B23),
    surfaceContainer = Color(0xFFEFEEE4),
    surfaceContainerLow = Color(0xFFFFFEF8),
    surfaceVariant = Color(0xFFE7E9DD),
    onSurfaceVariant = Color(0xFF4D5B4C),
    outlineVariant = Color(0xFFD3D9CA),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB6DDBB),
    onPrimary = Color(0xFF153423),
    primaryContainer = Color(0xFF344D35),
    onPrimaryContainer = Color(0xFFDEEDCB),
    background = Color(0xFF141B17),
    onBackground = Color(0xFFE9EBDE),
    surface = Color(0xFF141B17),
    onSurface = Color(0xFFE9EBDE),
    surfaceContainer = Color(0xFF202A23),
    surfaceContainerLow = Color(0xFF1B241E),
    surfaceVariant = Color(0xFF303D33),
    onSurfaceVariant = Color(0xFFC3CDBF),
    outlineVariant = Color(0xFF425045),
)

private val DefaultTypography = Typography()
private val NulltriTypography = Typography(
    displaySmall = DefaultTypography.displaySmall.copy(fontFamily = FontFamily.Serif),
    headlineMedium = DefaultTypography.headlineMedium.copy(fontFamily = FontFamily.Serif),
    titleMedium = DefaultTypography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
)

@Composable
internal fun NulltriTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = NulltriTypography,
        content = content,
    )
}
