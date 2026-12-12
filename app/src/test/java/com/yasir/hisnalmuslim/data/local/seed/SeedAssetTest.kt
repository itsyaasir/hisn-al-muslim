package com.yasir.hisnalmuslim.data.local.seed

import java.io.File
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Guards the bundled content against the encoding artifacts and gaps the dataset used to have. */
class SeedAssetTest {

    private val json = Json { ignoreUnknownKeys = true }

    private val dataset: SeedDataset by lazy {
        val file = listOf("src/main/assets/hisnul_muslim_seed.json", "app/src/main/assets/hisnul_muslim_seed.json")
            .map(::File)
            .first { it.exists() }
        json.decodeFromString(SeedDataset.serializer(), file.readText())
    }

    private val englishFields get() = dataset.adhkar.flatMap { listOfNotNull(it.title, it.transliteration, it.translation) } +
        dataset.collections.map { it.title }

    @Test
    fun bundledSeedVersionMatchesAsset() {
        assertEquals(AssetSeedDataSource.BUNDLED_SEED_VERSION, dataset.seedVersion)
    }

    @Test
    fun idsAreUnique() {
        assertEquals(dataset.adhkar.size, dataset.adhkar.map { it.id }.toSet().size)
        assertEquals(dataset.collections.size, dataset.collections.map { it.id }.toSet().size)
    }

    @Test
    fun everyDhikrBelongsToAKnownCollection() {
        val collectionIds = dataset.collections.map { it.id }.toSet()
        val orphans = dataset.adhkar.filter { it.collectionId !in collectionIds }.map { it.id }
        assertTrue("Orphaned adhkar: $orphans", orphans.isEmpty())
        val empty = collectionIds - dataset.adhkar.map { it.collectionId }.toSet()
        assertTrue("Empty collections: $empty", empty.isEmpty())
    }

    @Test
    fun widgetAndReminderCollectionsExist() {
        val ids = dataset.collections.map { it.id }
        assertTrue(ids.containsAll(listOf(1L, 2L, 4L)))
    }

    @Test
    fun noLegacyAynEncodingOrEscapes() {
        val legacy = Regex("""\bAA[a-z]""")
        val offenders = englishFields.filter { legacy.containsMatchIn(it) || '\\' in it }
        assertTrue("Legacy encoding in: ${offenders.take(5)}", offenders.isEmpty())
    }

    @Test
    fun noMissingSpaceAfterSentencePunctuation() {
        val glued = Regex("""[a-z][.:;,][A-Za-z]""")
        val offenders = englishFields.filter { field ->
            glued.findAll(field).any { match -> !field.isUrlOrAbbreviationAt(match.range.first) }
        }
        assertTrue("Missing space in: ${offenders.take(5)}", offenders.isEmpty())
    }

    @Test
    fun translationParenthesesAreBalanced() {
        val offenders = dataset.adhkar.filter { dhikr ->
            val text = dhikr.translation.orEmpty()
            text.count { it == '(' } != text.count { it == ')' }
        }.map { it.id }
        assertTrue("Unbalanced parentheses in: $offenders", offenders.isEmpty())
    }

    @Test
    fun titlesStartWithACapitalLetter() {
        val offenders = (dataset.adhkar.map { it.id to it.title } + dataset.collections.map { it.id to it.title })
            .filter { (_, title) -> title.trimStart('\'', '‘', '"', '(').firstOrNull()?.isLowerCase() == true }
        assertTrue("Lowercase titles: $offenders", offenders.isEmpty())
    }

    @Test
    fun repeatCountsArePositive() {
        val offenders = dataset.adhkar.filter { (it.repeatCount ?: 1) < 1 }.map { it.id }
        assertTrue(offenders.isEmpty())
    }

    private fun String.isUrlOrAbbreviationAt(index: Int): Boolean {
        val window = substring(maxOf(0, index - 12), minOf(length, index + 6)).lowercase()
        return listOf("http", "www", ".com", "e.g", "i.e", "p.b", "s.a").any { it in window }
    }
}
