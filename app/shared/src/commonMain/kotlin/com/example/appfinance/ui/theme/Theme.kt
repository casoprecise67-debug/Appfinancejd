package com.example.appfinance.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    onPrimary = Color.White,
    primaryContainer = LightPurple,
    onPrimaryContainer = DarkNavy,
    secondary = LightPurple,
    onSecondary = DarkNavy,
    tertiary = DarkNavy,
    onTertiary = Color.White,
    background = BackgroundColor,
    onBackground = DarkText,
    surface = SurfaceColor,
    onSurface = DarkText,
    error = ExpenseRed,
    onError = Color.White
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        shapes = AppShapes,
        content = content
    )
}
