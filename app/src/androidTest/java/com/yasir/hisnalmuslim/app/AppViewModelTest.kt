package com.yasir.hisnalmuslim.app

import android.content.Context
import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.ReminderKind
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.seedDhikr
import com.yasir.hisnalmuslim.testing.tempPreferencesDataStore
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppViewModelTest {

    private lateinit var database: HisnulMuslimDatabase
    private lateinit var settingsRepository: SettingsRepository
    private lateinit var viewModel: AppViewModel
    private val reminderSyncs = CopyOnWriteArrayList<AppSettings>()
    private val widgetRefreshes = AtomicInteger()

    @Before
    fun setUp() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = inMemoryDatabase(context)
        settingsRepository = SettingsRepository(tempPreferencesDataStore(context))
        viewModel = AppViewModel(
            seedImporter = database.importer(dataset(1, seedDhikr(1))),
            settingsRepository = settingsRepository,
            reminderSync = object : ReminderSync {
                override suspend fun syncAll(settings: AppSettings) {
                    reminderSyncs += settings
                }
            },
            dailyDhikrWidgetRefresher = object : DailyDhikrWidgetRefresher {
                override suspend fun refresh() {
                    widgetRefreshes.incrementAndGet()
                }
            },
        )
        assertCounts(reminderSyncs = 1, widgetRefreshes = 1)
    }

    @After
    fun tearDown() {
        viewModel.viewModelScope.cancel()
        database.close()
    }

    @Test
    fun syncsRemindersWhenAReminderChanges() = runBlocking {
        settingsRepository.setReminderEnabled(ReminderKind.MORNING, true)
        assertCounts(reminderSyncs = 2, widgetRefreshes = 1)
        assertTrue(reminderSyncs.last().morningReminderEnabled)

        settingsRepository.setReminderMinutes(ReminderKind.MORNING, 7 * 60)
        assertCounts(reminderSyncs = 3, widgetRefreshes = 1)
        assertEquals(7 * 60, reminderSyncs.last().morningReminderMinutes)
    }

    @Test
    fun leavesRemindersAloneWhenAnotherSettingChanges() = runBlocking {
        settingsRepository.setPureBlackTheme(true)
        assertCounts(reminderSyncs = 1, widgetRefreshes = 1)
    }

    @Test
    fun resyncsRemindersWithTheCurrentSettings() = runBlocking {
        settingsRepository.setReminderEnabled(ReminderKind.EVENING, true)
        assertCounts(reminderSyncs = 2, widgetRefreshes = 1)

        viewModel.resyncReminders()
        assertCounts(reminderSyncs = 3, widgetRefreshes = 1)
        assertTrue(reminderSyncs.last().eveningReminderEnabled)
    }

    @Test
    fun refreshesTheWidgetWhenTheReflectionChanges() = runBlocking {
        settingsRepository.advanceDailyReflection()
        assertCounts(reminderSyncs = 1, widgetRefreshes = 2)
    }

    /** Waits for the counts, then a little longer to catch any extra call. */
    private suspend fun assertCounts(reminderSyncs: Int, widgetRefreshes: Int) {
        val expected = reminderSyncs to widgetRefreshes
        fun actual() = this.reminderSyncs.size to this.widgetRefreshes.get()
        repeat(250) { if (actual() != expected) delay(20) }
        delay(300)
        assertEquals("reminder syncs to widget refreshes", expected, actual())
    }
}
