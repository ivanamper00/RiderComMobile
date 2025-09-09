package org.amper.ridercom.splash.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.ui.LoadingView
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.font.fontSize36
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.app_name


@Composable
fun SplashScreenRoot(
    viewModel: SplashViewModel = koinViewModel<SplashViewModel>(),
    onNavigate: (Route) -> Unit = {}
){
    val state by viewModel.splashState.collectAsStateWithLifecycle()
    SplashScreen(
        state = state,
        onNavigate = onNavigate
    )
}

@Composable
private fun SplashScreen(
    state: SplashState,
    onNavigate: (Route) -> Unit
){
    if(state.isLoading.not()){
        if(state.isAuthenticated){
            onNavigate(Route.Landing)
        } else {
            onNavigate(Route.Login)
        }
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = spacing16dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        LoadingView()
        Text(
            text = stringResource(Res.string.app_name),
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = fontSize36,
                color = MaterialTheme.colorScheme.onSurface
            )
        )
    }
}



@Composable
@Preview
private fun SplashScreenPreview(){
    RiderComTheme {
        SplashScreenRoot()
    }
}