package org.amper.ridercom.app.route

import kotlinx.serialization.Serializable
import org.amper.ridercom.core.domain.model.UIText
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.event_map_label
import ridercom.composeapp.generated.resources.forgot_password_title
import ridercom.composeapp.generated.resources.home_label
import ridercom.composeapp.generated.resources.login_title
import ridercom.composeapp.generated.resources.registration_title

@Serializable
sealed interface Route {

    @Serializable
    data object AuthGraph: Route

    @Serializable
    data object Splash: Route

    @Serializable
    data object Auth: Route
    @Serializable
    data object LandingGraph: Route

    @Serializable
    data object Landing: Route
    @Serializable
    data object Login: Route
    @Serializable
    data object ForgotPassword: Route
    @Serializable
    data object Registration: Route

    @Serializable
    data object Home: Route

    @Serializable
    data object Settings: Route

    @Serializable
    data object Notifications: Route

    @Serializable
    data object Activities: Route
    @Serializable
    data object Profile: Route
    @Serializable
    data object Event: Route
    @Serializable
    data object CreateEvent: Route
    @Serializable
    data object Messaging: Route
}

private val Route.backLabel: UIText? get() = when(this){
    Route.ForgotPassword -> UIText.StringRes(Res.string.forgot_password_title)
    Route.Login -> UIText.StringRes(Res.string.login_title)
    Route.Registration -> UIText.StringRes(Res.string.registration_title)
    Route.Landing -> UIText.StringRes(Res.string.home_label)
    Route.Event -> UIText.StringRes(Res.string.event_map_label)
    else -> null
}

private val backList = listOf(
    Route.Login,
    Route.ForgotPassword,
    Route.Registration,
    Route.Landing,
    Route.Event
).associateBy { it::class.qualifiedName }

fun String.toRouteUiText(): UIText? {
    return backList[this]?.backLabel
}