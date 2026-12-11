package com.yasir.hisnalmuslim.widget

import org.junit.Assert.assertEquals
import org.junit.Test

class WidgetShortcutTest {

    @Test
    fun suggestsTheCollectionForTheTimeOfDay() {
        assertEquals(WidgetShortcut.SLEEP, WidgetShortcut.suggestedFor(0))
        assertEquals(WidgetShortcut.SLEEP, WidgetShortcut.suggestedFor(2))
        assertEquals(WidgetShortcut.MORNING, WidgetShortcut.suggestedFor(3))
        assertEquals(WidgetShortcut.MORNING, WidgetShortcut.suggestedFor(11))
        assertEquals(WidgetShortcut.EVENING, WidgetShortcut.suggestedFor(12))
        assertEquals(WidgetShortcut.EVENING, WidgetShortcut.suggestedFor(19))
        assertEquals(WidgetShortcut.SLEEP, WidgetShortcut.suggestedFor(20))
        assertEquals(WidgetShortcut.SLEEP, WidgetShortcut.suggestedFor(23))
    }

    @Test
    fun shortcutsPointAtTheReminderCollections() {
        assertEquals(listOf(1L, 2L, 4L), WidgetShortcut.entries.map { it.collectionId })
    }
}
