package org.imageni.features.login.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch
import org.imageni.core.components.R
import org.imageni.core.components.base.isValidEmail
import org.imageni.core.components.base.isValidPassword
import org.imageni.features.login.domain.LoginUseCases
import org.imageni.features.login.presentation.auth.mvi.AuthScreenAction
import org.imageni.features.login.presentation.auth.mvi.AuthScreenSideEffect
import org.imageni.features.login.presentation.auth.mvi.AuthScreenState
import org.imageni.features.login.presentation.reg.mvi.RegScreenSideEffect
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class AuthScreenViewModel @Inject constructor(
    private val loginUseCases: LoginUseCases
) : ViewModel(), ContainerHost<AuthScreenState, AuthScreenSideEffect> {

    private val ceh = CoroutineExceptionHandler { _, exc ->
        intent {
            reduce {
                state.copy(isLoading = false, error = exc.message ?: "")
            }
        }
    }

    override val container = container<AuthScreenState, AuthScreenSideEffect>(AuthScreenState())


    fun dispatch(action: AuthScreenAction) {
        when (action) {
            is AuthScreenAction.EmailChanged -> onEmailChanged(action.value)
            is AuthScreenAction.PasswordChanged -> onPasswordChanged(action.value)
            AuthScreenAction.StartRegistration -> startAuthenticate()
            AuthScreenAction.OnNavigateToReg -> navigateToReg()
            AuthScreenAction.OnNavigateToLogin -> navigateToBack()
        }
    }

    private fun onEmailChanged(value: String) = intent {
        reduce {
            state.copy(
                email = value,
                isEmailValid = value.isValidEmail()
            )
        }
    }

    private fun onPasswordChanged(value: String) = intent {
        reduce {
            state.copy(
                password = value,
                isPasswordValid = value.isValidPassword()
            )
        }
    }

    private fun startAuthenticate() = intent {

        viewModelScope.launch(ceh) {
            reduce { state.copy(isLoading = true) }

            loginUseCases.authenticate(state.email, state.password)
                .onSuccess {
                    if (it.code == 200) {
                        loginUseCases.setNewStartScreen()
                        postSideEffect(AuthScreenSideEffect.OnNavigateToMain)
                    } else {
                        reduce { state.copy(isLoading = false) }
                        postSideEffect(AuthScreenSideEffect.ShowError(R.string.error_error))
                    }
                }
                .onFailure {
                    reduce { state.copy(isLoading = false) }
                    postSideEffect(AuthScreenSideEffect.ShowError(R.string.error_error))
                }
        }

        /*if (!state.isFormValid) return@intent

        reduce { state.copy(isLoading = true) }

        // TODO: авторизация
        // delay(1000)

        reduce { state.copy(isLoading = false) }
        postSideEffect(AuthScreenSideEffect.OnNavigateToMain)*/
    }


    private fun navigateToReg() = intent {
        postSideEffect(AuthScreenSideEffect.OnNavigateToReg)
    }

    private fun navigateToBack() = intent {
        postSideEffect(AuthScreenSideEffect.OnNavigateToLogin)
    }


}