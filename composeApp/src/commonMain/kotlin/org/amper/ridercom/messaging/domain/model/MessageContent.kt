package org.amper.ridercom.messaging.domain.model

data class MessageContent(
    val messageType: MessageType = MessageType.TEXT,
    val content: String = "",
)
