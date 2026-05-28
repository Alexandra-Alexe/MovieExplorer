package com.example.movieexplorer.data.remote

import com.example.movieexplorer.data.model.MovieDetailsDto
import com.example.movieexplorer.data.model.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") query: String
    ): SearchResponseDto


    @GET("/")
    suspend fun getMovieDetails(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full"
    ): MovieDetailsDto
}