package org.amper.ridercom.messaging.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.messaging.domain.model.MessageContent
import org.amper.ridercom.messaging.ui.component.ChatTextField
import org.amper.ridercom.messaging.ui.component.MessageItem
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MessagingScreenRoot(
    viewModel: MessagingViewModel = koinViewModel<MessagingViewModel>(),
    backData: BackData? = null
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    MessagingScreen(
        state = state,
        backData = backData,
        onAction = viewModel::onAction
    )
}

@Composable
private fun MessagingScreen(
    state: MessagingState,
    backData: BackData? = null,
    onAction: (MessageAction) -> Unit
){
    var text by remember { mutableStateOf("") }
    val lazyListState = rememberLazyListState()

    LaunchedEffect(state){
        if(state.messages.isNotEmpty()){
            lazyListState.animateScrollToBottom()
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            backData?.ToToolBarBack()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .imePadding()
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = spacing120dp))
                .background(color = MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.Bottom
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1F),
                contentPadding = PaddingValues(top = spacing120dp, start = spacing8dp, end = spacing8dp, bottom = spacing16dp),
                verticalArrangement = Arrangement.spacedBy(spacing8dp, Alignment.Bottom),
                state = lazyListState
            ) {
                items(
                    items = state.messages
                ) { item ->
                    MessageItem(
                        message = item,
                        isSender = item.sender.senderId == "12345"
                    )
                }
            }
            ChatTextField(
                value = text,
                onValueChange = {
                    text = it
                },
                onSend = {
                    onAction(MessageAction.OnMessageSend(
                        data = listOf(
                            MessageContent(content = text)
                        )
                    ))
                    text = ""
                }
            )
        }
    }
}

private suspend fun LazyListState.animateScrollToBottom() {
    animateScrollToItem(layoutInfo.totalItemsCount - 1)
}

@Preview
@Composable
private fun MessagingScreenPreview(){
    RiderComTheme {
        MessagingScreenRoot()
    }
}