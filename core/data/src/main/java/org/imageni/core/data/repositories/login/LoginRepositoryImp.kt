package org.imageni.core.data.repositories.login

import io.ktor.client.call.body
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.imageni.core.data.network.main_api.login.LoginApi
import org.imageni.core.data.network.main_api.login.dto.authenticate.AuthenticateResponse
import org.imageni.core.data.network.main_api.login.dto.registration.RegistrationResponse
import javax.inject.Inject

class LoginRepositoryImp @Inject constructor(
    private val loginApi: LoginApi
): LoginRepository {

    override suspend fun registration(
        email: String,
        password: String
    ): Result<RegistrationResponse> = withContext(Dispatchers.IO) {
        try {
            val response = loginApi.registration(email = email, password = password)

            if (response.status.isSuccess()) {
                return@withContext Result.success(response.body<RegistrationResponse>())
            } else {
                return@withContext Result.failure(Exception(response.body<RegistrationResponse>().msg))
            }

        } catch (e: Exception) {
            return@withContext Result.failure(Exception(e.message.orEmpty()))
        }
    }

    override suspend fun authenticate(
        email: String,
        password: String
    ): Result<AuthenticateResponse> = withContext(Dispatchers.IO) {
        try {
            val response = loginApi.authenticate(email = email, password = password)

            if (response.status.isSuccess()) {
                return@withContext Result.success(response.body<AuthenticateResponse>())
            } else {
                return@withContext Result.failure(Exception(response.body<AuthenticateResponse>().msg))
            }

        } catch (e: Exception) {
            return@withContext Result.failure(Exception(e.message.orEmpty()))
        }
    }

}