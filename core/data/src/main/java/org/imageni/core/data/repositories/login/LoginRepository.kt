package org.imageni.core.data.repositories.login

import org.imageni.core.data.network.main_api.login.dto.authenticate.AuthenticateResponse
import org.imageni.core.data.network.main_api.login.dto.registration.RegistrationResponse

interface LoginRepository {

    suspend fun registration(email: String, password: String): Result<RegistrationResponse>

    suspend fun authenticate(email: String, password: String): Result<AuthenticateResponse>

}