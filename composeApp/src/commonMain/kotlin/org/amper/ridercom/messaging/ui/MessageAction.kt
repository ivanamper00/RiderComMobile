package org.amper.ridercom.messaging.ui

import org.amper.ridercom.messaging.domain.model.MessageContent

sealed interface MessageAction {
    data class OnMessageSend(val data: List<MessageContent>): MessageAction
}
