package com.apipsee.dailyprogress.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

val Purple = Color(0xFFB19CD9)
val PurpleDark = Color(0xFF7B4397)
val Black = Color(0xFF1A1A1A)
val White = Color(0xFFFAFAFA)
val Gray = Color(0xFFE8E8E8)
val GrayDark = Color(0xFF2D2D2D)

val LightColorScheme = lightColorScheme(
    primary = Purple,
    secondary = PurpleDark,
    tertiary = Gray,
    background = White,
    surface = Gray,
    onPrimary = White,
    onSecondary = White,
    onBackground = Black,
    onSurface = Black
)

val DarkColorScheme = darkColorScheme(
    primary = Purple,
    secondary = PurpleDark,
    tertiary = GrayDark,
    background = Black,
    surface = GrayDark,
    onPrimary = Black,
    onSecondary = White,
    onBackground = White,
    onSurface = White
)
