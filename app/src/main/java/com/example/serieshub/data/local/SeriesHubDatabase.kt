package com.example.serieshub.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.serieshub.data.local.dao.ShowDao
import com.example.serieshub.data.local.entity.ShowEntity

/**
 * Main database class for the application, built using the Room persistence library.
 *
 * This database stores information about the user's favorite shows.
 * It follows the singleton pattern via Hilt dependency injection.
 *
 * @see ShowDao
 * @see ShowEntity
 */
@Database(entities = [ShowEntity::class], version = 1, exportSchema = false)
abstract class SeriesHubDatabase : RoomDatabase() {

    /**
     * Provides access to the Data Access Object (DAO) for shows.
     */
    abstract fun showDao(): ShowDao
}