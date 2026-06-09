package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.ShowUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<ShowUiModel>>(emptyList())
    val searchResults: StateFlow<List<ShowUiModel>> = _searchResults

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun searchShows(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            val result = repository.searchShows(query)
            result.onSuccess { items ->
                val uiModels = items.map { item ->
                    ShowUiModel(
                        id = item.show.id,
                        name = item.show.name,
                        summary = item.show.summary,
                        imageUrl = item.show.image?.medium,
                        isFavorite = false // Simplified: default to false for search results initially
                    )
                }
                _searchResults.value = uiModels
            }.onFailure {
                _errorMessage.value = it.localizedMessage ?: "Failed to fetch data."
            }

            _isLoading.value = false
        }
    }

    fun toggleFavorite(show: ShowUiModel) {
        viewModelScope.launch {
            val entity = ShowEntity(
                id = show.id,
                name = show.name,
                summary = show.summary,
                imageUrl = show.imageUrl
            )

            if (show.isFavorite) {
                repository.removeShowFromFavorites(entity)
            } else {
                repository.addShowToFavorites(entity)
            }

            // Optimistic UI update
            _searchResults.value = _searchResults.value.map {
                if (it.id == show.id) it.copy(isFavorite = !it.isFavorite) else it
            }
        }
    }
}