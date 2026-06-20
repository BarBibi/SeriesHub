package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.ShowUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Favorites screen.
 *
 * It observes the local database for favorite shows and maps the [ShowEntity]
 * objects to [ShowUiModel] for the UI layer.
 */
@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    /**
     * Observable list of favorite shows.
     * Automatically updates when the underlying database changes.
     */
    val favoriteShows: LiveData<List<ShowUiModel>> = repository.getFavoriteShows().map { entities ->
        entities.map { entity ->
            ShowUiModel(
                id = entity.id,
                name = entity.name,
                summary = entity.summary,
                imageUrl = entity.imageUrl,
                isFavorite = true
            )
        }
    }

    /**
     * Removes a show from the favorites database.
     */
    fun removeFromFavorites(show: ShowUiModel) {
        viewModelScope.launch {
            val entity = ShowEntity(
                id = show.id,
                name = show.name,
                summary = show.summary,
                imageUrl = show.imageUrl
            )
            repository.removeShowFromFavorites(entity)
        }
    }
}