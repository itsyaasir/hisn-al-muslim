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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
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

class HomeViewModel(
    private val repository: DhikrRepository,
    private val settingsRepository: SettingsRepository,
    private val timeProvider: TimeProvider,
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
    }.filter { state ->
        // The first import reaches the two queries one after the other. Showing the collections
        // alone would leave the list on them, with the reflection scrolled out of view above.
        state.collections.isEmpty() == (state.dailyHighlight == null)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(),
    )

    fun showAnotherReflection() {
        viewModelScope.launch { settingsRepository.advanceDailyReflection() }
    }
}
