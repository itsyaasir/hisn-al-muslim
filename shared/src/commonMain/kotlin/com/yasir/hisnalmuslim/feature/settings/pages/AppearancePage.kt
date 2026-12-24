package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import com.yasir.hisnalmuslim.core.platform.platformDynamicSeedColor
import com.yasir.hisnalmuslim.feature.settings.ConnectedChoiceRow
import com.yasir.hisnalmuslim.feature.settings.SettingsGroup
import com.yasir.hisnalmuslim.feature.settings.SettingsIcon
import com.yasir.hisnalmuslim.feature.settings.SettingsPageScaffold
import com.yasir.hisnalmuslim.feature.settings.SettingsSliderTile
import com.yasir.hisnalmuslim.feature.settings.SettingsStaticTile
import com.yasir.hisnalmuslim.feature.settings.SettingsSwitchTile
import com.yasir.hisnalmuslim.feature.settings.percentageLabel
import com.yasir.hisnalmuslim.feature.settings.settingsGroupShape
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.designsystem.theme.groupedTileContainerColor
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.DefaultThemeSeedColor
import com.yasir.hisnalmuslim.core.model.MonochromeThemeSeedColor
import com.yasir.hisnalmuslim.core.model.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AppearancePage(
    contentPadding: PaddingValues,
    settings: AppSettings,
    onBack: () -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onDynamicColorChange: (Boolean) -> Unit,
    onPureBlackThemeChange: (Boolean) -> Unit,
    onThemeSeedColorChange: (Long) -> Unit,
) {
    // iOS and Android 11 and older have no wallpaper colours, so the switch would do nothing.
    val hasDynamicColor = platformDynamicSeedColor(darkTheme = false) != null
    SettingsPageScaffold(
        contentPadding = contentPadding,
        title = stringResource(Res.string.settings_appearance_title),
        onBack = onBack,
    ) {
        item { Spacer(Modifier.height(4.dp)) }

        item {
            SettingsGroup {
                AppearanceModeTile(
                    shape = settingsGroupShape(0, 1),
                    selectedMode = settings.themeMode,
                    onModeSelected = onThemeModeChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                if (hasDynamicColor) {
                    SettingsSwitchTile(
                        shape = settingsGroupShape(0, 2),
                        icon = { SettingsIcon(AppIcons.Palette) },
                        title = stringResource(Res.string.settings_dynamic_color_title),
                        subtitle = stringResource(Res.string.settings_dynamic_color_summary),
                        checked = settings.dynamicColorEnabled,
                        onCheckedChange = onDynamicColorChange,
                    )
                }
                SettingsSwitchTile(
                    shape = if (hasDynamicColor) settingsGroupShape(1, 2) else settingsGroupShape(0, 1),
                    icon = { SettingsIcon(AppIcons.DarkMode) },
                    title = stringResource(Res.string.settings_black_theme_title),
                    subtitle = stringResource(Res.string.settings_black_theme_summary),
                    checked = settings.pureBlackThemeEnabled,
                    onCheckedChange = onPureBlackThemeChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                SettingsSliderTile(
                    shape = settingsGroupShape(0, 1),
                    icon = { SettingsIcon(AppIcons.TextSize) },
                    title = stringResource(Res.string.settings_interface_size_title),
                    subtitle = stringResource(Res.string.settings_interface_size_summary),
                    value = settings.fontScale,
                    valueRange = 0.85f..1.35f,
                    valueLabel = { percentageLabel(it) },
                    onValueChange = onFontScaleChange,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            SettingsGroup {
                ThemeColorTile(
                    shape = settingsGroupShape(0, 1),
                    selectedColor = settings.themeSeedColor,
                    onColorSelected = onThemeSeedColorChange,
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun AppearanceModeTile(
    shape: RoundedCornerShape,
    selectedMode: ThemeMode,
    onModeSelected: (ThemeMode) -> Unit,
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
                SettingsIcon(AppIcons.Palette)
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(Res.string.settings_theme_title),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                    )
                    Text(
                        text = stringResource(Res.string.settings_theme_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ConnectedChoiceRow(
                options = ThemeMode.entries,
                selected = selectedMode,
                labelFor = { it.label() },
                onSelected = onModeSelected,
            )
        }
    }
}

internal val ThemeSeedOptions = listOf(
    DefaultThemeSeedColor,
    MonochromeThemeSeedColor,
    0xFFFEB4A7,
    0xFFFFB3C0,
    0xFFFCAAFF,
    0xFFB9C3FF,
    0xFF62D3FF,
    0xFF44D9F1,
    0xFF52DBC9,
    0xFF78DD77,
    0xFF9FD75C,
    0xFFC1D02D,
    0xFFFABD00,
    0xFFFFB86E,
)

@Composable
private fun ThemeColorTile(
    shape: RoundedCornerShape,
    selectedColor: Long,
    onColorSelected: (Long) -> Unit,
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
                SettingsIcon(AppIcons.Palette)
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(Res.string.settings_color_scheme_title),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                    )
                    Text(
                        text = stringResource(Res.string.settings_color_scheme_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(
                    items = ThemeSeedOptions,
                    key = { it },
                ) { colorValue ->
                    ThemeSeedSwatch(
                        colorValue = colorValue,
                        selected = colorValue == selectedColor,
                        onClick = { onColorSelected(colorValue) },
                    )
                }
            }
        }
    }
}

@Composable
internal fun ThemeSeedSwatch(
    colorValue: Long,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val isDefault = colorValue == DefaultThemeSeedColor
    val isMonochrome = colorValue == MonochromeThemeSeedColor
    val swatchColor = when {
        isDefault -> groupedTileContainerColor()
        isMonochrome -> Color.White
        else -> Color(colorValue)
    }
    val indicatorColor = when {
        isDefault -> MaterialTheme.colorScheme.primary
        isMonochrome -> MaterialTheme.colorScheme.primary
        else -> Color.Black.copy(alpha = 0.72f)
    }

    Surface(
        color = swatchColor,
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = RoundedCornerShape(18.dp),
            )
            .clickable(onClick = onClick),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            if (isMonochrome) {
                Row(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(Color.White),
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(Color(0xFF141414)),
                    )
                }
            }
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(
                            if (isMonochrome) MaterialTheme.colorScheme.surface else Color.Transparent,
                            CircleShape,
                        )
                        .padding(if (isMonochrome) 2.dp else 0.dp)
                        .background(indicatorColor, CircleShape),
                )
            } else if (isDefault) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                            CircleShape,
                        ),
                )
            }
        }
    }
}

@Composable
internal fun ThemeMode.label(): String {
    return stringResource(
        when (this) {
            ThemeMode.SYSTEM -> Res.string.settings_theme_mode_system
            ThemeMode.LIGHT -> Res.string.settings_theme_mode_light
            ThemeMode.DARK -> Res.string.settings_theme_mode_dark
        },
    )
}
