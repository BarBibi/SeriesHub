package com.example.serieshub.data.repository

import androidx.lifecycle.LiveData
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import com.example.serieshub.utils.Resource

interface SeriesRepository {
    // Remote API calls
    suspend fun getShows(): Resource<List<Show>>
    suspend fun searchShows(query: String): Resource<List<SearchResponseItem>>
    suspend fun getShowDetails(id: Int): Resource<Show>
    suspend fun getShowEpisodes(id: Int): Resource<List<Episode>>
    suspend fun getSchedule(country: String, date: String): Resource<List<ScheduleResponse>>

    // Local Database operations
    fun getFavoriteShows(): LiveData<List<ShowEntity>>
    fun isFavorite(showId: Int): LiveData<Boolean>
    suspend fun addShowToFavorites(show: ShowEntity)
    suspend fun removeShowFromFavorites(show: ShowEntity)
}