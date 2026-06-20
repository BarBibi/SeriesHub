package com.example.serieshub.di

import com.example.serieshub.data.repository.SeriesRepository
import com.example.serieshub.data.repository.SeriesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that binds repository interfaces to their concrete implementations.
 *
 * Using an abstract class with [@Binds] is a more efficient way to provide
 * interface implementations than [@Provides].
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    /**
     * Binds the [SeriesRepositoryImpl] implementation to the [SeriesRepository] interface.
     */
    @Binds
    @Singleton
    abstract fun bindSeriesRepository(
        seriesRepositoryImpl: SeriesRepositoryImpl
    ): SeriesRepository
}