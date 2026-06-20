package com.example.serieshub.di

import android.content.Context
import androidx.room.Room
import com.example.serieshub.data.local.SeriesHubDatabase
import com.example.serieshub.data.local.dao.ShowDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that provides database-related dependencies.
 *
 * This object is responsible for creating the singleton [SeriesHubDatabase] instance
 * and providing the [ShowDao] for injection into repositories.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Creates and provides the singleton instance of [SeriesHubDatabase].
     */
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SeriesHubDatabase {
        return Room.databaseBuilder(
            context,
            SeriesHubDatabase::class.java,
            "series_hub_db"
        ).build()
    }

    /**
     * Provides the [ShowDao] from the database instance.
     */
    @Provides
    fun provideShowDao(database: SeriesHubDatabase): ShowDao {
        return database.showDao()
    }
}