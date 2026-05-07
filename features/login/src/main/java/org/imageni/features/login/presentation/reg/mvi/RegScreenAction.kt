package org.imageni.features.login.presentation.reg.mvi

sealed interface RegScreenAction {

    data object OnNavigateToBack : RegScreenAction
    data object OnNavigateToAuth : RegScreenAction

    data class EmailChanged(val value: String) : RegScreenAction
    data class PasswordChanged(val value: String) : RegScreenAction

    data object StartRegistration : RegScreenAction
}
