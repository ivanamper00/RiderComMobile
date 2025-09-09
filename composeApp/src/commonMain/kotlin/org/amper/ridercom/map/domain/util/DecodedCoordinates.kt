package org.amper.ridercom.map.domain.util

import org.amper.ridercom.map.domain.model.LatLong

object PolylineDecoder {
    fun decode(encodedPolyline: String): List<LatLong> {
        // Replace with your actual multiplatform polyline decoding logic
        // This is a placeholder
        val path = mutableListOf<LatLong>()
        // ... (decoding algorithm) ...
        // Example of what the Google Polyline Algorithm does:
        var index = 0
        var lat = 0.0
        var lng = 0.0
        while (index < encodedPolyline.length) {
            var shift = 0
            var result = 0
            var byte: Int
            do {
                byte = encodedPolyline[index++].code - 63
                result = result or (byte and 0x1f shl shift)
                shift += 5
            } while (byte >= 0x20)
            val dlat = if (result and 1 != 0) (result shr 1).inv() else result shr 1
            lat += dlat * 1e-5

            shift = 0
            result = 0
            do {
                byte = encodedPolyline[index++].code - 63
                result = result or (byte and 0x1f shl shift)
                shift += 5
            } while (byte >= 0x20)
            val dlng = if (result and 1 != 0) (result shr 1).inv() else result shr 1
            lng += dlng * 1e-5
            path.add(LatLong(lat, lng))
        }
        return path
    }
}