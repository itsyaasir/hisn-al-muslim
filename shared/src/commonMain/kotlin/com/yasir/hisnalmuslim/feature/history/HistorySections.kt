package com.yasir.hisnalmuslim.feature.history

import androidx.compose.runtime.Immutable
import com.yasir.hisnalmuslim.core.model.HistoryEntry
import kotlin.time.Instant
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.minus
import kotlinx.datetime.toLocalDateTime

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
 */
fun groupHistoryByDay(
    entries: List<HistoryEntry>,
    now: Long,
    timeZone: TimeZone = TimeZone.currentSystemDefault(),
): List<HistoryDay> {
    if (entries.isEmpty()) return emptyList()
    val todayDate = localDate(now, timeZone)
    val today = todayDate.atStartOfDayIn(timeZone).toEpochMilliseconds()
    val yesterday = todayDate.minus(1, DateTimeUnit.DAY).atStartOfDayIn(timeZone).toEpochMilliseconds()

    return entries
        .groupBy { startOfDay(it.openedAt, timeZone) }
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

private fun localDate(time: Long, timeZone: TimeZone): LocalDate =
    Instant.fromEpochMilliseconds(time).toLocalDateTime(timeZone).date

private fun startOfDay(time: Long, timeZone: TimeZone): Long =
    localDate(time, timeZone).atStartOfDayIn(timeZone).toEpochMilliseconds()
