package org.imageni.features.onboarding.presentation.onboarding_screen.mvi

import androidx.annotation.RawRes
import androidx.annotation.StringRes

data class PageItemState(
    @RawRes val gifRes: Int?,
    @StringRes val titleId: Int,
    @StringRes val descriptionId: Int
)
