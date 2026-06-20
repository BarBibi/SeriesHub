package com.example.serieshub.data.remote

import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit interface defining the TVMaze API endpoints.
 *
 * TVMaze provides a free, open API for TV show data.
 * Documentation: https://www.tvmaze.com/api
 */
interface TvMazeApi {
    /**
     * Lists all shows in the database, with pagination.
     * @param page Each page contains 250 shows.
     */
    @GET("shows")
    suspend fun getShows(@Query("page") page: Int = 0): Response<List<Show>>

    /**
     * Performs a fuzzy search for shows by title.
     */
    @GET("search/shows")
    suspend fun searchShows(@Query("q") query: String): Response<List<SearchResponseItem>>

    /**
     * Retrieves full information for a specific show.
     */
    @GET("shows/{id}")
    suspend fun getShowDetails(@Path("id") showId: Int): Response<Show>

    /**
     * Lists all episodes for a given show, including special episodes.
     */
    @GET("shows/{id}/episodes")
    suspend fun getShowEpisodes(@Path("id") showId: Int): Response<List<Episode>>

    /**
     * Retrieves the schedule of shows airing in a specific country on a specific date.
     */
    @GET("schedule")
    suspend fun getSchedule(
        @Query("country") country: String = "US",
        @Query("date") date: String
    ): Response<List<ScheduleResponse>>

    /**
     * Retrieves details for a single specific episode.
     */
    @GET("episodes/{id}")
    suspend fun getEpisodeDetails(@Path("id") episodeId: Int): Response<Episode>
}