package com.example.serieshub.data.remote

import com.example.serieshub.data.remote.model.Episode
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
}