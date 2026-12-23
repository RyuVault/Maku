package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Maku's Bauhaus palette.
 *
 * Fixed brand colors across light and dark:
 * - Vermilion red #D62828
 * - Signal yellow #F4C300
 * - Cobalt blue #1F4E9C
 * - Paper cream #F2EBDD
 * - Ink black #111111
 */
internal object MakuColorScheme : BaseColorScheme() {

    private val Red = Color(0xFFD62828)
    private val Yellow = Color(0xFFF4C300)
    private val Blue = Color(0xFF1F4E9C)
    private val Cream = Color(0xFFF2EBDD)
    private val Ink = Color(0xFF111111)

    override val lightScheme = lightColorScheme(
        primary = Red,
        onPrimary = Color.White,
        primaryContainer = Yellow,
        onPrimaryContainer = Ink,
        inversePrimary = Color(0xFFFFB4AB),
        secondary = Blue,
        onSecondary = Color.White,
        secondaryContainer = Yellow,
        onSecondaryContainer = Ink,
        tertiary = Blue,
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFDCE6F6),
        onTertiaryContainer = Color(0xFF0D2A57),
        background = Cream,
        onBackground = Ink,
        surface = Color(0xFFF7F0E3),
        onSurface = Ink,
        surfaceVariant = Color(0xFFE7DDCA),
        onSurfaceVariant = Color(0xFF3A352D),
        surfaceTint = Color.Transparent,
        inverseSurface = Ink,
        inverseOnSurface = Cream,
        error = Color(0xFFB3261E),
        onError = Color.White,
        errorContainer = Color(0xFFF9DEDC),
        onErrorContainer = Color(0xFF410E0B),
        outline = Ink,
        outlineVariant = Ink,
        scrim = Ink,
        surfaceBright = Color(0xFFFBF5E9),
        surfaceDim = Color(0xFFD9CFBC),
        surfaceContainerLowest = Color(0xFFFBF6EC),
        surfaceContainerLow = Color(0xFFF6EFE2),
        surfaceContainer = Cream,
        surfaceContainerHigh = Color(0xFFEDE4D2),
        surfaceContainerHighest = Color(0xFFE7DDCA),
    )

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFF0544A),
        onPrimary = Ink,
        primaryContainer = Color(0xFF4A1210),
        onPrimaryContainer = Color(0xFFFFDAD6),
        inversePrimary = Red,
        secondary = Color(0xFF8FB4F5),
        onSecondary = Color(0xFF0A1F44),
        secondaryContainer = Yellow,
        onSecondaryContainer = Ink,
        tertiary = Yellow,
        onTertiary = Ink,
        tertiaryContainer = Color(0xFF3A2F00),
        onTertiaryContainer = Color(0xFFFFE082),
        background = Color(0xFF121212),
        onBackground = Cream,
        surface = Color(0xFF191816),
        onSurface = Cream,
        surfaceVariant = Color(0xFF262420),
        onSurfaceVariant = Color(0xFFD8CEBB),
        surfaceTint = Color.Transparent,
        inverseSurface = Cream,
        inverseOnSurface = Ink,
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Cream,
        outlineVariant = Color(0xFF8C8374),
        scrim = Color.Black,
        surfaceBright = Color(0xFF33302B),
        surfaceDim = Color(0xFF121212),
        surfaceContainerLowest = Color(0xFF0E0E0D),
        surfaceContainerLow = Color(0xFF161513),
        surfaceContainer = Color(0xFF1B1A18),
        surfaceContainerHigh = Color(0xFF24221F),
        surfaceContainerHighest = Color(0xFF2D2A26),
    )
}
