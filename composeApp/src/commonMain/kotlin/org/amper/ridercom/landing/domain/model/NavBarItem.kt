package org.amper.ridercom.landing.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.ui.graphics.vector.ImageVector
import org.jetbrains.compose.resources.StringResource
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.activity_title
import ridercom.composeapp.generated.resources.home_label
import ridercom.composeapp.generated.resources.notification_label
import ridercom.composeapp.generated.resources.settings_label

enum class NavBarItem(val icon: ImageVector, val contentDesc: StringResource? ){
    HOME(
        icon = Icons.Filled.Home,
        contentDesc = Res.string.home_label
    ),
    ACTIVITIES(
        icon = Icons.Filled.TwoWheeler,
        contentDesc = Res.string.activity_title
    ),
    NOTIFICATIONS(
        icon = Icons.Filled.Notifications,
        contentDesc = Res.string.notification_label
    ),
    SETTINGS(
        icon = Icons.Filled.Settings,
        contentDesc = Res.string.settings_label
    ),


}
