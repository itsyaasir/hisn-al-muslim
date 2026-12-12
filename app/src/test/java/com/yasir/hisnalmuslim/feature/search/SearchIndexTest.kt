package com.yasir.hisnalmuslim.feature.search

import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.Dhikr
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchIndexTest {

    private val morning = Collection(1, "Words of remembrance for morning", "أَذْكَارُ الصَّبَاحِ", 1, 10, 2)
    private val sleep = Collection(4, "What to say before sleeping", "أَذْكَارُ النَّوْمِ", 4, 40, 1)

    private val kursi = dhikr(
        id = 10,
        collection = morning,
        title = "Recite Ayat-Al-Kursiy (Al-Baqarah :255)",
        arabic = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ",
        transliteration = "Allahu la ilaha illa huwa alhayyul-qayyoom",
        translation = "Allah! There is none worthy of worship but He, the Ever Living.",
    )
    private val refuge = dhikr(
        id = 11,
        collection = morning,
        title = "I take refuge in Allah’s perfect words from...",
        arabic = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
        transliteration = "A‘oothu bikalimatil-lahit-tammati min sharri ma khalaq",
        translation = "I take refuge in Allah’s perfect words from the evil of what He has created.",
    )
    private val bedtime = dhikr(
        id = 40,
        collection = sleep,
        title = "In Your name my Lord, I lie down...",
        arabic = "بِاسْمِكَ رَبِّي وَضَعْتُ جَنْبِي",
        transliteration = "Bismika rabbee wada‘tu janbee",
        translation = "In Your name my Lord, I lie down and in Your name I rise.",
    )

    private val index = SearchIndex(listOf(morning, sleep), listOf(kursi, refuge, bedtime))

    @Test
    fun blankQueryReturnsNothing() {
        assertTrue(index.search("   ").isEmpty)
    }

    @Test
    fun matchesCollectionsByEnglishAndArabicTitle() {
        assertEquals(listOf(morning), index.search("morning").collections)
        assertEquals(listOf(sleep), index.search("النوم").collections)
    }

    @Test
    fun matchesArabicWithoutDiacriticsOrHamza() {
        val result = index.search("اعوذ بكلمات")
        assertEquals(listOf(refuge.id), result.adhkar.map { it.dhikr.id })
        assertEquals(MatchField.ARABIC, result.adhkar.single().field)
        assertTrue(result.adhkar.single().snippet.isArabic)
    }

    @Test
    fun matchesTransliterationIgnoringAynMark() {
        val result = index.search("aoothu")
        assertEquals(listOf(refuge.id), result.adhkar.map { it.dhikr.id })
        assertEquals(MatchField.TRANSLITERATION, result.adhkar.single().field)
    }

    @Test
    fun everyTokenMustMatch() {
        assertEquals(listOf(bedtime.id), index.search("name rise").adhkar.map { it.dhikr.id })
        assertTrue(index.search("name kursiy").adhkar.isEmpty())
    }

    @Test
    fun titleMatchesRankBeforeTranslationMatches() {
        val ids = index.search("refuge").adhkar.map { it.dhikr.id to it.field }
        assertEquals(refuge.id to MatchField.TITLE, ids.first())
    }

    @Test
    fun titlesScopeLooksOnlyAtTitles() {
        val result = index.search("refuge", scope = SearchScope.TITLES)
        assertTrue(result.adhkar.isNotEmpty())
        assertTrue(result.adhkar.all { it.field == MatchField.TITLE })
    }

    @Test
    fun contentsScopeSkipsTitlesAndCollections() {
        val result = index.search("morning", scope = SearchScope.CONTENTS)
        assertTrue(result.collections.isEmpty())
        assertTrue(result.adhkar.none { it.field == MatchField.TITLE })
        assertEquals(listOf(refuge.id), index.search("aoothu", scope = SearchScope.CONTENTS).adhkar.map { it.dhikr.id })
        assertTrue(index.search("aoothu", scope = SearchScope.TITLES).adhkar.isEmpty())
    }

    @Test
    fun snippetHighlightsTheMatchingWord() {
        val match = index.search("evil").adhkar.single()
        val snippet = match.snippet
        val highlighted = snippet.highlights.map { snippet.text.substring(it) }
        assertEquals(listOf("evil"), highlighted)
    }

    @Test
    fun resultCountIsCapped() {
        val many = (1L..150L).map { id -> refuge.copy(id = id) }
        val result = SearchIndex(emptyList(), many).search("refuge", maxAdhkar = 100)
        assertEquals(100, result.adhkar.size)
    }

    private fun dhikr(
        id: Long,
        collection: Collection,
        title: String,
        arabic: String,
        transliteration: String,
        translation: String,
    ) = Dhikr(
        id = id,
        collectionId = collection.id,
        collectionTitle = collection.title,
        collectionSubtitle = collection.subtitle,
        collectionOrderIndex = collection.orderIndex,
        title = title,
        arabicText = arabic,
        transliteration = transliteration,
        translation = translation,
        repeatCount = 1,
        notes = null,
        sourceReference = null,
        orderIndex = id.toInt(),
        tags = emptyList(),
    )
}
