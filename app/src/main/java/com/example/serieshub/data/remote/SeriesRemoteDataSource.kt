package com.example.serieshub.data.remote

import javax.inject.Inject
import javax.inject.Singleton

/**
 * Remote data source implementation that interacts with the [TvMazeApi].
 *
 * This class inherits from [BaseDataSource] to utilize its error handling logic.
 * It is responsible for making the actual network requests and is injected into the repository.
 *
 * @property api The Retrofit-generated interface for TVMaze API endpoints.
 */
@Singleton
class SeriesRemoteDataSource @Inject constructor(
    private val api: TvMazeApi
) : BaseDataSource() {
    /** Fetches the first page of shows. */
    suspend fun getShows() = getResult { api.getShows() }
    
    /** Searches for shows based on a query string. */
    suspend fun searchShows(query: String) = getResult { api.searchShows(query) }
    
    /** Fetches full details for a specific show. */
    suspend fun getShowDetails(id: Int) = getResult { api.getShowDetails(id) }
    
    /** Fetches all episodes associated with a show. */
    suspend fun getShowEpisodes(id: Int) = getResult { api.getShowEpisodes(id) }
    
    /** Fetches the broadcast schedule for a given country and date. */
    suspend fun getSchedule(country: String, date: String) = getResult {
        api.getSchedule(country, date)
    }
    
    /** Fetches detailed information for a specific episode. */
    suspend fun getEpisodeDetails(id: Int) = getResult { api.getEpisodeDetails(id) }
}