package org.imageni.features.login.presentation.login.mvi

import androidx.annotation.StringRes

sealed interface LoginScreenSideEffect {

    data object OnNavigateToAuth: LoginScreenSideEffect
    data object OnNavigateToReg: LoginScreenSideEffect
    data object OnNavigateToMain: LoginScreenSideEffect

    data object ShowGoogleBottomSheet: LoginScreenSideEffect

    data class ShowError(@StringRes val messageId: Int): LoginScreenSideEffect

}