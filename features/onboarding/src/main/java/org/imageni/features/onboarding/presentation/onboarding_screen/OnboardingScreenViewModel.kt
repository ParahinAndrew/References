package org.imageni.features.onboarding.presentation.onboarding_screen

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.imageni.features.onboarding.R
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenAction
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenSideEffect
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenState
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.PageItemState
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject
import org.imageni.core.components.R as CoreR


@HiltViewModel
class OnboardingScreenViewModel @Inject constructor() :
    ViewModel(),
    ContainerHost<OnboardingScreenState, OnboardingScreenSideEffect> {

    override val container = container<OnboardingScreenState, OnboardingScreenSideEffect>(
        initialState = OnboardingScreenState(
            pages = listOf(
                PageItemState(
                    R.raw.onboarding_second_screen,
                    CoreR.string.onboarding_title_2,
                    CoreR.string.onboarding_desc_2
                ),
                PageItemState(
                    R.raw.onboarding_third_screen,
                    CoreR.string.onboarding_title_3,
                    CoreR.string.onboarding_desc_3
                )
            )
        )
    )

    fun dispatch(action: OnboardingScreenAction) = intent {
        when (action) {
            OnboardingScreenAction.OnNext -> {
                val nextPage = state.currentPage + 1
                if (nextPage < state.pages.size) {
                    reduce { state.copy(currentPage = nextPage) }
                } else {
                    postSideEffect(OnboardingScreenSideEffect.OnNavigateToLogin)
                }
            }

            OnboardingScreenAction.OnPrevious -> {
                val prevPage = state.currentPage - 1
                if (prevPage >= 0) {
                    reduce { state.copy(currentPage = prevPage) }
                }
            }

            is OnboardingScreenAction.OnPageChanged -> {
                reduce { state.copy(currentPage = action.page) }
            }
        }
    }
}
