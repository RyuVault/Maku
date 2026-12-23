package mihon.feature.support

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import eu.kanade.presentation.components.AppBar
import eu.kanade.presentation.components.BauhausStripe
import eu.kanade.presentation.components.MakuColors
import eu.kanade.presentation.more.settings.widget.TextPreferenceWidget
import eu.kanade.presentation.util.Screen
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.automirroredrounded.OpenInNew
import mihon.icons.simpleicons.Github
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource

private const val MAKU_REPO_URL = "https://github.com/RyuVault/Maku"
private const val MAKU_ISSUES_URL = "https://github.com/RyuVault/Maku/issues"

class SupportUsScreen : Screen() {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val uriHandler = LocalUriHandler.current

        Scaffold(
            topBar = {
                AppBar(
                    title = stringResource(MR.strings.label_support_us),
                    navigateUp = navigator::pop,
                )
            },
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(top = paddingValues.calculateTopPadding()),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                ) {
                    Text(
                        text = "MAKU ITU GRATIS",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black,
                        color = MakuColors.Ink,
                    )
                    Text(
                        text = stringResource(MR.strings.supportUsScreen.currentlySupportedBy, 200),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MakuColors.Ink,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
                BauhausStripe()

                SupportItem(
                    icon = SimpleIcons.Github,
                    title = "Repositori GitHub Maku",
                    onClick = { uriHandler.openUri(MAKU_REPO_URL) },
                )
                SupportItem(
                    icon = MaterialSymbols.AutoMirroredRounded.OpenInNew,
                    title = "Laporan bug & ide fitur",
                    onClick = { uriHandler.openUri(MAKU_ISSUES_URL) },
                )
                SupportItem(
                    icon = MaterialSymbols.AutoMirroredRounded.OpenInNew,
                    title = "Lisensi Apache-2.0",
                    onClick = { uriHandler.openUri("$MAKU_REPO_URL/blob/main/LICENSE") },
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                ) {
                    Text(
                        text = "Maku dibangun di atas Mihon (github.com/mihonapp/mihon) dan kontributor-kontributornya. " +
                            "Semua kredit untuk fondasi pembaca manga ini tetap milik mereka.",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
    }

    @Composable
    private fun SupportItem(
        icon: ImageVector,
        title: String,
        onClick: () -> Unit,
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = MaterialTheme.shapes.small,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        ) {
            TextPreferenceWidget(
                title = title,
                icon = icon,
                widget = {
                    Icon(
                        imageVector = MaterialSymbols.AutoMirroredRounded.OpenInNew,
                        contentDescription = null,
                    )
                },
                onPreferenceClick = onClick,
            )
        }
    }
}
