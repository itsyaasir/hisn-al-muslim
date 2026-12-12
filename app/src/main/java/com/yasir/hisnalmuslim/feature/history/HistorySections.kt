package com.yasir.hisnalmuslim.feature.history

import androidx.compose.runtime.Immutable
import com.yasir.hisnalmuslim.core.model.HistoryEntry
import java.util.Calendar
import java.util.TimeZone

enum class HistoryDayKind { TODAY, YESTERDAY, EARLIER }

/** Entries read on one calendar day; [dayStart] is local midnight of that day. */
@Immutable
data class HistoryDay(
    val dayStart: Long,
    val kind: HistoryDayKind,
    val entries: List<HistoryEntry>,
)

/**
 * Splits newest-first [entries] into calendar days in [timeZone], keeping their order.
 * Uses [Calendar] rather than java.time because minSdk is below 26 and desugaring is off.
 */
fun groupHistoryByDay(
    entries: List<HistoryEntry>,
    now: Long,
    timeZone: TimeZone = TimeZone.getDefault(),
): List<HistoryDay> {
    if (entries.isEmpty()) return emptyList()
    val calendar = Calendar.getInstance(timeZone)
    val today = calendar.startOfDay(now)
    calendar.timeInMillis = today
    calendar.add(Calendar.DAY_OF_YEAR, -1)
    val yesterday = calendar.timeInMillis

    return entries
        .groupBy { calendar.startOfDay(it.openedAt) }
        .map { (dayStart, dayEntries) ->
            HistoryDay(
                dayStart = dayStart,
                kind = when {
                    dayStart >= today -> HistoryDayKind.TODAY
                    dayStart == yesterday -> HistoryDayKind.YESTERDAY
                    else -> HistoryDayKind.EARLIER
                },
                entries = dayEntries,
            )
        }
}

private fun Calendar.startOfDay(time: Long): Long {
    timeInMillis = time
    set(Calendar.HOUR_OF_DAY, 0)
    set(Calendar.MINUTE, 0)
    set(Calendar.SECOND, 0)
    set(Calendar.MILLISECOND, 0)
    return timeInMillis
}
