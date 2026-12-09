
package com.example.growflo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GrowFloColorScheme = lightColorScheme(
    primary = GrowFloGreen,
    onPrimary = Color.White,

    primaryContainer = GrowFloLightGreen,
    onPrimaryContainer = GrowFloDarkGreen,

    secondary = GrowFloDarkGreen,
    onSecondary = Color.White,

    tertiary = GrowFloGreen,
    onTertiary = Color.White,

    background = GrowFloBackground,
    onBackground = GrowFloText,

    surface = GrowFloSurface,
    onSurface = GrowFloText,

    surfaceVariant = GrowFloLightGreen,
    onSurfaceVariant = GrowFloDarkGreen,

    error = Color(0xFFB3261E)
)

@Composable
fun GrowFloTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GrowFloColorScheme,
        typography = Typography,
        content = content
    )
}
