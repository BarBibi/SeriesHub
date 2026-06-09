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

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SeriesHubDatabase {
        return Room.databaseBuilder(
            context,
            SeriesHubDatabase::class.java,
            "series_hub_db"
        ).build()
    }

    @Provides
    fun provideShowDao(database: SeriesHubDatabase): ShowDao {
        return database.showDao()
    }
}