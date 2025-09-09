package org.amper.ridercom.activity.ui

import org.amper.ridercom.activity.domain.model.Activity
import org.amper.ridercom.core.domain.Error
import org.amper.ridercom.core.domain.ErrorState
import org.amper.ridercom.core.domain.LoadingState

data class ActivityState(
    override val isLoading: Boolean = false,
    override val error: Error? = null,
    val activities: List<Activity> = emptyList(),
): LoadingState, ErrorState
