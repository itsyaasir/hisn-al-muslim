package com.yasir.hisnalmuslim.notifications

import kotlinx.coroutines.suspendCancellableCoroutine
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNAuthorizationStatusDenied
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNUserNotificationCenter
import kotlin.coroutines.resume

/** Asks for permission the first time; after that iOS answers with the user's earlier choice. */
internal suspend fun UNUserNotificationCenter.requestReminderPermission(): Boolean =
    suspendCancellableCoroutine { continuation ->
        requestAuthorizationWithOptions(
            options = UNAuthorizationOptionAlert or UNAuthorizationOptionSound,
        ) { granted, _ -> continuation.resume(granted) }
    }

/** True once the user has turned notifications off; false while they have not been asked. */
internal suspend fun UNUserNotificationCenter.areNotificationsDenied(): Boolean =
    suspendCancellableCoroutine { continuation ->
        getNotificationSettingsWithCompletionHandler { settings ->
            continuation.resume(settings?.authorizationStatus == UNAuthorizationStatusDenied)
        }
    }

internal suspend fun UNUserNotificationCenter.pendingRequests(): List<UNNotificationRequest> =
    suspendCancellableCoroutine { continuation ->
        getPendingNotificationRequestsWithCompletionHandler { requests ->
            continuation.resume(requests.orEmpty().filterIsInstance<UNNotificationRequest>())
        }
    }
