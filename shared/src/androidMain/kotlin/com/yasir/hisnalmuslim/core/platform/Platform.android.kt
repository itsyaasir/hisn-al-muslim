package com.yasir.hisnalmuslim.core.platform

import android.animation.ValueAnimator
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.text.format.DateFormat
import android.text.format.DateUtils
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale

internal actual fun firstStrongCharIsRightToLeft(text: String): Boolean {
    for (char in text) {
        when (Character.getDirectionality(char)) {
            Character.DIRECTIONALITY_LEFT_TO_RIGHT -> return false
            Character.DIRECTIONALITY_RIGHT_TO_LEFT,
            Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC,
            -> return true
        }
    }
    return false
}

internal actual fun formatInteger(value: Int, languageTag: String, useGrouping: Boolean): String =
    NumberFormat.getIntegerInstance(Locale.forLanguageTag(languageTag))
        .apply { isGroupingUsed = useGrouping }
        .format(value)

internal actual fun formatDecimal(value: Double, languageTag: String, fractionDigits: Int): String =
    NumberFormat.getNumberInstance(Locale.forLanguageTag(languageTag))
        .apply {
            isGroupingUsed = false
            minimumFractionDigits = fractionDigits
            maximumFractionDigits = fractionDigits
        }
        .format(value)

@Composable
internal actual fun systemAnimationsEnabled(): Boolean =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ValueAnimator.areAnimatorsEnabled() else true

@Composable
internal actual fun platformDynamicSeedColor(darkTheme: Boolean): Color? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null
    val context = LocalContext.current
    return remember(context, darkTheme) {
        if (darkTheme) dynamicDarkColorScheme(context).primary else dynamicLightColorScheme(context).primary
    }
}

@Composable
internal actual fun SystemBarAppearance(darkTheme: Boolean, followsSystem: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    LaunchedEffect(view, darkTheme) {
        val window = (view.context as? Activity)?.window ?: return@LaunchedEffect
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !darkTheme
            isAppearanceLightNavigationBars = !darkTheme
        }
    }
}

@Composable
internal actual fun rememberAppVersion(): AppVersion {
    val context = LocalContext.current
    return remember(context) {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            info.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            info.versionCode.toLong()
        }
        AppVersion(name = info.versionName.orEmpty(), code = code.toString())
    }
}

@Composable
internal actual fun rememberDateTimeFormatter(): DateTimeFormatter {
    val context = LocalContext.current
    return remember(context) { AndroidDateTimeFormatter(context) }
}

private class AndroidDateTimeFormatter(private val context: Context) : DateTimeFormatter {
    override fun dayWithWeekday(epochMillis: Long): String = DateUtils.formatDateTime(
        context,
        epochMillis,
        DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_SHOW_WEEKDAY or DateUtils.FORMAT_ABBREV_ALL,
    )

    override fun time(epochMillis: Long): String =
        DateUtils.formatDateTime(context, epochMillis, DateUtils.FORMAT_SHOW_TIME)

    override fun timeOfDay(minutesOfDay: Int): String {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, minutesOfDay / 60)
            set(Calendar.MINUTE, minutesOfDay % 60)
        }
        return DateFormat.getTimeFormat(context).format(calendar.time)
    }
}
