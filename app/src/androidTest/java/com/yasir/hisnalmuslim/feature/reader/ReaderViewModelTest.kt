package com.yasir.hisnalmuslim.feature.reader

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.testing.closeAfter
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import com.yasir.hisnalmuslim.testing.tempPreferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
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

/** Runs the real ViewModel against an in-memory Room database, the same wiring the screen uses. */
@RunWith(AndroidJUnit4::class)
class ReaderViewModelTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()
    private lateinit var database: HisnulMuslimDatabase
    private lateinit var viewModel: ReaderViewModel
    private lateinit var subscription: Job

    @Before
    fun setUp() = runBlocking {
        database = inMemoryDatabase(context)
        database.importer(dataset(1, seedDhikr(1, repeatCount = 3), seedDhikr(2, repeatCount = 1))).importIfNeeded()
        withContext(Dispatchers.Main) {
            viewModel = ReaderViewModel(
                database.repository(),
                SettingsRepository(tempPreferencesDataStore(context)),
            )
            // uiState is shared WhileSubscribed: keep a collector alive like the screen does.
            subscription = CoroutineScope(Dispatchers.Main).launch { viewModel.uiState.collect {} }
            viewModel.bind(dhikrId = 1, collectionId = 1)
        }
        awaitState { it.dhikr?.id == 1L }
    }

    @After
    fun tearDown() {
        subscription.cancel()
        database.closeAfter(viewModel)
    }

    @Test
    fun counterCountsDownToCompletion() = runBlocking {
        assertTrue(viewModel.uiState.value.showsCounterHero)
        assertEquals(3, viewModel.uiState.value.remainingCount)

        tap(times = 3)

        val state = viewModel.uiState.value
        assertEquals(0, state.remainingCount)
        assertTrue(state.isCounterRoundComplete)
        assertEquals(1, state.completedCount)
    }

    @Test
    fun counterDoesNotOvershootTarget() = runBlocking {
        tap(times = 3)
        onMain { viewModel.incrementCounter() }
        onMain { viewModel.incrementCounter() }

        assertEquals(3, viewModel.uiState.value.currentCount)
        assertEquals(1, viewModel.uiState.value.completedCount)
    }

    @Test
    fun resetClearsTheRound() = runBlocking {
        tap(times = 3)
        onMain { viewModel.resetCounter() }
        awaitState { it.currentCount == 0 && it.completedCount == 0 }
        assertFalse(viewModel.uiState.value.isCounterRoundComplete)
    }

    @Test
    fun singleRepeatDhikrHasNoCounter() = runBlocking {
        onMain { viewModel.selectDhikr(2) }
        awaitState { it.dhikr?.id == 2L }
        assertFalse(viewModel.uiState.value.showsCounterHero)

        onMain { viewModel.incrementCounter() }
        assertEquals(0, viewModel.uiState.value.currentCount)
    }

    @Test
    fun toggleFavorite() = runBlocking {
        onMain { viewModel.toggleFavorite() }
        awaitState { it.isFavorite }
        onMain { viewModel.toggleFavorite() }
        awaitState { !it.isFavorite }
    }

    /** Each tap reads the latest state, so wait for the write to come back before tapping again. */
    private suspend fun tap(times: Int) {
        repeat(times) { index ->
            onMain { viewModel.incrementCounter() }
            awaitState { it.currentCount == index + 1 }
        }
    }

    private suspend fun onMain(block: () -> Unit) = withContext(Dispatchers.Main) { block() }

    private suspend fun awaitState(predicate: (ReaderUiState) -> Boolean) {
        withTimeout(5_000) { viewModel.uiState.first(predicate) }
    }
}
