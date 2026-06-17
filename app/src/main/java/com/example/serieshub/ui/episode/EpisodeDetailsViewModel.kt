package com.example.serieshub.ui.episode

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.repository.SeriesRepositoryImpl
import com.example.serieshub.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EpisodeDetailsViewModel @Inject constructor(
    private val repository: SeriesRepositoryImpl,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val episodeId: Int = savedStateHandle.get<Int>("episodeId") ?: 0

    private val _episodeDetails = MutableLiveData<Resource<Episode>>()
    val episodeDetails: LiveData<Resource<Episode>> = _episodeDetails

    init {
        fetchEpisodeDetails()
    }

    private fun fetchEpisodeDetails() {
        if (episodeId == 0) return
        _episodeDetails.value = Resource.loading()
        viewModelScope.launch {
            _episodeDetails.value = repository.getEpisodeDetails(episodeId)
        }
    }
}