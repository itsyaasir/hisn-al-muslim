package com.yasir.hisnalmuslim.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.yasir.hisnalmuslim.data.local.entity.HistoryEntity
import com.yasir.hisnalmuslim.data.local.entity.HistoryRow
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {
    /**
     * Newest first. `position` is the 1-based place of the dhikr in its collection, using
     * the same order as the reader (orderIndex, then title).
     */
    @Query(
        """
        SELECT
            adhkar.id,
            adhkar.collectionId,
            adhkar.collectionTitle,
            adhkar.collectionSubtitle,
            adhkar.collectionOrderIndex,
            adhkar.title,
            adhkar.arabicText,
            adhkar.transliteration,
            adhkar.translation,
            adhkar.repeatCount,
            adhkar.notes,
            adhkar.sourceReference,
            adhkar.sourceReferenceArabic,
            adhkar.orderIndex,
            adhkar.tags,
            history.openedAt,
            (
                SELECT COUNT(*) FROM adhkar AS earlier
                WHERE earlier.collectionId = adhkar.collectionId
                    AND (
                        earlier.orderIndex < adhkar.orderIndex
                        OR (earlier.orderIndex = adhkar.orderIndex AND earlier.title < adhkar.title)
                    )
            ) + 1 AS position,
            (
                SELECT COUNT(*) FROM adhkar AS siblings
                WHERE siblings.collectionId = adhkar.collectionId
            ) AS itemCount
        FROM history
        INNER JOIN adhkar ON adhkar.id = history.dhikrId
        ORDER BY history.openedAt DESC
        """,
    )
    fun observeHistory(): Flow<List<HistoryRow>>

    @Upsert
    suspend fun upsert(entity: HistoryEntity)

    @Query("DELETE FROM history WHERE collectionId = :collectionId")
    suspend fun deleteByCollectionId(collectionId: Long)

    @Query("DELETE FROM history")
    suspend fun deleteAll()
}
