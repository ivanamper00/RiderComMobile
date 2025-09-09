package org.amper.ridercom.notification.ui

import org.amper.ridercom.core.domain.LoadingState
import org.amper.ridercom.notification.domain.model.Notification

data class NotificationState(
    override val isLoading: Boolean = true,
    val notifications: List<Notification> = emptyList()
): LoadingState
