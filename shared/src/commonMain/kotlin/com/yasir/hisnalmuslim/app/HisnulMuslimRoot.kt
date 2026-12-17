package com.yasir.hisnalmuslim.app

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.yasir.hisnalmuslim.core.designsystem.theme.HisnulMuslimTheme
import com.yasir.hisnalmuslim.core.model.ThemeSettings
import com.yasir.hisnalmuslim.navigation.HisnulMuslimNavHost
import com.yasir.hisnalmuslim.notifications.NotificationOpenTarget

@Composable
fun HisnulMuslimRoot(
    themeSettings: ThemeSettings,
    pendingNotificationTarget: NotificationOpenTarget? = null,
    onPendingNotificationTargetConsumed: () -> Unit = {},
    onExit: () -> Unit = {},
) {
    HisnulMuslimTheme(
        settings = themeSettings,
    ) {
        Surface {
            HisnulMuslimNavHost(
                pendingNotificationTarget = pendingNotificationTarget,
                onPendingNotificationTargetConsumed = onPendingNotificationTargetConsumed,
                onExit = onExit,
            )
        }
    }
}
