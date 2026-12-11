package com.yasir.hisnalmuslim.notifications

import android.app.AlarmManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings

/**
 * Exact alarms need the user-granted SCHEDULE_EXACT_ALARM access on Android 12+
 * (denied by default from Android 14). Without it reminders fall back to inexact
 * alarms, which the system may deliver some minutes late.
 */
object ExactAlarms {
    fun canSchedule(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true
        val alarmManager = context.getSystemService(AlarmManager::class.java) ?: return false
        return alarmManager.canScheduleExactAlarms()
    }

    /** Whether the user can be sent to a system screen to grant exact alarms. */
    fun isUserGrantable(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    fun settingsIntent(context: Context): Intent? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null
        return Intent(
            Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
            Uri.fromParts("package", context.packageName, null),
        )
    }
}
