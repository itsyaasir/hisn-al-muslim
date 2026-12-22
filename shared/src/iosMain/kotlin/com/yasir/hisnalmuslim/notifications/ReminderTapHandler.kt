package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.core.model.ReminderKind
import com.yasir.hisnalmuslim.core.model.fixedCollectionId
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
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
 * Turns a tapped reminder into [openTarget], and shows reminders while the app is open too.
 * The delegate is a separate object because Koin cannot register a subclass of NSObject.
 */
class ReminderTapHandler(
    private val dhikrRepository: DhikrRepository,
) {
    private val scope = CoroutineScope(Dispatchers.Main)
    private val _openTarget = MutableStateFlow<NotificationOpenTarget?>(null)
    val openTarget: StateFlow<NotificationOpenTarget?> = _openTarget.asStateFlow()

    // The notification center keeps only a weak reference to its delegate.
    private val delegate = ReminderNotificationDelegate(::onReminderTapped)

    fun attach(center: UNUserNotificationCenter) {
        center.delegate = delegate
    }

    fun onTargetOpened() {
        _openTarget.value = null
    }

    private fun onReminderTapped(kind: ReminderKind) {
        scope.launch { _openTarget.value = openTargetFor(kind) }
    }

    private suspend fun openTargetFor(kind: ReminderKind): NotificationOpenTarget? {
        val collectionId = kind.fixedCollectionId
            ?: return dhikrRepository.getRandomDhikr()?.let { NotificationOpenTarget(it.id, it.collectionId) }
        return dhikrRepository.getCollectionById(collectionId)
            ?.let { NotificationOpenTarget(it.firstDhikrId, it.id) }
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
