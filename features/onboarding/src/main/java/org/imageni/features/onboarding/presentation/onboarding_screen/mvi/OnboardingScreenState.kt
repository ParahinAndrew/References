package org.imageni.features.onboarding.presentation.onboarding_screen.mvi

data class OnboardingScreenState(
    val pages: List<PageItemState>,
    val currentPage: Int = 0
)
