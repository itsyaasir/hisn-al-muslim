package com.yasir.hisnalmuslim.notifications

/** The dhikr a tapped reminder or widget should open in the reader. */
data class NotificationOpenTarget(
    val dhikrId: Long,
    val collectionId: Long,
)
