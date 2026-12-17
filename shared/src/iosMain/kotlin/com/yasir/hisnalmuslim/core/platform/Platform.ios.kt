package com.yasir.hisnalmuslim.core.platform

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import platform.Foundation.NSBundle
import platform.Foundation.NSCalendar
import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterNoStyle
import platform.Foundation.NSDateFormatterShortStyle
import platform.Foundation.NSLocale
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterDecimalStyle
import platform.Foundation.currentLocale
import platform.Foundation.dateWithTimeIntervalSince1970
import platform.UIKit.UIAccessibilityIsReduceMotionEnabled
import platform.UIKit.UIApplication
import platform.UIKit.UIScreen
import platform.UIKit.UIUserInterfaceStyle
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene

// Foundation has no public "strong directionality" lookup; Hebrew, Arabic, Syriac, Thaana,
// NKo and the Arabic presentation forms cover every right-to-left script the app shows.
internal actual fun firstStrongCharIsRightToLeft(text: String): Boolean {
    for (char in text) {
        val code = char.code
        if (code in 0x0590..0x08FF || code in 0xFB1D..0xFDFF || code in 0xFE70..0xFEFF) return true
        if (char.isLetter()) return false
    }
    return false
}

internal actual fun formatInteger(value: Int, languageTag: String, useGrouping: Boolean): String {
    val formatter = NSNumberFormatter().apply {
        locale = NSLocale(localeIdentifier = languageTag)
        numberStyle = NSNumberFormatterDecimalStyle
        usesGroupingSeparator = useGrouping
    }
    return formatter.stringFromNumber(NSNumber(int = value)) ?: value.toString()
}

internal actual fun formatDecimal(value: Double, languageTag: String, fractionDigits: Int): String {
    val formatter = NSNumberFormatter().apply {
        locale = NSLocale(localeIdentifier = languageTag)
        numberStyle = NSNumberFormatterDecimalStyle
        usesGroupingSeparator = false
        minimumFractionDigits = fractionDigits.toULong()
        maximumFractionDigits = fractionDigits.toULong()
    }
    return formatter.stringFromNumber(NSNumber(double = value)) ?: value.toString()
}

@Composable
internal actual fun systemAnimationsEnabled(): Boolean = !UIAccessibilityIsReduceMotionEnabled()

@Composable
internal actual fun platformDynamicSeedColor(darkTheme: Boolean): Color? = null

// iOS picks the status bar style from the window's appearance. When the app's light or dark
// choice differs from the system's, the window is overridden to match (share sheets and alerts
// follow too); otherwise the override is cleared so isSystemInDarkTheme keeps seeing changes.
@Composable
internal actual fun SystemBarAppearance(darkTheme: Boolean) {
    val composeSeesDark = isSystemInDarkTheme()
    LaunchedEffect(darkTheme, composeSeesDark) {
        // The screen's traits ignore window overrides, so this is the real system setting.
        val systemDark = UIScreen.mainScreen.traitCollection.userInterfaceStyle ==
            UIUserInterfaceStyle.UIUserInterfaceStyleDark
        val style = when {
            darkTheme == systemDark -> UIUserInterfaceStyle.UIUserInterfaceStyleUnspecified
            darkTheme -> UIUserInterfaceStyle.UIUserInterfaceStyleDark
            else -> UIUserInterfaceStyle.UIUserInterfaceStyleLight
        }
        UIApplication.sharedApplication.connectedScenes
            .filterIsInstance<UIWindowScene>()
            .flatMap { scene -> scene.windows.filterIsInstance<UIWindow>() }
            .forEach { window -> window.overrideUserInterfaceStyle = style }
    }
}

@Composable
internal actual fun rememberAppVersion(): AppVersion = remember {
    val info = NSBundle.mainBundle.infoDictionary
    AppVersion(
        name = info?.get("CFBundleShortVersionString") as? String ?: "",
        code = info?.get("CFBundleVersion") as? String ?: "",
    )
}

@Composable
internal actual fun rememberDateTimeFormatter(): DateTimeFormatter = remember { IosDateTimeFormatter() }

private class IosDateTimeFormatter : DateTimeFormatter {
    private val dayFormatter = NSDateFormatter().apply {
        locale = NSLocale.currentLocale
        setLocalizedDateFormatFromTemplate("EEEMMMd")
    }
    private val timeFormatter = NSDateFormatter().apply {
        locale = NSLocale.currentLocale
        dateStyle = NSDateFormatterNoStyle
        timeStyle = NSDateFormatterShortStyle
    }

    override fun dayWithWeekday(epochMillis: Long): String = dayFormatter.stringFromDate(epochMillis.toNSDate())

    override fun time(epochMillis: Long): String = timeFormatter.stringFromDate(epochMillis.toNSDate())

    override fun timeOfDay(minutesOfDay: Int): String {
        val date = NSCalendar.currentCalendar.dateBySettingHour(
            h = (minutesOfDay / 60).toLong(),
            minute = (minutesOfDay % 60).toLong(),
            second = 0,
            ofDate = NSDate(),
            options = 0u,
        ) ?: return "${minutesOfDay / 60}:${(minutesOfDay % 60).toString().padStart(2, '0')}"
        return timeFormatter.stringFromDate(date)
    }
}

private fun Long.toNSDate(): NSDate = NSDate.dateWithTimeIntervalSince1970(this / 1000.0)
