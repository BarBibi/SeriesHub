package com.example.serieshub.data.remote

import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TvMazeApi {
    @GET("shows")
    suspend fun getShows(@Query("page") page: Int = 0): Response<List<Show>>

    @GET("search/shows")
    suspend fun searchShows(@Query("q") query: String): Response<List<SearchResponseItem>>

    @GET("shows/{id}")
    suspend fun getShowDetails(@Path("id") showId: Int): Response<Show>

    @GET("shows/{id}/episodes")
    suspend fun getShowEpisodes(@Path("id") showId: Int): Response<List<Episode>>

    @GET("schedule")
    suspend fun getSchedule(
        @Query("country") country: String = "US",
        @Query("date") date: String
    ): Response<List<ScheduleResponse>>

    @GET("episodes/{id}")
    suspend fun getEpisodeDetails(@Path("id") episodeId: Int): Response<Episode>
}