package org.imageni.features.onboarding.presentation.onboarding_screen.mvi

sealed interface OnboardingScreenSideEffect {

    data object OnNavigateToLogin: OnboardingScreenSideEffect

}