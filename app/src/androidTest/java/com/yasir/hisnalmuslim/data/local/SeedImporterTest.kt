package com.yasir.hisnalmuslim.data.local

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.AssetSeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataset
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import com.yasir.hisnalmuslim.core.util.TimeProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SeedImporterTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()
    private lateinit var database: HisnulMuslimDatabase
    private lateinit var repository: DhikrRepository

    @Before
    fun setUp() {
        database = inMemoryDatabase(context)
        repository = database.repository()
    }

    @After
    fun tearDown() = database.close()

    @Test
    fun firstRunImportsEverything() = runBlocking {
        database.importer(dataset(1, seedDhikr(1), seedDhikr(2))).importIfNeeded()

        assertEquals(2, database.dhikrDao().count())
        assertEquals(1, database.seedStatusDao().getStatus()?.version)
    }

    @Test
    fun sameVersionDoesNotReapplyOrLoadAsset() = runBlocking {
        database.importer(dataset(1, seedDhikr(1, translation = "Original"))).importIfNeeded()
        var loaded = false
        val trackingSource = object : SeedDataSource {
            override fun seedVersion(): Int = 1
            override fun loadDataset(): SeedDataset {
                loaded = true
                return dataset(1, seedDhikr(1, translation = "Changed"))
            }
        }
        SeedImporter(database, trackingSource, TimeProvider { 2L }).importIfNeeded()

        assertFalse(loaded)
        assertEquals("Original", repository.observeCollectionDhikr(1).first().single().translation)
    }

    @Test
    fun newVersionUpdatesContentAndKeepsFavoritesAndProgress() = runBlocking {
        database.importer(dataset(1, seedDhikr(1, translation = "Old"), seedDhikr(2))).importIfNeeded()
        repository.addFavorite(1)
        repository.updateProgress(dhikrId = 1, currentCount = 2, completedCount = 1)

        database.importer(dataset(2, seedDhikr(1, translation = "New"), seedDhikr(3))).importIfNeeded()

        val adhkar = repository.observeCollectionDhikr(1).first()
        assertEquals(listOf(1L, 3L), adhkar.map { it.id })
        assertEquals("New", adhkar.first { it.id == 1L }.translation)
        assertTrue(repository.observeIsFavorite(1).first())
        assertEquals(2, repository.observeProgress(1).first()?.currentCount)
        assertEquals(2, database.seedStatusDao().getStatus()?.version)
    }

    @Test
    fun removedDhikrTakesItsFavoriteWithIt() = runBlocking {
        database.importer(dataset(1, seedDhikr(1), seedDhikr(2))).importIfNeeded()
        repository.addFavorite(2)

        database.importer(dataset(2, seedDhikr(1))).importIfNeeded()

        assertFalse(repository.observeIsFavorite(2).first())
        assertTrue(repository.observeFavorites().first().isEmpty())
    }

    @Test
    fun bundledAssetImportsCleanly() = runBlocking {
        val source = AssetSeedDataSource(context, Json { ignoreUnknownKeys = true })
        val asset = source.loadDataset()

        SeedImporter(database, source, TimeProvider { 1L }).importIfNeeded()

        assertEquals(asset.adhkar.size, database.dhikrDao().count())
        assertEquals(asset.seedVersion, database.seedStatusDao().getStatus()?.version)
        assertEquals(asset.collections.size, repository.observeCollections().first().size)
    }
}
