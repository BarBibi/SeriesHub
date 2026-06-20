package com.example.serieshub.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.serieshub.data.local.entity.ShowEntity

/**
 * Data Access Object (DAO) for the favorite_shows table.
 * Provides methods for standard CRUD operations and custom queries related to favorite TV shows.
 */
@Dao
interface ShowDao {
    /**
     * Observes all favorite shows stored in the local database.
     * @return [LiveData] list of [ShowEntity].
     */
    @Query("SELECT * FROM favorite_shows")
    fun getFavoriteShows(): LiveData<List<ShowEntity>>

    /**
     * Inserts a show into the database. If the show already exists, it will be replaced.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShow(show: ShowEntity)

    /**
     * Inserts a list of shows into the database.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShows(shows: List<ShowEntity>)

    /**
     * Deletes a specific show from the database.
     */
    @Delete
    suspend fun deleteShow(show: ShowEntity)

    /**
     * Checks if a show exists in the favorites list.
     * @param showId The ID of the show to check.
     * @return [LiveData] emitting true if the show exists in the database.
     */
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_shows WHERE id = :showId)")
    fun isFavorite(showId: Int): LiveData<Boolean>
}