package org.amper.ridercom.auth.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.amper.ridercom.auth.data.dto.LoginRequest
import org.amper.ridercom.auth.data.dto.LoginResponseDto
import org.amper.ridercom.auth.data.dto.RegistrationRequest
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.Result
import org.amper.ridercom.core.util.LOGIN_URL
import org.amper.ridercom.core.util.REGISTRATION_URL
import org.amper.ridercom.core.util.extension.safeCall

class KtorAuthDataSource(
    private val client: HttpClient
): AuthDataSource {

    override suspend fun login(credentials: LoginRequest): Result<LoginResponseDto?, DataError> = safeCall {
        client.post(
            urlString = LOGIN_URL
        ) {
            header(
                key = "Content-Type",
                value = "application/json"
            )
            setBody(credentials)
        }
    }

    override suspend fun register(request: RegistrationRequest): Result<Unit?, DataError> = safeCall {
        client.post(
            urlString = REGISTRATION_URL
        ) {
            header(
                key = "Content-Type",
                value = "application/json"
            )
            setBody(request)
        }
    }
}