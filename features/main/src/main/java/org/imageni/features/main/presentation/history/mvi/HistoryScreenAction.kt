package org.imageni.features.main.presentation.history.mvi

interface HistoryScreenAction {

    data object NavigateOnHistory: HistoryScreenAction

    data object NavigateOnProfile: HistoryScreenAction

}