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

@HiltViewModel
class ScheduleViewModel @Inject constructor(
    private val repository: SeriesRepository
) : ViewModel() {

    private val _schedule = MutableLiveData<Resource<List<ScheduleResponse>>>()
    val schedule: LiveData<Resource<List<ScheduleResponse>>> = _schedule

    init {
        fetchSchedule()
    }

    private fun fetchSchedule() {
        _schedule.value = Resource.loading()
        viewModelScope.launch {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = sdf.format(Date())
            _schedule.value = repository.getSchedule("US", currentDate)
        }
    }
}
