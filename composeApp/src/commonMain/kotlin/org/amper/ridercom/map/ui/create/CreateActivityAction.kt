package org.amper.ridercom.map.ui.create

import org.amper.ridercom.auth.domain.model.UserDetail

sealed interface CreateActivityAction {
    data object OnRouteCreationComplete: CreateActivityAction
    data object OnCreationSubmit: CreateActivityAction
    data class OnSearchRoute(val data: String): CreateActivityAction
    data class OnSearchParticipant(val data: String): CreateActivityAction
    data class OnRemoveParticipant(val data: UserDetail): CreateActivityAction
}