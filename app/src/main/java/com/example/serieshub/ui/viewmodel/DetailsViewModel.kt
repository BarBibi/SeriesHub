package com.example.serieshub.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.local.provider.ContactProvider
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.Show
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.ui.model.Contact
import com.example.serieshub.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Details screen, managing data for a specific TV show.
 *
 * It fetches show details and episode lists from the repository and manages
 * contact loading for the recommendation feature.
 *
 * @property repository Data repository for show and episode information.
 * @property contactProvider Provider for accessing system contacts.
 * @property savedStateHandle Handle to access navigation arguments (e.g., showId).
 */
@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: SeriesRepository,
    private val contactProvider: ContactProvider,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val showId: Int = savedStateHandle.get<Int>("showId") ?: 0

    /** Observable [Resource] containing the details of the TV show. */
    private val _showDetails = MutableLiveData<Resource<Show>>()
    val showDetails: LiveData<Resource<Show>> = _showDetails

    /** Observable [Resource] containing the list of episodes for the show. */
    private val _episodes = MutableLiveData<Resource<List<Episode>>>()
    val episodes: LiveData<Resource<List<Episode>>> = _episodes

    /** Observable [Resource] containing the list of device contacts. */
    private val _contacts = MutableLiveData<Resource<List<Contact>>>()
    val contacts: LiveData<Resource<List<Contact>>> = _contacts

    init {
        fetchShowData()
    }

    /**
     * Fetches basic show info and episode list in parallel using coroutines.
     */
    private fun fetchShowData() {
        if (showId == 0) return

        viewModelScope.launch {
            _showDetails.value = Resource.loading()
            _showDetails.value = repository.getShowDetails(showId)
        }

        viewModelScope.launch {
            _episodes.value = Resource.loading()
            _episodes.value = repository.getShowEpisodes(showId)
        }
    }

    /**
     * Triggers contact loading from the [contactProvider].
     * Should only be called after [android.Manifest.permission.READ_CONTACTS] is granted.
     */
    fun loadContacts() {
        _contacts.value = Resource.loading()
        viewModelScope.launch {
            try {
                val fetchedContacts = contactProvider.getContacts()
                _contacts.value = Resource.success(fetchedContacts)
            } catch (e: Exception) {
                _contacts.value = Resource.error(e.localizedMessage ?: "Error loading contacts")
            }
        }
    }
}