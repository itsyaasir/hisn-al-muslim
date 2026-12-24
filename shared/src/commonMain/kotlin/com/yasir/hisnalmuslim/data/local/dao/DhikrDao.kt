package com.yasir.hisnalmuslim.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.yasir.hisnalmuslim.data.local.entity.DhikrEntity
import com.yasir.hisnalmuslim.data.local.model.CollectionRow
import kotlinx.coroutines.flow.Flow

@Dao
interface DhikrDao {
    @Query(
        """
        SELECT *
        FROM adhkar
        ORDER BY collectionOrderIndex, orderIndex, title
        """,
    )
    fun observeAllOrdered(): Flow<List<DhikrEntity>>

    @Query(
        """
        SELECT adhkar.*
        FROM adhkar
        INNER JOIN favorites ON favorites.dhikrId = adhkar.id
        ORDER BY favorites.createdAt DESC
        """,
    )
    fun observeFavorites(): Flow<List<DhikrEntity>>

    @Query(
        """
        SELECT
            grouped.collectionId AS id,
            grouped.collectionTitle AS title,
            grouped.collectionSubtitle AS subtitle,
            grouped.collectionOrderIndex AS orderIndex,
            (
                SELECT innerAdhkar.id
                FROM adhkar AS innerAdhkar
                WHERE innerAdhkar.collectionId = grouped.collectionId
                ORDER BY innerAdhkar.orderIndex, innerAdhkar.id
                LIMIT 1
            ) AS firstDhikrId,
            COUNT(*) AS itemCount
        FROM adhkar AS grouped
        GROUP BY
            grouped.collectionId,
            grouped.collectionTitle,
            grouped.collectionSubtitle,
            grouped.collectionOrderIndex
        ORDER BY grouped.collectionOrderIndex, grouped.collectionTitle
        """,
    )
    fun observeCollections(): Flow<List<CollectionRow>>

    @Query(
        """
        SELECT
            grouped.collectionId AS id,
            grouped.collectionTitle AS title,
            grouped.collectionSubtitle AS subtitle,
            grouped.collectionOrderIndex AS orderIndex,
            (
                SELECT innerAdhkar.id
                FROM adhkar AS innerAdhkar
                WHERE innerAdhkar.collectionId = grouped.collectionId
                ORDER BY innerAdhkar.orderIndex, innerAdhkar.id
                LIMIT 1
            ) AS firstDhikrId,
            COUNT(*) AS itemCount
        FROM adhkar AS grouped
        WHERE grouped.collectionId = :collectionId
        GROUP BY
            grouped.collectionId,
            grouped.collectionTitle,
            grouped.collectionSubtitle,
            grouped.collectionOrderIndex
        ORDER BY grouped.collectionTitle
        LIMIT 1
        """,
    )
    suspend fun getCollectionById(collectionId: Long): CollectionRow?

    @Query(
        """
        SELECT *
        FROM adhkar
        WHERE collectionId = :collectionId
        ORDER BY orderIndex, title
        """,
    )
    fun observeCollectionDhikr(collectionId: Long): Flow<List<DhikrEntity>>

    @Query(
        """
        SELECT *
        FROM adhkar
        ORDER BY RANDOM()
        LIMIT 1
        """,
    )
    suspend fun getRandomDhikr(): DhikrEntity?

    @Query("SELECT COUNT(*) FROM adhkar")
    suspend fun count(): Int

    @Upsert
    suspend fun upsertAll(adhkar: List<DhikrEntity>)

    @Query("DELETE FROM adhkar WHERE id NOT IN (:ids)")
    suspend fun deleteAllExcept(ids: List<Long>)
}
