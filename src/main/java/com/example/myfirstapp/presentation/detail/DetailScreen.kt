package com.example.myfirstapp.presentation.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.myfirstapp.R
import com.example.myfirstapp.data.local.entity.MovieEntity
import com.example.myfirstapp.presentation.home.MovieViewModel
import com.example.myfirstapp.ui.theme.CardColor
import com.example.myfirstapp.ui.theme.PurpleMain
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import org.koin.androidx.compose.koinViewModel
import android.graphics.BitmapFactory
import androidx.compose.ui.Alignment

@Composable
fun DetailScreen(
    navController: NavController,
    movieName: String
) {

    val context = LocalContext.current

    val viewModel: MovieViewModel = koinViewModel()

    var resultText by remember {
        mutableStateOf("")
    }

    val imageRes = when(movieName) {

        "Batman" -> R.drawable.batmen

        "Inception" -> R.drawable.inception

        else -> R.drawable.interstellar
    }

    val description = when(movieName) {

        "Batman" -> "Dark DC action movie"

        "Inception" -> "Dream and mind science fiction"

        else -> "Epic space exploration movie"
    }

    val rating = when(movieName) {

        "Batman" -> "8.7"

        "Inception" -> "9.0"

        else -> "9.5"
    }

    val videoUri = android.net.Uri.parse(
        "android.resource://${context.packageName}/${R.raw.trailer}"
    )

    val exoPlayer = remember {

        ExoPlayer.Builder(context).build().apply {

            setMediaItem(
                MediaItem.fromUri(videoUri)
            )

            prepare()

            playWhenReady = false
        }
    }

    DisposableEffect(Unit) {

        onDispose {
            exoPlayer.release()
        }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)

    ) {

        Card(

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardColor
            )

        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = movieName,
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "⭐ $rating"
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(description)

                Spacer(modifier = Modifier.height(20.dp))

                Image(
                    painter = painterResource(imageRes),
                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .clip(RoundedCornerShape(20.dp)),

                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Trailer",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                AndroidView(

                    factory = {

                        PlayerView(context).apply {
                            player = exoPlayer
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(20.dp))
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row {

                    Button(

                        onClick = {

                            viewModel.addMovie(

                                MovieEntity(
                                    title = movieName,
                                    rating = rating,
                                    description = description
                                )
                            )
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

                            val bitmap = BitmapFactory.decodeResource(
                                context.resources,
                                imageRes
                            )

                            val image = InputImage.fromBitmap(bitmap, 0)

                            val labeler = ImageLabeling.getClient(
                                ImageLabelerOptions.DEFAULT_OPTIONS
                            )

                            labeler.process(image)

                                .addOnSuccessListener { labels ->

                                    resultText = labels.joinToString("\n") {
                                        "${it.text} (${it.confidence})"
                                    }
                                }

                                .addOnFailureListener {

                                    resultText = "Error: ${it.message}"
                                }
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = PurpleMain
                        )

                    ) {

                        Text("Analyze")
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                if(resultText.isNotEmpty()) {

                    Card(

                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )

                    ) {

                        Text(
                            text = resultText,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(

                    onClick = {
                        navController.popBackStack()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = PurpleMain
                    ),

                    modifier = Modifier.align(Alignment.CenterHorizontally)

                ) {

                    Text("Back")
                }
            }
        }
    }
}




//package com.example.myfirstapp.presentation.detail
//
//import android.graphics.BitmapFactory
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.viewinterop.AndroidView
//import androidx.media3.common.MediaItem
//import androidx.media3.exoplayer.ExoPlayer
//import androidx.media3.ui.PlayerView
//import androidx.navigation.NavController
//import com.example.myfirstapp.R
//import com.example.myfirstapp.data.local.entity.MovieEntity
//import com.example.myfirstapp.presentation.home.MovieViewModel
//import com.google.mlkit.vision.common.InputImage
//import com.google.mlkit.vision.label.ImageLabeling
//import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
//import org.koin.androidx.compose.koinViewModel
//
//@Composable
//fun DetailScreen(
//    navController: NavController,
//    movieName: String
//) {
//
//    val context = LocalContext.current
//
//    val imageRes = when (movieName) {
//
//        "Batman" -> R.drawable.batmen
//
//        "Inception" -> R.drawable.inception
//
//        else -> R.drawable.interstellar
//    }
//
//    val viewModel: MovieViewModel = koinViewModel()
//
//    var resultText by remember {
//        mutableStateOf("result will appear here")
//    }
//
//    val videoUri = android.net.Uri.parse(
//        "android.resource://${context.packageName}/${R.raw.trailer}"
//    )
//
//    val exoPlayer = remember {
//
//        ExoPlayer.Builder(context).build().apply {
//
//            setMediaItem(
//                MediaItem.fromUri(videoUri)
//            )
//
//            prepare()
//
//            playWhenReady = true
//        }
//    }
//
//    DisposableEffect(Unit) {
//
//        onDispose {
//            exoPlayer.release()
//        }
//    }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = movieName,
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Text("⭐ 9.5")
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Image(
//            painter = painterResource(imageRes),
//            contentDescription = null,
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(220.dp)
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        AndroidView(
//
//            factory = {
//
//                PlayerView(context).apply {
//                    player = exoPlayer
//                }
//            },
//
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(220.dp)
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//
//                viewModel.addMovie(
//                    MovieEntity(
//                        title = movieName,
//                        rating = "9.5",
//                        description = "Movie description"
//                    )
//                )
//            }
//        ) {
//            Text("Add to favorites")
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Button(
//            onClick = {
//
//                val bitmap = BitmapFactory.decodeResource(
//                    context.resources,
//                    imageRes
//                )
//
//                val image = InputImage.fromBitmap(bitmap, 0)
//
//                val labeler = ImageLabeling.getClient(
//                    ImageLabelerOptions.DEFAULT_OPTIONS
//                )
//
//                labeler.process(image)
//                    .addOnSuccessListener { labels ->
//
//                        resultText = labels.joinToString("\n") {
//                            "${it.text} (${it.confidence})"
//                        }
//                    }
//
//                    .addOnFailureListener {
//
//                        resultText = "Error: ${it.message}"
//                    }
//            }
//        ) {
//            Text("Analyze Poster")
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Text(resultText)
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//                navController.popBackStack()
//            }
//        ) {
//            Text("Back")
//        }
//    }
//}