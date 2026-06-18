package com.example.serieshub.ui.model

import androidx.annotation.StringRes

data class MoodCategory(
    @StringRes val titleResId: Int,
    val shows: List<ShowUiModel>
)