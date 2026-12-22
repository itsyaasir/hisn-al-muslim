package com.yasir.hisnalmuslim.core.designsystem.component

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ContentDirectionTest {
    @Test
    fun arabicIsRightToLeft() {
        assertTrue("سبحان الله".isRightToLeftText())
        assertTrue("ﷺ".isRightToLeftText())
    }

    @Test
    fun latinIsLeftToRight() {
        assertFalse("Glory is to Allah".isRightToLeftText())
        assertFalse("ʿAbdullāh".isRightToLeftText())
    }

    @Test
    fun firstLetterDecidesInMixedText() {
        assertFalse("Allah (الله)".isRightToLeftText())
        assertTrue("الله (Allah)".isRightToLeftText())
    }

    @Test
    fun whateverComesBeforeTheFirstLetterIsIgnored() {
        assertTrue("(33) «سبحان".isRightToLeftText())
        // Arabic digits, comma and vowel mark, then Latin: a reference cut short by search.
        assertFalse("١٢٣ Bukhari".isRightToLeftText())
        assertFalse("، Muslim".isRightToLeftText())
        assertFalse("\u0650 Muslim".isRightToLeftText())
    }

    @Test
    fun textWithoutLettersIsLeftToRight() {
        assertFalse("".isRightToLeftText())
        assertFalse("١/٢".isRightToLeftText())
    }
}
