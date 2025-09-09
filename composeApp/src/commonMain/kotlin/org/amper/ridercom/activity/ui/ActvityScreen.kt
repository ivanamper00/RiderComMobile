package org.amper.ridercom.activity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.ui.HeaderText
import org.amper.ridercom.home.domain.model.RoomDetails
import org.amper.ridercom.home.ui.component.ActivityCardItem
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.finishes_title
import ridercom.composeapp.generated.resources.upcoming_title

@Composable
fun ActivityScreenRoot(
    viewModel: UserActivityViewModel = koinViewModel<UserActivityViewModel>(),
    onNavigate: (Route) -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ActivityScreen(
        state = state,
        onNavigate = onNavigate
    )
}

@Composable
fun ActivityScreen(
    state: ActivityState,
    onNavigate: (Route) -> Unit
) {
    LazyColumn (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(spacing16dp),
        contentPadding = PaddingValues(bottom = spacing120dp, top = spacing16dp),
    ) {
        item {
            HeaderText(
                modifier = Modifier.padding(start = spacing16dp),
                text = stringResource(Res.string.upcoming_title)
            )
            LazyRow(
                modifier = Modifier
                    .fillParentMaxHeight(0.4F)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(spacing16dp),
                horizontalArrangement = Arrangement.spacedBy(spacing16dp)
            ) {
                this@LazyRow.items(state.activities) {
                    ActivityCardItem(
                        room = RoomDetails()
                    )
                }
            }
        }

        item {
            HeaderText(
                modifier = Modifier.padding(start = spacing16dp),
                text = stringResource(Res.string.finishes_title)
            )
        }
    }
}