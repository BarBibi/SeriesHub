package com.example.serieshub.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.serieshub.data.local.dao.ShowDao
import com.example.serieshub.data.local.entity.ShowEntity

@Database(entities = [ShowEntity::class], version = 1, exportSchema = false)
abstract class SeriesHubDatabase : RoomDatabase() {

    abstract fun showDao(): ShowDao
}