package org.amper.ridercom.map.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.DefaultMapUiSettings
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.map.domain.model.Checkpoint
import org.amper.ridercom.map.domain.model.MemberMarker
import org.amper.ridercom.map.domain.util.PolylineDecoder
import org.amper.ridercom.map.ui.component.marker.CheckPointMarkerItem
import org.amper.ridercom.map.ui.component.marker.MemberMarkerItem
import org.amper.ridercom.map.domain.config.MapConfig
import org.amper.ridercom.map.ui.toLatLng

@Composable
actual fun EventMapComponent(
    modifier: Modifier,
    markers: List<Marker>,
    focusedMarker: Marker?,
    onRemoveMarkerFocus: () -> Unit,
    routeData: List<String>?
) {
    val memberMarker : List<MemberMarker> = markers.filterIsInstance<MemberMarker>()
    val checkpoint : List<Checkpoint> = markers.filterIsInstance<Checkpoint>()
    val bounds = getBounds(checkpoint.map { it.location.toLatLng() })
    val cameraPositionState = rememberCameraPositionState()
    val coroutineScope = rememberCoroutineScope()
    var mapLoadedState by remember { mutableStateOf(false) }

    LaunchedEffect(mapLoadedState, focusedMarker) {
        if(mapLoadedState){
            focusedMarker?.let {
                cameraPositionState.recenter(coroutineScope, it.location.toLatLng())
            } ?: cameraPositionState.recenter(coroutineScope, bounds)
        }
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
        onMapLoaded = {
            mapLoadedState = true
        },
        uiSettings = DefaultMapUiSettings.copy(
            zoomControlsEnabled = MapConfig.mapZoomControlsEnabled,
            mapToolbarEnabled = MapConfig.mapToolbarEnabled
        ),
        onMapClick = {
            onRemoveMarkerFocus()
        }
    ) {

        checkpoint.forEach {
            CheckPointMarkerItem(it) {
                if(focusedMarker == it) {
                    onRemoveMarkerFocus()
                }
            }
        }

        memberMarker.forEach {
            MemberMarkerItem(it, isFocused = focusedMarker == it) {
                if(focusedMarker == it) {
                    onRemoveMarkerFocus()
                }
            }
        }

        routeData?.map {
            PolylineDecoder.decode(it).map {l -> l.toLatLng()}
        }?.forEach {
            Polyline(points = it, color = MapConfig.polylineRouteColor)
        }
    }
}

fun getBounds(list: List<LatLng>): LatLngBounds {
    return LatLngBounds.Builder().apply {
        list.takeIf { it.isNotEmpty() }
            ?.onEach { loc -> include(loc) }
            ?: include(LatLng(0.0, 0.0))
    }.build()

}

fun CameraPositionState.recenter(coroutineScope: CoroutineScope, bounds: LatLngBounds, padding: Int = MapConfig.cameraBoundsPadding){
    coroutineScope.launch {
        animate(CameraUpdateFactory.newLatLngBounds(bounds, padding))
    }
}

private fun CameraPositionState.recenter(coroutineScope: CoroutineScope, latLng: LatLng){
    coroutineScope.launch {
        animate(CameraUpdateFactory.newLatLng(latLng))
    }
}