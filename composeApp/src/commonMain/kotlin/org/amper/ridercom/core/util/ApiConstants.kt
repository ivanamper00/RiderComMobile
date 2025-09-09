package org.amper.ridercom.core.util


const val API_VERSION = "/api/v1"

const val APP_BASE_URL = "http://10.0.2.2:8080$API_VERSION"

private const val ACCOUNT = "/account"

const val LOGIN_URL = "$APP_BASE_URL$ACCOUNT/login"
const val REGISTRATION_URL = "$APP_BASE_URL$ACCOUNT/register"

fun getMapsPhotoUrl(name: String, maxWidthPx: Int = 800) = "$APP_BASE_URL/$name?maxWidthPx=$maxWidthPx"