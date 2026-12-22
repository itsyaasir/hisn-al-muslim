package com.yasir.hisnalmuslim.app

import android.Manifest
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yasir.hisnalmuslim.notifications.PendingOpenTarget
import com.yasir.hisnalmuslim.notifications.ReminderContract
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val appViewModel: AppViewModel by viewModel()
    private val pendingOpenTarget: PendingOpenTarget by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // A recreated activity still has the intent that first started it, but opened it long ago.
        if (savedInstanceState == null) handleIntent(intent)

        // Waiting for the tapped dhikr too keeps Home from flashing by before the reader.
        splashScreen.setKeepOnScreenCondition {
            !appViewModel.uiState.value.isReady || pendingOpenTarget.isPending
        }

        setContent {
            val uiState by appViewModel.uiState.collectAsStateWithLifecycle()
            NotificationPermissionEffect(
                shouldRequestPermission = uiState.shouldPromptNotificationPermission,
                onPromptHandled = appViewModel::markNotificationPermissionPrompted,
            )
            HisnulMuslimRoot(
                themeSettings = uiState.themeSettings,
                onExit = ::finish,
            )
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val target = ReminderContract.extractOpenTarget(intent) ?: return
        pendingOpenTarget.openCollection(target.collectionId, target.dhikrId)
    }
}

@Composable
private fun NotificationPermissionEffect(
    shouldRequestPermission: Boolean,
    onPromptHandled: () -> Unit,
) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) {
        onPromptHandled()
    }

    LaunchedEffect(shouldRequestPermission) {
        if (!shouldRequestPermission) return@LaunchedEffect
        if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.TIRAMISU) {
            onPromptHandled()
            return@LaunchedEffect
        }

        val permissionGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS,
        ) == android.content.pm.PackageManager.PERMISSION_GRANTED

        if (permissionGranted) {
            onPromptHandled()
        } else {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}
