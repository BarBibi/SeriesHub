package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.repository.SeriesRepositoryImpl
import com.example.serieshub.ui.model.MoodCategory
import com.example.serieshub.ui.model.ShowUiModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Resource
import com.example.serieshub.utils.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoodViewModel @Inject constructor(
    private val repository: SeriesRepositoryImpl
) : ViewModel() {

    private val _moodCategories = MutableLiveData<Resource<List<MoodCategory>>>()
    val moodCategories: LiveData<Resource<List<MoodCategory>>> = _moodCategories

    init {
        fetchAndGroupShows()
    }

    private fun fetchAndGroupShows() {
        _moodCategories.value = Resource.loading()

        viewModelScope.launch {
            val result = repository.getShows()

            when (result.status) {
                is Success -> {
                    // Note: In TVMaze API, genres are returned inside the Show object.
                    // We map the raw Show models to ShowUiModels first.
                    val rawShows = result.status.data ?: emptyList()

                    val uiModels = rawShows.map { show ->
                        ShowUiModel(
                            id = show.id,
                            name = show.name,
                            summary = show.summary,
                            imageUrl = show.image?.medium
                        )
                    }

                    // Define categories with humorous titles
                    val categories = listOf(
                        MoodCategory("Need a Laugh? 😂", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Comedy") == true }),
                        MoodCategory("Adrenaline Rush 💥", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Action") == true }),
                        MoodCategory("Bring the Tissues 😭", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Drama") == true }),
                        MoodCategory("Sleep is for the Weak 👻", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Horror") == true }),
                        MoodCategory("Beam Me Up 🛸", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Science-Fiction") == true }),
                        MoodCategory("Whodunnit? 🕵️", uiModels.filter { rawShowById(rawShows, it.id).genres?.contains("Mystery") == true })
                    ).filter { it.shows.isNotEmpty() } // Remove empty categories

                    _moodCategories.value = Resource.success(categories)
                }
                is Error -> {
                    _moodCategories.value = Resource.error(result.status.message ?: "Failed to load moods")
                }
                is Loading -> { }
            }
        }
    }

    private fun rawShowById(shows: List<com.example.serieshub.data.remote.model.Show>, id: Int) =
        shows.first { it.id == id }
}