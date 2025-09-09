package org.amper.ridercom.core.domain.model

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import org.amper.ridercom.app.route.toRouteUiText
import org.amper.ridercom.core.ui.ToolbarBack

data class BackData(
    val onBack: () -> Unit = {},
    val backLabel: UIText? = null
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackData?.ToToolBarBack(
    tint: Color = LocalContentColor.current,
    containerColor: Color = Color.Transparent,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    title: @Composable () -> Unit = {},
){
    ToolbarBack(
        onBackClick = this?.onBack,
        backToPageLabel = this?.backLabel?.asString().orEmpty(),
        backTintColor = tint,
        containerColor = containerColor,
        content = title,
        modifier = modifier,
        actions = actions
    )
}

fun NavController.getBackData(): BackData? {
    return previousBackStackEntry?.destination?.route?.toRouteUiText()?.let {
        BackData(
            onBack = {
                popBackStack()
            },
            backLabel = it
        )
    }
}