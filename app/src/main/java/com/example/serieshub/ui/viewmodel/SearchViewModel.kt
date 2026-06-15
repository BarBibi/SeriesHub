package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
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

    private val _searchResource = MutableLiveData<Resource<List<ShowUiModel>>>()
    private val favoriteShows = repository.getFavoriteShows()

    val searchResults = MediatorLiveData<Resource<List<ShowUiModel>>>().apply {
        addSource(_searchResource) { resource ->
            value = combineSearchAndFavorites(resource, favoriteShows.value)
        }
        addSource(favoriteShows) { favorites ->
            value = combineSearchAndFavorites(_searchResource.value, favorites)
        }
    }

    private fun combineSearchAndFavorites(
        searchResource: Resource<List<ShowUiModel>>?,
        favorites: List<ShowEntity>?
    ): Resource<List<ShowUiModel>> {
        if (searchResource == null) return Resource.loading()
        if (searchResource.status !is Success) return searchResource

        val favoriteIds = favorites?.map { it.id }?.toSet() ?: emptySet()
        val updatedShows = searchResource.status.data?.map { show ->
            show.copy(isFavorite = favoriteIds.contains(show.id))
        } ?: emptyList()

        return Resource.success(updatedShows)
    }

    init {
        fetchDefaultShows()
    }

    private fun fetchDefaultShows() {
        _searchResource.value = Resource.loading()

        viewModelScope.launch {
            val result = repository.getShows()

            when (result.status) {
                is Success -> {
                    val uiModels = result.status.data?.map { show ->
                        ShowUiModel(
                            id = show.id,
                            name = show.name,
                            summary = show.summary,
                            imageUrl = show.image?.medium,
                            isFavorite = false
                        )
                    } ?: emptyList()
                    _searchResource.value = Resource.success(uiModels)
                }
                is Error -> {
                    _searchResource.value = Resource.error(
                        result.status.message ?: "Failed to fetch shows"
                    )
                }
                is Loading -> { }
            }
        }
    }

    fun searchShows(query: String) {
        if (query.isBlank()) {
            fetchDefaultShows()
            return
        }

        _searchResource.value = Resource.loading()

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
                            isFavorite = false
                        )
                    } ?: emptyList()
                    _searchResource.value = Resource.success(uiModels)
                }
                is Error -> {
                    _searchResource.value = Resource.error(
                        result.status.message ?: "Failed to fetch search results"
                    )
                }
                is Loading -> { }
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
