package org.amper.ridercom.auth.ui.registration

import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.domain.Error
import org.amper.ridercom.core.domain.ErrorState
import org.amper.ridercom.core.domain.LoadingState

data class RegistrationState(
    val user: UserDetail? = null,
    override val isLoading: Boolean = false,
    override val error: Error? = null,
): LoadingState, ErrorState
