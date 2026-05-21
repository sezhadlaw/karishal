package com.example.myfirstapp.presentation.map

import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext

@Composable
fun MapScreen() {

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        Configuration.getInstance().load(
            context,
            androidx.preference.PreferenceManager
                .getDefaultSharedPreferences(context)
        )
    }

    AndroidView(
        modifier = Modifier.fillMaxSize(),

        factory = {

            MapView(it).apply {

                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )

                setTileSource(TileSourceFactory.MAPNIK)

                controller.setZoom(15.0)

                val almaty = GeoPoint(43.238949, 76.889709)

                controller.setCenter(almaty)

                val marker = Marker(this)

                marker.position = almaty
                marker.setAnchor(
                    Marker.ANCHOR_CENTER,
                    Marker.ANCHOR_BOTTOM
                )

                marker.title = "Almaty"

                overlays.add(marker)
            }
        }
    )
}