package com.example.serieshub.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.serieshub.data.local.entity.ShowEntity

@Dao
interface ShowDao {
    @Query("SELECT * FROM favorite_shows")
    fun getFavoriteShows(): LiveData<List<ShowEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShow(show: ShowEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShows(shows: List<ShowEntity>)

    @Delete
    suspend fun deleteShow(show: ShowEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_shows WHERE id = :showId)")
    fun isFavorite(showId: Int): LiveData<Boolean>
}