package com.example.serieshub.data.remote.model

data class ScheduleResponse(
    val id: Int,
    val name: String,
    val season: Int,
    val number: Int,
    val airtime: String,
    val show: Show?
)