package org.amper.ridercom.landing.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.BottomAppBarScrollBehavior
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.amper.ridercom.landing.domain.model.NavBarItem
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavBar(
    modifier: Modifier = Modifier,
    navBarItems: List<NavBarItem>,
    onClick: (NavBarItem) -> Unit,
    startNavItem: NavBarItem,
    scrollBehavior: BottomAppBarScrollBehavior? = null,
){
    var selectedItem by remember { mutableStateOf(startNavItem) }
    BottomAppBar(
        scrollBehavior = scrollBehavior,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        navBarItems.forEach {
            NavigationBarItem(
                selected = selectedItem == it,
                onClick = {
                    selectedItem = it
                    onClick(it)
                },
                icon = {
                    Icon(
                        imageVector = it.icon,
                        contentDescription = it.contentDesc?.let { sr ->
                            stringResource(sr)
                        }
                    )
                },
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors().copy(
                    selectedIndicatorColor = MaterialTheme.colorScheme.primary,
                    selectedIconColor = MaterialTheme.colorScheme.onSurface,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(
                        alpha = 0.5F
                    ),
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
private fun BottomNavBarPreview(){
    RiderComTheme {
        BottomNavBar(
            modifier = Modifier.fillMaxWidth(),
            navBarItems = NavBarItem.entries,
            onClick = {
                when(it){
                    NavBarItem.HOME -> {}
                        else -> {}
                }
            },
            startNavItem = NavBarItem.HOME
        )
    }
}