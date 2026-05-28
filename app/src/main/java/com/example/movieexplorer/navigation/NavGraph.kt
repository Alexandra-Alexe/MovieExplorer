package com.example.movieexplorer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieexplorer.ui.screens.DetailsScreen
import com.example.movieexplorer.ui.screens.SearchScreen
import com.example.movieexplorer.viewmodel.MovieViewModel
import com.example.movieexplorer.viewmodel.MovieViewModelFactory
import com.example.movieexplorer.ui.screens.FavoritesScreen

@Composable
fun AppNavGraph(
    movieViewModelFactory: MovieViewModelFactory,
    modifier: Modifier = Modifier
) {
    val movieViewModel: MovieViewModel = viewModel(factory = movieViewModelFactory)
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Search.route,
        modifier = modifier
    ) {
        composable(Routes.Search.route) {
            SearchScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(Routes.Details.createRoute(imdbId))
                },
                onFavoritesClick = {
                    navController.navigate(Routes.Favorites.route)
                },
                movieViewModel = movieViewModel
            )
        }

        composable(
            route = Routes.Details.route,
            arguments = listOf(
                navArgument("imdbId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val imdbId = backStackEntry.arguments?.getString("imdbId").orEmpty()

            DetailsScreen(
                imdbId = imdbId,
                onBackClick = { navController.popBackStack() },
                movieViewModel = movieViewModel
            )
        }

        composable(Routes.Favorites.route) {
            FavoritesScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(Routes.Details.createRoute(imdbId))
                },
                onBackClick = {
                    navController.popBackStack()
                },
                movieViewModel = movieViewModel
            )
        }
    }
}