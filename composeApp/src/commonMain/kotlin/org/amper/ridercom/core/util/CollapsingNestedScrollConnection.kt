package org.amper.ridercom.core.util

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource

class CollapsingNestedScrollConnection(private val height: Float): NestedScrollConnection {

    var collapsingHeight by mutableFloatStateOf(height)
        private set

    var scrollPercent by mutableFloatStateOf(1F)
        private set

    var movementY by mutableFloatStateOf(0F)
        private set

    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        movementY = available.y
        scrollPercent = (scrollPercent + (available.y / 100))
            .coerceIn(
                minimumValue = 0F,
                maximumValue = 1F
            )
        collapsingHeight = (collapsingHeight + (available.y / 1000))
            .coerceIn(
                minimumValue = 0F,
                maximumValue = height
            )
        println("AMPER ${available.x} ${available.y}  ${available.packedValue} $scrollPercent $collapsingHeight")
        return super.onPreScroll(available, source)
    }


}