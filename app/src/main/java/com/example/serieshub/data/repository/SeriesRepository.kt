package com.example.serieshub.data.repository

import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import kotlinx.coroutines.flow.Flow

interface SeriesRepository {
    // Remote API calls
    suspend fun searchShows(query: String): Result<List<SearchResponseItem>>
    suspend fun getShowDetails(id: Int): Result<Show>
    suspend fun getShowEpisodes(id: Int): Result<List<Episode>>

    // Local Database operations
    fun getFavoriteShows(): Flow<List<ShowEntity>>
    fun isFavorite(showId: Int): Flow<Boolean>
    suspend fun addShowToFavorites(show: ShowEntity)
    suspend fun removeShowFromFavorites(show: ShowEntity)
}