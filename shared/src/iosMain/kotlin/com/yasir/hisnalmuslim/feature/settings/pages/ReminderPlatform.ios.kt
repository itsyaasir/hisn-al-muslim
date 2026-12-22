package com.yasir.hisnalmuslim.feature.settings.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.yasir.hisnalmuslim.notifications.areNotificationsDenied
import com.yasir.hisnalmuslim.notifications.requestReminderPermission
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationOpenNotificationSettingsURLString
import platform.UserNotifications.UNUserNotificationCenter

@Composable
internal actual fun rememberReminderPlatform(): ReminderPlatform {
    val scope = rememberCoroutineScope()
    val platform = remember(scope) { IosReminderPlatform(scope) }
    LifecycleResumeEffect(platform) {
        platform.refresh()
        onPauseOrDispose {}
    }
    return platform
}

private class IosReminderPlatform(private val scope: CoroutineScope) : ReminderPlatform {
    private val center get() = UNUserNotificationCenter.currentNotificationCenter()

    // Stays true until the user has been asked, which happens when they turn reminders on.
    override var systemNotificationsEnabled by mutableStateOf(true)
        private set

    override val exactAlarmsNeedGrant: Boolean = false

    // iOS has no picker for system sounds; an app can only offer sound files it ships itself.
    override val canPickRingtone: Boolean = false

    fun refresh() {
        scope.launch { systemNotificationsEnabled = !center.areNotificationsDenied() }
    }

    override fun requestNotifications(onGranted: () -> Unit) {
        scope.launch {
            val granted = center.requestReminderPermission()
            systemNotificationsEnabled = granted
            if (granted) onGranted()
        }
    }

    override fun openNotificationSettings() {
        val url = NSURL.URLWithString(UIApplicationOpenNotificationSettingsURLString) ?: return
        UIApplication.sharedApplication.openURL(url, options = emptyMap<Any?, Any>(), completionHandler = null)
    }

    override fun openExactAlarmSettings() = Unit

    override fun pickTime(currentMinutes: Int, onSelected: (Int) -> Unit) =
        presentTimePicker(currentMinutes, onSelected)

    override fun pickRingtone(existingUri: String?, onPicked: (String?) -> Unit) = Unit

    override suspend fun ringtoneTitle(uri: String?): String? = null
}
