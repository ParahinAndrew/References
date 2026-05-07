package org.imageni.android.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.imageni.core.components.base.StartScreen
import org.imageni.features.login.navigation.loginGraph
import org.imageni.features.login.presentation.login.LoginScreenDestination
import org.imageni.features.main.navigation.mainGraph
import org.imageni.features.main.presentation.mian.MainScreenDestination
import org.imageni.features.onboarding.presentation.onboarding_screen.OnboardingScreen
import org.imageni.features.onboarding.presentation.onboarding_screen.OnboardingScreenDestination

@Composable
fun AppNavigation(
    startScreen: StartScreen
) {

    val startDestination = when (startScreen) {
        StartScreen.ONBOARDING -> OnboardingScreenDestination
        StartScreen.LOGIN -> LoginScreenDestination
        StartScreen.MAIN -> MainScreenDestination
    }

    val navController = rememberNavController()

    NavHost(
        modifier = Modifier.fillMaxSize(),
        navController = navController,
        startDestination = startDestination,
    ) {

        composable<OnboardingScreenDestination> {
            OnboardingScreen(
                onLogin = {
                    navController.navigate(LoginScreenDestination) {
                        popUpTo(navController.graph.id) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        loginGraph(
            navController = navController,
            onFinished = {
                navController.navigate(MainScreenDestination) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            }
        )

        mainGraph(
            navController = navController,
            onBilling = {

            }
        )


    }

}
