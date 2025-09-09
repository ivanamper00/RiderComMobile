package org.amper.ridercom.map.ui.create

import org.amper.ridercom.core.domain.Error
import org.amper.ridercom.core.domain.ErrorState
import org.amper.ridercom.core.domain.LoadingState

data class CreateActivityState(
    override val isLoading: Boolean = false,
    override val error: Error? = null
): LoadingState, ErrorState
