package org.imageni.features.main.presentation.mian.mvi

import org.imageni.core.components.base.GenerateTools

interface MainScreenAction {

    data object NavigateOnHistory: MainScreenAction

    data object NavigateOnProfile: MainScreenAction

    data object AddFromGallery: MainScreenAction
    data object AddFromCamera: MainScreenAction

    data class OnVariant(val variantId: GenerateTools): MainScreenAction

}