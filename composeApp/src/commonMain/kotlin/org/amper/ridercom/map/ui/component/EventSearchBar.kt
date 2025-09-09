package org.amper.ridercom.map.ui.component

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.noSpacing
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun EventSearchBarPreview(){
    RiderComTheme {
        EventSearchBar(
            onSearch = {

            }
        ) {

        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventSearchBar(
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit,
    searchIcon: ImageVector = Icons.Default.TravelExplore,
    placeHolder: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var closeVisible by remember { mutableStateOf(false) }
    val animatedPadding by animateDpAsState(
        if (closeVisible) { noSpacing } else { spacing16dp },
        label = "padding"
    )
    fun search(query: String) {
        searchQuery = query
        onSearch(searchQuery)
        closeVisible = searchQuery.isNotEmpty()
    }


    SearchBar(
        modifier = modifier.padding(horizontal = animatedPadding),
        inputField = {
            CardInputText(
                data = InputTextData(
                    value = searchQuery,
                    onChange = ::search,
                    trailingIcon = if(closeVisible) {
                        Icons.Default.Close
                    } else {
                        null
                    },
                    leadingIcon = searchIcon,
                    onTrailingIconClick = {
                        search("")
                    },
                    placeholder = placeHolder
                )
            )
        },
        expanded = closeVisible,
        onExpandedChange = {

        },
        content = content,
    )


}