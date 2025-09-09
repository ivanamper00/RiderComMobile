package org.amper.ridercom.home.domain.model

import org.amper.ridercom.map.domain.model.Checkpoint

data class MapDetails(
    val checkPoints: List<Checkpoint> = emptyList(),
)
