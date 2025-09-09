package org.amper.ridercom.map.ui.create.route

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import org.amper.ridercom.map.domain.model.Checkpoint
import org.amper.ridercom.map.domain.model.LatLong
import org.amper.ridercom.map.ui.component.EventMapComponent
import org.amper.ridercom.map.ui.component.EventSearchBar
import org.amper.ridercom.map.ui.create.CreateActivityAction
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing24dp
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
@Preview
private fun CreateRoutePreview(){
    RiderComTheme {
        CreateModifyRouteScreen()
    }
}

@Composable
fun CreateModifyRouteScreen(
    modifier: Modifier = Modifier,
    onAction: (CreateActivityAction) -> Unit = {},
){
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        EventSearchBar(
            modifier = Modifier.fillMaxWidth(),
            onSearch = {
                onAction(CreateActivityAction.OnSearchRoute(it))
            },
            content = {

            }
        )
        Box(
            modifier = Modifier
                .fillMaxHeight(0.65F)
        ) {
            EventMapComponent(
                markers = listOf(
                    Checkpoint(
                        name = "Sample",
                        description = "",
                        location = LatLong(15.5546887,121.0935392)
                    )
                ),
                onRemoveMarkerFocus = {

                }
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.4F)
                .clip(RoundedCornerShape(topEnd = spacing24dp, topStart = spacing24dp))
        ) {

        }
    }
}