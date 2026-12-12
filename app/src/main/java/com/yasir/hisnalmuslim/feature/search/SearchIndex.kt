package com.yasir.hisnalmuslim.feature.search

import androidx.compose.runtime.Immutable
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.util.SearchNormalizer

enum class MatchField {
    TITLE,
    TRANSLATION,
    TRANSLITERATION,
    ARABIC,
    REFERENCE,
}

/**
 * Where the words are looked for, picked with the chips under the search field: everywhere,
 * only in titles (collection and dhikr names), or only in the text itself (Arabic,
 * translation, transliteration and source).
 */
enum class SearchScope { ALL, TITLES, CONTENTS }

private fun SearchScope.includes(field: MatchField): Boolean = when (this) {
    SearchScope.ALL -> true
    SearchScope.TITLES -> field == MatchField.TITLE
    SearchScope.CONTENTS -> field != MatchField.TITLE
}

/** A short excerpt of the matched field, with the matching words' character ranges. */
@Immutable
data class Snippet(
    val text: String,
    val highlights: List<IntRange>,
    val isArabic: Boolean,
)

@Immutable
data class DhikrMatch(
    val dhikr: Dhikr,
    val field: MatchField,
    val snippet: Snippet,
)

@Immutable
data class SearchResults(
    val collections: List<Collection> = emptyList(),
    val adhkar: List<DhikrMatch> = emptyList(),
) {
    val isEmpty: Boolean get() = collections.isEmpty() && adhkar.isEmpty()
}

/**
 * In-memory search over the bundled content. The dataset is a few hundred entries,
 * so normalizing everything once and scanning per query is fast and avoids an FTS table.
 */
class SearchIndex(
    collections: List<Collection>,
    adhkar: List<Dhikr>,
) {
    private class IndexedCollection(val collection: Collection, val haystack: String)

    private class IndexedField(val field: MatchField, val original: String, val normalized: String)

    private class IndexedDhikr(val dhikr: Dhikr, val fields: List<IndexedField>) {
        private val haystacks: Map<SearchScope, String> = SearchScope.entries.associateWith { scope ->
            fields.filter { scope.includes(it.field) }.joinToString(" ") { it.normalized }
        }

        fun haystack(scope: SearchScope): String = haystacks.getValue(scope)
    }

    private val indexedCollections = collections.map { collection ->
        IndexedCollection(
            collection = collection,
            haystack = SearchNormalizer.normalize(listOfNotNull(collection.title, collection.subtitle).joinToString(" ")),
        )
    }

    private val indexedAdhkar = adhkar.map { dhikr ->
        IndexedDhikr(
            dhikr = dhikr,
            fields = listOfNotNull(
                indexedField(MatchField.TITLE, dhikr.title),
                indexedField(MatchField.TRANSLATION, dhikr.translation),
                indexedField(MatchField.TRANSLITERATION, dhikr.transliteration),
                indexedField(MatchField.ARABIC, dhikr.arabicText),
                indexedField(MatchField.REFERENCE, dhikr.sourceReference),
            ),
        )
    }

    fun search(
        query: String,
        maxAdhkar: Int = MAX_DHIKR_RESULTS,
        scope: SearchScope = SearchScope.ALL,
    ): SearchResults {
        val tokens = SearchNormalizer.tokens(query)
        if (tokens.isEmpty()) return SearchResults()

        // Collections only have titles, so a contents search leaves them out.
        val collections = if (scope == SearchScope.CONTENTS) {
            emptyList()
        } else {
            indexedCollections
                .filter { indexed -> tokens.all(indexed.haystack::contains) }
                .map { it.collection }
        }

        val adhkar = indexedAdhkar.asSequence()
            .filter { indexed -> tokens.all(indexed.haystack(scope)::contains) }
            .mapNotNull { indexed ->
                // Prefer the highest-priority field matching the most tokens.
                val best = indexed.fields.filter { scope.includes(it.field) }.maxWithOrNull(
                    compareBy<IndexedField> { field -> tokens.count(field.normalized::contains) }
                        .thenByDescending { field -> field.field.ordinal },
                ) ?: return@mapNotNull null
                indexed.dhikr to best
            }
            .sortedWith(compareBy({ it.second.field.ordinal }, { it.first.collectionOrderIndex }, { it.first.orderIndex }))
            .take(maxAdhkar)
            .map { (dhikr, best) ->
                DhikrMatch(
                    dhikr = dhikr,
                    field = best.field,
                    snippet = buildSnippet(best, tokens),
                )
            }
            .toList()

        return SearchResults(collections = collections, adhkar = adhkar)
    }

    private fun indexedField(field: MatchField, text: String?): IndexedField? {
        if (text.isNullOrBlank()) return null
        return IndexedField(field, text, SearchNormalizer.normalize(text))
    }

    private fun buildSnippet(field: IndexedField, tokens: List<String>): Snippet {
        val original = field.original
        val words = findWordRanges(original)
        if (words.isEmpty()) {
            return Snippet(original, emptyList(), field.field == MatchField.ARABIC)
        }
        val matching = ArrayList<Int>()
        for (index in words.indices) {
            val range = words[index]
            val normalizedWord = SearchNormalizer.normalize(original.substring(range.first, range.last + 1))
            if (normalizedWord.isNotEmpty() && tokens.any { token ->
                    normalizedWord.contains(token) || (token.contains(normalizedWord) && normalizedWord.length > 2)
                }
            ) {
                matching.add(index)
            }
        }
        val firstMatch = matching.firstOrNull() ?: 0
        val startWord = (firstMatch - CONTEXT_WORDS_BEFORE).coerceAtLeast(0)
        val endWord = (startWord + SNIPPET_WORDS).coerceAtMost(words.size)

        val startChar = words[startWord].first
        val endChar = words[endWord - 1].last + 1
        val prefix = if (startWord > 0) "… " else ""
        val suffix = if (endWord < words.size) " …" else ""
        val text = prefix + original.substring(startChar, endChar) + suffix
        val shift = prefix.length - startChar
        val highlights = matching
            .filter { it in startWord until endWord }
            .map { index ->
                val range = words[index]
                (range.first + shift)..(range.last + shift)
            }
        return Snippet(text, highlights, field.field == MatchField.ARABIC)
    }

    private fun findWordRanges(text: String): List<IntRange> {
        val ranges = ArrayList<IntRange>()
        var i = 0
        val len = text.length
        while (i < len) {
            while (i < len && text[i].isWhitespace()) i++
            if (i >= len) break
            val start = i
            while (i < len && !text[i].isWhitespace()) i++
            ranges.add(start until i)
        }
        return ranges
    }

    companion object {
        const val MAX_DHIKR_RESULTS = 100
        private const val CONTEXT_WORDS_BEFORE = 4
        private const val SNIPPET_WORDS = 22
    }
}
