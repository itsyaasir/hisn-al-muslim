package com.yasir.hisnalmuslim.feature.search

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn

@Immutable
data class SearchUiState(
    val query: String = "",
    val results: SearchResults = SearchResults(),
    val settings: AppSettings = AppSettings(),
)

@OptIn(FlowPreview::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    repository: DhikrRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {
    private val query = MutableStateFlow("")

    private val index = combine(
        repository.observeCollections(),
        repository.observeAllDhikrOrdered(),
        ::SearchIndex,
    ).flowOn(Dispatchers.Default)

    private val results = combine(
        query.debounce { if (it.isBlank()) 0L else QUERY_DEBOUNCE_MILLIS },
        index,
    ) { currentQuery, currentIndex ->
        currentIndex.search(currentQuery)
    }.flowOn(Dispatchers.Default)

    val uiState: StateFlow<SearchUiState> = combine(
        query,
        results,
        settingsRepository.observeSettings(),
    ) { currentQuery, currentResults, settings ->
        SearchUiState(
            query = currentQuery,
            results = currentResults,
            settings = settings,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SearchUiState(),
    )

    fun onQueryChange(newValue: String) {
        query.value = newValue
    }

    private companion object {
        const val QUERY_DEBOUNCE_MILLIS = 150L
    }
}
