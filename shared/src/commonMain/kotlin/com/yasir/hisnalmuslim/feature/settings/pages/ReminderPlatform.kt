package com.yasir.hisnalmuslim.feature.settings.pages

import androidx.compose.runtime.Composable

/**
 * Platform side of the reminders page: notification permission, exact-alarm access,
 * the time and sound pickers. State properties are Compose state, refreshed on resume.
 */
internal interface ReminderPlatform {
    val systemNotificationsEnabled: Boolean

    /** True when exact alarms are denied and the user can grant them in system settings. */
    val exactAlarmsNeedGrant: Boolean

    /** Asks for notification permission if needed; [onGranted] runs once it is held. */
    fun requestNotifications(onGranted: () -> Unit)

    fun openNotificationSettings()

    fun openExactAlarmSettings()

    fun pickTime(currentMinutes: Int, onSelected: (Int) -> Unit)

    /** False where the system offers no sound picker; the page then leaves the sound out. */
    val canPickRingtone: Boolean

    /** [onPicked] gets the new sound URI, or null when the picker is cancelled. */
    fun pickRingtone(existingUri: String?, onPicked: (String?) -> Unit)

    suspend fun ringtoneTitle(uri: String?): String?
}

@Composable
internal expect fun rememberReminderPlatform(): ReminderPlatform
