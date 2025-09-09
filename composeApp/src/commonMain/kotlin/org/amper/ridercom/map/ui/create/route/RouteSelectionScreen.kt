package org.amper.ridercom.map.ui.create.route

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.map.ui.component.RouteItem
import org.amper.ridercom.map.domain.config.MapConfig.destinationMarkerIcon
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun RouteSelectionPreview(){
    RiderComTheme {
        RouteSelectionScreen()
    }
}

@Composable
fun RouteSelectionScreen(
    modifier: Modifier = Modifier,
) {
    var origin by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }

    fun onOriginChange(query: String){
        origin = query
    }
    fun onDestinationChange(query: String){
        destination = query
    }

    Column(
        modifier = modifier.padding(top = spacing16dp)
            .fillMaxSize()
    ) {
        CardInputText(
            modifier = Modifier
                .padding(horizontal = spacing16dp)
                .padding(bottom = spacing8dp)
                .fillMaxWidth(),
            data = InputTextData(
                value = origin,
                label = "Origin",
                onChange = ::onOriginChange,
                leadingIcon = Icons.Default.LocationOn
            )
        )
        CardInputText(
            modifier = Modifier
                .padding(horizontal = spacing16dp)
                .padding(bottom = spacing8dp)
                .fillMaxWidth(),
            data = InputTextData(
                value = destination,
                label = "Destination",
                onChange = ::onDestinationChange,
                leadingIcon = destinationMarkerIcon
            )
        )
        LazyColumn(
            modifier = Modifier.weight(1F),
            verticalArrangement = Arrangement.spacedBy(spacing8dp),
            contentPadding = PaddingValues(spacing16dp)
        ) {
            items(10) {
                RouteItem(
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}