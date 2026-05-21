package com.example.myfirstapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myfirstapp.ui.theme.PurpleDark
import com.example.myfirstapp.ui.theme.PurpleMain

@Composable
fun HomeScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF8F6FC),
                        Color(0xFFEDE7F6)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Movie App",
                style = MaterialTheme.typography.headlineMedium,
                color = PurpleDark
            )

            Spacer(modifier = Modifier.height(40.dp))

            MainButton(
                text = "Open Movies"
            ) {
                navController.navigate("movies")
            }

            Spacer(modifier = Modifier.height(16.dp))

            MainButton(
                text = "Open Map"
            ) {
                navController.navigate("map")
            }

            Spacer(modifier = Modifier.height(16.dp))

            MainButton(
                text = "Favorites"
            ) {
                navController.navigate("favorites")
            }
        }
    }
}

@Composable
fun MainButton(
    text: String,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,

        colors = ButtonDefaults.buttonColors(
            containerColor = PurpleMain
        ),

        shape = RoundedCornerShape(18.dp),

        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
    ) {

        Text(text)
    }
}