package com.yasir.hisnalmuslim.feature.search

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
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
    val scope: SearchScope = SearchScope.ALL,
    /** Null until there is a query and it has been searched. */
    val results: SearchResults? = null,
    val settings: AppSettings = AppSettings(),
)

@OptIn(FlowPreview::class)
class SearchViewModel(
    repository: DhikrRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {
    /**
     * What the search field shows. Snapshot state rather than part of [uiState]: the field must
     * get each keystroke back on the next frame, or fast typing drops and reorders letters.
     */
    var query by mutableStateOf("")
        private set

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
        snapshotFlow { query }.debounce { if (it.isBlank()) 0L else QUERY_DEBOUNCE_MILLIS },
        scope,
        index,
    ) { currentQuery, currentScope, currentIndex ->
        if (currentQuery.isBlank()) null else currentIndex.search(currentQuery, scope = currentScope)
    }.flowOn(Dispatchers.Default)

    val uiState: StateFlow<SearchUiState> = combine(
        scope,
        results,
        settingsRepository.observeSettings(),
    ) { currentScope, currentResults, settings ->
        SearchUiState(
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
        query = newValue
    }

    /** Tapping the selected chip again goes back to showing everything. */
    fun onScopeToggle(newScope: SearchScope) {
        scope.value = if (scope.value == newScope) SearchScope.ALL else newScope
    }

    fun clear() {
        query = ""
        scope.value = SearchScope.ALL
    }

    private companion object {
        const val QUERY_DEBOUNCE_MILLIS = 150L
    }
}
