package com.shishusneh.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = RoseSoft,
    secondary = Mint,
    tertiary = BabyBlue,
    background = Cream,
    surface = SurfaceLight,
    onPrimary = Color.White,
    onSecondary = Ink,
    onBackground = Ink,
    onSurface = Ink
)

private val DarkColors = darkColorScheme(
    primary = RoseSoft,
    secondary = Mint,
    tertiary = BabyBlue,
    background = Color(0xFF15191B),
    surface = SurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFECE8E0),
    onSurface = Color(0xFFECE8E0)
)

@Composable
fun ShishuSnehTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = ShishuTypography,
        content = content
    )
}
