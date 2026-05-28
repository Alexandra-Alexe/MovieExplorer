package com.example.movieexplorer.data.repository

import com.example.movieexplorer.data.local.FavoriteMovieDao
import com.example.movieexplorer.data.local.FavoriteMovieEntity
import com.example.movieexplorer.data.model.Movie
import com.example.movieexplorer.data.model.MovieDetails
import com.example.movieexplorer.data.model.toMovie
import com.example.movieexplorer.data.model.toMovieDetails
import com.example.movieexplorer.data.remote.RetrofitInstance

class MovieRepository(
    private val favoriteMovieDao: FavoriteMovieDao // baza de date locala
) {
    private val api = RetrofitInstance.api // API ul prin Retrofit

    suspend fun searchMovies(query: String, apiKey: String): Result<List<Movie>> {
        return try {
            val response = api.searchMovies(apiKey = apiKey, query = query)

            if (response.response == "True") {
                val movies = response.search?.map { it.toMovie() } ?: emptyList()
                Result.success(movies)
            } else {
                Result.failure(Exception(response.error ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetails(imdbId: String, apiKey: String): Result<MovieDetails> {
        return try {
            val response = api.getMovieDetails(apiKey = apiKey, imdbId = imdbId)

            if (response.response == "True") {
                Result.success(response.toMovieDetails())
            } else {
                Result.failure(Exception(response.error ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addToFavorites(movie: Movie) {
        val sanitizedMovie = FavoriteMovieEntity(
            imdbID = movie.imdbID.trim(),
            title = movie.title.trim(),
            year = movie.year.trim(),
            poster = movie.poster.trim()
        )

        favoriteMovieDao.insert(sanitizedMovie)
    }

    suspend fun getFavorites(): List<FavoriteMovieEntity> {
        return favoriteMovieDao.getAll()
    }

    suspend fun removeFromFavorites(imdbID: String) {
        favoriteMovieDao.deleteById(imdbID.trim())
    }

    // operații care pot dura- deci nu vreau ca app sa blocheze interfata
    suspend fun isFavorite(imdbID: String): Boolean {
        return favoriteMovieDao.isFavorite(imdbID.trim())
    }

}