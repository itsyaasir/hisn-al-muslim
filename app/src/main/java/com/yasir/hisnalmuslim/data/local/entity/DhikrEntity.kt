package com.yasir.hisnalmuslim.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "adhkar",
    indices = [
        Index(value = ["collectionId", "orderIndex"]),
        Index(value = ["collectionOrderIndex", "orderIndex"]),
    ],
)
data class DhikrEntity(
    @PrimaryKey val id: Long,
    val collectionId: Long,
    val collectionTitle: String,
    val collectionSubtitle: String?,
    val collectionOrderIndex: Int,
    val title: String,
    val arabicText: String,
    val transliteration: String?,
    val translation: String?,
    val repeatCount: Int?,
    val notes: String?,
    val sourceReference: String?,
    val sourceReferenceArabic: String?,
    val orderIndex: Int,
)
