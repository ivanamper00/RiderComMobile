package org.amper.ridercom.profile.ui.tab.activity

import androidx.compose.runtime.Composable
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
private fun ActivitiesViewPreview() {
    RiderComTheme {
        ActivitiesViewRoot()
    }
}

@Composable
fun ActivitiesViewRoot(
    onNavigate: (Route) -> Unit = {},
) {
    ActivitiesView()
}

@Composable
private fun ActivitiesView() {

}