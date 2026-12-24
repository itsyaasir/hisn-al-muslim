package com.yasir.hisnalmuslim.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

/**
 * Where the reader last was in a collection. One row per collection: reopening a
 * collection moves its row to the top instead of adding a new one.
 */
@Entity(
    tableName = "history",
    primaryKeys = ["collectionId"],
    foreignKeys = [
        ForeignKey(
            entity = DhikrEntity::class,
            parentColumns = ["id"],
            childColumns = ["dhikrId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("dhikrId"), Index("openedAt")],
)
data class HistoryEntity(
    val collectionId: Long,
    val dhikrId: Long,
    val openedAt: Long,
)
