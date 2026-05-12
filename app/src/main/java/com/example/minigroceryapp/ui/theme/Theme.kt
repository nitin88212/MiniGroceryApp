package com.example.minigroceryapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = OceanBlue,
    onPrimary = AppWhite,
    secondary = SuccessTeal,
    onSecondary = AppWhite,
    tertiary = SkyBlue,
    onTertiary = AppBlack,
    background = IceBlue,
    onBackground = AppBlack,
    surface = AppWhite,
    onSurface = AppBlack,
    surfaceVariant = MistBlue,
    onSurfaceVariant = GrayDark,
    outline = ColorTokens.Outline
)

private val DarkColors = darkColorScheme(
    primary = SkyBlueDark,
    onPrimary = ColorTokens.DarkBackground,
    secondary = SuccessTealDark,
    onSecondary = AppWhite,
    tertiary = OceanBlueDark,
    onTertiary = AppWhite,
    background = ColorTokens.DarkBackground,
    onBackground = AppWhite,
    surface = ColorTokens.DarkSurface,
    onSurface = AppWhite,
    surfaceVariant = ColorTokens.DarkSurfaceVariant,
    onSurfaceVariant = ColorTokens.DarkTextMuted,
    outline = ColorTokens.DarkOutline
)

@Composable
fun MiniGroceryAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}

private object ColorTokens {
    val Outline = androidx.compose.ui.graphics.Color(0xFFD5E9F5)
    val DarkBackground = androidx.compose.ui.graphics.Color(0xFF081726)
    val DarkSurface = androidx.compose.ui.graphics.Color(0xFF102235)
    val DarkSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF18344F)
    val DarkTextMuted = androidx.compose.ui.graphics.Color(0xFFB9CDDC)
    val DarkOutline = androidx.compose.ui.graphics.Color(0xFF294A63)
}
