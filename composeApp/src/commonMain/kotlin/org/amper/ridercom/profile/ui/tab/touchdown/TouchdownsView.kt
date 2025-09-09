package org.amper.ridercom.profile.ui.tab.touchdown

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.ui.LoadingView
import org.amper.ridercom.home.ui.component.PlacesItem
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
private fun TouchdownsViewPreview() {
    RiderComTheme {
        TouchdownsView(
            state = TouchdownState(
                isLoading = false,
                places = List(10) {
                    "$it"
                }
            )
        )
    }
}

@Composable
fun TouchdownsViewRoot(
    viewModel: TouchdownViewModel = koinViewModel<TouchdownViewModel>(),
    onNavigate: (Route) -> Unit = {},
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    TouchdownsView(
        state = state
    )
}
@Composable
fun TouchdownsView(
    state: TouchdownState
) {
    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize(),
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(spacing16dp),
        verticalArrangement = Arrangement.spacedBy(spacing16dp),
        horizontalArrangement = Arrangement.spacedBy(spacing16dp)
    ){
        if(state.isLoading){
            items(3){
                LoadingView(
                    modifier = Modifier.fillMaxSize()
                )
            }
        } else {
            items(state.places) {
                PlacesItem()
            }
        }

    }
}