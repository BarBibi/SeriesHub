package com.example.serieshub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data class representing a TV show entity in the "favorite_shows" table.
 *
 * This entity stores the essential information needed to display a show in the
 * favorites list, even when the device is offline.
 *
 * @property id Unique identifier for the show (from TVMaze API).
 * @property name Title of the TV show.
 * @property summary A brief HTML summary of the show's plot.
 * @property imageUrl URL string for the show's poster image.
 */
@Entity(tableName = "favorite_shows")
data class ShowEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val summary: String?,
    val imageUrl: String?
)