package org.amper.ridercom.core.domain

import org.amper.ridercom.core.domain.model.UIText
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.disk_full_error
import ridercom.composeapp.generated.resources.no_internet_error
import ridercom.composeapp.generated.resources.request_timeout_error
import ridercom.composeapp.generated.resources.serialization_error
import ridercom.composeapp.generated.resources.server_error
import ridercom.composeapp.generated.resources.too_many_request_error
import ridercom.composeapp.generated.resources.unauthorized_error
import ridercom.composeapp.generated.resources.unknown_error

sealed interface DataError : Error {
    enum class Remote : DataError {
        UNAUTHORIZED,
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        SERVER,
        SERIALIZATION,
        UNKNOWN
    }

    enum class Local : DataError {
        DISK_FULL,
        UNKNOWN
    }
}

fun DataError.toUiText(): UIText {
    return when(this){
        DataError.Local.DISK_FULL -> UIText.StringRes(Res.string.disk_full_error)
        DataError.Local.UNKNOWN -> UIText.StringRes(Res.string.unknown_error)
        DataError.Remote.UNAUTHORIZED -> UIText.StringRes(Res.string.unauthorized_error)
        DataError.Remote.REQUEST_TIMEOUT ->  UIText.StringRes(Res.string.request_timeout_error)
        DataError.Remote.TOO_MANY_REQUESTS ->  UIText.StringRes(Res.string.too_many_request_error)
        DataError.Remote.NO_INTERNET ->  UIText.StringRes(Res.string.no_internet_error)
        DataError.Remote.SERVER ->  UIText.StringRes(Res.string.server_error)
        DataError.Remote.SERIALIZATION ->  UIText.StringRes(Res.string.serialization_error)
        DataError.Remote.UNKNOWN ->  UIText.StringRes(Res.string.unknown_error)
    }
}