package com.yasir.hisnalmuslim.feature.home

import android.content.Context
import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import com.yasir.hisnalmuslim.testing.tempPreferencesDataStore
import java.util.concurrent.CopyOnWriteArrayList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeViewModelTest {

    private lateinit var database: HisnulMuslimDatabase
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = inMemoryDatabase(context)
        viewModel = HomeViewModel(
            repository = database.repository(),
            settingsRepository = SettingsRepository(tempPreferencesDataStore(context)),
            timeProvider = TimeProvider { 1_000L },
        )
    }

    @After
    fun tearDown() {
        viewModel.viewModelScope.cancel()
        database.close()
    }

    /** The list would stay on the first collection when the reflection turns up above it. */
    @Test
    fun showsTheCollectionsAndTheReflectionTogetherOnFirstLaunch() = runBlocking {
        val states = CopyOnWriteArrayList<HomeUiState>()
        val collector = launch(Dispatchers.Main.immediate) { viewModel.uiState.collect { states += it } }
        // Home is already listening to the empty database when the first import finishes.
        delay(300)
        // As many as the real content, so that picking the reflection takes a while.
        val adhkar = Array(300) { seedDhikr(it + 1L) }
        database.importer(dataset(1, *adhkar)).importIfNeeded()

        withTimeout(5_000) { viewModel.uiState.first { it.collections.isNotEmpty() && it.dailyHighlight != null } }
        collector.cancel()
        assertEquals(emptyList<HomeUiState>(), states.filter { it.collections.isEmpty() != (it.dailyHighlight == null) })
    }
}
