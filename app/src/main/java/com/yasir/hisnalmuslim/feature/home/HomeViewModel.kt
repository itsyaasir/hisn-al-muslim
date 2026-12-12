package com.yasir.hisnalmuslim.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.Immutable
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.util.DailyDhikr
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.widget.DailyDhikrWidgetUpdater
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Immutable
data class HomeUiState(
    val collections: List<Collection> = emptyList(),
    val dailyHighlight: Dhikr? = null,
    val canAdvanceDailyHighlight: Boolean = false,
    val settings: AppSettings = AppSettings(),
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: DhikrRepository,
    private val settingsRepository: SettingsRepository,
    private val timeProvider: TimeProvider,
    private val dailyDhikrWidgetUpdater: DailyDhikrWidgetUpdater,
) : ViewModel() {

    private val dailyCandidates = repository.observeAllDhikrOrdered()
        .map(DailyDhikr::candidates)
        .flowOn(Dispatchers.Default)

    val uiState: StateFlow<HomeUiState> = combine(
        repository.observeCollections(),
        dailyCandidates,
        settingsRepository.observeDailyReflectionOffset(),
        settingsRepository.observeSettings(),
    ) { collections, candidates, dailyReflectionOffset, settings ->
        HomeUiState(
            collections = collections,
            dailyHighlight = DailyDhikr.pickFromCandidates(candidates, timeProvider.now(), dailyReflectionOffset),
            canAdvanceDailyHighlight = candidates.size > 1,
            settings = settings,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(),
    )

    fun showAnotherReflection() {
        viewModelScope.launch {
            settingsRepository.advanceDailyReflection()
            dailyDhikrWidgetUpdater.refresh()
        }
    }
}
