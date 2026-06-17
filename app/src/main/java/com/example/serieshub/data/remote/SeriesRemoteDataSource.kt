package com.example.serieshub.data.remote

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SeriesRemoteDataSource @Inject constructor(
    private val api: TvMazeApi
) : BaseDataSource() {
    suspend fun getShows() = getResult { api.getShows() }
    suspend fun searchShows(query: String) = getResult { api.searchShows(query) }
    suspend fun getShowDetails(id: Int) = getResult { api.getShowDetails(id) }
    suspend fun getShowEpisodes(id: Int) = getResult { api.getShowEpisodes(id) }
    suspend fun getSchedule(country: String, date: String) = getResult {
        api.getSchedule(country, date)
    }
    suspend fun getEpisodeDetails(id: Int) = getResult { api.getEpisodeDetails(id) }
}