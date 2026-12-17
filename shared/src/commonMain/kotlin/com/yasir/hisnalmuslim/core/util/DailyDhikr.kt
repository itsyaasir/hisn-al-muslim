package com.yasir.hisnalmuslim.core.util

import com.yasir.hisnalmuslim.core.model.Dhikr
import kotlin.time.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.offsetAt

/**
 * Picks the "dhikr of the day" shown on Home and in the daily widget, so both always agree.
 * Only short adhkar qualify: long narrations don't fit a card or a widget.
 */
object DailyDhikr {
    private const val MAX_ARABIC_LENGTH = 140
    private const val MAX_TRANSLATION_LENGTH = 220
    private const val DAY_MILLIS = 24L * 60 * 60 * 1000

    /**
     * Opening words of hadith narrations and instructions ("He said…", "On the authority of…",
     * "When you hear…") rather than adhkar to recite. Compared after [SearchNormalizer.normalize].
     */
    private val narrationOpeners = setOf(
        "قال", "وقال", "عن", "اذا", "فاذا", "كان", "وكان", "من", "يقرا", "ثم", "ان", "انه",
    ).map(SearchNormalizer::normalize).toSet()

    fun candidates(items: List<Dhikr>): List<Dhikr> = items
        .filter { dhikr ->
            val translation = dhikr.translation?.trim().orEmpty()
            dhikr.arabicText.length <= MAX_ARABIC_LENGTH &&
                translation.isNotEmpty() &&
                translation.length <= MAX_TRANSLATION_LENGTH &&
                !dhikr.isNarration()
        }
        .distinctBy { SearchNormalizer.normalize(it.arabicText) }
        .ifEmpty { items }

    private fun Dhikr.isNarration(): Boolean {
        val firstWord = arabicText.trim().substringBefore(' ').trim { !it.isLetter() }
        return SearchNormalizer.normalize(firstWord) in narrationOpeners
    }

    /** Changes at local midnight, not UTC midnight. */
    fun localEpochDay(nowMillis: Long, zone: TimeZone = TimeZone.currentSystemDefault()): Long =
        (nowMillis + zone.offsetMillisAt(nowMillis)).floorDiv(DAY_MILLIS)

    fun pick(
        items: List<Dhikr>,
        nowMillis: Long,
        offset: Long,
        zone: TimeZone = TimeZone.currentSystemDefault(),
    ): Dhikr? = pickFromCandidates(candidates(items), nowMillis, offset, zone)

    fun pickFromCandidates(
        pool: List<Dhikr>,
        nowMillis: Long,
        offset: Long,
        zone: TimeZone = TimeZone.currentSystemDefault(),
    ): Dhikr? {
        if (pool.isEmpty()) return null
        val index = (localEpochDay(nowMillis, zone) + offset).mod(pool.size.toLong()).toInt()
        return pool[index]
    }

    private fun TimeZone.offsetMillisAt(epochMillis: Long): Long =
        offsetAt(Instant.fromEpochMilliseconds(epochMillis)).totalSeconds * 1000L
}
