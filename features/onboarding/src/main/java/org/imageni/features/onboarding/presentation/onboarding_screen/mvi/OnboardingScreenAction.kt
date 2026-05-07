package org.imageni.features.onboarding.presentation.onboarding_screen.mvi

sealed interface OnboardingScreenAction {

    object OnNext : OnboardingScreenAction
    object OnPrevious : OnboardingScreenAction
    data class OnPageChanged(val page: Int) : OnboardingScreenAction

}