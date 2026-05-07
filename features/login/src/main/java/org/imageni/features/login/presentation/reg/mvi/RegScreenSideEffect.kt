package org.imageni.features.login.presentation.reg.mvi

import androidx.annotation.StringRes

sealed interface RegScreenSideEffect {

    data object OnNavigateToAuth: RegScreenSideEffect
    data object OnNavigateToLogin: RegScreenSideEffect
    data object OnNavigateToMain: RegScreenSideEffect

    data class ShowError(@StringRes val messageId: Int): RegScreenSideEffect

}