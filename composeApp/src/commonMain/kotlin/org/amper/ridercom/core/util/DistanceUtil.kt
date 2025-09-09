package org.amper.ridercom.core.util

import androidx.compose.runtime.Composable
import org.amper.ridercom.profile.domain.model.Distance
import org.jetbrains.compose.resources.stringResource
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.km_unit
import ridercom.composeapp.generated.resources.mile_unit
import kotlin.math.roundToInt

sealed interface DistanceMeasurement {
    @Composable
    fun convert(distance: Int): String
    data object Metric: DistanceMeasurement {
        private const val KILOMETER = 1000

        @Composable
        override fun convert(distance: Int): String {
            return if(distance > KILOMETER){
                stringResource(Res.string.km_unit, (distance / KILOMETER))
            } else {
                distance.toString()
            }
        }
    }

    data object Standard: DistanceMeasurement {
        private const val MILE = 1609

        @Composable
        override fun convert(distance: Int): String {
            return if(distance > MILE){
                stringResource(Res.string.mile_unit, (distance / MILE))
            } else {
                distance.toString()
            }
        }
    }
}


@Composable
fun Distance.getConvertedTotal(): String {
    return unit.convert(total)
}