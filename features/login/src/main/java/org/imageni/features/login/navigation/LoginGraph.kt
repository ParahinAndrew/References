package org.imageni.features.login.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import org.imageni.features.login.presentation.auth.AuthScreen
import org.imageni.features.login.presentation.auth.AuthScreenDestination
import org.imageni.features.login.presentation.login.LoginScreen
import org.imageni.features.login.presentation.login.LoginScreenDestination
import org.imageni.features.login.presentation.reg.RegScreen
import org.imageni.features.login.presentation.reg.RegScreenDestination


fun NavGraphBuilder.loginGraph (
    navController: NavController,
    onFinished: () -> Unit
) {

    composable<LoginScreenDestination> {
        LoginScreen(
            onReg = {
                navController.navigate(RegScreenDestination)
            },
            onAuth = {
                navController.navigate(AuthScreenDestination)
            },
            onFinish = {
                onFinished()
            }
        )
    }

    composable<AuthScreenDestination> {
        AuthScreen(
            onLogin = {
                navController.navigate(LoginScreenDestination) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            },
            onReg = { navController.navigate(RegScreenDestination) },
            onFinish = { onFinished() }
        )
    }

    composable<RegScreenDestination> {
        RegScreen(
            onLogin = {
                navController.navigate(LoginScreenDestination) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            },
            onAuth = { navController.navigate(AuthScreenDestination) },
            onFinish = { onFinished() }
        )
    }

}