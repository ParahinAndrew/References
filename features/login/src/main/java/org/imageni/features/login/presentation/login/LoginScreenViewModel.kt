package org.imageni.features.login.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import org.imageni.core.components.R
import org.imageni.features.login.domain.LoginUseCases
import org.imageni.features.login.presentation.auth.mvi.AuthScreenSideEffect
import org.imageni.features.login.presentation.login.mvi.LoginScreenAction
import org.imageni.features.login.presentation.login.mvi.LoginScreenSideEffect
import org.imageni.features.login.presentation.login.mvi.LoginScreenState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import video.ai_generator.android.login.google_auth.UserEmailPassword
import javax.inject.Inject


@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val loginUseCases: LoginUseCases
): ViewModel(), ContainerHost<LoginScreenState, LoginScreenSideEffect> {

    private val ceh = CoroutineExceptionHandler { _, exc ->
        intent {
            reduce {
                state.copy(isLoading = false, error = exc.message ?: "")
            }
        }
    }

    override val container = container<LoginScreenState, LoginScreenSideEffect>(LoginScreenState())


    fun dispatch(action: LoginScreenAction) {
        when(action){
            is LoginScreenAction.OnNavigateToReg -> navigateToReg()
            is LoginScreenAction.OnNavigateToAuth -> navigateToAuth()
            is LoginScreenAction.LoginWithGoogle -> loginGoogle()
            is LoginScreenAction.GoogleAuthSuccess -> startAuthenticate(action.user)
            is LoginScreenAction.GoogleAuthError -> showGoogleAuthError()
        }
    }
    private fun loginGoogle() = intent {

        postSideEffect(LoginScreenSideEffect.ShowGoogleBottomSheet)
    }

    private fun startAuthenticate(user: UserEmailPassword) = intent {

        viewModelScope.launch(ceh) {
            reduce { state.copy(isLoading = true) }

            loginUseCases.authenticate(user.email, user.password)
                .onSuccess {
                    if (it.code == 200) {
                        loginUseCases.setNewStartScreen()
                        postSideEffect(LoginScreenSideEffect.OnNavigateToMain)
                    } else {
                        reduce { state.copy(isLoading = false) }
                        postSideEffect(LoginScreenSideEffect.ShowError(R.string.error_error))
                    }
                }
                .onFailure {
                    reduce { state.copy(isLoading = false) }
                    postSideEffect(LoginScreenSideEffect.ShowError(R.string.error_error))
                }
        }

    }

    private fun showGoogleAuthError() = intent {
        postSideEffect(LoginScreenSideEffect.ShowError(R.string.error_error))
    }

    private fun navigateToReg() = intent {
        postSideEffect(LoginScreenSideEffect.OnNavigateToReg)
    }

    private fun navigateToAuth() = intent {
        postSideEffect(LoginScreenSideEffect.OnNavigateToAuth)
    }

}