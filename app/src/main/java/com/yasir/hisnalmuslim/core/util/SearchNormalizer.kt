package com.yasir.hisnalmuslim.core.util

import java.text.Normalizer

/**
 * Folds text so that searches ignore the differences users don't type:
 * Arabic diacritics (tashkeel), tatweel and letter variants, Latin accents,
 * case, and the ‘ ' - marks used in transliteration ("a‘oothu" ~ "aoothu").
 */
object SearchNormalizer {
    fun normalize(text: String): String {
        if (text.isEmpty()) return ""
        val decomposed = Normalizer.normalize(text, Normalizer.Form.NFD)
        val builder = StringBuilder(decomposed.length)
        var pendingSpace = false
        for (char in decomposed) {
            if (Character.getType(char) == Character.NON_SPACING_MARK.toInt()) continue
            if (char.isWhitespace()) {
                if (builder.isNotEmpty()) pendingSpace = true
                continue
            }
            val folded = when (char) {
                // Arabic letter variants
                'أ', 'إ', 'آ', 'ٱ' -> 'ا'
                'ى', 'ئ' -> 'ي'
                'ؤ' -> 'و'
                'ة' -> 'ه'
                // Tatweel and transliteration marks
                'ـ', '‘', '’', '\'', 'ʿ', 'ʾ', '`', '-' -> continue
                else -> char.lowercaseChar()
            }
            if (pendingSpace) {
                builder.append(' ')
                pendingSpace = false
            }
            builder.append(folded)
        }
        return builder.toString()
    }

    /** Splits a query into normalized tokens; every token must match for a hit. */
    fun tokens(query: String): List<String> {
        val normalized = normalize(query)
        return if (normalized.isEmpty()) emptyList() else normalized.split(' ')
    }
}
