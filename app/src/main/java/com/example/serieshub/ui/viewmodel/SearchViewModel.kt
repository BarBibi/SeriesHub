package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.ShowUiModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Resource
import com.example.serieshub.utils.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    private val _searchResults = MutableLiveData<Resource<List<ShowUiModel>>>()
    val searchResults: LiveData<Resource<List<ShowUiModel>>> = _searchResults

    fun searchShows(query: String) {
        if (query.isBlank()) return

        // Notify UI that loading has started
        _searchResults.value = Resource.loading()

        viewModelScope.launch {
            val result = repository.searchShows(query)

            when (result.status) {
                is Success -> {
                    val uiModels = result.status.data?.map { item ->
                        ShowUiModel(
                            id = item.show.id,
                            name = item.show.name,
                            summary = item.show.summary,
                            imageUrl = item.show.image?.medium,
                            isFavorite = false // Simplified logic for search
                        )
                    } ?: emptyList()
                    _searchResults.value = Resource.success(uiModels)
                }
                is Error -> {
                    _searchResults.value = Resource.error(
                        result.status.message ?: "Failed to fetch search results"
                    )
                }
                is Loading -> { /* Ignored here as we handle it before the coroutine */ }
            }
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
        }
    }
}