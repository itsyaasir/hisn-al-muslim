package com.yasir.hisnalmuslim.feature.settings.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

// Placeholder until iOS reminders land (step 4): no permission flow or pickers yet.
@Composable
internal actual fun rememberReminderPlatform(): ReminderPlatform = remember { IosReminderPlatform }

private object IosReminderPlatform : ReminderPlatform {
    override val systemNotificationsEnabled: Boolean = true
    override val exactAlarmsNeedGrant: Boolean = false
    override fun requestNotifications(onGranted: () -> Unit) = onGranted()
    override fun openNotificationSettings() = Unit
    override fun openExactAlarmSettings() = Unit
    override fun pickTime(currentMinutes: Int, onSelected: (Int) -> Unit) = Unit
    override fun pickRingtone(existingUri: String?, onPicked: (String?) -> Unit) = Unit
    override suspend fun ringtoneTitle(uri: String?): String? = null
}
