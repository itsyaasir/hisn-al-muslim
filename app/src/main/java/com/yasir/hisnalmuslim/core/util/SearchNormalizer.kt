package com.yasir.hisnalmuslim.core.util

import java.text.Normalizer

/**
 * Folds text so that searches ignore the differences users don't type:
 * Arabic diacritics (tashkeel), tatweel and letter variants, Latin accents,
 * case, and the ‘ ' - marks used in transliteration ("a‘oothu" ~ "aoothu").
 */
object SearchNormalizer {
    private val combiningMarks = Regex("\\p{Mn}+")
    private val whitespace = Regex("\\s+")

    fun normalize(text: String): String {
        val decomposed = Normalizer.normalize(text, Normalizer.Form.NFD)
        val builder = StringBuilder(decomposed.length)
        for (char in decomposed) {
            when (char) {
                // Arabic letter variants
                'أ', 'إ', 'آ', 'ٱ' -> builder.append('ا')
                'ى', 'ئ' -> builder.append('ي')
                'ؤ' -> builder.append('و')
                'ة' -> builder.append('ه')
                // Tatweel and transliteration marks
                'ـ', '‘', '’', '\'', 'ʿ', 'ʾ', '`', '-' -> Unit
                else -> builder.append(char.lowercaseChar())
            }
        }
        return builder.toString()
            .replace(combiningMarks, "")
            .replace(whitespace, " ")
            .trim()
    }

    /** Splits a query into normalized tokens; every token must match for a hit. */
    fun tokens(query: String): List<String> {
        return normalize(query).split(' ').filter { it.isNotEmpty() }
    }
}
