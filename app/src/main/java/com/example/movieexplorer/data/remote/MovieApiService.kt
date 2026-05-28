package com.example.movieexplorer.data.remote

import com.example.movieexplorer.data.model.MovieDetailsDto
import com.example.movieexplorer.data.model.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    // definire request uri catre API -- ENDPOINT URILE
    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") query: String // parametrul S - search dupa titlu
    ): SearchResponseDto


    @GET("/")
    suspend fun getMovieDetails(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String, // parametrul I - search dupa Imdb id
        @Query("plot") plot: String = "full"
    ): MovieDetailsDto
}