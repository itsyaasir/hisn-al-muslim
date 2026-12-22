package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.core.model.ReminderKind
import com.yasir.hisnalmuslim.core.model.RepeatableReminderPattern
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNTimeIntervalNotificationTrigger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class IosReminderSchedulerTest {
    @Test
    fun fixedReminderRepeatsDailyAtItsTime() {
        val request = reminderRequest(ReminderKind.MORNING, "Morning", 6 * 60 + 5)

        assertEquals("MORNING", request.identifier)
        assertEquals("Morning", request.content.title)
        val trigger = assertIs<UNCalendarNotificationTrigger>(request.trigger)
        assertTrue(trigger.repeats)
        assertEquals(6, trigger.dateComponents.hour)
        assertEquals(5, trigger.dateComponents.minute)
    }

    @Test
    fun everyRepeatablePatternRepeatsAtItsInterval() {
        RepeatableReminderPattern.entries.forEach { pattern ->
            val trigger = assertIs<UNTimeIntervalNotificationTrigger>(repeatable(pattern).trigger)
            assertTrue(trigger.repeats)
            assertEquals(pattern.intervalMinutes * 60.0, trigger.timeInterval)
        }
    }

    @Test
    fun repeatableIsKeptOnlyWhenNothingChanged() {
        val pending = repeatable(RepeatableReminderPattern.EVERY_4_HOURS)

        assertTrue(pending.isSameRepeatable(repeatable(RepeatableReminderPattern.EVERY_4_HOURS)))
        assertFalse(pending.isSameRepeatable(repeatable(RepeatableReminderPattern.EVERY_HOUR)))
        assertFalse(pending.isSameRepeatable(repeatable(RepeatableReminderPattern.EVERY_4_HOURS, title = "تذكير")))
        val morning = reminderRequest(ReminderKind.MORNING, "Morning", 6 * 60)
        assertFalse(morning.isSameRepeatable(morning))
    }

    private fun repeatable(pattern: RepeatableReminderPattern, title: String = "Adhkar reminder") =
        reminderRequest(ReminderKind.REPEATABLE, title, pattern.intervalMinutes)
}
