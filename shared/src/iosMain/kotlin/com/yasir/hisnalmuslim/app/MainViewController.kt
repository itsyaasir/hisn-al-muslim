package com.yasir.hisnalmuslim.app

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.window.ComposeUIViewController
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.notifications.PendingOpenTarget
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import platform.UIKit.UIViewController

/** The whole app as one view controller, hosted by the SwiftUI shell in iosApp. */
@Suppress("FunctionName", "unused") // Called from Swift.
fun MainViewController(): UIViewController = ComposeUIViewController {
    val appViewModel = koinViewModel<AppViewModel>()
    val uiState by appViewModel.uiState.collectAsStateWithLifecycle()
    // Same gate as Android's splash screen: show nothing until the seed import is done.
    if (uiState.isReady) {
        // iOS refuses to schedule while notifications are off, so catch up when the user returns
        // from turning them on in Settings.
        val lifecycleOwner = LocalLifecycleOwner.current
        LaunchedEffect(lifecycleOwner) {
            lifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) { appViewModel.syncReminders() }
        }

        // Gives the widget its first content, and new content after an app update.
        val widgetRefresher = koinInject<DailyDhikrWidgetRefresher>()
        LaunchedEffect(widgetRefresher) { widgetRefresher.refresh() }

        val pendingOpenTarget = koinInject<PendingOpenTarget>()
        val openTarget by pendingOpenTarget.target.collectAsStateWithLifecycle()
        HisnulMuslimRoot(
            themeSettings = uiState.themeSettings,
            pendingNotificationTarget = openTarget,
            onPendingNotificationTargetConsumed = pendingOpenTarget::onOpened,
        )
    }
}
