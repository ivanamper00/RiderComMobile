package org.amper.ridercom.map.ui.component.marker

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.rememberUpdatedMarkerState
import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.map.domain.model.MarkerType
import org.amper.ridercom.map.ui.component.CustomMarker
import org.amper.ridercom.map.domain.config.MapConfig
import org.amper.ridercom.map.ui.toLatLng

@Composable
@GoogleMapComposable
fun CheckPointMarkerItem(
    marker: Marker,
    isClickable: Boolean = true,
    onInfoWindowClose: () -> Unit = {},
){
    val markerState = rememberUpdatedMarkerState(
        marker.location.toLatLng()
    )

    MarkerComposable(
        state = markerState,
        title = marker.name,
        anchor = Offset(0.5f, 1f),
        onClick = {
            isClickable.not()
        },
        onInfoWindowClose = {
            if(isClickable) onInfoWindowClose()
        }
    ) {
        when(marker.getType()) {
            MarkerType.DESTINATION -> {
                CustomMarker(
                    imageVector = MapConfig.destinationMarkerIcon,
                )
            }
            MarkerType.ORIGIN -> {
                CustomMarker(
                    imageVector = MapConfig.originMarkerIcon,
                )
            }
            else -> {
                CustomMarker(
                    imageVector = MapConfig.stopsMarkerIcon,
                )
            }
        }
    }

}
