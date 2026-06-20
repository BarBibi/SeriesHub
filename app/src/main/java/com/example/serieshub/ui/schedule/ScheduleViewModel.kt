package com.example.serieshub.ui.schedule

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
 * ViewModel for the Schedule screen.
 *
 * It provides the daily TV broadcast schedule for the current date.
 */
@HiltViewModel
class ScheduleViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    /** Observable [Resource] containing the daily schedule list. */
    private val _schedule = MutableLiveData<Resource<List<ScheduleResponse>>>()
    val schedule: LiveData<Resource<List<ScheduleResponse>>> = _schedule

    init {
        fetchSchedule()
    }

    /**
     * Fetches the broadcast schedule for the current device date (formatted as YYYY-MM-DD).
     * Defaults to the "US" country code.
     */
    private fun fetchSchedule() {
        _schedule.value = Resource.loading()
        viewModelScope.launch {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = sdf.format(Date())
            _schedule.value = repository.getSchedule("US", currentDate)
        }
    }
}
