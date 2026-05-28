package com.example.movieexplorer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
// conecteaza entitatea de DAO
@Database(
    entities = [FavoriteMovieEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteMovieDao(): FavoriteMovieDao // oferă acces la operațiile definite în DAO
}