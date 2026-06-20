package com.example.serieshub.data.remote.model

/**
 * Data model for an item in the TVMaze broadcast schedule response.
 *
 * Each item represents a specific episode airing on a specific network at a specific time.
 */
data class ScheduleResponse(
    val id: Int,
    val name: String,
    val season: Int,
    val number: Int,
    val airtime: String,
    val show: Show?
)