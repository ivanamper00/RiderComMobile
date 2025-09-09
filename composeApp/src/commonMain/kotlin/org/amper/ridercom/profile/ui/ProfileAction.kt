package org.amper.ridercom.profile.ui

sealed interface ProfileAction {
    data object Logout: ProfileAction
}
