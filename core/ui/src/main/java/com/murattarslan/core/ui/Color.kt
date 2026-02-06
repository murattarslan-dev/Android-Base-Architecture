package com.murattarslan.core.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Design Tokens - Renk Tanımlamaları
 */
private val PrimaryColor = Color(0xFF2196F3)
private val PrimaryColorDark = Color(0xFF14598C)
private val SecondaryColor = Color(0xFF03DAC6)
private val SecondaryColorDark = Color(0xFF059387)
private val BackgroundDark = Color(0xFF121212)
private val BackgroundLight = Color(0xFFF5F5F5)

val DarkColorScheme = darkColorScheme(
    primary = PrimaryColorDark,
    secondary = SecondaryColorDark,
    background = BackgroundDark,
    surface = BackgroundDark,
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    secondary = SecondaryColor,
    background = BackgroundLight,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)