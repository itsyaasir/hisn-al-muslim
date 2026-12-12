package com.yasir.hisnalmuslim.data.local

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HistoryTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()
    private lateinit var database: HisnulMuslimDatabase
    private lateinit var repository: DhikrRepository

    @Before
    fun setUp() = runBlocking {
        database = inMemoryDatabase(context)
        repository = database.repository()
        database.importer(dataset(1, seedDhikr(1), seedDhikr(2), seedDhikr(3))).importIfNeeded()
    }

    @After
    fun tearDown() = database.close()

    @Test
    fun keepsOneEntryPerCollectionWithItsPosition() = runBlocking {
        repository.recordReading(collectionId = 1, dhikrId = 1)
        repository.recordReading(collectionId = 1, dhikrId = 2)

        val entry = repository.observeHistory().first().single()
        assertEquals(2L, entry.dhikr.id)
        assertEquals(2, entry.position)
        assertEquals(3, entry.itemCount)
    }

    @Test
    fun removeAndRestore() = runBlocking {
        repository.recordReading(collectionId = 1, dhikrId = 3)
        val entry = repository.observeHistory().first().single()

        repository.removeHistory(1)
        assertTrue(repository.observeHistory().first().isEmpty())

        repository.restoreHistory(entry)
        assertEquals(entry, repository.observeHistory().first().single())
    }

    @Test
    fun survivesContentUpdateButGoesWhenItsDhikrIsRemoved() = runBlocking {
        repository.recordReading(collectionId = 1, dhikrId = 3)

        database.importer(dataset(2, seedDhikr(1), seedDhikr(2), seedDhikr(3))).importIfNeeded()
        assertEquals(1, repository.observeHistory().first().size)

        database.importer(dataset(3, seedDhikr(1), seedDhikr(2))).importIfNeeded()
        assertTrue(repository.observeHistory().first().isEmpty())
    }
}
