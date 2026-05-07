package org.imageni.features.main.presentation.mian.mvi

sealed interface MainScreenSideEffect {

    data object OnNavigateToHistory: MainScreenSideEffect

    data object OnNavigateToProfile: MainScreenSideEffect

    data object OnNavigateToGenerate: MainScreenSideEffect

}