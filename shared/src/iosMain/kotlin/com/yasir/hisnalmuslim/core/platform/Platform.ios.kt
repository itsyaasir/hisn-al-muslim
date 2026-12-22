package com.yasir.hisnalmuslim.core.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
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
import platform.UIKit.UIUserInterfaceStyle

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

// Creating a formatter is slow and lists format a number per row. Only composition formats
// numbers, on the main thread, so a plain map is enough.
private val numberFormatters = mutableMapOf<Pair<String, Int>, NSNumberFormatter>()

internal actual fun formatNumber(value: Double, languageTag: String, fractionDigits: Int): String {
    val formatter = numberFormatters.getOrPut(languageTag to fractionDigits) {
        NSNumberFormatter().apply {
            locale = NSLocale(localeIdentifier = languageTag)
            numberStyle = NSNumberFormatterDecimalStyle
            usesGroupingSeparator = false
            minimumFractionDigits = fractionDigits.toULong()
            maximumFractionDigits = fractionDigits.toULong()
        }
    }
    return formatter.stringFromNumber(NSNumber(double = value)) ?: value.toString()
}

internal actual fun systemAnimationsEnabled(): Boolean = !UIAccessibilityIsReduceMotionEnabled()

@Composable
internal actual fun platformDynamicSeedColor(darkTheme: Boolean): Color? = null

// iOS picks the status bar style from the window's appearance. A light or dark choice made in
// the app is applied to the window (share sheets and alerts follow it too); in System mode the
// override is cleared, so isSystemInDarkTheme reads the real setting rather than our override.
@Composable
internal actual fun SystemBarAppearance(darkTheme: Boolean, followsSystem: Boolean) {
    LaunchedEffect(darkTheme, followsSystem) {
        val style = when {
            followsSystem -> UIUserInterfaceStyle.UIUserInterfaceStyleUnspecified
            darkTheme -> UIUserInterfaceStyle.UIUserInterfaceStyleDark
            else -> UIUserInterfaceStyle.UIUserInterfaceStyleLight
        }
        appWindows().forEach { window -> window.overrideUserInterfaceStyle = style }
    }
}

@Composable
internal actual fun rememberDateTimeFormatter(): DateTimeFormatter = remember { IosDateTimeFormatter() }

private class IosDateTimeFormatter : DateTimeFormatter {
    private val dayFormatter by lazy {
        NSDateFormatter().apply {
            locale = NSLocale.currentLocale
            setLocalizedDateFormatFromTemplate("EEEMMMd")
        }
    }
    private val timeFormatter by lazy {
        NSDateFormatter().apply {
            locale = NSLocale.currentLocale
            dateStyle = NSDateFormatterNoStyle
            timeStyle = NSDateFormatterShortStyle
        }
    }

    override fun dayWithWeekday(epochMillis: Long): String = dayFormatter.stringFromDate(epochMillis.toNSDate())

    override fun time(epochMillis: Long): String = timeFormatter.stringFromDate(epochMillis.toNSDate())

    override fun timeOfDay(minutesOfDay: Int): String {
        val date = todayAt(minutesOfDay) ?: return "${minutesOfDay / 60}:${(minutesOfDay % 60).toString().padStart(2, '0')}"
        return timeFormatter.stringFromDate(date)
    }
}

private fun Long.toNSDate(): NSDate = NSDate.dateWithTimeIntervalSince1970(this / 1000.0)

/** Today at [minutesOfDay] in the current calendar; null if that time doesn't exist today. */
internal fun todayAt(minutesOfDay: Int): NSDate? = NSCalendar.currentCalendar.dateBySettingHour(
    h = (minutesOfDay / 60).toLong(),
    minute = (minutesOfDay % 60).toLong(),
    second = 0,
    ofDate = NSDate(),
    options = 0u,
)
