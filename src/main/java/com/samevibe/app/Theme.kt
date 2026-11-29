package com.samevibe.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val Violet = Color(0xFF6C3BFF)
val Coral = Color(0xFFFF6B6B)
val Mint = Color(0xFF22D3A5)
val Night = Color(0xFF14122B)

private val Light = lightColorScheme(
    primary = Violet, secondary = Coral, tertiary = Mint, onPrimary = Color.White,
    background = Color(0xFFF6F3FF), surface = Color.White,
    onBackground = Night, onSurface = Night,
    onSurfaceVariant = Color(0xFF55527A), outline = Color(0xFFDDD6F7)
)
private val Dark = darkColorScheme(
    primary = Violet, secondary = Coral, tertiary = Mint, onPrimary = Color.White,
    background = Night, surface = Color(0xFF201D40),
    onBackground = Color(0xFFF6F3FF), onSurface = Color(0xFFF6F3FF),
    onSurfaceVariant = Color(0xFFB9B4DD), outline = Color(0xFF3A3568)
)

@Composable
fun SameVibeTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) =
    MaterialTheme(
        colorScheme = if (dark) Dark else Light,
        shapes = Shapes(small = RoundedCornerShape(14.dp), medium = RoundedCornerShape(18.dp)),
        content = content
    )
