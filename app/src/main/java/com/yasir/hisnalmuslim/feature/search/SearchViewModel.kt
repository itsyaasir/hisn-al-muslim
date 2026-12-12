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
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn

@Immutable
data class SearchUiState(
    val query: String = "",
    val scope: SearchScope = SearchScope.ALL,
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
    private val scope = MutableStateFlow(SearchScope.ALL)

    private val index = combine(
        repository.observeCollections(),
        repository.observeAllDhikrOrdered(),
        ::SearchIndex,
    )
        .flowOn(Dispatchers.Default)
        .shareIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            replay = 1,
        )

    private val results = combine(
        query.debounce { if (it.isBlank()) 0L else QUERY_DEBOUNCE_MILLIS },
        scope,
        index,
    ) { currentQuery, currentScope, currentIndex ->
        currentIndex.search(currentQuery, scope = currentScope)
    }.flowOn(Dispatchers.Default)

    val uiState: StateFlow<SearchUiState> = combine(
        query,
        scope,
        results,
        settingsRepository.observeSettings(),
    ) { currentQuery, currentScope, currentResults, settings ->
        SearchUiState(
            query = currentQuery,
            scope = currentScope,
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

    /** Tapping the selected chip again goes back to showing everything. */
    fun onScopeToggle(newScope: SearchScope) {
        scope.value = if (scope.value == newScope) SearchScope.ALL else newScope
    }

    fun clear() {
        query.value = ""
        scope.value = SearchScope.ALL
    }

    private companion object {
        const val QUERY_DEBOUNCE_MILLIS = 150L
    }
}
