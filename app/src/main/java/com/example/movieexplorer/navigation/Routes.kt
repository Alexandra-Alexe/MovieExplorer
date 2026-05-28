package com.example.movieexplorer.navigation

sealed class Routes(val route: String) {
    object Search : Routes("search")

    object Details : Routes("details/{imdbId}") {
        fun createRoute(imdbId: String): String {
            return "details/$imdbId"
        }
    }

    object Favorites : Routes("favorites")
}