package com.example.movieexplorer.data.model

import com.google.gson.annotations.SerializedName
// raspunsul search ului ca json
data class SearchResponseDto(
    @SerializedName("Search")
    val search: List<MovieDto>?,

    @SerializedName("Response")
    val response: String,

    @SerializedName("Error")
    val error: String?
)