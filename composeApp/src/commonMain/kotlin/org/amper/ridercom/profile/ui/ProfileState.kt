package org.amper.ridercom.profile.ui

import org.amper.ridercom.core.domain.LoadingState
import org.amper.ridercom.profile.domain.model.Profile

data class ProfileState (
    override val isLoading: Boolean = false,
    val profile: Profile = Profile(),
    val isLoggedOut: Boolean = false
): LoadingState
