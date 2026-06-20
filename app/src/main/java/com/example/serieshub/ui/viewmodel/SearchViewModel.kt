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

/**
 * ViewModel responsible for managing the state and logic of the Search screen.
 *
 * Handles fetching default shows, searching for specific shows, and toggling favorite status.
 * It uses a [MediatorLiveData] to combine search results from the network with local favorite
 * status to provide a unified [ShowUiModel] list to the UI.
 *
 * @property repository The [SeriesRepository] used for data operations.
 */
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    private val _searchResource = MutableLiveData<Resource<List<ShowUiModel>>>()
    private val favoriteShows = repository.getFavoriteShows()

    /**
     * Unified stream of search results that automatically updates when either
     * the search results change or the local favorites list is modified.
     */
    val searchResults = MediatorLiveData<Resource<List<ShowUiModel>>>().apply {
        addSource(_searchResource) { resource ->
            value = combineSearchAndFavorites(resource, favoriteShows.value)
        }
        addSource(favoriteShows) { favorites ->
            value = combineSearchAndFavorites(_searchResource.value, favorites)
        }
    }

    /**
     * Combines search results with the current favorites to set the [ShowUiModel.isFavorite] flag correctly.
     */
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

    /**
     * Fetches a default list of shows to display when the search query is empty.
     */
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

    /**
     * Initiates a search for shows based on the provided [query].
     * If the query is blank, it falls back to fetching default shows.
     */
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

    /**
     * Toggles the favorite status of a show.
     * Adds the show to the local database if it's not a favorite, otherwise removes it.
     */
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
