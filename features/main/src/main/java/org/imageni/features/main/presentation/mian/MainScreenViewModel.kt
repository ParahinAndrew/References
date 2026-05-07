package org.imageni.features.main.presentation.mian

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.imageni.features.main.presentation.mian.mvi.MainScreenAction
import org.imageni.features.main.presentation.mian.mvi.MainScreenSideEffect
import org.imageni.features.main.presentation.mian.mvi.MainScreenState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(

): ViewModel(), ContainerHost<MainScreenState, MainScreenSideEffect> {

    override val container = container<MainScreenState, MainScreenSideEffect>(MainScreenState())


    fun dispatch(action: MainScreenAction) {
        when (action) {

        }
    }



}