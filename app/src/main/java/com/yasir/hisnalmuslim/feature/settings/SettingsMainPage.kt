package com.yasir.hisnalmuslim.feature.settings

import android.app.LocaleConfig
import android.app.LocaleManager
import android.os.Build
import android.os.LocaleList
import android.provider.Settings
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.R
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingsMainPage(
    contentPadding: PaddingValues,
    localeLabel: String?,
    versionLabel: String,
    onOpenAppearance: () -> Unit,
    onOpenReading: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenAbout: () -> Unit,
    onResetFavorites: () -> Unit,
) {
    var showResetFavoritesDialog by rememberSaveable { mutableStateOf(false) }
    val hasLanguageTile = localeLabel != null
    val appGroupCount = if (hasLanguageTile) 2 else 1

    fun openResetFavoritesDialog() {
        showResetFavoritesDialog = true
    }

    fun dismissResetFavoritesDialog() {
        showResetFavoritesDialog = false
    }

    fun confirmResetFavorites() {
        dismissResetFavoritesDialog()
        onResetFavorites()
    }

    SettingsPageScaffold(
        contentPadding = contentPadding,
        title = stringResource(R.string.settings_title),
        rootPage = true,
    ) {
        item { Spacer(Modifier.height(14.dp)) }

        item {
            SettingsGroup {
                SettingsNavigationTile(
                    shape = settingsGroupShape(0, 3),
                    icon = { SettingsIcon(Icons.Outlined.Palette) },
                    title = stringResource(R.string.settings_appearance_title),
                    subtitle = stringResource(R.string.settings_appearance_summary),
                    onClick = onOpenAppearance,
                )
                SettingsNavigationTile(
                    shape = settingsGroupShape(1, 3),
                    icon = { SettingsIcon(Icons.Outlined.TextFields) },
                    title = stringResource(R.string.settings_reading_title),
                    subtitle = stringResource(R.string.settings_reading_summary),
                    onClick = onOpenReading,
                )
                SettingsNavigationTile(
                    shape = settingsGroupShape(2, 3),
                    icon = { SettingsIcon(Icons.Outlined.NotificationsNone) },
                    title = stringResource(R.string.settings_reminders_title),
                    subtitle = stringResource(R.string.settings_reminders_summary),
                    onClick = onOpenNotifications,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                if (hasLanguageTile) {
                    SettingsNavigationTile(
                        shape = settingsGroupShape(0, 2),
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.language),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(24.dp),
                            )
                        },
                        title = stringResource(R.string.settings_language_title),
                        subtitle = localeLabel,
                        onClick = onOpenLanguage,
                    )
                }
                SettingsNavigationTile(
                    shape = settingsGroupShape(appGroupCount - 1, appGroupCount),
                    icon = { SettingsIcon(Icons.Outlined.Info) },
                    title = stringResource(R.string.settings_about_title),
                    subtitle = stringResource(R.string.settings_about_summary, versionLabel),
                    onClick = onOpenAbout,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                TextButton(onClick = ::openResetFavoritesDialog) {
                    Text(stringResource(R.string.settings_reset_favorites))
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }

    if (showResetFavoritesDialog) {
        AlertDialog(
            onDismissRequest = ::dismissResetFavoritesDialog,
            title = { Text(stringResource(R.string.settings_reset_favorites)) },
            text = {
                Text(stringResource(R.string.settings_reset_favorites_message))
            },
            confirmButton = {
                TextButton(onClick = ::confirmResetFavorites) {
                    Text(stringResource(R.string.settings_reset_favorites_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = ::dismissResetFavoritesDialog) {
                    Text(stringResource(R.string.common_cancel))
                }
            },
        )
    }
}

internal data class SettingsAppLocale(
    val locale: Locale,
    val name: String,
)

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun SettingsLocaleBottomSheet(
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState()
    val listState = rememberLazyListState()
    val localeManager = context.getSystemService(LocaleManager::class.java)
    val currentLocales = localeManager.applicationLocales
    val supportedLocales = remember(context) {
        LocaleConfig(context).supportedLocales ?: LocaleList()
    }
    val localeItemColors = ListItemDefaults.colors()
    val localeItemShapes = ListItemDefaults.shapes()

    val supportedLocalesList = remember(supportedLocales) {
        buildList {
            for (index in 0 until supportedLocales.size()) {
                val locale = supportedLocales[index]
                add(
                    SettingsAppLocale(
                        locale = locale,
                        name = locale.getDisplayName(locale).replaceFirstChar {
                            if (it.isLowerCase()) it.titlecase(locale) else it.toString()
                        },
                    ),
                )
            }
        }.sortedBy { it.name }
    }

    fun selectLocale(localeList: LocaleList) {
        scope.launch { bottomSheetState.hide() }.invokeOnCompletion {
            localeManager.applicationLocales = localeList
            onDismiss()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.settings_language_sheet_title),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 16.dp),
            )

            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clip(MaterialTheme.shapes.large),
            ) {
                item {
                    SegmentedListItem(
                        onClick = { selectLocale(LocaleList()) },
                        content = { Text(stringResource(R.string.settings_language_system_default)) },
                        trailingContent = {
                            if (currentLocales.isEmpty) {
                                Icon(
                                    painter = painterResource(R.drawable.check),
                                    contentDescription = stringResource(R.string.common_selected),
                                )
                            }
                        },
                        colors = localeItemColors,
                        selected = currentLocales.isEmpty,
                        shapes = localeItemShapes,
                    )
                }

                item { Spacer(Modifier.height(12.dp)) }

                itemsIndexed(
                    supportedLocalesList,
                    key = { _, item -> item.name },
                ) { _, item ->
                    val selected = !currentLocales.isEmpty && item.locale == currentLocales[0]

                    SegmentedListItem(
                        onClick = { selectLocale(LocaleList(item.locale)) },
                        content = { Text(item.name) },
                        trailingContent = {
                            if (selected) {
                                Icon(
                                    painter = painterResource(R.drawable.check),
                                    contentDescription = stringResource(R.string.common_selected),
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        },
                        selected = selected,
                        shapes = localeItemShapes,
                        colors = localeItemColors,
                    )
                }
            }
        }
    }
}
