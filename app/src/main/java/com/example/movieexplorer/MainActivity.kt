package com.example.movieexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.movieexplorer.data.local.AppDatabase
import com.example.movieexplorer.data.repository.MovieRepository
import com.example.movieexplorer.navigation.AppNavGraph
import com.example.movieexplorer.ui.theme.MovieExplorerTheme
import com.example.movieexplorer.viewmodel.MovieViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "movie_database"
        ).build()

        val repository = MovieRepository(
            favoriteMovieDao = database.favoriteMovieDao()
        )

        val factory = MovieViewModelFactory(repository)

        setContent {
            MovieExplorerTheme {
                AppNavGraph(movieViewModelFactory = factory)
            }
        }
    }
}