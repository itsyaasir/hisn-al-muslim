package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.ReminderKind
import com.yasir.hisnalmuslim.core.model.displayTitle
import com.yasir.hisnalmuslim.core.model.fixedCollectionId
import com.yasir.hisnalmuslim.core.model.reminderPreferences
import com.yasir.hisnalmuslim.core.model.shouldDeliverReminder
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.resources.Res
import com.yasir.hisnalmuslim.resources.repeatable_reminder_notification_title
import org.jetbrains.compose.resources.getString
import platform.Foundation.NSDateComponents
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNTimeIntervalNotificationTrigger
import platform.UserNotifications.UNUserNotificationCenter

/**
 * Keeps one repeating notification request per enabled reminder, identified by the kind's name.
 * iOS delivers them without running the app, and calendar triggers follow the wall clock, so
 * unlike Android nothing has to be scheduled again after a delivery, a reboot or a time change.
 */
class IosReminderScheduler(
    private val dhikrRepository: DhikrRepository,
) : ReminderSync {
    override suspend fun syncAll(settings: AppSettings) {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        val requests = ReminderKind.entries.mapNotNull { kind ->
            val title = if (settings.shouldDeliverReminder(kind)) reminderTitle(kind, settings) else null
            title?.let { reminderRequest(kind, it, settings.reminderPreferences(kind).triggerMinutes) }
        }

        val unwanted = ReminderKind.entries.map { it.name } - requests.map { it.identifier }.toSet()
        center.removePendingNotificationRequestsWithIdentifiers(unwanted)
        center.removeDeliveredNotificationsWithIdentifiers(unwanted)
        if (requests.isEmpty()) return

        // Normally granted on the reminders page already. Settings restored from a backup of
        // another phone come without the permission, and this is where that gets asked.
        center.requestReminderPermission()

        val pending = center.pendingRequests()
        requests
            // Adding the repeatable reminder again would restart its countdown on every launch.
            .filterNot { request -> pending.any { it.isSameRepeatable(request) } }
            .forEach { center.addNotificationRequest(it, withCompletionHandler = null) }
    }

    private suspend fun reminderTitle(kind: ReminderKind, settings: AppSettings): String? {
        val collectionId = kind.fixedCollectionId
            ?: return getString(Res.string.repeatable_reminder_notification_title)
        return dhikrRepository.getCollectionById(collectionId)?.displayTitle(settings)
    }
}

/** [triggerMinutes] is the time of day, or the interval for [ReminderKind.REPEATABLE]. */
internal fun reminderRequest(kind: ReminderKind, title: String, triggerMinutes: Int): UNNotificationRequest {
    val content = UNMutableNotificationContent().apply {
        setTitle(title)
        setSound(UNNotificationSound.defaultSound)
    }
    val trigger = if (kind == ReminderKind.REPEATABLE) {
        UNTimeIntervalNotificationTrigger.triggerWithTimeInterval(triggerMinutes * 60.0, repeats = true)
    } else {
        val timeOfDay = NSDateComponents().apply {
            hour = (triggerMinutes / 60).toLong()
            minute = (triggerMinutes % 60).toLong()
        }
        UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(timeOfDay, repeats = true)
    }
    return UNNotificationRequest.requestWithIdentifier(kind.name, content, trigger)
}

internal fun UNNotificationRequest.isSameRepeatable(other: UNNotificationRequest): Boolean {
    val interval = (trigger as? UNTimeIntervalNotificationTrigger)?.timeInterval ?: return false
    return identifier == other.identifier &&
        interval == (other.trigger as? UNTimeIntervalNotificationTrigger)?.timeInterval &&
        content.title == other.content.title
}
