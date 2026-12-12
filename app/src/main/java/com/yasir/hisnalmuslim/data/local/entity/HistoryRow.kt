package com.yasir.hisnalmuslim.data.local.entity

import androidx.room.Embedded

data class HistoryRow(
    @Embedded val dhikr: DhikrRow,
    val openedAt: Long,
    val position: Int,
    val itemCount: Int,
)
