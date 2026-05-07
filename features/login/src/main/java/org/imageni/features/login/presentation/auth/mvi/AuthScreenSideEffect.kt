package org.imageni.features.login.presentation.auth.mvi

import androidx.annotation.StringRes

sealed interface AuthScreenSideEffect {

    data object OnNavigateToReg: AuthScreenSideEffect

    data object OnNavigateToLogin: AuthScreenSideEffect
    data object OnNavigateToMain: AuthScreenSideEffect

    data class ShowError(@StringRes val messageId: Int): AuthScreenSideEffect

}