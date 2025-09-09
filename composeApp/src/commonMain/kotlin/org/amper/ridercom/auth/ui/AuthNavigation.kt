package org.amper.ridercom.auth.ui

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.auth.ui.forgotpassword.ForgotPasswordScreenRoot
import org.amper.ridercom.auth.ui.login.LoginScreenRoot
import org.amper.ridercom.auth.ui.registration.RegistrationScreenRoot
import org.amper.ridercom.core.domain.model.getBackData

fun NavGraphBuilder.authNavigation(
    navController: NavController
) {
    navigation<Route.AuthGraph>(
        startDestination = Route.Login
    ) {
        composable<Route.Login> {
            LoginScreenRoot(
                onNavigate = {
                    navController.navigate(it) {
                        if (it is Route.LandingGraph) {
                            popUpTo(Route.Login){
                                inclusive = true
                            }
                        }
                    }
                }
            )
        }
        composable<Route.Registration> {
            RegistrationScreenRoot(
                onNavigate = {
                    navController.navigate(it)
                },
                backData = navController.getBackData()
            )
        }
        composable<Route.ForgotPassword> {
            ForgotPasswordScreenRoot(
                onNavigate = {
                    navController.navigate(it)
                },
                backData = navController.getBackData()
            )
        }
    }
}