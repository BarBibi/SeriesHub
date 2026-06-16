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

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: SeriesRepository,
    private val contactProvider: ContactProvider,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val showId: Int = savedStateHandle.get<Int>("showId") ?: 0

    private val _showDetails = MutableLiveData<Resource<Show>>()
    val showDetails: LiveData<Resource<Show>> = _showDetails

    private val _episodes = MutableLiveData<Resource<List<Episode>>>()
    val episodes: LiveData<Resource<List<Episode>>> = _episodes

    // State for Contacts
    private val _contacts = MutableLiveData<Resource<List<Contact>>>()
    val contacts: LiveData<Resource<List<Contact>>> = _contacts

    init {
        fetchShowData()
    }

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
     * Call this explicitly from the Fragment only after READ_CONTACTS permission is granted.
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