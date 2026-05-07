package org.imageni.features.login.presentation.login.mvi

data class LoginScreenState(
    val isLoading: Boolean = false,
    val error: String = "",
)
