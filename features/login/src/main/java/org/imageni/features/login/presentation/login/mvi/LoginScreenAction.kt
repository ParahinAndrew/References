package org.imageni.features.login.presentation.login.mvi

import video.ai_generator.android.login.google_auth.UserEmailPassword

interface LoginScreenAction {

    data object OnNavigateToAuth: LoginScreenAction
    data object OnNavigateToReg: LoginScreenAction
    data object LoginWithGoogle: LoginScreenAction
    data class GoogleAuthSuccess(val user: UserEmailPassword) : LoginScreenAction
    object GoogleAuthError : LoginScreenAction

}