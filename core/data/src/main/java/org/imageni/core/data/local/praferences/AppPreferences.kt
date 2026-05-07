package org.imageni.core.data.local.praferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.imageni.core.components.base.StartScreen
import javax.inject.Inject

class AppPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    companion object {

        private val CURRENT_START_SCREEN = stringPreferencesKey("current_start_screen")

        private val EMAIL_KEY = stringPreferencesKey("user_email")
        private val PASSWORD_KEY = stringPreferencesKey("user_password")
        private val SUB_TIME_KEY = intPreferencesKey("sub_time")
        private val SUB_TOKENS_KEY = intPreferencesKey("sub_tokens")
        private val HAVE_HISTORY = booleanPreferencesKey("have_history")
        private val IS_NEED_RATING_KEY = booleanPreferencesKey("is_need_rating")
    }


    suspend fun setNewStartScreen(newStartScreen: StartScreen) {
        dataStore.edit { preferences ->
            preferences[CURRENT_START_SCREEN] = newStartScreen.name
        }
    }

    suspend fun getStartScreen(): StartScreen {
        val screenName = dataStore.data.first()[CURRENT_START_SCREEN]
        return if (screenName != null) {
            try {
                StartScreen.valueOf(screenName)
            } catch (e: IllegalArgumentException) {
                StartScreen.ONBOARDING
            }
        } else {
            StartScreen.ONBOARDING
        }
    }

    suspend fun saveEmail(email: String) {
        dataStore.edit { preferences ->
            preferences[EMAIL_KEY] = email
        }
    }

    val emailFlowDataStore: Flow<String> = dataStore.data
        .map { preferences ->
            preferences[EMAIL_KEY] ?: ""
        }

    // Получение email синхронно
    suspend fun getEmail(): String {
        return dataStore.data.first()[EMAIL_KEY] ?: ""
    }



    suspend fun savePassword(password: String) {
        dataStore.edit { preferences ->
            preferences[PASSWORD_KEY] = password
        }
    }

    val passwordFlowDataStore: Flow<String> = dataStore.data
        .map { preferences ->
            preferences[PASSWORD_KEY] ?: ""
        }


    // Получение password синхронно (для случаев, когда нельзя использовать Flow)
    suspend fun getPassword(): String {
        return dataStore.data.first()[PASSWORD_KEY] ?: ""
    }


    suspend fun saveSubTime(subTime: Int) {
        dataStore.edit { preferences ->
            preferences[SUB_TIME_KEY] = subTime
        }
    }

    val subTimeFlowDataStore: Flow<Int> = dataStore.data
        .map { preferences ->
            preferences[SUB_TIME_KEY] ?: 0
        }


    // Получение subTime синхронно (для случаев, когда нельзя использовать Flow)
    suspend fun getSubTime(): Int {
        return dataStore.data.first()[SUB_TIME_KEY] ?: 0
    }


    suspend fun saveTokens(tokens: Int) {
        dataStore.edit { preferences ->
            preferences[SUB_TOKENS_KEY] = tokens
        }
    }

    val tokensFlow: Flow<Int> = dataStore.data
        .map { preferences ->
            preferences[SUB_TOKENS_KEY] ?: 0
        }

    suspend fun getTokens(): Int {
        return dataStore.data.first()[SUB_TOKENS_KEY] ?: 0
    }


    suspend fun setSubTokens(newTokens: Int) {
        dataStore.edit { preferences ->
            preferences[SUB_TOKENS_KEY] = newTokens
        }
    }

    suspend fun getSubTokens(): Int = dataStore.data.first()[SUB_TOKENS_KEY] ?: 0

    val flowSubTokens: Flow<Int> = dataStore.data.map { preferences -> preferences[SUB_TOKENS_KEY] ?: 0 }


    suspend fun setHaveHistory(isHave: Boolean) {
        dataStore.edit { preferences ->
            preferences[HAVE_HISTORY] = isHave
        }
    }

    suspend fun getHaveHistory(): Boolean {
        return dataStore.data.first()[HAVE_HISTORY] ?: false
    }

    val haveHistoryFlow: Flow<Boolean> = dataStore.data
        .map { preferences ->
            preferences[HAVE_HISTORY] ?: false
        }
        .distinctUntilChanged()


    suspend fun updateIsNeedRating(isNeedRating: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_NEED_RATING_KEY] = isNeedRating
        }
    }

    // Получение значения как Flow (рекомендуемый способ)
    val isNeedRatingFlow: Flow<Boolean> = dataStore.data
        .map { preferences ->
            // Указываем значение по умолчанию true, если ключ отсутствует
            preferences[IS_NEED_RATING_KEY] ?: true
        }
        .distinctUntilChanged() // Опционально: если хотите получать обновления только при изменении значения

    suspend fun getIsNeedRating(): Boolean {
        return dataStore.data.first()[IS_NEED_RATING_KEY] ?: true
    }



    suspend fun clearDataStore() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }

}