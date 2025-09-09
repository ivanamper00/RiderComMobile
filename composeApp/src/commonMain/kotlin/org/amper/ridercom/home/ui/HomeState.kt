package org.amper.ridercom.home.ui

import org.amper.ridercom.core.domain.LoadingState
import org.amper.ridercom.home.domain.model.RoomDetails

data class HomeState(
    override val isLoading: Boolean = true,
    val rooms: List<RoomDetails> = emptyList(),
    val places: List<String> = emptyList()
): LoadingState
