package org.imageni.features.login.presentation.auth.mvi

interface AuthScreenAction {

    data object OnNavigateToReg: AuthScreenAction

    data object OnNavigateToLogin : AuthScreenAction

    data class EmailChanged(val value: String) : AuthScreenAction
    data class PasswordChanged(val value: String) : AuthScreenAction

    data object StartRegistration : AuthScreenAction

}