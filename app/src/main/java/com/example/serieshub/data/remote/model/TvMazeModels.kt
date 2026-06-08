package com.example.serieshub.data.remote.model

import com.google.gson.annotations.SerializedName

data class SearchResponseItem(
    @SerializedName("score") val score: Double,
    @SerializedName("show") val show: Show
)

data class Show(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image") val image: ImageDto?,
    @SerializedName("rating") val rating: RatingDto?,
    @SerializedName("genres") val genres: List<String>?
)

data class Episode(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("season") val season: Int,
    @SerializedName("number") val number: Int,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image") val image: ImageDto?
)

data class ImageDto(
    @SerializedName("medium") val medium: String,
    @SerializedName("original") val original: String
)

data class RatingDto(
    @SerializedName("average") val average: Double?
)