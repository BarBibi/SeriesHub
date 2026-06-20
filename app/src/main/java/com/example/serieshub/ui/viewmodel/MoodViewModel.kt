package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.R
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.MoodCategory
import com.example.serieshub.ui.model.ShowUiModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Resource
import com.example.serieshub.utils.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Mood discovery screen.
 *
 * It fetches a large list of shows and categorizes them into mood-based categories
 * (e.g., Comedy, Action, Drama) based on their genre tags.
 */
@HiltViewModel
class MoodViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    /** Observable [Resource] containing categorized mood lists. */
    private val _moodCategories = MutableLiveData<Resource<List<MoodCategory>>>()
    val moodCategories: LiveData<Resource<List<MoodCategory>>> = _moodCategories

    init {
        fetchAndGroupShows()
    }

    /**
     * Fetches a batch of shows and filters them into predefined mood categories.
     */
    private fun fetchAndGroupShows() {
        _moodCategories.value = Resource.loading()

        viewModelScope.launch {
            val result = repository.getShows()

            when (result.status) {
                is Success -> {
                    val rawShows = result.status.data ?: emptyList()

                    val uiModels = rawShows.map { show ->
                        ShowUiModel(
                            id = show.id,
                            name = show.name,
                            summary = show.summary,
                            imageUrl = show.image?.medium
                        )
                    }

                    // Categorization logic based on show genres
                    val categories = listOf(
                        MoodCategory(R.string.mood_comedy, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Comedy") == true }),
                        MoodCategory(R.string.mood_action, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Action") == true }),
                        MoodCategory(R.string.mood_drama, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Drama") == true }),
                        MoodCategory(R.string.mood_horror, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Horror") == true }),
                        MoodCategory(R.string.mood_scifi, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Science-Fiction") == true }),
                        MoodCategory(R.string.mood_mystery, uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Mystery") == true })
                    ).filter { it.shows.isNotEmpty() }

                    _moodCategories.value = Resource.success(categories)
                }
                is Error -> {
                    _moodCategories.value = Resource.error(result.status.message ?: "Failed to load moods")
                }
                is Loading -> { }
            }
        }
    }

    /** Helper to find the original remote model by ID to access genre data. */
    private fun rawShowById(shows: List<com.example.serieshub.data.remote.model.Show>, id: Int) =
        shows.first { it.id == id }
}
