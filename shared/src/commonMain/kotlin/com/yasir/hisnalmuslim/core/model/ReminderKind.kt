package com.yasir.hisnalmuslim.core.model

enum class ReminderKind {
    MORNING,
    EVENING,
    SLEEPING,
    REPEATABLE,
}

/** The collection a reminder opens, or null for the repeatable one, which opens a random dhikr. */
val ReminderKind.fixedCollectionId: Long?
    get() = when (this) {
        ReminderKind.MORNING -> 1L
        ReminderKind.EVENING -> 2L
        ReminderKind.SLEEPING -> 4L
        ReminderKind.REPEATABLE -> null
    }
