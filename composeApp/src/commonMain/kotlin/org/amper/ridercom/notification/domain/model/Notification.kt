package org.amper.ridercom.notification.domain.model

data class Notification(
    val route: String,
    val isViewed: Boolean = false,
    val date: String = "",
)
