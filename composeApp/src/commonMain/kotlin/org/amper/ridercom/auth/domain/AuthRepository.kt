package org.amper.ridercom.auth.domain

import org.amper.ridercom.auth.domain.model.RegistrationDetail
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.Result

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<UserDetail?, DataError>

    suspend fun register(request: RegistrationDetail): Result<Unit?, DataError>
    fun refreshToken(token: String): Result<String?, DataError>

}