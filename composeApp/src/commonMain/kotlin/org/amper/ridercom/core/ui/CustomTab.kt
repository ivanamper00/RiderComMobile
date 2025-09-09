package org.amper.ridercom.core.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

interface CustomTabData {
    val label: String
}

data class TabRowContent(
    val customTabData: CustomTabData,
    val isSelected: Boolean,
    val onClick: () -> Unit
)

@Composable
fun DefaultCustomTab(tabRowContent: TabRowContent) {
    Tab(
        selected = tabRowContent.isSelected,
        onClick = tabRowContent.onClick,
        text = {
            Text(
                text = tabRowContent.customTabData.label
            )
        }
    )
}
@Composable
fun <T: CustomTabData> CustomTabRow(
    tabs: List<T>,
    modifier: Modifier = Modifier,
    tabRowContent: @Composable (TabRowContent) -> Unit = { DefaultCustomTab(it) },
    startTab: T,
    onTabSelected: @Composable (T) -> Unit = {}
){
    var selectedTab by remember { mutableStateOf(startTab) }

    Column(
        modifier = modifier
    ) {
        TabRow(
            selectedTabIndex = tabs.indexOf(selectedTab),
            containerColor = Color.Transparent
        ) {
            tabs.forEach {
                tabRowContent(
                    TabRowContent(
                        customTabData = it,
                        onClick = {
                            selectedTab = it
                        },
                        isSelected = selectedTab == it
                    )
                )
            }
        }

        onTabSelected(selectedTab)
    }
}