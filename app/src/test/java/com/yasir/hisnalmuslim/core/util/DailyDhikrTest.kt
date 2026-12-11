package com.yasir.hisnalmuslim.core.util

import com.yasir.hisnalmuslim.core.model.Dhikr
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DailyDhikrTest {

    private val short = (1L..5L).map { dhikr(it, arabic = "سبحان الله $it", translation = "Glory be to Allah") }
    private val long = dhikr(99, arabic = "ا".repeat(400), translation = "A long narration")

    @Test
    fun skipsAdhkarTooLongForACardOrWidget() {
        assertEquals(short, DailyDhikr.candidates(short + long))
    }

    @Test
    fun skipsNarrationsAndDuplicates() {
        val narration = dhikr(60, arabic = "وقالَ ﷺ: من قالها", translation = "And he said: whoever says it")
        val duplicate = dhikr(61, arabic = "سُبْحانَ الله 1", translation = "Glory be to Allah")
        val pool = DailyDhikr.candidates(listOf(short.first(), narration, duplicate))
        assertEquals(listOf(short.first()), pool)
    }

    @Test
    fun skipsAdhkarWithoutATranslation() {
        val untranslated = dhikr(50, arabic = "سبحان الله", translation = " ")
        assertEquals(short, DailyDhikr.candidates(short + untranslated))
    }

    @Test
    fun sameDaySamePickAndOffsetAdvances() {
        val utc = TimeZone.getTimeZone("UTC")
        val morning = 19_000L * 24 * HOUR + 7 * HOUR
        val evening = morning + 14 * HOUR
        val first = DailyDhikr.pick(short, morning, offset = 0, zone = utc)
        assertEquals(first, DailyDhikr.pick(short, evening, offset = 0, zone = utc))
        assertNotEquals(first, DailyDhikr.pick(short, morning, offset = 1, zone = utc))
        assertNotEquals(first, DailyDhikr.pick(short, morning + 24 * HOUR, offset = 0, zone = utc))
    }

    @Test
    fun dayChangesAtLocalMidnight() {
        val riyadh = TimeZone.getTimeZone("Asia/Riyadh") // UTC+3
        val utcMidnight = 19_000L * 24 * HOUR
        // 22:00 UTC is already 01:00 the next day in Riyadh.
        assertEquals(19_000L, DailyDhikr.localEpochDay(utcMidnight + 22 * HOUR, TimeZone.getTimeZone("UTC")))
        assertEquals(19_001L, DailyDhikr.localEpochDay(utcMidnight + 22 * HOUR, riyadh))
    }

    @Test
    fun emptyListPicksNothing() {
        assertNull(DailyDhikr.pick(emptyList(), 0L, 0L))
    }

    private fun dhikr(id: Long, arabic: String, translation: String) = Dhikr(
        id = id,
        collectionId = 1,
        collectionTitle = "Morning",
        collectionSubtitle = null,
        collectionOrderIndex = 1,
        title = "Dhikr $id",
        arabicText = arabic,
        transliteration = null,
        translation = translation,
        repeatCount = 1,
        notes = null,
        sourceReference = null,
        orderIndex = id.toInt(),
        tags = emptyList(),
    )

    private companion object {
        const val HOUR = 60L * 60 * 1000
    }
}
