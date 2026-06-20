package com.example.serieshub.data.repository

import androidx.lifecycle.LiveData
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import com.example.serieshub.utils.Resource

/**
 * Repository interface defining the data access operations for TV shows and related metadata.
 * Acts as an abstraction layer between the UI/ViewModel and the data sources (Network and Local DB).
 */
interface SeriesRepository {
    
    /**
     * Fetches a list of shows from the remote server.
     * @return [Resource] containing a list of [Show] or error message.
     */
    suspend fun getShows(): Resource<List<Show>>

    /**
     * Searches for shows matching the given [query].
     * @param query The search term.
     * @return [Resource] containing search results.
     */
    suspend fun searchShows(query: String): Resource<List<SearchResponseItem>>

    /**
     * Fetches detailed information for a specific show by its [id].
     */
    suspend fun getShowDetails(id: Int): Resource<Show>

    /**
     * Fetches the list of episodes for a specific show.
     */
    suspend fun getShowEpisodes(id: Int): Resource<List<Episode>>

    /**
     * Fetches the broadcast schedule for a specific [country] and [date].
     * @param country ISO 3166-1 country code (e.g., "US").
     * @param date Date in YYYY-MM-DD format.
     */
    suspend fun getSchedule(country: String, date: String): Resource<List<ScheduleResponse>>

    /**
     * Observes the list of shows marked as favorites in the local database.
     */
    fun getFavoriteShows(): LiveData<List<ShowEntity>>

    /**
     * Checks if a specific show is currently in the favorites list.
     * @return [LiveData] emitting true if it's a favorite.
     */
    fun isFavorite(showId: Int): LiveData<Boolean>

    /**
     * Saves a show to the local favorites database.
     */
    suspend fun addShowToFavorites(show: ShowEntity)

    /**
     * Removes a show from the local favorites database.
     */
    suspend fun removeShowFromFavorites(show: ShowEntity)
}