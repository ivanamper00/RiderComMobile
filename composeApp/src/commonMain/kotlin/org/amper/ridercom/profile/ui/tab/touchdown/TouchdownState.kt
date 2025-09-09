package org.amper.ridercom.profile.ui.tab.touchdown

import org.amper.ridercom.core.domain.LoadingState

data class TouchdownState(
    override val isLoading: Boolean = true,
    val places: List<String> = emptyList()
): LoadingState
