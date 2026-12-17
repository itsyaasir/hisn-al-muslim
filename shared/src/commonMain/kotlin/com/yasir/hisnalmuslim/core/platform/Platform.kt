package com.yasir.hisnalmuslim.core.platform

import androidx.compose.runtime.remember
import androidx.compose.ui.text.intl.Locale
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/*
 * The few things the shared UI needs from the platform it runs on. Each has an Android and an
 * iOS actual; anything bigger (reminders, sharing, language) gets its own interface instead.
 */

/** True when the first character with a strong direction in [text] is right-to-left. */
internal expect fun firstStrongCharIsRightToLeft(text: String): Boolean

/** [value] with the digits (and, if [useGrouping], the grouping) of the locale [languageTag]. */
internal expect fun formatInteger(value: Int, languageTag: String, useGrouping: Boolean = true): String

/** [value] with exactly [fractionDigits] decimals, in the digits and separator of [languageTag]. */
internal expect fun formatDecimal(value: Double, languageTag: String, fractionDigits: Int): String

/** Whether the user leaves system animations on (Android's animator scale, iOS Reduce Motion). */
/**
 * [value] as Android's `getString(id, value)` printed it: digits of the UI locale (Arabic-Indic
 * under Arabic), no grouping. Compose resources substitute format args with `toString()`, so
 * numbers go through this before reaching `stringResource`.
 */
@Composable
internal fun localizedNumber(value: Int): String {
    val languageTag = Locale.current.toLanguageTag()
    return remember(value, languageTag) { formatInteger(value, languageTag, useGrouping = false) }
}

/** [value] as Android's `%.Nf` printed it in the UI locale; see [localizedNumber]. */
@Composable
internal fun localizedDecimal(value: Float, fractionDigits: Int): String {
    val languageTag = Locale.current.toLanguageTag()
    return remember(value, fractionDigits, languageTag) {
        formatDecimal(value.toDouble(), languageTag, fractionDigits)
    }
}

@Composable
internal expect fun systemAnimationsEnabled(): Boolean

/** The wallpaper-derived accent where the platform has one (Android 12+), else null. */
@Composable
internal expect fun platformDynamicSeedColor(darkTheme: Boolean): Color?

/**
 * Makes the system status and navigation bar icons readable on the app's background.
 * [followsSystem] is true when [darkTheme] came from the system setting rather than the user.
 */
@Composable
internal expect fun SystemBarAppearance(darkTheme: Boolean, followsSystem: Boolean)

@Immutable
data class AppVersion(val name: String, val code: String)

@Composable
internal expect fun rememberAppVersion(): AppVersion

/** Dates and times in the user's locale and 12/24-hour preference. */
internal interface DateTimeFormatter {
    /** E.g. "Tue, Dec 9". */
    fun dayWithWeekday(epochMillis: Long): String
    fun time(epochMillis: Long): String
    fun timeOfDay(minutesOfDay: Int): String
}

@Composable
internal expect fun rememberDateTimeFormatter(): DateTimeFormatter
