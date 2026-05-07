package org.imageni.features.main.presentation.history.mvi

sealed interface HistoryScreenSideEffect {

    data object OnNavigateToHistory: HistoryScreenSideEffect

    data object OnNavigateToProfile: HistoryScreenSideEffect

    data object OnNavigateToGenerate: HistoryScreenSideEffect

}