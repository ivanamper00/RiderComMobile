package org.amper.ridercom.auth.data.remote

import org.amper.ridercom.auth.data.dto.LoginRequest
import org.amper.ridercom.auth.data.dto.LoginResponseDto
import org.amper.ridercom.auth.data.dto.RegistrationRequest
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.Result

interface AuthDataSource {

    suspend fun login(credentials: LoginRequest): Result<LoginResponseDto?, DataError>

    suspend fun register(request: RegistrationRequest): Result<Unit?, DataError>

}