package com.example.myfirstapp.presentation.movie

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myfirstapp.R
import com.example.myfirstapp.data.local.entity.MovieEntity
import com.example.myfirstapp.presentation.home.MovieViewModel
import com.example.myfirstapp.ui.theme.CardColor
import com.example.myfirstapp.ui.theme.PurpleMain
import org.koin.androidx.compose.koinViewModel

@Composable
fun MovieScreen(navController: NavController) {

    val viewModel: MovieViewModel = koinViewModel()

    val movieList = listOf(

        MovieEntity(
            title = "Interstellar",
            rating = "9.5",
            description = "Space movie"
        ),

        MovieEntity(
            title = "Batman",
            rating = "8.7",
            description = "DC movie"
        ),

        MovieEntity(
            title = "Inception",
            rating = "9.0",
            description = "Dream movie"
        )
    )

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)

    ) {

        items(movieList) { movie ->

            val imageRes = when(movie.title) {

                "Batman" -> R.drawable.batmen

                "Inception" -> R.drawable.inception

                else -> R.drawable.interstellar
            }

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

                    Image(
                        painter = painterResource(imageRes),
                        contentDescription = null,

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),

                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = movie.title,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "⭐ ${movie.rating}"
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = movie.description
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row {

                        Button(

                            onClick = {
                                viewModel.addMovie(movie)
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = PurpleMain
                            )

                        ) {

                            Text("Favorite")
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Button(

                            onClick = {
                                navController.navigate("detail/${movie.title}")
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = PurpleMain
                            )

                        ) {

                            Text("Trailer")
                        }
                    }
                }
            }
        }
    }
}