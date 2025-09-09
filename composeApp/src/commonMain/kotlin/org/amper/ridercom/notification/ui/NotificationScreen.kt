package org.amper.ridercom.notification.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.ktor.http.headers
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.notification.domain.model.Notification
import org.amper.ridercom.notification.ui.component.NotificationItem
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NotificationScreenRoot(
    viewModel: NotificationViewModel = koinViewModel<NotificationViewModel>(),
    onNavigate: (Route) -> Unit = {}
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    NotificationScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigate = onNavigate
    )
}

@Composable
private fun NotificationScreen(
    state: NotificationState,
    onAction: (NotificationAction) -> Unit,
    onNavigate: (Route) -> Unit
) {
    val notifications = List(10) {
        Notification(
            route = "Sample"
        )
    }
    LazyColumn (
        modifier = Modifier
            .fillMaxSize(),
    ) {
        items(notifications){
            NotificationItem(
                notification = it
            )
            HorizontalDivider(
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
@Preview
private fun NotificationScreenPreview(){
    RiderComTheme {
        NotificationScreenRoot()
    }
}