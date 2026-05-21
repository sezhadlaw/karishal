package com.example.myfirstapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.myfirstapp.presentation.detail.DetailScreen
import com.example.myfirstapp.presentation.favorites.FavoriteScreen
import com.example.myfirstapp.presentation.home.HomeScreen
import com.example.myfirstapp.presentation.login.LoginScreen
import com.example.myfirstapp.presentation.map.MapScreen
import com.example.myfirstapp.presentation.movie.MovieScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("favorites") {
            FavoriteScreen(navController)
        }

        composable("map") {
            MapScreen()
        }
        composable("movies") {
            MovieScreen(navController)
        }
        composable(
            route = "detail/{movieName}"
        ) { backStackEntry ->

            val movieName =
                backStackEntry.arguments?.getString("movieName") ?: ""

            DetailScreen(
                navController = navController,
                movieName = movieName
            )
        }
    }
}