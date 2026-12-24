package com.yasir.hisnalmuslim.widget

import java.text.Bidi
import org.junit.Assert.assertEquals
import org.junit.Test

class WidgetTextDirectionTest {

    @Test
    fun arabicFullStopStaysWithTheArabicInAnEnglishWidget() {
        val text = "سُبْحَانَ رَبِّيَ الْأَعْلَى.\nسُبُّوحٌ، قُدُّوسٌ."
        assertEquals(listOf(false, false), text.fullStopsRtl(Bidi.DIRECTION_LEFT_TO_RIGHT))
        assertEquals(
            listOf(true, true),
            text.keepingDirection(rtl = true).fullStopsRtl(Bidi.DIRECTION_LEFT_TO_RIGHT),
        )
    }

    @Test
    fun englishFullStopStaysWithTheEnglishInAnArabicWidget() {
        val text = "How perfect my Lord is, The Most High."
        assertEquals(listOf(true), text.fullStopsRtl(Bidi.DIRECTION_RIGHT_TO_LEFT))
        assertEquals(
            listOf(false),
            text.keepingDirection(rtl = false).fullStopsRtl(Bidi.DIRECTION_RIGHT_TO_LEFT),
        )
    }

    /** Whether each line's full stop is placed right to left, in a widget with this direction. */
    private fun String.fullStopsRtl(widgetDirection: Int): List<Boolean> = lines().map { line ->
        Bidi(line, widgetDirection).getLevelAt(line.indexOf('.')) % 2 == 1
    }
}
