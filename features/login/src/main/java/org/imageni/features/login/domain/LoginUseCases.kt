package org.imageni.features.login.domain

import org.imageni.core.components.base.StartScreen
import org.imageni.core.data.local.praferences.AppPreferences
import org.imageni.core.data.repositories.login.LoginRepository
import javax.inject.Inject


class LoginUseCases @Inject constructor(
    private val loginRepository: LoginRepository,
    private val appPreferences: AppPreferences
) {

    suspend fun registration(email: String, password: String) =
        loginRepository.registration(email, password)

    suspend fun authenticate(email: String, password: String) =
        loginRepository.authenticate(email, password)

    suspend fun setNewStartScreen() {
        appPreferences.setNewStartScreen(StartScreen.MAIN)
    }

}