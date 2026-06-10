package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.Show
import com.example.serieshub.data.repository.SeriesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: SeriesRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val showId: Int = savedStateHandle.get<Int>("showId") ?: 0

    private val _showDetails = MutableStateFlow<Show?>(null)
    val showDetails: StateFlow<Show?> = _showDetails

    private val _episodes = MutableStateFlow<List<Episode>>(emptyList())
    val episodes: StateFlow<List<Episode>> = _episodes

    init {
        fetchShowData()
    }

    private fun fetchShowData() {
        if (showId == 0) return

        viewModelScope.launch {
            repository.getShowDetails(showId).onSuccess { show ->
                _showDetails.value = show
            }
        }

        viewModelScope.launch {
            repository.getShowEpisodes(showId).onSuccess { epList ->
                _episodes.value = epList
            }
        }
    }
}