package org.amper.ridercom.map.ui.current

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.map.ui.component.BottomMemberLocator
import org.amper.ridercom.map.ui.component.EventMapComponent
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing4dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.chat_label

@Composable
fun ActivityScreenRoot(
    viewModel: ActivityViewModel = koinViewModel<ActivityViewModel>(),
    backData: BackData? = null,
    onNavigate: (Route) -> Unit = {}
){
    val state by viewModel.mapState.collectAsStateWithLifecycle()
    ActivityScreen(
        state = state,
        onAction = viewModel::onAction,
        backData = backData,
        onNavigate = onNavigate,
    )
}

@Composable
private fun ActivityScreen(
    state: ActivityState,
    onAction: (ActivityAction) -> Unit = {},
    backData: BackData? = null,
    onNavigate: (Route) -> Unit = {}
) {
    var focusCameraState: Marker? by remember { mutableStateOf(null) }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(spacing8dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(spacing4dp))
                    .background(
                        MaterialTheme.colorScheme.surface.copy(
                            alpha = 0.7F
                        )
                    )
            ){
                backData?.ToToolBarBack(
                    tint = MaterialTheme.colorScheme.onSurface
                )

                IconButton(
                    modifier = Modifier
                        .padding(spacing16dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.background)
                        .align(Alignment.CenterEnd),
                    onClick = {
                        onNavigate(Route.Messaging)
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = stringResource(Res.string.chat_label),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        },
        bottomBar = {

        }
    ) {
        Box (
            modifier = Modifier.fillMaxSize()
        ) {
            EventMapComponent(
                markers = state.markers,
                focusedMarker = focusCameraState,
                routeData = state.routeEncodedLine,
                onRemoveMarkerFocus = {
                    focusCameraState = null
                }
            )
            BottomMemberLocator(
                modifier = Modifier
                    .navigationBarsPadding()
                    .align(Alignment.BottomCenter),
                members = state.members,
                onMemberClick = {
                    focusCameraState = it
                },
            )
        }
    }
}

@Composable
@Preview
private fun MapScreenPreview(){
    RiderComTheme {
        ActivityScreenRoot()
    }
}