package org.amper.ridercom.auth.domain

import org.amper.ridercom.app.data.local.AppKeys
import org.amper.ridercom.app.domain.local.AppPreferenceRepository
import org.amper.ridercom.app.domain.local.saveObject
import org.amper.ridercom.auth.data.dto.LoginRequest
import org.amper.ridercom.auth.data.dto.LoginResponseDto
import org.amper.ridercom.auth.data.dto.toRegistrationRequest
import org.amper.ridercom.auth.data.remote.AuthDataSource
import org.amper.ridercom.auth.domain.model.RegistrationDetail
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.Result
import org.amper.ridercom.core.domain.map

class AuthRepo(
    private val appPrefRepo: AppPreferenceRepository,
    private val dataSource: AuthDataSource
): AuthRepository {

    override suspend fun login(username: String, password: String): Result<UserDetail?, DataError> = dataSource
        .login(
            LoginRequest(
                username = username,
                password = password,
            )
        ).map {
            it?.mapLoginResponse()
        }

    override suspend fun register(
        request: RegistrationDetail
    ): Result<Unit?, DataError> = dataSource.register(
            request = request.toRegistrationRequest()
        ).map { }

    override fun refreshToken(token: String): Result<String?, DataError> {
        TODO("Not yet implemented")
    }

    private suspend fun LoginResponseDto.mapLoginResponse(): UserDetail = UserDetail(
        userId = user?.id,
        username = user?.username,
        contactNumber = user?.contactNumber,
        email = user?.email,
        firstName = user?.userInfo?.firstName,
        lastName = user?.userInfo?.lastName,
        address = user?.userInfo?.address,
        dateOfBirth = user?.userInfo?.dateOfBirth,
        profilePic = user?.userInfo?.profilePic
    ).apply {
        token?.let { token -> appPrefRepo.save(AppKeys.USER_TOKEN, token)}
        appPrefRepo.saveObject(AppKeys.USER, this)
    }
}