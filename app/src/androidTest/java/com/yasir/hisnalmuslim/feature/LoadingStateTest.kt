package com.yasir.hisnalmuslim.feature

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.feature.favorites.FavoritesViewModel
import com.yasir.hisnalmuslim.feature.history.HistoryViewModel
import com.yasir.hisnalmuslim.feature.reader.ReaderViewModel
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import com.yasir.hisnalmuslim.testing.tempPreferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/** Screens say "nothing here" only for a loaded state, so loading must never pass for one. */
@RunWith(AndroidJUnit4::class)
class LoadingStateTest {

    private lateinit var database: HisnulMuslimDatabase
    private lateinit var repository: DhikrRepository
    private lateinit var settingsRepository: SettingsRepository
    private val viewModels = mutableListOf<ViewModel>()

    @Before
    fun setUp() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = inMemoryDatabase(context)
        database.importer(dataset(1, seedDhikr(1), seedDhikr(2))).importIfNeeded()
        repository = database.repository()
        settingsRepository = SettingsRepository(tempPreferencesDataStore(context))
    }

    @After
    fun tearDown() {
        viewModels.forEach { it.viewModelScope.cancel() }
        database.close()
    }

    @Test
    fun favoritesLoadWithTheirContent() = runBlocking {
        repository.addFavorite(2)
        val viewModel = FavoritesViewModel(repository, settingsRepository).also(viewModels::add)

        assertFalse(viewModel.uiState.value.isLoaded)
        assertEquals(listOf(2L), viewModel.uiState.await { it.isLoaded }.favorites.map { it.id })
    }

    @Test
    fun historyLoadsWithItsContent() = runBlocking {
        repository.recordReading(collectionId = 1, dhikrId = 2)
        val viewModel = HistoryViewModel(repository, settingsRepository, TimeProvider { 1_000L }).also(viewModels::add)

        assertFalse(viewModel.uiState.value.isLoaded)
        assertFalse(viewModel.uiState.await { it.isLoaded }.isEmpty)
    }

    @Test
    fun favoritesAndHistoryLoadWhenEmpty() = runBlocking {
        val favorites = FavoritesViewModel(repository, settingsRepository).also(viewModels::add)
        val history = HistoryViewModel(repository, settingsRepository, TimeProvider { 1_000L }).also(viewModels::add)

        assertTrue(favorites.uiState.await { it.isLoaded }.favorites.isEmpty())
        assertTrue(history.uiState.await { it.isLoaded }.isEmpty)
    }

    @Test
    fun readerLoadsWithItsContent() = runBlocking {
        settingsRepository.setPureBlackTheme(true)
        val viewModel = ReaderViewModel(repository, settingsRepository).also(viewModels::add)
        // Until a dhikr is asked for there is nothing to call missing, even once settings are read.
        assertFalse(viewModel.uiState.await { it.settings.pureBlackThemeEnabled }.isLoaded)

        withContext(Dispatchers.Main) { viewModel.bind(dhikrId = 2, collectionId = 1) }
        assertEquals(2L, viewModel.uiState.await { it.isLoaded }.currentDhikrId)
    }

    @Test
    fun readerLoadsAnUnknownCollectionAsMissing() = runBlocking {
        val viewModel = ReaderViewModel(repository, settingsRepository).also(viewModels::add)
        // Only the collection is unknown: a reading of an unknown dhikr can't be recorded.
        withContext(Dispatchers.Main) { viewModel.bind(dhikrId = 1, collectionId = 9) }

        assertTrue(viewModel.uiState.await { it.isLoaded }.collectionDhikr.isEmpty())
    }

    private suspend fun <T> Flow<T>.await(predicate: suspend (T) -> Boolean): T =
        withTimeout(5_000) { first(predicate) }
}
