package com.example.movieexplorer.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieexplorer.data.local.FavoriteMovieEntity
import com.example.movieexplorer.data.model.Movie
import com.example.movieexplorer.data.model.MovieDetails
import com.example.movieexplorer.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val apiKey = "1d2793d8"

    var movies by mutableStateOf<List<Movie>>(emptyList())
        private set

    var selectedMovie by mutableStateOf<MovieDetails?>(null)
        private set

    var favorites by mutableStateOf<List<FavoriteMovieEntity>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun searchMovies(query: String) {
        val sanitizedQuery = query
            .trim()
            .replace(Regex("\\s+"), " ")

        if (sanitizedQuery.isBlank()) {
            errorMessage = "Please enter a movie title"
            movies = emptyList()
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            val result = repository.searchMovies(sanitizedQuery, apiKey)

            result
                .onSuccess { movies = it }
                .onFailure {
                    movies = emptyList()
                    errorMessage = it.message
                }

            isLoading = false
        }
    }

    fun loadMovieDetails(imdbId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            val result = repository.getMovieDetails(imdbId, apiKey)

            result
                .onSuccess { selectedMovie = it }
                .onFailure {
                    selectedMovie = null
                    errorMessage = it.message
                }

            isLoading = false
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            favorites = repository.getFavorites()
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            val isFavorite = repository.isFavorite(movie.imdbID)

            if (isFavorite) {
                repository.removeFromFavorites(movie.imdbID)
            } else {
                repository.addToFavorites(movie)
            }

            loadFavorites()
        }
    }

    fun toggleFavoriteFromDetails(movieDetails: MovieDetails) {
        viewModelScope.launch { // LAUNCH PT A NU BLOCA APP
            val isFavorite = repository.isFavorite(movieDetails.imdbID)

            val movie = Movie(
                imdbID = movieDetails.imdbID,
                title = movieDetails.title,
                year = movieDetails.year,
                poster = movieDetails.poster
            )

            if (isFavorite) {
                repository.removeFromFavorites(movieDetails.imdbID)
            } else {
                repository.addToFavorites(movie)
            }

            loadFavorites()
        }
    }
}