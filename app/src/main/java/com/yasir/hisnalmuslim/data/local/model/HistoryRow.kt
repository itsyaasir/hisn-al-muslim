package com.yasir.hisnalmuslim.data.local.model

import androidx.room.Embedded
import com.yasir.hisnalmuslim.data.local.entity.DhikrEntity

data class HistoryRow(
    @Embedded val dhikr: DhikrEntity,
    val openedAt: Long,
    val position: Int,
    val itemCount: Int,
)
