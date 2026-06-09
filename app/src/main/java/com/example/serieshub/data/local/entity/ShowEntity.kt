package com.example.serieshub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a TV show saved in the local Room database.
 */
@Entity(tableName = "favorite_shows")
data class ShowEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val summary: String?,
    val imageUrl: String?
)