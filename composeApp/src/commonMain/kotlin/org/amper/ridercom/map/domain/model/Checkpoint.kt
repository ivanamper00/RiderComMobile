package org.amper.ridercom.map.domain.model

import org.amper.ridercom.map.domain.Marker

data class Checkpoint(
    override val name: String = "",
    val description: String,
    override val location: LatLong = LatLong(),
    val markerType: MarkerType = MarkerType.UNKOWN
): Marker {

    override fun getMarkerHue(): Float = 0F

    override fun getType(): MarkerType = markerType

}