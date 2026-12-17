package com.yasir.hisnalmuslim.feature.settings

import com.yasir.hisnalmuslim.core.platform.localizedDecimal
import com.yasir.hisnalmuslim.core.platform.localizedNumber
import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.designsystem.component.FloatingIconButton
import com.yasir.hisnalmuslim.core.designsystem.component.FloatingTopBarScaffold
import com.yasir.hisnalmuslim.core.designsystem.component.mergePaddingValues
import com.yasir.hisnalmuslim.core.designsystem.theme.appTopBarContainerColor
import com.yasir.hisnalmuslim.core.designsystem.theme.groupedItemShape
import com.yasir.hisnalmuslim.core.designsystem.theme.groupedTileContainerColor

internal val PaneMaxWidth = 600.dp

@Composable
internal fun SettingsSectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun SettingsPageScaffold(
    contentPadding: PaddingValues,
    title: String,
    onBack: (() -> Unit)? = null,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit,
) {
    val topBarContainer = appTopBarContainerColor()
    val layoutDirection = LocalLayoutDirection.current

    FloatingTopBarScaffold(
        contentPadding = contentPadding,
        title = title,
        containerColor = topBarContainer,
        navigation = onBack?.let { back ->
            {
                FloatingIconButton(
                    icon = AppIcons.ChevronBack,
                    contentDescription = stringResource(Res.string.common_back),
                    onClick = back,
                    iconSize = 18.dp,
                )
            }
        },
    ) { innerPadding ->
        val listContentPadding = mergePaddingValues(
            innerPadding,
            PaddingValues(horizontal = 16.dp),
            layoutDirection,
        )
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = PaneMaxWidth),
                contentPadding = listContentPadding,
                content = content,
            )
        }
    }
}

@Composable
internal fun SettingsGroup(content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp), content = content)
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun SettingsNavigationTile(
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
                imageVector = AppIcons.ChevronForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
            )
        },
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun SettingsSwitchTile(
    shape: RoundedCornerShape,
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
) {
    SettingsSegmentedTile(
        enabled = enabled,
        onClick = { onCheckedChange(!checked) },
        shape = shape,
        icon = icon,
        title = title,
        subtitle = subtitle,
        trailingContent = {
            Switch(
                checked = checked,
                enabled = enabled,
                onCheckedChange = onCheckedChange,
                thumbContent = {
                    if (checked) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_check),
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    } else {
                        Icon(
                            imageVector = AppIcons.Close,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    }
                },
            )
        },
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun SettingsSegmentedTile(
    enabled: Boolean = true,
    onClick: () -> Unit,
    shape: RoundedCornerShape,
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String? = null,
    trailingContent: @Composable () -> Unit,
) {
    SegmentedListItem(
        enabled = enabled,
        onClick = onClick,
        leadingContent = { icon() },
        content = {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
            )
        },
        supportingContent = subtitle?.let {
            {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        },
        trailingContent = trailingContent,
        colors = settingsListItemColors(),
        shapes = settingsSegmentedListItemShapes(shape),
    )
}

@Composable
internal fun SettingsCardNavigationRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .alpha(if (enabled) 1f else 0.56f),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHighest,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.size(42.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = AppIcons.ChevronForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
internal fun SettingsSliderTile(
    shape: RoundedCornerShape,
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    valueLabel: @Composable (Float) -> String,
    enabled: Boolean = true,
    onValueChange: (Float) -> Unit,
) {
    var sliderValue by remember(value) { mutableFloatStateOf(value) }
    SettingsStaticTile(shape = shape) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (enabled) 1f else 0.56f),
        ) {
            Row(
                modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                icon()
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text = valueLabel(sliderValue),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Row(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Spacer(Modifier.width(40.dp))
                Slider(
                    value = sliderValue,
                    onValueChange = { sliderValue = it },
                    onValueChangeFinished = {
                        if (sliderValue != value) {
                            onValueChange(sliderValue)
                        }
                    },
                    enabled = enabled,
                    valueRange = valueRange,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
internal fun <T> ConnectedChoiceRow(
    options: List<T>,
    selected: T,
    labelFor: @Composable (T) -> String,
    onSelected: (T) -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        shape = RoundedCornerShape(22.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            options.forEachIndexed { index, option ->
                val isSelected = option == selected
                val optionShape = connectedChoiceShape(index, options.size)
                Surface(
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        Color.Transparent
                    },
                    shape = optionShape,
                    modifier = Modifier
                        .weight(1f)
                        .clip(optionShape)
                        .clickable { onSelected(option) },
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = labelFor(option),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun settingsListItemColors() = ListItemDefaults.colors(
    containerColor = groupedTileContainerColor(),
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun settingsSegmentedListItemShapes(
    shape: RoundedCornerShape,
) = ListItemDefaults.shapes(
    shape = shape,
    selectedShape = shape,
    pressedShape = shape,
    focusedShape = shape,
    hoveredShape = shape,
    draggedShape = shape,
)

@Composable
internal fun SettingsStaticTile(
    shape: RoundedCornerShape,
    content: @Composable () -> Unit,
) {
    Surface(
        color = groupedTileContainerColor(),
        shape = shape,
        modifier = Modifier.fillMaxWidth(),
    ) {
        content()
    }
}

@Composable
internal fun SettingsIcon(imageVector: androidx.compose.ui.graphics.vector.ImageVector) {
    Icon(
        imageVector = imageVector,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(24.dp),
    )
}

internal fun settingsGroupShape(index: Int, count: Int): RoundedCornerShape =
    groupedItemShape(index, count)

private val ConnectedSingleShape = RoundedCornerShape(18.dp)
private val ConnectedStartShape = RoundedCornerShape(
    topStart = 18.dp,
    bottomStart = 18.dp,
    topEnd = 10.dp,
    bottomEnd = 10.dp,
)
private val ConnectedMiddleShape = RoundedCornerShape(10.dp)
private val ConnectedEndShape = RoundedCornerShape(
    topStart = 10.dp,
    bottomStart = 10.dp,
    topEnd = 18.dp,
    bottomEnd = 18.dp,
)

internal fun connectedChoiceShape(index: Int, count: Int): RoundedCornerShape = when {
    count <= 1 -> ConnectedSingleShape
    index == 0 -> ConnectedStartShape
    index == count - 1 -> ConnectedEndShape
    else -> ConnectedMiddleShape
}

@Composable
internal fun percentageLabel(value: Float): String {
    return stringResource(Res.string.settings_percentage_value, localizedNumber((value * 100).toInt()))
}

@Composable
internal fun multiplierLabel(value: Float): String {
    return stringResource(Res.string.settings_multiplier_value, localizedDecimal(value, fractionDigits = 2))
}
