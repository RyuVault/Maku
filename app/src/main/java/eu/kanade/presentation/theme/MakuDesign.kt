package eu.kanade.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.kanade.tachiyomi.R

/** Jost, the geometric grotesk used across every Maku surface. */
val MakuFontFamily = FontFamily(
    Font(R.font.jost, FontWeight.Thin),
    Font(R.font.jost, FontWeight.Light),
    Font(R.font.jost, FontWeight.Normal),
    Font(R.font.jost, FontWeight.Medium),
    Font(R.font.jost, FontWeight.SemiBold),
    Font(R.font.jost, FontWeight.Bold),
    Font(R.font.jost, FontWeight.ExtraBold),
    Font(R.font.jost, FontWeight.Black),
    Font(R.font.jost_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.jost_italic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.jost_italic, FontWeight.Bold, FontStyle.Italic),
)

/** Hard square corners. Nothing in Maku is rounded. */
val MakuShapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(0.dp),
    extraLarge = RoundedCornerShape(0.dp),
)

private fun style(
    size: Int,
    lineHeight: Int,
    weight: FontWeight,
    letterSpacing: Double = 0.0,
) = TextStyle(
    fontFamily = MakuFontFamily,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    fontWeight = weight,
    letterSpacing = letterSpacing.sp,
)

val MakuTypography = Typography(
    displayLarge = style(52, 56, FontWeight.Black, -1.2),
    displayMedium = style(44, 48, FontWeight.Black, -1.0),
    displaySmall = style(36, 42, FontWeight.Bold, -0.8),
    headlineLarge = style(32, 38, FontWeight.Bold, -0.5),
    headlineMedium = style(28, 34, FontWeight.Bold, -0.4),
    headlineSmall = style(24, 30, FontWeight.Bold, -0.2),
    titleLarge = style(22, 28, FontWeight.SemiBold),
    titleMedium = style(18, 24, FontWeight.SemiBold),
    titleSmall = style(16, 22, FontWeight.SemiBold),
    bodyLarge = style(16, 24, FontWeight.Normal),
    bodyMedium = style(15, 22, FontWeight.Normal),
    bodySmall = style(13, 18, FontWeight.Normal),
    labelLarge = style(15, 20, FontWeight.SemiBold, 0.2),
    labelMedium = style(13, 18, FontWeight.Medium, 0.3),
    labelSmall = style(11, 16, FontWeight.Medium, 0.8),
)
