package com.example.serieshub.data.repository

import androidx.lifecycle.LiveData
import com.example.serieshub.data.local.dao.ShowDao
import com.example.serieshub.data.local.entity.ShowEntity
import com.example.serieshub.data.remote.SeriesRemoteDataSource
import com.example.serieshub.utils.Resource
import com.example.serieshub.utils.performFetchingAndSaving
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [SeriesRepository].
 *
 * This class coordinates data flow between the [SeriesRemoteDataSource] (API) and
 * the [ShowDao] (Local DB). It is the single source of truth for the rest of the application.
 *
 * @property remoteDataSource Provider for data from the TVMaze API.
 * @property localDataSource Provider for data from the local Room database.
 */
@Singleton
class SeriesRepositoryImpl @Inject constructor(
    private val remoteDataSource: SeriesRemoteDataSource,
    private val localDataSource: ShowDao
) : SeriesRepository {
    // Note: To fully utilize performFetchingAndSaving, network responses must be mapped
    // to Room Entities. The implementation below requires adapting TVMaze API data
    // to your Local DB structures or modifying the UI to observe this specific LiveData pattern.

    override fun getFavoriteShows(): LiveData<List<ShowEntity>> = localDataSource.getFavoriteShows()

    override fun isFavorite(showId: Int): LiveData<Boolean> = localDataSource.isFavorite(showId)

    override suspend fun addShowToFavorites(show: ShowEntity) {
        localDataSource.insertShow(show)
    }

    override suspend fun removeShowFromFavorites(show: ShowEntity) {
        localDataSource.deleteShow(show)
    }

    // Abstracted direct network calls using the updated RemoteDataSource
    override suspend fun getShows() = remoteDataSource.getShows()
    override suspend fun searchShows(query: String) = remoteDataSource.searchShows(query)
    override suspend fun getShowDetails(id: Int) = remoteDataSource.getShowDetails(id)
    override suspend fun getShowEpisodes(id: Int) = remoteDataSource.getShowEpisodes(id)

    override suspend fun getSchedule(country: String, date: String) =
        remoteDataSource.getSchedule(country, date)
    suspend fun getEpisodeDetails(id: Int) = remoteDataSource.getEpisodeDetails(id)
}
