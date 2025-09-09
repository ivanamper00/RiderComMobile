package org.amper.ridercom.home.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.amper.ridercom.core.ui.HeaderText
import org.amper.ridercom.home.ui.component.ActivityCardItem
import org.amper.ridercom.home.ui.component.PlacesItem
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.happening_now_label
import ridercom.composeapp.generated.resources.travel_spots_label

@Composable
fun HomeScreenRoot(
    viewModel: HomeViewModel = koinViewModel<HomeViewModel>()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(
        state = state
    )
}

@Composable
private fun HomeScreen(
    state: HomeState,
) {
    LazyColumn (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(spacing16dp),
        contentPadding = PaddingValues(bottom = spacing120dp, top = spacing16dp),
    ) {
        item {
            HeaderText(
                modifier = Modifier.padding(start = spacing16dp),
                text = stringResource(Res.string.happening_now_label)
            )
            LazyRow(
                modifier = Modifier
                    .fillParentMaxHeight(0.4F)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(spacing16dp),
                horizontalArrangement = Arrangement.spacedBy(spacing16dp)
            ) {
                this@LazyRow.items(state.rooms){
                    ActivityCardItem(
                        room = it
                    )
                }
            }
        }

        item {
            HeaderText(
                modifier = Modifier.padding(start = spacing16dp),
                text = stringResource(Res.string.travel_spots_label)
            )
            LazyRow(
                modifier = Modifier
                    .fillParentMaxHeight(0.45F)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(spacing16dp),
                horizontalArrangement = Arrangement.spacedBy(spacing16dp)
            ) {
                this@LazyRow.items(state.places) {
                    PlacesItem(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.background
                            )
                            .fillMaxHeight(),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview(){
    RiderComTheme {
        HomeScreenRoot(
            viewModel = viewModel<HomeViewModel>()
        )
    }
}
