package com.example.serieshub.ui.model

/**
 * A unified model representing a TV show in the UI layer.
 *
 * This abstracts away the difference between API models and Room entities, providing
 * only the necessary fields for display and interaction.
 *
 * @property id Unique identifier for the show.
 * @property name Title of the TV show.
 * @property summary A brief summary of the show's plot.
 * @property imageUrl URL for the show's poster image.
 * @property isFavorite Indicates whether the show is currently in the user's favorites list.
 */
data class ShowUiModel(
    val id: Int,
    val name: String,
    val summary: String?,
    val imageUrl: String?,
    val isFavorite: Boolean = false
)