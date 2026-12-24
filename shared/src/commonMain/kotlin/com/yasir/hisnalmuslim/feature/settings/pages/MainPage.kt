package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import com.yasir.hisnalmuslim.feature.settings.AppLanguageController
import com.yasir.hisnalmuslim.feature.settings.SettingsGroup
import com.yasir.hisnalmuslim.feature.settings.SettingsIcon
import com.yasir.hisnalmuslim.feature.settings.SettingsNavigationTile
import com.yasir.hisnalmuslim.feature.settings.SettingsPageScaffold
import com.yasir.hisnalmuslim.feature.settings.settingsGroupShape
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
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.resources.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MainPage(
    contentPadding: PaddingValues,
    localeLabel: String?,
    versionLabel: String,
    onOpenAppearance: () -> Unit,
    onOpenReading: () -> Unit,
    onOpenReminders: () -> Unit,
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
        title = stringResource(Res.string.settings_title),
    ) {
        item { Spacer(Modifier.height(14.dp)) }

        item {
            SettingsGroup {
                SettingsNavigationTile(
                    shape = settingsGroupShape(0, 3),
                    icon = { SettingsIcon(AppIcons.Palette) },
                    title = stringResource(Res.string.settings_appearance_title),
                    subtitle = stringResource(Res.string.settings_appearance_summary),
                    onClick = onOpenAppearance,
                )
                SettingsNavigationTile(
                    shape = settingsGroupShape(1, 3),
                    icon = { SettingsIcon(AppIcons.TextSize) },
                    title = stringResource(Res.string.settings_reading_title),
                    subtitle = stringResource(Res.string.settings_reading_summary),
                    onClick = onOpenReading,
                )
                SettingsNavigationTile(
                    shape = settingsGroupShape(2, 3),
                    icon = { SettingsIcon(AppIcons.Notifications) },
                    title = stringResource(Res.string.settings_reminders_title),
                    subtitle = stringResource(Res.string.settings_reminders_summary),
                    onClick = onOpenReminders,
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
                                painter = painterResource(Res.drawable.ic_language),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(24.dp),
                            )
                        },
                        title = stringResource(Res.string.settings_language_title),
                        subtitle = localeLabel,
                        onClick = onOpenLanguage,
                    )
                }
                SettingsNavigationTile(
                    shape = settingsGroupShape(appGroupCount - 1, appGroupCount),
                    icon = { SettingsIcon(AppIcons.Info) },
                    title = stringResource(Res.string.settings_about_title),
                    subtitle = stringResource(Res.string.settings_about_summary, versionLabel),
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
                    Text(stringResource(Res.string.settings_reset_favorites))
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }

    if (showResetFavoritesDialog) {
        AlertDialog(
            onDismissRequest = ::dismissResetFavoritesDialog,
            title = { Text(stringResource(Res.string.settings_reset_favorites)) },
            text = {
                Text(stringResource(Res.string.settings_reset_favorites_message))
            },
            confirmButton = {
                TextButton(onClick = ::confirmResetFavorites) {
                    Text(stringResource(Res.string.settings_reset_favorites_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = ::dismissResetFavoritesDialog) {
                    Text(stringResource(Res.string.common_cancel))
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun LocaleBottomSheet(
    controller: AppLanguageController,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState()
    val listState = rememberLazyListState()
    val selectedTag = controller.selectedTag
    val localeItemColors = ListItemDefaults.colors()
    val localeItemShapes = ListItemDefaults.shapes()
    val supportedLocalesList = remember(controller) { controller.supportedLanguages() }

    fun selectLocale(languageTag: String?) {
        scope.launch { bottomSheetState.hide() }.invokeOnCompletion {
            controller.select(languageTag)
            onDismiss()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(Res.string.settings_language_sheet_title),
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
                        onClick = { selectLocale(null) },
                        content = { Text(stringResource(Res.string.settings_language_system_default)) },
                        trailingContent = {
                            if (selectedTag == null) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_check),
                                    contentDescription = stringResource(Res.string.common_selected),
                                )
                            }
                        },
                        colors = localeItemColors,
                        selected = selectedTag == null,
                        shapes = localeItemShapes,
                    )
                }

                item { Spacer(Modifier.height(12.dp)) }

                itemsIndexed(
                    supportedLocalesList,
                    key = { _, item -> item.languageTag },
                ) { _, item ->
                    val selected = item.languageTag == selectedTag

                    SegmentedListItem(
                        onClick = { selectLocale(item.languageTag) },
                        content = { Text(item.name) },
                        trailingContent = {
                            if (selected) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_check),
                                    contentDescription = stringResource(Res.string.common_selected),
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
