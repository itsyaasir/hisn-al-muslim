package com.yasir.hisnalmuslim.core.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchNormalizerTest {

    @Test
    fun stripsArabicDiacriticsAndTatweel() {
        assertEquals("اللهم", SearchNormalizer.normalize("اللَّهُمَّ"))
        assertEquals("الحمد", SearchNormalizer.normalize("الحــمْدُ"))
    }

    @Test
    fun unifiesArabicLetterVariants() {
        assertEquals(SearchNormalizer.normalize("اعوذ"), SearchNormalizer.normalize("أَعُوذُ"))
        assertEquals(SearchNormalizer.normalize("ايمان"), SearchNormalizer.normalize("إيمان"))
        assertEquals(SearchNormalizer.normalize("رحمه"), SearchNormalizer.normalize("رَحْمَة"))
        assertEquals(SearchNormalizer.normalize("علي"), SearchNormalizer.normalize("عَلَى"))
    }

    @Test
    fun ignoresTransliterationMarksAndCase() {
        assertEquals("aoothu", SearchNormalizer.normalize("A‘oothu"))
        assertEquals("bismillah", SearchNormalizer.normalize("Bismil-lah"))
        assertEquals("ibn abbas", SearchNormalizer.normalize("Ibn ‘Abbas"))
    }

    @Test
    fun foldsLatinAccents() {
        assertEquals("tuhfah al akhyar", SearchNormalizer.normalize("Tuḥfah al Akhyār"))
    }

    @Test
    fun collapsesWhitespaceIntoTokens() {
        assertEquals(listOf("morning", "remembrance"), SearchNormalizer.tokens("  Morning \n  remembrance "))
        assertTrue(SearchNormalizer.tokens("  ").isEmpty())
        assertEquals("foo bar", SearchNormalizer.normalize("  foo - bar  "))
        assertEquals("", SearchNormalizer.normalize(""))
    }
}
