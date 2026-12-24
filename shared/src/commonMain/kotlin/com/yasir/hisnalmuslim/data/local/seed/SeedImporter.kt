package com.yasir.hisnalmuslim.data.local.seed

import androidx.room.immediateTransaction
import androidx.room.useWriterConnection
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.entity.SeedStatusEntity
import com.yasir.hisnalmuslim.data.mapper.toEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Keeps the bundled content in the database in step with the asset.
 *
 * Content is (re)applied whenever the asset's `seedVersion` differs from the stored one.
 * Rows are upserted rather than replaced so favorites and progress, which cascade-delete
 * with their dhikr, survive a content update.
 */
class SeedImporter(
    private val database: HisnulMuslimDatabase,
    private val seedDataSource: SeedDataSource,
    private val timeProvider: TimeProvider,
) {
    private val mutex = Mutex()

    /** Returns once the content is current; callers that overlap wait for the same import. */
    suspend fun importIfNeeded() = mutex.withLock {
        val storedVersion = database.seedStatusDao().getStatus()?.version
        if (storedVersion == seedDataSource.seedVersion() && database.dhikrDao().count() > 0) {
            return@withLock
        }

        val dataset = withContext(Dispatchers.IO) { seedDataSource.loadDataset() }
        if (storedVersion == dataset.seedVersion && database.dhikrDao().count() > 0) {
            return@withLock
        }

        val collectionsById = dataset.collections.associateBy { it.id }
        val entities = dataset.adhkar.map { item ->
            item.toEntity(
                collection = checkNotNull(collectionsById[item.collectionId]) {
                    "Missing collection ${item.collectionId} for dhikr ${item.id}"
                },
                orderIndex = item.orderIndex,
            )
        }

        database.useWriterConnection { connection ->
            connection.immediateTransaction {
                database.dhikrDao().upsertAll(entities)
                database.dhikrDao().deleteAllExcept(entities.map { it.id })
                database.seedStatusDao().upsert(
                    SeedStatusEntity(
                        version = dataset.seedVersion,
                        importedAt = timeProvider.now(),
                    ),
                )
            }
        }
    }
}
