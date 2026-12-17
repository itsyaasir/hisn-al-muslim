package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import com.yasir.hisnalmuslim.feature.settings.ConnectedChoiceRow
import com.yasir.hisnalmuslim.feature.settings.SettingsGroup
import com.yasir.hisnalmuslim.feature.settings.SettingsIcon
import com.yasir.hisnalmuslim.feature.settings.SettingsNavigationTile
import com.yasir.hisnalmuslim.feature.settings.SettingsPageScaffold
import com.yasir.hisnalmuslim.feature.settings.SettingsSectionLabel
import com.yasir.hisnalmuslim.feature.settings.SettingsSliderTile
import com.yasir.hisnalmuslim.feature.settings.SettingsStaticTile
import com.yasir.hisnalmuslim.feature.settings.SettingsSwitchTile
import com.yasir.hisnalmuslim.feature.settings.multiplierLabel
import com.yasir.hisnalmuslim.feature.settings.settingsGroupShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.model.ArabicFontFamily
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.CollectionTitleLanguage
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ReadingPage(
    contentPadding: PaddingValues,
    settings: AppSettings,
    onBack: () -> Unit,
    onCollectionTitleLanguageChange: (CollectionTitleLanguage) -> Unit,
    onArabicFontFamilyChange: (ArabicFontFamily) -> Unit,
    onArabicFontScaleChange: (Float) -> Unit,
    onTransliterationFontScaleChange: (Float) -> Unit,
    onTranslationFontScaleChange: (Float) -> Unit,
    onShowTransliterationChange: (Boolean) -> Unit,
    onShowTranslationChange: (Boolean) -> Unit,
    onShowReferenceChange: (Boolean) -> Unit,
    onAutoAdvanceAfterCountChange: (Boolean) -> Unit,
) {
    var showArabicFontSheet by rememberSaveable { mutableStateOf(false) }

    fun openArabicFontSheet() {
        showArabicFontSheet = true
    }

    fun dismissArabicFontSheet() {
        showArabicFontSheet = false
    }

    if (showArabicFontSheet) {
        ArabicFontBottomSheet(
            selectedFont = settings.arabicFontFamily,
            onFontSelected = onArabicFontFamilyChange,
            onDismiss = ::dismissArabicFontSheet,
        )
    }

    SettingsPageScaffold(
        contentPadding = contentPadding,
        title = stringResource(Res.string.settings_reading_title),
        onBack = onBack,
    ) {
        item { Spacer(Modifier.height(4.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_collections))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                CollectionTitleLanguageTile(
                    shape = settingsGroupShape(0, 1),
                    selectedLanguage = settings.collectionTitleLanguage,
                    onLanguageSelected = onCollectionTitleLanguageChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_arabic))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                SettingsNavigationTile(
                    shape = settingsGroupShape(0, 2),
                    icon = { SettingsIcon(AppIcons.Read) },
                    title = stringResource(Res.string.settings_arabic_font_title),
                    subtitle = settings.arabicFontFamily.label(),
                    onClick = ::openArabicFontSheet,
                )
                SettingsSliderTile(
                    shape = settingsGroupShape(1, 2),
                    icon = { SettingsIcon(AppIcons.TextSize) },
                    title = stringResource(Res.string.settings_arabic_text_size_title),
                    subtitle = stringResource(Res.string.settings_arabic_text_size_summary),
                    value = settings.arabicFontScale,
                    valueRange = 1.0f..1.6f,
                    valueLabel = { multiplierLabel(it) },
                    onValueChange = onArabicFontScaleChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_transliteration))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                SettingsSwitchTile(
                    shape = settingsGroupShape(0, 2),
                    icon = { SettingsIcon(AppIcons.Translate) },
                    title = stringResource(Res.string.settings_transliteration_title),
                    subtitle = stringResource(Res.string.settings_transliteration_summary),
                    checked = settings.showTransliteration,
                    onCheckedChange = onShowTransliterationChange,
                )
                SettingsSliderTile(
                    shape = settingsGroupShape(1, 2),
                    icon = { SettingsIcon(AppIcons.Translate) },
                    title = stringResource(Res.string.settings_transliteration_size_title),
                    subtitle = stringResource(Res.string.settings_transliteration_size_summary),
                    value = settings.transliterationFontScale,
                    valueRange = 0.9f..1.4f,
                    valueLabel = { multiplierLabel(it) },
                    enabled = settings.showTransliteration,
                    onValueChange = onTransliterationFontScaleChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_translation))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                SettingsSwitchTile(
                    shape = settingsGroupShape(0, 2),
                    icon = { SettingsIcon(AppIcons.Translate) },
                    title = stringResource(Res.string.settings_translation_title),
                    subtitle = stringResource(Res.string.settings_translation_summary),
                    checked = settings.showTranslation,
                    onCheckedChange = onShowTranslationChange,
                )
                SettingsSliderTile(
                    shape = settingsGroupShape(1, 2),
                    icon = { SettingsIcon(AppIcons.Translate) },
                    title = stringResource(Res.string.settings_translation_size_title),
                    subtitle = stringResource(Res.string.settings_translation_size_summary),
                    value = settings.translationFontScale,
                    valueRange = 0.9f..1.4f,
                    valueLabel = { multiplierLabel(it) },
                    enabled = settings.showTranslation,
                    onValueChange = onTranslationFontScaleChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_reference))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                SettingsSwitchTile(
                    shape = settingsGroupShape(0, 1),
                    icon = { SettingsIcon(AppIcons.Visibility) },
                    title = stringResource(Res.string.settings_reference_title),
                    subtitle = stringResource(Res.string.settings_reference_summary),
                    checked = settings.showReference,
                    onCheckedChange = onShowReferenceChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsSectionLabel(stringResource(Res.string.settings_reading_section_counter))
        }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            SettingsGroup {
                SettingsSwitchTile(
                    shape = settingsGroupShape(0, 1),
                    icon = { SettingsIcon(AppIcons.Next) },
                    title = stringResource(Res.string.settings_auto_advance_title),
                    subtitle = stringResource(Res.string.settings_auto_advance_summary),
                    checked = settings.autoAdvanceAfterCount,
                    onCheckedChange = onAutoAdvanceAfterCountChange,
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ArabicFontBottomSheet(
    selectedFont: ArabicFontFamily,
    onFontSelected: (ArabicFontFamily) -> Unit,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState()
    val fontItemColors = ListItemDefaults.colors()
    val fontItemShapes = ListItemDefaults.shapes()

    fun selectFont(fontFamily: ArabicFontFamily) {
        scope.launch { bottomSheetState.hide() }.invokeOnCompletion {
            onFontSelected(fontFamily)
            onDismiss()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(Res.string.settings_arabic_font_sheet_title),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 16.dp),
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clip(MaterialTheme.shapes.large),
            ) {
                itemsIndexed(
                    ArabicFontFamily.entries,
                    key = { _, item -> item.name },
                ) { _, item ->
                    val selected = item == selectedFont

                    SegmentedListItem(
                        onClick = { selectFont(item) },
                        content = { Text(item.label()) },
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
                        shapes = fontItemShapes,
                        colors = fontItemColors,
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun CollectionTitleLanguageTile(
    shape: RoundedCornerShape,
    selectedLanguage: CollectionTitleLanguage,
    onLanguageSelected: (CollectionTitleLanguage) -> Unit,
) {
    SettingsStaticTile(shape = shape) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SettingsIcon(AppIcons.Read)
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(Res.string.settings_collection_titles_title),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                    )
                    Text(
                        text = stringResource(Res.string.settings_collection_titles_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ConnectedChoiceRow(
                options = CollectionTitleLanguage.entries,
                selected = selectedLanguage,
                labelFor = { it.label() },
                onSelected = onLanguageSelected,
            )
        }
    }
}

// Font names are proper nouns and stay untranslated.
internal fun ArabicFontFamily.label(): String {
    return when (this) {
        ArabicFontFamily.AMIRI -> "Amiri"
        ArabicFontFamily.NOTO_NASKH -> "Noto Naskh"
        ArabicFontFamily.SCHEHERAZADE -> "Scheherazade"
    }
}

@Composable
internal fun CollectionTitleLanguage.label(): String {
    return stringResource(
        when (this) {
            CollectionTitleLanguage.ENGLISH -> Res.string.settings_collection_titles_english
            CollectionTitleLanguage.ARABIC -> Res.string.settings_collection_titles_arabic
        },
    )
}
