package com.smartbook.rs.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** SmartBook brand palette extracted from `res/values/colors.xml`. */
object SmartBookColors {
    val BrandBlue = Color(0xFF3897F1)
    val BrandBlueDark = Color(0xFF1E78D6)
    val LightBackground = Color(0xFFFAFAFA)
    val CardWhite = Color(0xFFFFFFFF)
    val CardBorder = Color(0xFFE3E7EC)
    val GrayText = Color(0xFF818C97)
    val DarkText = Color(0xFF1F2329)
    val BadgeOverlay = Color(0xCC1C2430)
}

private val SmartBookLightScheme = lightColorScheme(
    primary = SmartBookColors.BrandBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEEFF),
    onPrimaryContainer = Color(0xFF0B3B6B),
    secondary = SmartBookColors.BrandBlueDark,
    onSecondary = Color.White,
    background = SmartBookColors.LightBackground,
    onBackground = SmartBookColors.DarkText,
    surface = SmartBookColors.CardWhite,
    onSurface = SmartBookColors.DarkText,
    surfaceVariant = Color(0xFFF0F3F7),
    onSurfaceVariant = SmartBookColors.GrayText,
    outline = SmartBookColors.CardBorder,
)

/** Top-level Compose theme matching SmartBook's blue-and-paper aesthetic. */
@Composable
fun SmartBookAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SmartBookLightScheme,
        content = content,
    )
}
