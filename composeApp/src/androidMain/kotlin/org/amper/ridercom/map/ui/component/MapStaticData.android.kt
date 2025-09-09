package org.amper.ridercom.map.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.maps.android.compose.DefaultMapProperties
import com.google.maps.android.compose.DefaultMapUiSettings
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch
import org.amper.ridercom.map.domain.config.MapConfig
import org.amper.ridercom.map.domain.model.Checkpoint
import org.amper.ridercom.map.domain.util.PolylineDecoder
import org.amper.ridercom.map.ui.component.marker.CheckPointMarkerItem
import org.amper.ridercom.map.ui.toLatLng

@Composable
actual fun MapStaticData(
    checkpointMarker: List<Checkpoint>,
    encodedPolyLine: List<String>,
    modifier: Modifier,
) {
    val decodedLine = encodedPolyLine.map {
        PolylineDecoder.decode(it).map {l -> l.toLatLng()}
    }
    val bounds = getBounds(decodedLine.flatMap { it })
    val cameraPositionState = rememberCameraPositionState()
    val coroutineScope = rememberCoroutineScope()

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
        uiSettings = DefaultMapUiSettings.copy(
            zoomControlsEnabled = false,
            mapToolbarEnabled = false,
            myLocationButtonEnabled = false,
            tiltGesturesEnabled = false,
            zoomGesturesEnabled = false,
            indoorLevelPickerEnabled = false,
            compassEnabled = false,
            scrollGesturesEnabled = false,
            scrollGesturesEnabledDuringRotateOrZoom = false,
            rotationGesturesEnabled = false,
        ),
        properties = DefaultMapProperties.copy(
            isBuildingEnabled = false,
            isMyLocationEnabled = false,
            mapType = MapType.NORMAL,
        ),
        onMapLoaded = {
            coroutineScope.launch {
                cameraPositionState.move(CameraUpdateFactory.newLatLngBounds(bounds, 100))
            }
        }
    ) {
        checkpointMarker.forEach {
            CheckPointMarkerItem(it, isClickable = false)
        }

        encodedPolyLine.map {
            PolylineDecoder.decode(it).map {l -> l.toLatLng()}
        }.forEach {
            Polyline(points = it, color = MapConfig.polylineRouteColor)
        }

    }
}