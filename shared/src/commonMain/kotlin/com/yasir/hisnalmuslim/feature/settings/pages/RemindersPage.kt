package com.yasir.hisnalmuslim.feature.settings.pages

import com.yasir.hisnalmuslim.core.platform.localizedNumber
import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import com.yasir.hisnalmuslim.feature.settings.SettingsCardNavigationRow
import com.yasir.hisnalmuslim.feature.settings.SettingsGroup
import com.yasir.hisnalmuslim.feature.settings.SettingsIcon
import com.yasir.hisnalmuslim.feature.settings.SettingsPageScaffold
import com.yasir.hisnalmuslim.feature.settings.SettingsSectionLabel
import com.yasir.hisnalmuslim.feature.settings.SettingsStaticTile
import com.yasir.hisnalmuslim.feature.settings.SettingsSwitchTile
import com.yasir.hisnalmuslim.feature.settings.settingsGroupShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.RepeatableReminderPattern
import com.yasir.hisnalmuslim.core.model.ReminderKind
import kotlinx.coroutines.launch
import com.yasir.hisnalmuslim.core.platform.rememberDateTimeFormatter

@Composable
internal fun RemindersPage(
    contentPadding: PaddingValues,
    settings: AppSettings,
    onBack: () -> Unit,
    onNotificationsEnabledChange: (Boolean) -> Unit,
    onReminderEnabledChange: (ReminderKind, Boolean) -> Unit,
    onReminderMinutesChange: (ReminderKind, Int) -> Unit,
    onReminderRingtoneUriChange: (ReminderKind, String?) -> Unit,
    onRepeatableReminderPatternChange: (RepeatableReminderPattern) -> Unit,
) {
    val platform = rememberReminderPlatform()
    val notificationsEnabled = settings.notificationsEnabled
    var showRepeatablePatternSheet by rememberSaveable { mutableStateOf(false) }

    fun requestNotificationsEnabled(enabled: Boolean) {
        if (enabled) {
            platform.requestNotifications { onNotificationsEnabledChange(true) }
        } else {
            onNotificationsEnabledChange(false)
        }
    }

    fun openRepeatablePatternSheet() {
        showRepeatablePatternSheet = true
    }

    fun dismissRepeatablePatternSheet() {
        showRepeatablePatternSheet = false
    }

    fun pickReminderTime(currentMinutes: Int, onMinutesSelected: (Int) -> Unit) {
        platform.pickTime(currentMinutes, onMinutesSelected)
    }

    fun pickReminderRingtone(kind: ReminderKind, existingUri: String?) {
        platform.pickRingtone(existingUri) { picked -> onReminderRingtoneUriChange(kind, picked) }
    }

    if (showRepeatablePatternSheet) {
        RepeatablePatternBottomSheet(
            selectedPattern = settings.repeatableReminderPattern,
            onPatternSelected = onRepeatableReminderPatternChange,
            onDismiss = ::dismissRepeatablePatternSheet,
        )
    }

    SettingsPageScaffold(
        contentPadding = contentPadding,
        title = stringResource(Res.string.settings_reminders_title),
        onBack = onBack,
    ) {
        item { Spacer(Modifier.height(4.dp)) }

        if (!platform.systemNotificationsEnabled) {
            item {
                ReminderNotice(
                    icon = AppIcons.Notifications,
                    title = stringResource(Res.string.settings_reminders_system_off_title),
                    body = stringResource(
                        Res.string.settings_reminders_system_off_body,
                        stringResource(Res.string.app_name),
                    ),
                    actionLabel = stringResource(Res.string.settings_reminders_open_settings),
                    onAction = platform::openNotificationSettings,
                )
            }

            item { Spacer(Modifier.height(12.dp)) }
        } else if (notificationsEnabled && platform.exactAlarmsNeedGrant) {
            item {
                ReminderNotice(
                    icon = AppIcons.Schedule,
                    title = stringResource(Res.string.settings_reminders_exact_alarm_title),
                    body = stringResource(Res.string.settings_reminders_exact_alarm_body),
                    actionLabel = stringResource(Res.string.settings_reminders_allow),
                    onAction = platform::openExactAlarmSettings,
                )
            }

            item { Spacer(Modifier.height(12.dp)) }
        }

        item {
            SettingsGroup {
                SettingsSwitchTile(
                    shape = settingsGroupShape(0, 1),
                    icon = { SettingsIcon(AppIcons.NotificationsActive) },
                    title = stringResource(Res.string.settings_reminders_enable),
                    checked = notificationsEnabled,
                    onCheckedChange = ::requestNotificationsEnabled,
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item { SettingsSectionLabel(stringResource(Res.string.settings_reminders_section_morning)) }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            ReminderGroup(
                title = stringResource(Res.string.settings_reminders_morning_title),
                description = stringResource(Res.string.settings_reminders_morning_summary),
                enabledIcon = { SettingsIcon(AppIcons.Sun) },
                notificationsEnabled = notificationsEnabled,
                enabled = settings.morningReminderEnabled,
                detailLabel = rememberFormattedReminderTime(settings.morningReminderMinutes),
                ringtoneLabel = rememberRingtoneLabel(platform, settings.morningReminderRingtoneUri),
                onEnabledChange = { onReminderEnabledChange(ReminderKind.MORNING, it) },
                onPickDetail = {
                    pickReminderTime(settings.morningReminderMinutes) {
                        onReminderMinutesChange(ReminderKind.MORNING, it)
                    }
                },
                onPickRingtone = {
                    pickReminderRingtone(ReminderKind.MORNING, settings.morningReminderRingtoneUri)
                },
            )
        }

        item { Spacer(Modifier.height(12.dp)) }

        item { SettingsSectionLabel(stringResource(Res.string.settings_reminders_section_evening)) }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            ReminderGroup(
                title = stringResource(Res.string.settings_reminders_evening_title),
                description = stringResource(Res.string.settings_reminders_evening_summary),
                enabledIcon = { SettingsIcon(AppIcons.DarkMode) },
                notificationsEnabled = notificationsEnabled,
                enabled = settings.eveningReminderEnabled,
                detailLabel = rememberFormattedReminderTime(settings.eveningReminderMinutes),
                ringtoneLabel = rememberRingtoneLabel(platform, settings.eveningReminderRingtoneUri),
                onEnabledChange = { onReminderEnabledChange(ReminderKind.EVENING, it) },
                onPickDetail = {
                    pickReminderTime(settings.eveningReminderMinutes) {
                        onReminderMinutesChange(ReminderKind.EVENING, it)
                    }
                },
                onPickRingtone = {
                    pickReminderRingtone(ReminderKind.EVENING, settings.eveningReminderRingtoneUri)
                },
            )
        }

        item { Spacer(Modifier.height(12.dp)) }

        item { SettingsSectionLabel(stringResource(Res.string.settings_reminders_section_sleeping)) }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            ReminderGroup(
                title = stringResource(Res.string.settings_reminders_sleeping_title),
                description = stringResource(Res.string.settings_reminders_sleeping_summary),
                enabledIcon = { SettingsIcon(AppIcons.Sleep) },
                notificationsEnabled = notificationsEnabled,
                enabled = settings.sleepingReminderEnabled,
                detailLabel = rememberFormattedReminderTime(settings.sleepingReminderMinutes),
                ringtoneLabel = rememberRingtoneLabel(platform, settings.sleepingReminderRingtoneUri),
                onEnabledChange = { onReminderEnabledChange(ReminderKind.SLEEPING, it) },
                onPickDetail = {
                    pickReminderTime(settings.sleepingReminderMinutes) {
                        onReminderMinutesChange(ReminderKind.SLEEPING, it)
                    }
                },
                onPickRingtone = {
                    pickReminderRingtone(ReminderKind.SLEEPING, settings.sleepingReminderRingtoneUri)
                },
            )
        }

        item { Spacer(Modifier.height(12.dp)) }

        item { SettingsSectionLabel(stringResource(Res.string.settings_reminders_section_repeatable)) }

        item { Spacer(Modifier.height(8.dp)) }

        item {
            RepeatableReminderGroup(
                enabledIcon = { SettingsIcon(AppIcons.Refresh) },
                notificationsEnabled = notificationsEnabled,
                enabled = settings.repeatableReminderEnabled,
                patternLabel = repeatableReminderPatternLabel(settings.repeatableReminderPattern),
                ringtoneLabel = rememberRingtoneLabel(platform, settings.repeatableReminderRingtoneUri),
                onEnabledChange = { onReminderEnabledChange(ReminderKind.REPEATABLE, it) },
                onPickPattern = ::openRepeatablePatternSheet,
                onPickRingtone = {
                    pickReminderRingtone(
                        ReminderKind.REPEATABLE,
                        settings.repeatableReminderRingtoneUri,
                    )
                },
            )
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun ReminderNotice(
    icon: ImageVector,
    title: String,
    body: String,
    actionLabel: String,
    onAction: () -> Unit,
) {
    SettingsStaticTile(shape = settingsGroupShape(0, 1)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.size(48.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            TextButton(onClick = onAction) {
                Text(actionLabel)
            }
        }
    }
}

@Composable
private fun ReminderGroup(
    title: String,
    description: String,
    enabledIcon: @Composable () -> Unit,
    notificationsEnabled: Boolean,
    enabled: Boolean,
    detailLabel: String,
    ringtoneLabel: String?,
    onEnabledChange: (Boolean) -> Unit,
    onPickDetail: () -> Unit,
    onPickRingtone: () -> Unit,
) {
    val controlsEnabled = notificationsEnabled && enabled
    ReminderCard(
        title = title,
        description = description,
        enabledIcon = enabledIcon,
        notificationsEnabled = notificationsEnabled,
        enabled = enabled,
        onEnabledChange = onEnabledChange,
        primaryDetailTitle = stringResource(Res.string.settings_reminders_time),
        primaryDetailLabel = detailLabel,
        onPickPrimaryDetail = onPickDetail,
        secondaryDetailLabel = ringtoneLabel,
        onPickSecondaryDetail = onPickRingtone,
        controlsEnabled = controlsEnabled,
    )
}

@Composable
private fun RepeatableReminderGroup(
    enabledIcon: @Composable () -> Unit,
    notificationsEnabled: Boolean,
    enabled: Boolean,
    patternLabel: String,
    ringtoneLabel: String?,
    onEnabledChange: (Boolean) -> Unit,
    onPickPattern: () -> Unit,
    onPickRingtone: () -> Unit,
) {
    val controlsEnabled = notificationsEnabled && enabled
    ReminderCard(
        title = stringResource(Res.string.settings_reminders_repeatable_title),
        description = stringResource(Res.string.settings_reminders_repeatable_summary),
        enabledIcon = enabledIcon,
        notificationsEnabled = notificationsEnabled,
        enabled = enabled,
        onEnabledChange = onEnabledChange,
        primaryDetailTitle = stringResource(Res.string.settings_reminders_time_pattern),
        primaryDetailLabel = patternLabel,
        onPickPrimaryDetail = onPickPattern,
        secondaryDetailLabel = ringtoneLabel,
        onPickSecondaryDetail = onPickRingtone,
        controlsEnabled = controlsEnabled,
    )
}

@Composable
private fun ReminderCard(
    title: String,
    description: String,
    enabledIcon: @Composable () -> Unit,
    notificationsEnabled: Boolean,
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit,
    primaryDetailTitle: String,
    primaryDetailLabel: String,
    onPickPrimaryDetail: () -> Unit,
    secondaryDetailLabel: String?,
    onPickSecondaryDetail: () -> Unit,
    controlsEnabled: Boolean,
) {
    SettingsStaticTile(shape = settingsGroupShape(0, 1)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.size(52.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        enabledIcon()
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = enabled,
                    enabled = notificationsEnabled,
                    onCheckedChange = onEnabledChange,
                    thumbContent = {
                        if (enabled) {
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
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
            )

            SettingsCardNavigationRow(
                icon = AppIcons.Schedule,
                title = primaryDetailTitle,
                subtitle = primaryDetailLabel,
                enabled = controlsEnabled,
                onClick = onPickPrimaryDetail,
            )
            if (secondaryDetailLabel != null) {
                SettingsCardNavigationRow(
                    icon = AppIcons.Music,
                    title = stringResource(Res.string.settings_reminders_ringtone),
                    subtitle = secondaryDetailLabel,
                    enabled = controlsEnabled,
                    onClick = onPickSecondaryDetail,
                )
            }
        }
    }
}

@Composable
private fun rememberFormattedReminderTime(minutes: Int): String {
    val formatter = rememberDateTimeFormatter()
    return remember(formatter, minutes) { formatter.timeOfDay(minutes) }
}

/** The chosen sound's name, or null where there is no choice to show. */
@Composable
private fun rememberRingtoneLabel(platform: ReminderPlatform, ringtoneUri: String?): String? {
    if (!platform.canPickRingtone) return null
    val defaultLabel = stringResource(Res.string.settings_reminders_default_sound)
    val label by produceState(initialValue = defaultLabel, key1 = platform, key2 = ringtoneUri) {
        value = platform.ringtoneTitle(ringtoneUri) ?: defaultLabel
    }
    return label
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun RepeatablePatternBottomSheet(
    selectedPattern: RepeatableReminderPattern,
    onPatternSelected: (RepeatableReminderPattern) -> Unit,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState()
    val listState = rememberLazyListState()
    val itemColors = ListItemDefaults.colors()
    val itemShapes = ListItemDefaults.shapes()

    fun selectPattern(pattern: RepeatableReminderPattern) {
        scope.launch { bottomSheetState.hide() }.invokeOnCompletion {
            onPatternSelected(pattern)
            onDismiss()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(Res.string.settings_reminders_pattern_sheet_title),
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
                itemsIndexed(
                    RepeatableReminderPattern.entries,
                    key = { _, item -> item.name },
                ) { _, item ->
                    val selected = item == selectedPattern

                    SegmentedListItem(
                        onClick = { selectPattern(item) },
                        content = { Text(repeatableReminderPatternLabel(item)) },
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
                        shapes = itemShapes,
                        colors = itemColors,
                    )
                }
            }
        }
    }
}

@Composable
internal fun repeatableReminderPatternLabel(pattern: RepeatableReminderPattern): String {
    val hours = pattern.intervalMinutes / 60
    return pluralStringResource(
        Res.plurals.settings_reminders_pattern_every_hours,
        hours,
        localizedNumber(hours),
    )
}
