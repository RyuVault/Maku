package eu.kanade.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.runtime.Composable
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.presentation.theme.colorscheme.MakuColorScheme

@Composable
fun TachiyomiTheme(
    appTheme: AppTheme? = null,
    amoled: Boolean? = null,
    content: @Composable () -> Unit,
) {
    BaseTachiyomiTheme(content = content)
}

@Composable
fun TachiyomiPreviewTheme(
    appTheme: AppTheme = AppTheme.DEFAULT,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit,
) = BaseTachiyomiTheme(content = content)

/**
 * Every legacy Mihon theme entry resolves to the single Maku Bauhaus scheme so old
 * preferences stay valid without leaking any prior palette into the UI.
 */
@Composable
private fun BaseTachiyomiTheme(
    content: @Composable () -> Unit,
) {
    val isDark = isSystemInDarkTheme()
    MaterialExpressiveTheme(
        colorScheme = MakuColorScheme.getColorScheme(
            isDark = isDark,
            isAmoled = false,
            overrideDarkSurfaceContainers = true,
        ),
        shapes = MakuShapes,
        typography = MakuTypography,
        content = content,
    )
}
