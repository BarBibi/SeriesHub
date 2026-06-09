package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.ShowUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    val favoriteShows: StateFlow<List<ShowUiModel>> = repository.getFavoriteShows()
        .map { entities ->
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
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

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