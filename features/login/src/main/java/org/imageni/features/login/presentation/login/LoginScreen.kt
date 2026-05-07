package org.imageni.features.login.presentation.login

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.serialization.Serializable
import org.imageni.core.components.ui.components.AppIconButton
import org.imageni.core.components.ui.theme.ImageniGradient
import org.imageni.core.components.ui.theme.ImageniTheme
import org.imageni.features.login.R
import org.imageni.features.login.presentation.login.google.GoogleAuthenticate
import org.imageni.core.components.R as CoreR
import org.imageni.features.login.presentation.login.mvi.LoginScreenAction
import org.imageni.features.login.presentation.login.mvi.LoginScreenSideEffect
import org.imageni.features.login.presentation.login.mvi.LoginScreenState
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Serializable
data object LoginScreenDestination

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun LoginScreen(
    onAuth: () -> Unit,
    onReg: () -> Unit,
    onFinish: () -> Unit,
    viewModel: LoginScreenViewModel = hiltViewModel()
) {

    val state by viewModel.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    viewModel.collectSideEffect { effect ->
        when (effect) {
            LoginScreenSideEffect.OnNavigateToAuth -> onAuth()
            LoginScreenSideEffect.OnNavigateToReg -> onReg()
            LoginScreenSideEffect.OnNavigateToMain -> onFinish()
            LoginScreenSideEffect.ShowGoogleBottomSheet -> {
                GoogleAuthenticate(
                    context = context,
                    onSuccess = { user ->
                        viewModel.dispatch(LoginScreenAction.GoogleAuthSuccess(user))
                    },
                    onError = {
                        viewModel.dispatch(LoginScreenAction.GoogleAuthError)
                    }
                ).startAuthentication()
            }
            is LoginScreenSideEffect.ShowError -> {
                snackbarHostState.showSnackbar(
                    message = context.getString(effect.messageId)
                )
            }
        }
    }

    LoginScreenContent(
        modifier = Modifier
            .fillMaxSize(),
        state = state,
        action = viewModel::dispatch,
        snackbarHostState
    )

}

@Composable
fun LoginScreenContent(
    modifier: Modifier,
    state: LoginScreenState,
    action: (LoginScreenAction) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(124.dp))

            Text(
                text = stringResource(CoreR.string.login_screen_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(28.dp))

            AppIconButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(brush = ImageniGradient.Primary),
                text = stringResource(CoreR.string.login_with_email),
                startIcon = {
                    Icon(
                        modifier = Modifier.padding(end = 8.dp),
                        painter = painterResource(R.drawable.ic_email_24),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.background
                    )
                },
                onClick = { action(LoginScreenAction.OnNavigateToReg) }
            )

            Spacer(Modifier.height(8.dp))

            AppIconButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(brush = ImageniGradient.Primary),
                text = stringResource(CoreR.string.login_with_google),
                startIcon = {
                    Image(
                        modifier = Modifier.padding(end = 8.dp),
                        painter = painterResource(R.drawable.ic_google_24),
                        contentDescription = null
                    )
                },
                onClick = { action(LoginScreenAction.LoginWithGoogle) }
            )

            Spacer(Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(CoreR.string.already_have_account),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.width(16.dp))

                Text(
                    text = stringResource(CoreR.string.login),
                    style = MaterialTheme.typography.bodyMedium.copy(brush = ImageniGradient.Primary),
                    modifier = Modifier.clickable {
                        action(LoginScreenAction.OnNavigateToAuth)
                    }
                )
            }
        }
    }
}



@Preview(
    name = "Login Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    showSystemUi = true
)
@Composable
fun LoginScreenDarkPreview() {
    ImageniTheme(darkTheme = true) {
        LoginScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = LoginScreenState(),
            action = {},
            SnackbarHostState()
        )
    }
}


@Preview(
    name = "Login Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true,
    showSystemUi = true
)
@Composable
fun LoginScreenLightPreview() {
    ImageniTheme(darkTheme = false) {
        LoginScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = LoginScreenState(),
            action = {},
            SnackbarHostState()
        )
    }
}
