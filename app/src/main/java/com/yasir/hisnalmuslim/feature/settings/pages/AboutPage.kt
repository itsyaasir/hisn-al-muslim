package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import com.yasir.hisnalmuslim.feature.settings.SettingsGroup
import com.yasir.hisnalmuslim.feature.settings.SettingsNavigationTile
import com.yasir.hisnalmuslim.feature.settings.SettingsPageScaffold
import com.yasir.hisnalmuslim.feature.settings.SettingsSegmentedTile
import com.yasir.hisnalmuslim.feature.settings.SettingsStaticTile
import com.yasir.hisnalmuslim.feature.settings.settingsGroupShape
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yasir.hisnalmuslim.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AboutPage(
    contentPadding: PaddingValues,
    versionLabel: String,
    versionCodeLabel: String,
    onBack: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    var showLicenseSheet by rememberSaveable { mutableStateOf(false) }
    fun openLicenseDialog() {
        showLicenseSheet = true
    }

    fun dismissLicenseDialog() {
        showLicenseSheet = false
    }

    val socialLinks = remember {
        listOf(
            AboutQuickLink(R.drawable.ic_github, R.string.settings_about_link_github, "https://github.com/itsyaasir"),
            AboutQuickLink(R.drawable.ic_x, R.string.settings_about_link_x, "https://x.com/itsyaasir"),
            AboutQuickLink(R.drawable.ic_globe, R.string.settings_about_link_website, "https://shariff.dev"),
            AboutQuickLink(R.drawable.ic_email, R.string.settings_about_link_email, "mailto:contact@shariff.dev"),
        )
    }

    SettingsPageScaffold(
        contentPadding = contentPadding,
        title = stringResource(R.string.settings_about_title),
        onBack = onBack,
    ) {
        item { Spacer(Modifier.height(4.dp)) }

        item {
            SettingsGroup {
                AboutAppCard(
                    shape = settingsGroupShape(0, 2),
                    versionLabel = versionLabel,
                    versionCodeLabel = versionCodeLabel,
                    onOpenRepository = { uriHandler.openUri("https://github.com/itsyaasir/hisn-al-muslim") },
                )
                AboutDeveloperCard(
                    shape = settingsGroupShape(1, 2),
                    socialLinks = socialLinks,
                    onOpenLink = uriHandler::openUri,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                ExternalLinkTile(
                    shape = settingsGroupShape(0, 1),
                    icon = {
                        PainterIcon(
                            drawableRes = R.drawable.ic_buy_me_a_coffee,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                    title = stringResource(R.string.settings_about_buy_me_a_coffee_title),
                    subtitle = stringResource(R.string.settings_about_buy_me_a_coffee_summary),
                    onClick = { uriHandler.openUri("https://example.com/buy-me-a-coffee") },
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                SettingsNavigationTile(
                    shape = settingsGroupShape(0, 1),
                    icon = {
                        PainterIcon(
                            drawableRes = R.drawable.ic_gavel,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    title = stringResource(R.string.settings_about_license_title),
                    subtitle = stringResource(R.string.settings_about_license_summary),
                    onClick = ::openLicenseDialog,
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }

    if (showLicenseSheet) {
        LicenseBottomSheet(
            onDismiss = ::dismissLicenseDialog,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LicenseBottomSheet(
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val licenseText by produceState(initialValue = "", key1 = context) {
        value = withContext(Dispatchers.IO) {
            context.resources.openRawResource(R.raw.gpl_v3).bufferedReader().use { it.readText() }
        }
    }
    val bottomSheetState = rememberModalBottomSheetState()
    val listState = rememberLazyListState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
    ) {
        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(horizontal = 20.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = stringResource(R.string.settings_about_copyright),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = stringResource(R.string.settings_about_license_notice),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item {
                Text(
                    text = licenseText,
                    style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ExternalLinkTile(
    shape: RoundedCornerShape,
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    SettingsSegmentedTile(
        enabled = enabled,
        onClick = onClick,
        shape = shape,
        icon = icon,
        title = title,
        subtitle = subtitle,
        trailingContent = {
            Icon(
                painter = painterResource(R.drawable.ic_open_in_browser),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        },
    )
}

@Composable
private fun AboutAppCard(
    shape: RoundedCornerShape,
    versionLabel: String,
    versionCodeLabel: String,
    onOpenRepository: () -> Unit,
) {
    SettingsStaticTile(shape = shape) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .padding(6.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_launcher_monochrome_asset),
                        contentDescription = stringResource(
                            R.string.settings_about_app_logo,
                            stringResource(R.string.app_name),
                        ),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = stringResource(R.string.settings_about_version_format, versionLabel, versionCodeLabel),
                    // Version numbers read LTR even in an RTL UI ("1.0.0 (1)", not "(1) 1.0.0").
                    style = MaterialTheme.typography.labelLarge.copy(textDirection = TextDirection.Ltr),
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                FilledTonalIconButton(
                    onClick = onOpenRepository,
                    colors = IconButtonDefaults.filledTonalIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_github),
                        contentDescription = stringResource(R.string.settings_about_link_github),
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutDeveloperCard(
    shape: RoundedCornerShape,
    socialLinks: List<AboutQuickLink>,
    onOpenLink: (String) -> Unit,
) {
    SettingsStaticTile(shape = shape) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(20.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .padding(10.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = AppIcons.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = stringResource(R.string.settings_about_developer_name),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = stringResource(R.string.settings_about_developer_role),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
                Spacer(Modifier.weight(1f))
            }
            Row {
                Spacer(Modifier.width((64 + 16).dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    socialLinks.forEach { link ->
                        FilledTonalIconButton(
                            onClick = { onOpenLink(link.url) },
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            ),
                            modifier = Modifier.width(52.dp),
                        ) {
                            Icon(
                                painter = painterResource(link.drawableRes),
                                contentDescription = stringResource(link.labelRes),
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

internal data class AboutQuickLink(
    val drawableRes: Int,
    @param:StringRes val labelRes: Int,
    val url: String,
)

@Composable
private fun PainterIcon(
    drawableRes: Int,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(18.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(drawableRes),
                contentDescription = null,
                tint = tint,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
