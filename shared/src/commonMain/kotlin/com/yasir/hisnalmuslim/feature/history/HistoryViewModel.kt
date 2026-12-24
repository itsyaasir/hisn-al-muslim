package com.yasir.hisnalmuslim.feature.history

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.HistoryEntry
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Immutable
data class HistoryUiState(
    /** False until the first read finishes, so that loading isn't taken for having no history. */
    val isLoaded: Boolean = false,
    val days: List<HistoryDay> = emptyList(),
    val settings: AppSettings = AppSettings(),
) {
    val isEmpty: Boolean get() = days.isEmpty()
}

class HistoryViewModel(
    private val repository: DhikrRepository,
    settingsRepository: SettingsRepository,
    private val timeProvider: TimeProvider,
) : ViewModel() {
    private val groupedDays = repository.observeHistory()
        .map { history -> groupHistoryByDay(history, now = timeProvider.now()) }
        .flowOn(Dispatchers.Default)

    val uiState: StateFlow<HistoryUiState> = combine(
        groupedDays,
        settingsRepository.observeSettings(),
    ) { days, settings ->
        HistoryUiState(
            isLoaded = true,
            days = days,
            settings = settings,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HistoryUiState(),
    )

    fun remove(entry: HistoryEntry) {
        viewModelScope.launch { repository.removeHistory(entry.dhikr.collectionId) }
    }

    fun restore(entry: HistoryEntry) {
        viewModelScope.launch { repository.restoreHistory(entry) }
    }

    fun clearAll() {
        viewModelScope.launch { repository.clearHistory() }
    }
}
