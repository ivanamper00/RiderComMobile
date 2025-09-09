package org.amper.ridercom.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.auth.ui.authNavigation
import org.amper.ridercom.landing.landingNavigation
import org.amper.ridercom.splash.ui.SplashScreenRoot
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    RiderComTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = Route.LandingGraph
        ) {
            composable<Route.Splash> {
                SplashScreenRoot(
                    onNavigate = {
                        navController.navigate(it) {
                            popUpTo(Route.Splash){
                                inclusive = true
                            }
                        }
                    }
                )
            }
            authNavigation( navController = navController )
            landingNavigation( navController = navController )
        }
    }
}