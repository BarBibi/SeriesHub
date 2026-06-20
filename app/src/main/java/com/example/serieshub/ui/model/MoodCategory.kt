package com.example.serieshub.ui.model

import androidx.annotation.StringRes

/**
 * Data class representing a category of shows grouped by "mood" or genre.
 *
 * @property titleResId String resource ID for the category title (e.g., R.string.mood_comedy).
 * @property shows List of [ShowUiModel] belonging to this category.
 */
data class MoodCategory(
    @StringRes val titleResId: Int,
    val shows: List<ShowUiModel>
)