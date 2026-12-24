package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.core.model.ReminderKind
import com.yasir.hisnalmuslim.core.model.fixedCollectionId
import platform.UserNotifications.UNNotification
import platform.UserNotifications.UNNotificationDefaultActionIdentifier
import platform.UserNotifications.UNNotificationPresentationOptionBanner
import platform.UserNotifications.UNNotificationPresentationOptionList
import platform.UserNotifications.UNNotificationPresentationOptionSound
import platform.UserNotifications.UNNotificationPresentationOptions
import platform.UserNotifications.UNNotificationResponse
import platform.UserNotifications.UNUserNotificationCenter
import platform.UserNotifications.UNUserNotificationCenterDelegateProtocol
import platform.darwin.NSObject

/**
 * Sends a tapped reminder to [PendingOpenTarget], and shows reminders while the app is open too.
 * The delegate is a separate object because Koin cannot register a subclass of NSObject.
 */
class ReminderTapHandler(
    private val pendingOpenTarget: PendingOpenTarget,
) {
    // The notification center keeps only a weak reference to its delegate.
    private val delegate = ReminderNotificationDelegate(::onReminderTapped)

    fun attach(center: UNUserNotificationCenter) {
        center.delegate = delegate
    }

    private fun onReminderTapped(kind: ReminderKind) {
        val collectionId = kind.fixedCollectionId
        if (collectionId != null) {
            pendingOpenTarget.openCollection(collectionId)
        } else {
            pendingOpenTarget.openRandomDhikr()
        }
    }
}

private class ReminderNotificationDelegate(
    private val onReminderTapped: (ReminderKind) -> Unit,
) : NSObject(), UNUserNotificationCenterDelegateProtocol {
    override fun userNotificationCenter(
        center: UNUserNotificationCenter,
        willPresentNotification: UNNotification,
        withCompletionHandler: (UNNotificationPresentationOptions) -> Unit,
    ) {
        withCompletionHandler(
            UNNotificationPresentationOptionBanner or
                UNNotificationPresentationOptionList or
                UNNotificationPresentationOptionSound,
        )
    }

    override fun userNotificationCenter(
        center: UNUserNotificationCenter,
        didReceiveNotificationResponse: UNNotificationResponse,
        withCompletionHandler: () -> Unit,
    ) {
        val identifier = didReceiveNotificationResponse.notification.request.identifier
        val kind = ReminderKind.entries.firstOrNull { it.name == identifier }
        if (kind != null && didReceiveNotificationResponse.actionIdentifier == UNNotificationDefaultActionIdentifier) {
            onReminderTapped(kind)
        }
        withCompletionHandler()
    }
}
