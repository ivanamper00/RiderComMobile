package org.amper.ridercom.map.ui

import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.PointOfInterest
import org.amper.ridercom.map.domain.model.LatLong
import org.amper.ridercom.map.domain.model.MapPointOfInterest

fun LatLng.toLatLong(): LatLong = LatLong(latitude = latitude, longitude = longitude)

fun LatLong.toLatLng(): LatLng = LatLng(latitude, longitude)

fun PointOfInterest.toMapPointOfInterest(): MapPointOfInterest =
    MapPointOfInterest(
        placeId = placeId,
        name = name,
        latLong = latLng.toLatLong()
    )