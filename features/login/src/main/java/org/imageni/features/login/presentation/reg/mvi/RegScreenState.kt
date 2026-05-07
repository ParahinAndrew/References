package org.imageni.features.login.presentation.reg.mvi

data class RegScreenState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String = "",
    val isEmailValid: Boolean = false,
    val isPasswordValid: Boolean = false,
) {
    val isFormValid: Boolean
        get() = isEmailValid && isPasswordValid && !isLoading
}
