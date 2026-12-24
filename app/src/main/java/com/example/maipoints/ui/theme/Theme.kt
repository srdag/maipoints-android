package com.example.maipoints.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    background = Ice,
    onBackground = Navy,
    surface = Color.White,
    onSurface = Navy,
    onSurfaceVariant = Slate,
    outlineVariant = LightSlate,
    error = ErrorRed,
)

internal val ColorScheme.placeholder: Color
    get() = MutedSlate

@Composable
fun MaiPointsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}