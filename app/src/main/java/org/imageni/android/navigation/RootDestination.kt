package org.imageni.android.navigation

sealed interface RootDestination {
    data object Onboarding : RootDestination
    data object Login : RootDestination
    data object Main : RootDestination
    data object Billing : RootDestination
}
