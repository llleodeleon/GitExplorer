package com.leodeleon.gitexplorer.presentation

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.leodeleon.gitexplorer.data.SearchDataSource
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList
import kotlinx.collections.immutable.toPersistentSet
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Loading : SearchUiState
    data class Success(
        val repositories: ImmutableList<RepositoryUiModel>,
        val totalCount: Int
    ) : SearchUiState
    data class Error(val message: String) : SearchUiState
}

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
@Stable
class SearchViewModel(private val dataSource: SearchDataSource) : ViewModel() {

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        _searchQuery
            .debounce(300L)
            .filter { query -> query.length >= 3 }
            .distinctUntilChanged()
            .flatMapLatest { query ->
                if (query.isBlank()) {
                    flowOf<SearchUiState>(SearchUiState.Idle)
                } else {
                    flow {
                        emit(SearchUiState.Loading)
                        dataSource.search(query).fold(
                            ifLeft = { emit(SearchUiState.Error(it.toString())) },
                            ifRight = { result -> 
                                emit(SearchUiState.Success(
                                    repositories = result.repositories.map { it.toUiModel() }.toPersistentList(),
                                    totalCount = result.totalCount
                                )) 
                            }
                        )
                    }
                }
            }
            .onEach { state -> _uiState.value = state }
            .launchIn(viewModelScope)
    }



    fun search(query: String) {
        _searchQuery.value = query
    }

    companion object {
        fun provideFactory(dataSource: SearchDataSource) = viewModelFactory {
            initializer {
                SearchViewModel(dataSource)
            }
        }
    }
}

