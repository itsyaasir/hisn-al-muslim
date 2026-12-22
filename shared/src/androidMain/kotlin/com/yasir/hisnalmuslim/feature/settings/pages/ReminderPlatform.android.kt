package com.yasir.hisnalmuslim.feature.settings.pages

import android.Manifest
import android.app.Activity
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.text.format.DateFormat
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.yasir.hisnalmuslim.notifications.ExactAlarms
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal actual fun rememberReminderPlatform(): ReminderPlatform {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val platform = remember(context) { AndroidReminderPlatform(context) }

    platform.ringtoneLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
        platform::onRingtonePicked,
    )
    platform.permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
        platform::onPermissionResult,
    )

    DisposableEffect(platform, lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) platform.refresh()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    return platform
}

private class AndroidReminderPlatform(private val context: Context) : ReminderPlatform {
    lateinit var ringtoneLauncher: ManagedActivityResultLauncher<Intent, ActivityResult>
    lateinit var permissionLauncher: ManagedActivityResultLauncher<String, Boolean>

    private var pendingRingtone: ((String?) -> Unit)? = null
    private var pendingGrant: (() -> Unit)? = null

    override var systemNotificationsEnabled by mutableStateOf(areSystemNotificationsEnabled(context))
        private set

    private var exactAlarmsAllowed by mutableStateOf(ExactAlarms.canSchedule(context))

    override val exactAlarmsNeedGrant: Boolean
        get() = !exactAlarmsAllowed && ExactAlarms.isUserGrantable()

    override val canPickRingtone: Boolean = true

    fun refresh() {
        systemNotificationsEnabled = areSystemNotificationsEnabled(context)
        exactAlarmsAllowed = ExactAlarms.canSchedule(context)
    }

    override fun requestNotifications(onGranted: () -> Unit) {
        val hasPermission = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
            PackageManager.PERMISSION_GRANTED
        if (hasPermission) {
            systemNotificationsEnabled = true
            onGranted()
        } else {
            pendingGrant = onGranted
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    fun onPermissionResult(granted: Boolean) {
        if (granted) {
            systemNotificationsEnabled = true
            pendingGrant?.invoke()
        } else {
            systemNotificationsEnabled = areSystemNotificationsEnabled(context)
        }
        pendingGrant = null
    }

    override fun openNotificationSettings() {
        val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
            }
        } else {
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.fromParts("package", context.packageName, null)
            }
        }
        context.startActivity(intent)
    }

    override fun openExactAlarmSettings() {
        ExactAlarms.settingsIntent(context)?.let(context::startActivity)
    }

    override fun pickTime(currentMinutes: Int, onSelected: (Int) -> Unit) {
        TimePickerDialog(
            context,
            { _, hourOfDay, minute -> onSelected((hourOfDay * 60) + minute) },
            currentMinutes / 60,
            currentMinutes % 60,
            DateFormat.is24HourFormat(context),
        ).show()
    }

    override fun pickRingtone(existingUri: String?, onPicked: (String?) -> Unit) {
        pendingRingtone = onPicked
        val intent = Intent(RingtoneManager.ACTION_RINGTONE_PICKER).apply {
            putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, RingtoneManager.TYPE_NOTIFICATION)
            putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true)
            putExtra(RingtoneManager.EXTRA_RINGTONE_DEFAULT_URI, Settings.System.DEFAULT_NOTIFICATION_URI)
            putExtra(
                RingtoneManager.EXTRA_RINGTONE_EXISTING_URI,
                existingUri?.let(Uri::parse) ?: Settings.System.DEFAULT_NOTIFICATION_URI,
            )
            putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, false)
        }
        ringtoneLauncher.launch(intent)
    }

    fun onRingtonePicked(result: ActivityResult) {
        val pickedUri = if (result.resultCode == Activity.RESULT_OK) {
            @Suppress("DEPRECATION")
            result.data?.getParcelableExtra<Uri>(RingtoneManager.EXTRA_RINGTONE_PICKED_URI)
        } else {
            null
        }
        pendingRingtone?.invoke(pickedUri?.toString())
        pendingRingtone = null
    }

    override suspend fun ringtoneTitle(uri: String?): String? = withContext(Dispatchers.IO) {
        val parsed = uri?.let(Uri::parse) ?: Settings.System.DEFAULT_NOTIFICATION_URI
        val ringtone = runCatching { RingtoneManager.getRingtone(context, parsed) }.getOrNull()
        ringtone?.getTitle(context)?.takeIf { it.isNotBlank() }
    }
}

private fun areSystemNotificationsEnabled(context: Context): Boolean {
    val permissionGranted = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
        PackageManager.PERMISSION_GRANTED
    return permissionGranted && NotificationManagerCompat.from(context).areNotificationsEnabled()
}
