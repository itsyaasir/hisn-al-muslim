package com.yasir.hisnalmuslim.feature.history

import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.model.HistoryEntry
import java.util.Calendar
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Test

class HistorySectionsTest {

    private val zone = TimeZone.getTimeZone("Europe/London")

    private fun at(day: Int, hour: Int): Long = Calendar.getInstance(zone).apply {
        clear()
        set(2026, Calendar.DECEMBER, day, hour, 0)
    }.timeInMillis

    private fun entry(collectionId: Long, openedAt: Long) = HistoryEntry(
        dhikr = Dhikr(
            id = collectionId * 10,
            collectionId = collectionId,
            collectionTitle = "Collection $collectionId",
            collectionSubtitle = null,
            collectionOrderIndex = collectionId.toInt(),
            title = "Dhikr",
            arabicText = "سبحان الله",
            transliteration = null,
            translation = null,
            repeatCount = 1,
            notes = null,
            sourceReference = null,
            orderIndex = 1,
            tags = emptyList(),
        ),
        openedAt = openedAt,
        position = 1,
        itemCount = 1,
    )

    @Test
    fun groupsIntoTodayYesterdayAndEarlierKeepingOrder() {
        val now = at(day = 12, hour = 18)
        val entries = listOf(
            entry(1, at(12, 17)),
            entry(2, at(12, 0)),
            entry(3, at(11, 23)),
            entry(4, at(9, 8)),
            entry(5, at(9, 7)),
        )

        val days = groupHistoryByDay(entries, now, zone)

        assertEquals(
            listOf(HistoryDayKind.TODAY, HistoryDayKind.YESTERDAY, HistoryDayKind.EARLIER),
            days.map { it.kind },
        )
        assertEquals(listOf(listOf(1L, 2L), listOf(3L), listOf(4L, 5L)), days.map { day -> day.entries.map { it.dhikr.collectionId } })
        assertEquals(at(9, 0), days[2].dayStart)
    }

    @Test
    fun emptyHistoryHasNoDays() {
        assertEquals(emptyList<HistoryDay>(), groupHistoryByDay(emptyList(), at(12, 9), zone))
    }
}
