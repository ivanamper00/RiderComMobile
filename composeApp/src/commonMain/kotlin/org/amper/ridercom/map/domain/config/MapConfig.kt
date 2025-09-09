package org.amper.ridercom.map.domain.config

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dining
import androidx.compose.material.icons.filled.FlagCircle
import androidx.compose.material.icons.filled.SportsMotorsports
import androidx.compose.material.icons.filled.TripOrigin
import androidx.compose.ui.graphics.Color

object MapConfig {
    val polylineRouteColor = Color.Blue
    val cameraBoundsPadding = 300
    val mapZoomControlsEnabled = false
    val mapToolbarEnabled = false


    val destinationMarkerIcon = Icons.Filled.FlagCircle
    val originMarkerIcon = Icons.Filled.TripOrigin
    val stopsMarkerIcon = Icons.Filled.Dining
    val memberMarkerIcon = Icons.Filled.SportsMotorsports

}