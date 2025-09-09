package org.amper.ridercom.landing

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.app.route.Route.LandingGraph
import org.amper.ridercom.core.domain.model.getBackData
import org.amper.ridercom.landing.ui.LandingScreenRoot
import org.amper.ridercom.map.ui.create.CreateEventScreenRoot
import org.amper.ridercom.map.ui.current.ActivityScreenRoot
import org.amper.ridercom.messaging.ui.MessagingScreenRoot
import org.amper.ridercom.profile.ui.ProfileScreenRoot

fun NavGraphBuilder.landingNavigation(
    navController: NavController
) {
    navigation<LandingGraph>(
        startDestination = Route.Landing,
    ) {
        composable<Route.Landing> {
            LandingScreenRoot(
                onNavigate = { route ->
                    navController.navigate(route){
                        restoreState = true
                    }
                }
            )
        }

        composable<Route.Profile> {
            ProfileScreenRoot(
                backData = navController.getBackData(),
                onNavigate = { route ->
                navController.navigate(route)
                }
            )
        }

        composable<Route.Event> {
            ActivityScreenRoot(
                backData = navController.getBackData(),
                onNavigate = {route ->
                    navController.navigate(route) {
                        restoreState = true
                    }
                }
            )
        }

        composable<Route.Messaging> {
            MessagingScreenRoot(
                backData = navController.getBackData()
            )
        }

        composable<Route.CreateEvent> {
            CreateEventScreenRoot(
                backData = navController.getBackData()
            )
        }
    }
}