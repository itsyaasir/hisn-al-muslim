package com.yasir.hisnalmuslim.widget

import com.yasir.hisnalmuslim.core.model.Dhikr
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class DailyDhikrSnapshotTest {
    /** The exact names the widget's Swift decoder expects, holding only what Home would show. */
    @Test
    fun writesTheHomeCandidatesInTheFormatTheWidgetReads() {
        val snapshot = DailyDhikrSnapshot.of(
            items = listOf(dhikr(id = 1, arabic = "سبحان الله"), dhikr(id = 2, arabic = "ا".repeat(400))),
            offset = 3,
        )

        assertEquals(
            """{"offset":3,"adhkar":[{"id":1,"collectionId":7,"arabicText":"سبحان الله","translation":"Glory"}]}""",
            Json.encodeToString(snapshot),
        )
    }

    private fun dhikr(id: Long, arabic: String) = Dhikr(
        id = id,
        collectionId = 7,
        collectionTitle = "Morning",
        collectionSubtitle = null,
        collectionOrderIndex = 1,
        title = "Dhikr $id",
        arabicText = arabic,
        transliteration = null,
        translation = "Glory",
        repeatCount = 1,
        notes = null,
        sourceReference = null,
        orderIndex = id.toInt(),
    )
}
