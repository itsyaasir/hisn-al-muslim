package com.yasir.hisnalmuslim.widget

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WidgetLinkTest {
    @Test
    fun readsCollectionAndDhikrLinks() {
        assertEquals(WidgetLink(4, null), parseWidgetLink("hisnulmuslim://collection/4"))
        assertEquals(WidgetLink(12, 87), parseWidgetLink("hisnulmuslim://collection/12/dhikr/87"))
    }

    @Test
    fun ignoresAnythingElse() {
        assertNull(parseWidgetLink("https://collection/4"))
        assertNull(parseWidgetLink("hisnulmuslim://collection/"))
        assertNull(parseWidgetLink("hisnulmuslim://collection/4/dhikr/x"))
        assertNull(parseWidgetLink("hisnulmuslim://collection/99999999999999999999"))
    }
}
