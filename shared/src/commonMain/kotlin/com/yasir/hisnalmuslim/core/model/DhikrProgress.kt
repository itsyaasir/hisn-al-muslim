package com.yasir.hisnalmuslim.core.model

data class DhikrProgress(
    val dhikrId: Long,
    val currentCount: Int,
    val completedCount: Int,
    val updatedAt: Long,
)
