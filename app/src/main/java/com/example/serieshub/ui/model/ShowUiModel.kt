package com.example.serieshub.ui.model

/**
 * A unified model representing a TV show in the UI layer.
 * This abstracts away the difference between API models and Room entities.
 */
data class ShowUiModel(
    val id: Int,
    val name: String,
    val summary: String?,
    val imageUrl: String?,
    val isFavorite: Boolean = false
)