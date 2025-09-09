package org.amper.ridercom.messaging.domain.model

data class Message(
    val messageId: String,
    val sender: Sender,
    val messageContents: List<MessageContent>,
)
