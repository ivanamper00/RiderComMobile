package org.amper.ridercom.messaging.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import org.amper.ridercom.core.util.extension.pushToLast
import org.amper.ridercom.messaging.domain.model.Message
import org.amper.ridercom.messaging.domain.model.MessageContent
import org.amper.ridercom.messaging.domain.model.MessageType
import org.amper.ridercom.messaging.domain.model.Sender

class MessagingViewModel(): ViewModel() {

    private val _state = MutableStateFlow(MessagingState())
    val state = _state.onStart {
        getMessages()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        _state.value
    )


    fun onAction(action: MessageAction){
        when(action){
            is MessageAction.OnMessageSend -> sendMessage(action.data)
        }
    }

    private fun sendMessage(data: List<MessageContent>) {
        val newMessage = Message(
            messageId = "123",
            sender = Sender(
                senderId = "12345",
                name = "Ivan Amper",
                profilePic = "https://avatars.githubusercontent.com/u/57562156?v=4"
            ),
            messageContents = data
        )
        _state.update {
            it.copy(
                messages = it.messages.toMutableList().apply {
                    if(last().sender == newMessage.sender){
                        set(
                            index = lastIndex,
                            element = last().copy(
                                messageContents = last().messageContents
                                    .pushToLast(newMessage.messageContents)
                            )
                        )
                        return@apply
                    }
                    add(newMessage)
                }
            )
        }
    }

    fun getMessages() {
        _state.update {
            it.copy(
                messages = listOf(
                    Message(
                        messageId = "asd",
                        sender = Sender(
                            senderId = "",
                            name = "Sender",
                            profilePic = "https://avatars.githubusercontent.com/u/57562156?v=4"
                        ),
                        messageContents = listOf(
                            MessageContent(
                                messageType = MessageType.IMAGE,
                                content = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                            )
                        )
                    ),
                    Message(
                        messageId = "asd",
                        sender = Sender(
                            senderId = "12345",
                            name = "Ivan Amper",
                            profilePic = "https://avatars.githubusercontent.com/u/57562156?v=4"
                        ),
                        messageContents = listOf(
                            MessageContent(
                                content = "Hellows"
                            )
                        )
                    ),
                    Message(
                        messageId = "asd",
                        sender = Sender(
                            senderId = "",
                            name = "Sender",
                            profilePic = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                        ),
                        messageContents = listOf(
                            MessageContent(
                                content = "Hellows"
                            )
                        )
                    ),
                    Message(
                        messageId = "asd",
                        sender = Sender(
                            senderId = "",
                            name = "Sender",
                            profilePic = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                        ),
                        messageContents = listOf(
                            MessageContent(
                                content = "Hellows"
                            ),
                            MessageContent(
                                messageType = MessageType.IMAGE,
                                content = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                            ),
                            MessageContent(
                                messageType = MessageType.IMAGE,
                                content = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                            ),
                            MessageContent(
                                messageType = MessageType.IMAGE,
                                content = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                            )
                        )
                    ),
                )
            )
        }
    }
}