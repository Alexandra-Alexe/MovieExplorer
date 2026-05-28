package com.example.movieexplorer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
// tabela din baza de date
@Entity(tableName = "favorite_movies")
data class FavoriteMovieEntity(
    @PrimaryKey val imdbID: String,
    val title: String,
    val year: String,
    val poster: String
)