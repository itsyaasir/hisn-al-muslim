package com.yasir.hisnalmuslim.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yasir.hisnalmuslim.core.model.toReminderSyncConfig
import com.yasir.hisnalmuslim.core.model.toThemeSettings
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.notifications.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel
class AppViewModel @Inject constructor(
    seedImporter: SeedImporter,
    private val settingsRepository: SettingsRepository,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    private val isReady = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            seedImporter.importIfNeeded()
            isReady.value = true
            settingsRepository.observeSettings()
                .distinctUntilChangedBy { it.toReminderSyncConfig() }
                .collectLatest { settings ->
                    withContext(Dispatchers.IO) {
                        reminderScheduler.syncAll(settings)
                    }
                }
        }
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
