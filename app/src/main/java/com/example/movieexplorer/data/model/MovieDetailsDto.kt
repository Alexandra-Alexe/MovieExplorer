package com.example.movieexplorer.data.model

import com.google.gson.annotations.SerializedName
// data transfer obj cu date brute de la API
data class MovieDetailsDto(
    @SerializedName("imdbID")
    val imdbID: String,

    @SerializedName("Title")
    val title: String,

    @SerializedName("Year")
    val year: String,

    @SerializedName("Poster")
    val poster: String,

    @SerializedName("Plot")
    val plot: String,

    @SerializedName("imdbRating")
    val imdbRating: String,

    @SerializedName("Response")
    val response: String,

    @SerializedName("Error")
    val error: String?
)