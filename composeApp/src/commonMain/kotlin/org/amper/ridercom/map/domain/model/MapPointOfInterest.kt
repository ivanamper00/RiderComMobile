package org.amper.ridercom.map.domain.model

data class MapPointOfInterest(
    val placeId: String,
    val name: String,
    val latLong: LatLong,
)
