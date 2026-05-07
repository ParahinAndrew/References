package org.imageni.features.main.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import org.imageni.features.main.presentation.history.HistoryScreen
import org.imageni.features.main.presentation.history.HistoryScreenDestination
import org.imageni.features.main.presentation.mian.MainScreen
import org.imageni.features.main.presentation.mian.MainScreenDestination

fun NavGraphBuilder.mainGraph(
    navController: NavController,
    onBilling: () -> Unit
) {

    composable<MainScreenDestination> {
        MainScreen(
            onProfile = {

            },
            onHistory = {
                navController.navigate(HistoryScreenDestination)
            },
            onGenerate = {

            }
        )
    }

    composable<HistoryScreenDestination> {
        HistoryScreen(
            onProfile = {

            },
            onHistory = {

            },
            onGenerate = {

            }
        )
    }


}