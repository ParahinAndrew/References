package org.imageni.features.login.presentation.reg

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch
import org.imageni.core.components.R
import org.imageni.core.components.base.isValidEmail
import org.imageni.core.components.base.isValidPassword
import org.imageni.core.data.onFailure
import org.imageni.core.data.onSuccess
import org.imageni.features.login.domain.LoginUseCases
import org.imageni.features.login.presentation.auth.mvi.AuthScreenSideEffect
import org.imageni.features.login.presentation.reg.mvi.RegScreenAction
import org.imageni.features.login.presentation.reg.mvi.RegScreenSideEffect
import org.imageni.features.login.presentation.reg.mvi.RegScreenState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class RegScreenViewModel @Inject constructor(
    private val loginUseCases: LoginUseCases
) : ViewModel(), ContainerHost<RegScreenState, RegScreenSideEffect> {

    private val ceh = CoroutineExceptionHandler { _, exc ->
        intent {
            reduce {
                state.copy(isLoading = false, error = exc.message ?: "")
            }
        }
    }

    override val container = container<RegScreenState, RegScreenSideEffect>(RegScreenState())

    fun dispatch(action: RegScreenAction) {
        when (action) {
            is RegScreenAction.EmailChanged -> onEmailChanged(action.value)
            is RegScreenAction.PasswordChanged -> onPasswordChanged(action.value)
            RegScreenAction.StartRegistration -> startRegistration()
            RegScreenAction.OnNavigateToAuth -> navigateToAuth()
            RegScreenAction.OnNavigateToBack -> navigateToBack()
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

    private fun startRegistration() = intent {
        viewModelScope.launch(ceh) {
            reduce { state.copy(isLoading = true) }

            loginUseCases.registration(state.email, state.password)
                .onSuccess {
                    if (it.code == 200) {
                        loginUseCases.setNewStartScreen()
                        postSideEffect(RegScreenSideEffect.OnNavigateToMain)
                    } else {
                        reduce { state.copy(isLoading = false) }
                        postSideEffect(RegScreenSideEffect.ShowError(R.string.error_error))
                    }
                }
                .onFailure {
                    reduce { state.copy(isLoading = false) }
                    postSideEffect(RegScreenSideEffect.ShowError(R.string.error_error))
                }
        }
    }

    private fun navigateToAuth() = intent {
        postSideEffect(RegScreenSideEffect.OnNavigateToAuth)
    }

    private fun navigateToBack() = intent {
        postSideEffect(RegScreenSideEffect.OnNavigateToLogin)
    }

}