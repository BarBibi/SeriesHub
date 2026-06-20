package com.example.serieshub.data.remote.model

import com.google.gson.annotations.SerializedName

/**
 * Wrapper for a search result from TVMaze API.
 * Contains a relevance [score] and the [show] data.
 */
data class SearchResponseItem(
    @SerializedName("score") val score: Double,
    @SerializedName("show") val show: Show
)

/**
 * Data model for a TV show from the TVMaze API.
 */
data class Show(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image") val image: ImageDto?,
    @SerializedName("rating") val rating: RatingDto?,
    @SerializedName("genres") val genres: List<String>?
)

/**
 * Data model for an episode from the TVMaze API.
 */
data class Episode(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("season") val season: Int,
    @SerializedName("number") val number: Int,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image") val image: ImageDto?
)

/**
 * DTO for image URLs provided by TVMaze.
 */
data class ImageDto(
    @SerializedName("medium") val medium: String,
    @SerializedName("original") val original: String
)

/**
 * DTO for show ratings.
 */
data class RatingDto(
    @SerializedName("average") val average: Double?
)