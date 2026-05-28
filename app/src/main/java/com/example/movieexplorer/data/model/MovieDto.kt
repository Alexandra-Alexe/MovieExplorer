package com.example.movieexplorer.data.model

import com.google.gson.annotations.SerializedName

data class MovieDto(
    @SerializedName("imdbID")
    val imdbID: String,

    @SerializedName("Title")
    val title: String,

    @SerializedName("Year")
    val year: String,

    @SerializedName("Poster")
    val poster: String
)
