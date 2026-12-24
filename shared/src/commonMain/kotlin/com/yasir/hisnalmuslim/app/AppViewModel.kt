package com.yasir.hisnalmuslim.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yasir.hisnalmuslim.core.model.toReminderSyncConfig
import com.yasir.hisnalmuslim.core.model.toThemeSettings
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AppViewModel(
    seedImporter: SeedImporter,
    private val settingsRepository: SettingsRepository,
    private val reminderSync: ReminderSync,
    private val dailyDhikrWidgetRefresher: DailyDhikrWidgetRefresher,
) : ViewModel() {

    private val isReady = MutableStateFlow(false)
    private val reminderResyncs = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            seedImporter.importIfNeeded()
            isReady.value = true
            // Once per launch, for new content after an update, then whenever the user picks
            // another reflection.
            launch {
                settingsRepository.observeDailyReflectionOffset()
                    .collectLatest { dailyDhikrWidgetRefresher.refresh() }
            }
            settingsRepository.observeSettings()
                .distinctUntilChangedBy { it.toReminderSyncConfig() }
                .combine(reminderResyncs) { settings, _ -> settings }
                .collectLatest { settings ->
                    withContext(Dispatchers.IO) {
                        reminderSync.syncAll(settings)
                    }
                }
        }
    }

    /** For platforms that can miss a change made while the app was in the background. */
    fun resyncReminders() {
        reminderResyncs.update { it + 1 }
    }

    val uiState: StateFlow<AppUiState> = combine(
        isReady,
        settingsRepository.observeSettings()
            .map { it.toThemeSettings() }
            .distinctUntilChanged(),
        settingsRepository.observeNotificationPermissionPrompted(),
    ) { isReady, themeSettings, notificationPermissionPrompted ->
        AppUiState(
            isReady = isReady,
            themeSettings = themeSettings,
            shouldPromptNotificationPermission = isReady && !notificationPermissionPrompted,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppUiState(),
    )

    fun markNotificationPermissionPrompted() {
        viewModelScope.launch { settingsRepository.markNotificationPermissionPrompted() }
    }
}
