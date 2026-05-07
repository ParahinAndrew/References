package org.imageni.features.login.presentation.reg

import android.annotation.SuppressLint
import android.content.res.Configuration
import android.util.Log.v
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.serialization.Serializable
import org.imageni.core.components.R
import org.imageni.core.components.ui.components.AppTextField
import org.imageni.core.components.ui.components.MainGradientButton
import org.imageni.core.components.ui.components.MainIcon
import org.imageni.core.components.ui.components.TopBarWithBackAndTitle
import org.imageni.core.components.ui.theme.ImageniGradient
import org.imageni.core.components.ui.theme.ImageniTheme
import org.imageni.features.login.presentation.reg.mvi.RegScreenAction
import org.imageni.features.login.presentation.reg.mvi.RegScreenSideEffect
import org.imageni.features.login.presentation.reg.mvi.RegScreenState
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Serializable
data object RegScreenDestination

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun RegScreen(
    onLogin: () -> Unit,
    onAuth: () -> Unit,
    onFinish: () -> Unit,
    viewModel: RegScreenViewModel = hiltViewModel()
) {

    val state by viewModel.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->

            when (effect) {

                RegScreenSideEffect.OnNavigateToAuth -> {
                    onAuth()
                }

                RegScreenSideEffect.OnNavigateToLogin -> {
                    onLogin()
                }

                RegScreenSideEffect.OnNavigateToMain -> {
                    onFinish()
                }

                is RegScreenSideEffect.ShowError -> {
                    snackbarHostState.showSnackbar(
                        message = context.getString(effect.messageId)
                    )
                }
            }
        }
    }

    viewModel.collectSideEffect { effect ->
        when (effect) {
            RegScreenSideEffect.OnNavigateToAuth -> onAuth()
            RegScreenSideEffect.OnNavigateToLogin -> onLogin()
            RegScreenSideEffect.OnNavigateToMain -> onFinish()
            is RegScreenSideEffect.ShowError -> {
                snackbarHostState.showSnackbar(
                    message = context.getString(effect.messageId)
                )
            }
        }
    }

    RegScreenContent(
        modifier = Modifier
            .fillMaxSize(),
        state = state,
        action = viewModel::dispatch,
        snackbarHostState
    )

}

@Composable
fun RegScreenContent(
    modifier: Modifier,
    state: RegScreenState,
    action: (RegScreenAction) -> Unit,
    snackbarHostState: SnackbarHostState
) {

    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            TopBarWithBackAndTitle(
                title = stringResource(R.string.reg_screen_title),
                onBackClick = {
                    action(RegScreenAction.OnNavigateToBack)
                },
                modifier = Modifier.padding(top = 20.dp)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = stringResource(R.string.reg_screen_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Email
            AppTextField(
                value = state.email,
                onValueChange = { action(RegScreenAction.EmailChanged(it)) },
                placeholder = stringResource(R.string.reg_screen_email_placeholder),
                keyboardType = KeyboardType.Email
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Password
            AppTextField(
                value = state.password,
                onValueChange = { action(RegScreenAction.PasswordChanged(it)) },
                placeholder = stringResource(R.string.reg_screen_password_placeholder),
                keyboardType = KeyboardType.Password,
                trailingIcon = {
                    MainIcon(
                        resId = R.drawable.ic_eye_close_18,
                        size = 18.dp,
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
                    )
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            MainGradientButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.reg_screen_register_button),
                onClick = { action(RegScreenAction.StartRegistration) },
                isEnabled = state.isFormValid
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.reg_screen_already_have_account),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = stringResource(R.string.reg_screen_login),
                    style = MaterialTheme.typography.bodyMedium.copy(brush = ImageniGradient.Primary),
                    modifier = Modifier.clickable { action(RegScreenAction.OnNavigateToAuth) }
                )
            }
        }
    }
}


@Preview(
    name = "Reg Screen Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
fun RegScreenDarkPreview() {
    ImageniTheme(darkTheme = true) {
        RegScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = RegScreenState().copy(isEmailValid = true, isPasswordValid = true),
            action = {},
            SnackbarHostState()
        )
    }
}


@Preview(
    name = "Reg Screen Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Composable
fun RegScreenLightPreview() {
    ImageniTheme(darkTheme = false) {
        RegScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = RegScreenState().copy(isEmailValid = true, isPasswordValid = true),
            action = {},
            SnackbarHostState()
        )
    }
}

