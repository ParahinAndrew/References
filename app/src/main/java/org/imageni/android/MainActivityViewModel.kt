package org.imageni.android

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.imageni.core.data.local.praferences.AppPreferences
import javax.inject.Inject


@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val appPreferences: AppPreferences
): ViewModel() {

    suspend fun getStartScreen() = appPreferences.getStartScreen()


}