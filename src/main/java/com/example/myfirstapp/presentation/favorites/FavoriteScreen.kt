package com.example.myfirstapp.presentation.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myfirstapp.presentation.home.MovieViewModel
import com.example.myfirstapp.ui.theme.CardColor
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.graphics.Color

@Composable
fun FavoriteScreen(navController: NavController) {

    val viewModel: MovieViewModel = koinViewModel()

    val movies by viewModel.movies.collectAsState()

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)

    ) {

        items(movies) { movie ->

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),

                shape = RoundedCornerShape(24.dp),

                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                ),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )

            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = movie.title,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "⭐ ${movie.rating}"
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = movie.description
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(

                        onClick = {
                            viewModel.deleteMovie(movie)
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        ),

                        shape = RoundedCornerShape(16.dp)

                    ) {

                        Text("Delete from favorites")
                    }
                }
            }
        }
    }
}