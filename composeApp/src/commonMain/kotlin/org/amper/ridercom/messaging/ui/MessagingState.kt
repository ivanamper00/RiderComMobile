package org.amper.ridercom.messaging.ui

import org.amper.ridercom.messaging.domain.model.Message

data class MessagingState(
    val messages: List<Message> = emptyList()
)
