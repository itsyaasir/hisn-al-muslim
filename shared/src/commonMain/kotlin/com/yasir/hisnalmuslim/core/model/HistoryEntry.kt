package com.yasir.hisnalmuslim.core.model

import androidx.compose.runtime.Immutable

/** The last place read in a collection. [position] is 1-based. */
@Immutable
data class HistoryEntry(
    val dhikr: Dhikr,
    val openedAt: Long,
    val position: Int,
    val itemCount: Int,
)
