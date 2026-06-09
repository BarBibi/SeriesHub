package com.example.serieshub.data.repository

import com.example.serieshub.data.local.dao.ShowDao
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.remote.TvMazeApi
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.data.remote.model.SearchResponseItem
import com.example.serieshub.data.remote.model.Show
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SeriesRepositoryImpl @Inject constructor(
    private val api: TvMazeApi,
    private val dao: ShowDao
) : SeriesRepository {

    override suspend fun searchShows(query: String): Result<List<SearchResponseItem>> {
        return try {
            val response = api.searchShows(query)
            Result.success(response)
        } catch (e: Exception) {
            // Catches network errors (e.g., No Internet connection)
            Result.failure(e)
        }
    }

    override suspend fun getShowDetails(id: Int): Result<Show> {
        return try {
            val response = api.getShowDetails(id)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getShowEpisodes(id: Int): Result<List<Episode>> {
        return try {
            val response = api.getShowEpisodes(id)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteShows(): Flow<List<ShowEntity>> {
        return dao.getFavoriteShows()
    }

    override fun isFavorite(showId: Int): Flow<Boolean> {
        return dao.isFavorite(showId)
    }

    override suspend fun addShowToFavorites(show: ShowEntity) {
        dao.insertShow(show)
    }

    override suspend fun removeShowFromFavorites(show: ShowEntity) {
        dao.deleteShow(show)
    }
}