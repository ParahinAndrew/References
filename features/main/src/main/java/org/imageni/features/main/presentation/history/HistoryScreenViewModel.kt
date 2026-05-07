package org.imageni.features.main.presentation.history

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.imageni.features.main.presentation.history.mvi.HistoryScreenAction
import org.imageni.features.main.presentation.history.mvi.HistoryScreenSideEffect
import org.imageni.features.main.presentation.history.mvi.HistoryScreenState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class HistoryScreenViewModel @Inject constructor(

): ViewModel(), ContainerHost<HistoryScreenState, HistoryScreenSideEffect> {

    override val container = container<HistoryScreenState, HistoryScreenSideEffect>(HistoryScreenState())


    fun dispatch(action: HistoryScreenAction) {
        when (action) {

        }
    }



}