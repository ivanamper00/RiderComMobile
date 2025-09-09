package org.amper.ridercom.map.ui.create

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.core.domain.model.UIText
import org.amper.ridercom.core.ui.AppButton
import org.amper.ridercom.map.ui.create.participant.ParticipantConfigurationScreen
import org.amper.ridercom.map.ui.create.participant.ParticipantConfigurationState
import org.amper.ridercom.map.ui.create.route.RouteSelectionScreen
import org.amper.ridercom.map.ui.create.route.CreateModifyRouteScreen
import org.amper.ridercom.map.ui.create.summary.EventSummaryScreen
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing60dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.next_label
import ridercom.composeapp.generated.resources.participant_title
import ridercom.composeapp.generated.resources.route_modification_title
import ridercom.composeapp.generated.resources.route_selection_title
import ridercom.composeapp.generated.resources.skip_label
import ridercom.composeapp.generated.resources.submit_label
import ridercom.composeapp.generated.resources.summary_title

@Composable
@Preview
private fun CreateEventScreenPreview(){
    RiderComTheme {
        CreateEventScreenRoot(
            viewModel = viewModel<CreateActivityViewModel>()
        )
    }
}

@Composable
fun CreateEventScreenRoot(
    viewModel: CreateActivityViewModel = koinViewModel<CreateActivityViewModel>(),
    backData: BackData? = null,
    onNavigate: (Route) -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val participantState by viewModel.participantState.collectAsStateWithLifecycle()
    CreateEventScreen(
        state = state,
        participantState = participantState,
        onAction = viewModel::onAction,
        backData = backData,
        onNavigate = onNavigate
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreateEventScreen(
    state: CreateActivityState,
    participantState: ParticipantConfigurationState,
    onAction: (CreateActivityAction) -> Unit,
    backData: BackData? = null,
    onNavigate: (Route) -> Unit
) {
    val pageCount = 4
    val pagerState = rememberPagerState(
        pageCount = { pageCount },
        initialPage = 0
    )
    val coroutineScope = rememberCoroutineScope()
    var editSummaryState by remember { mutableStateOf(false) }


    fun onPrevious() {
        coroutineScope.launch {
            pagerState.animateScrollToPage(
                (pagerState.currentPage - 1).coerceAtLeast(0)
            )
        }
    }
    fun onNext() {
        coroutineScope.launch {
            pagerState.animateScrollToPage(
                (pagerState.currentPage + 1).coerceAtMost(pageCount - 1)
            )
        }
    }
    fun navigateToPage(page: Int){
        editSummaryState = page == 2
        coroutineScope.launch {
            pagerState.scrollToPage(page)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            backData?.copy(
                onBack = {
                    if(pagerState.currentPage == 0) {
                        backData.onBack()
                    } else {
                        onPrevious()
                    }
                },
                backLabel = getBackLabel(
                    default = backData.backLabel,
                    currentPage = pagerState.currentPage
                )
            ).ToToolBarBack(
                containerColor = MaterialTheme.colorScheme.surface,
                tint = MaterialTheme.colorScheme.onSurface,
                actions = {
                    if(editSummaryState){
                        IconButton(
                            onClick = {
                                navigateToPage(3)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = getPageTitle(pagerState.currentPage),
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Color.White
                ),
                textAlign = TextAlign.Center
            )
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(topStart = spacing60dp))
                    .background(
                        color = MaterialTheme.colorScheme.background
                    )
            ){
                HorizontalPager(
                    modifier = Modifier
                        .weight(1F)
                        .fillMaxSize(),
                    state = pagerState,
                    userScrollEnabled = false,
                    verticalAlignment = Alignment.Top
                ) { page ->
                    when(page) {
                        0 -> RouteSelectionScreen()

                        1 -> CreateModifyRouteScreen(onAction = onAction)

                        2 -> ParticipantConfigurationScreen(state = participantState)

                        3 -> EventSummaryScreen(
                            onEditRoute = {
                                navigateToPage(1)
                            },
                            onEditParticipant = {
                                navigateToPage(2)
                            },
                        )
                    }
                }
                AppButton(
                    modifier = Modifier
                        .padding(bottom = spacing8dp)
                        .padding(horizontal = spacing8dp)
                        .fillMaxWidth(),
                    text = getButtonLabelByPage(pagerState.currentPage),
                    onClick = ::onNext
                )
            }
        }
    }
}

@Composable
private fun getBackLabel(
    default: UIText?,
    currentPage: Int
): UIText? = when(currentPage){
    1 -> UIText.DynamicText(getPageTitle(0))
    2 -> UIText.DynamicText(getPageTitle(1))
    3 -> UIText.DynamicText(getPageTitle(2))
    else -> default
}

@Composable
private fun getPageTitle(page: Int): String = when(page){
    0 -> stringResource(Res.string.route_selection_title)
    1 -> stringResource(Res.string.route_modification_title)
    2 -> stringResource(Res.string.participant_title)
    3 -> stringResource(Res.string.summary_title)
    else -> ""
}
@Composable
private fun getButtonLabelByPage(page: Int): String = when(page){
    3 -> stringResource(Res.string.submit_label)
    0 -> stringResource(Res.string.skip_label)
    else -> stringResource(Res.string.next_label)
}