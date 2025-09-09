package org.amper.ridercom.messaging.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import coil3.compose.AsyncImage
import org.amper.ridercom.messaging.domain.model.Message
import org.amper.ridercom.messaging.domain.model.MessageContent
import org.amper.ridercom.messaging.domain.model.MessageType
import org.amper.ridercom.messaging.domain.model.Sender
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing48dp
import org.amper.ridercom.theme.spacing4dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.man_avatar

@Composable
fun MessageItem(
    modifier: Modifier = Modifier,
    message: Message,
    isSender: Boolean = false
){
    val direction = if(isSender){
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        Row (
            modifier = modifier.fillMaxWidth()
        ) {
            AsyncImage(
                modifier = Modifier.height(spacing48dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .aspectRatio(1F),
                model = message.sender.profilePic,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(Res.drawable.man_avatar)
            )

            Column(
                modifier = Modifier.padding(spacing8dp),
                verticalArrangement = Arrangement.spacedBy(spacing4dp)
            ) {
                message.messageContents
                    .filter { it.messageType == MessageType.IMAGE }
                    .takeIf { it.isNotEmpty() }
                    ?.let {
                        val hasMorePhotos = it.size > 1
                        MessageContainer(
                            backgroundColor = if(hasMorePhotos){
                                Color.Transparent
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ) {
                            if(hasMorePhotos){
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(spacing8dp),
                                    maxItemsInEachRow = 3
                                ) {
                                    it.forEach { messageContent ->
                                        AsyncImage(
                                            modifier = Modifier
                                                .background(MaterialTheme.colorScheme.surface)
                                                .fillMaxSize(0.3F)
                                                .aspectRatio(1F),
                                            model = messageContent.content,
                                            contentDescription = null,
                                        )
                                    }
                                }
                            } else {
                                AsyncImage(
                                    modifier = Modifier
                                        .fillMaxSize(0.75F)
                                        .aspectRatio(1f),
                                    model = it.first().content,
                                    contentDescription = null,
                                )
                            }
                        }
                    }

                message.messageContents
                    .filter { it.messageType == MessageType.MEDIA }
                    .takeIf { it.isNotEmpty() }
                    ?.forEach { _ ->
                        MessageContainer {
                            //TODO Media player
                        }
                    }

                message.messageContents
                    .filter { it.messageType == MessageType.TEXT }
                    .takeIf { it.isNotEmpty() }
                    ?.forEach {
                        MessageContainer {
                            Text(
                                modifier = Modifier.padding(spacing8dp),
                                text = it.content,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
            }
        }
    }
}

@Preview
@Composable
private fun MessageItemPreview() {
    RiderComTheme {
        MessageItem(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            message = Message(
                messageId = "asd",
                sender = Sender(
                    senderId = "",
                    name = "Ivan Amper",
                    profilePic = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                ),
                messageContents = listOf(
                    MessageContent(
                        content = "Hellows"
                    )
                )
            )
        )
    }
}

@Preview
@Composable
private fun MessageItemSenderPreview() {
    RiderComTheme {
        MessageItem(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            message = Message(
                messageId = "asd",
                sender = Sender(
                    senderId = "12345",
                    name = "Ivan Amper",
                    profilePic = "https://scontent.fcrk2-2.fna.fbcdn.net/v/t39.30808-1/489434627_3631045033707115_3584983942213966_n.jpg?stp=cp6_dst-jpg_s40x40_tt6&_nc_cat=111&ccb=1-7&_nc_sid=e99d92&_nc_eui2=AeFvkfU8mxhXK9U_vc39Z8zZj_nR-LyDKqmP-dH4vIMqqRPtvEH9CIyRgLGTMw_r7d2uELoXxzU1j2LZnTrzEs1R&_nc_ohc=PK-CBDUJnMQQ7kNvwGcR1ew&_nc_oc=AdmNsmJZwUbwW8PFxJVA460fAhSvuNHiW8t9wfhbtNrJDvheDFtJ8fkL4f-ih33l4C0dSTMvwJsaHKkrhlCtPK2z&_nc_zt=24&_nc_ht=scontent.fcrk2-2.fna&_nc_gid=jW0b9ynn_pEsYVUggjlQFg&oh=00_AfWRayo-ZAj57GdcjiSqwlLX71H1IH7LGvijcyrWxEJgNQ&oe=68ACB827"
                ),
                messageContents = listOf(
                    MessageContent(
                        content = "Hellows"
                    )
                )
            ),
            isSender = true
        )
    }
}