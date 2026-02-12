package com.ugo.core.presentation.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color


@Immutable
data class AppCustomColors(
    val buttonPrimary: Color,
    val buttonSecondary: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textWhite: Color,
    val backgroundMain: Color,
    val backgroundSecondary: Color,
    val backgroundTertiary: Color,
    val backgroundWhite: Color,
    val backgroundWhite20: Color,
    val strokeMain: Color
)

val LightExtendedColors = AppCustomColors(
    buttonPrimary = ButtonPrimary,
    buttonSecondary = ButtonSecondary,
    textPrimary = TextPrimary,
    textSecondary = TextSecondary,
    textWhite = TextWhite,
    backgroundMain = BackgroundMain,
    backgroundSecondary = BackgroundSecondary,
    backgroundTertiary = BackgroundTertiary,
    backgroundWhite = BackgroundWhite,
    backgroundWhite20 = BackgroundWhite20,
    strokeMain = StrokeMain
)

val DarkExtendedColors = AppCustomColors(
    buttonPrimary = ButtonPrimary,
    buttonSecondary = ButtonSecondary,
    textPrimary = TextWhite,
    textSecondary = TextSecondary,
    textWhite = TextWhite,
    backgroundMain = TextPrimary,
    backgroundSecondary = TextPrimary,
    backgroundTertiary = TextSecondary,
    backgroundWhite = TextPrimary,
    backgroundWhite20 = BackgroundWhite20,
    strokeMain = StrokeMain
)

val LightColorScheme = lightColorScheme(
    primary = ButtonPrimary,
    onPrimary = TextWhite,
    secondary = ButtonSecondary,
    onSecondary = TextPrimary,
    background = BackgroundMain,
    surface = BackgroundWhite,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    outline = StrokeMain
)

val DarkColorScheme = darkColorScheme(
    primary = ButtonPrimary,
    onPrimary = TextWhite,
    secondary = ButtonSecondary,
    onSecondary = TextWhite,
    background = TextPrimary,
    surface = TextSecondary,
    onBackground = TextWhite,
    onSurface = TextWhite,
    outline = StrokeMain
)

// The CompositionLocal that components will use to "look up" colors
internal val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

val ColorScheme.extended: AppCustomColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColors.current