package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = CyberGreen,
    onPrimary = Color.Black,
    primaryContainer = IndustrialDarkSurface,
    onPrimaryContainer = CyberGreen,
    secondary = NeonCyan,
    onSecondary = Color.Black,
    tertiary = ElectricAmber,
    background = IndustrialDarkBackground,
    onBackground = IndustrialTextPrimary,
    surface = IndustrialDarkSurface,
    onSurface = IndustrialTextPrimary,
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = IndustrialTextSecondary,
    error = DangerRed,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
