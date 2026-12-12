package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dimoPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "dimo_user_preferences"
)

data class UserPreferences(
    val hasCompletedIntro: Boolean = false,
    val selectedLanguageCode: String = "en",
    val nickname: String = "زبان‌آموز دیمو",
    val avatarIndex: Int = 0,
    val isDarkTheme: Boolean = true,
    val soundEnabled: Boolean = true,
    val ttsSpeechRate: Float = 0.92f,
    val dailyGoalXp: Int = 50,
    val lastRoute: String = "home"
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val HAS_COMPLETED_INTRO = booleanPreferencesKey("has_completed_intro")
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language_code")
        val NICKNAME = stringPreferencesKey("nickname")
        val AVATAR_INDEX = intPreferencesKey("avatar_index")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val TTS_SPEECH_RATE = floatPreferencesKey("tts_speech_rate")
        val DAILY_GOAL_XP = intPreferencesKey("daily_goal_xp")
        val LAST_ROUTE = stringPreferencesKey("last_route")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dimoPrefsDataStore.data.map { prefs ->
        UserPreferences(
            hasCompletedIntro = prefs[Keys.HAS_COMPLETED_INTRO] ?: false,
            selectedLanguageCode = prefs[Keys.SELECTED_LANGUAGE] ?: "en",
            nickname = prefs[Keys.NICKNAME] ?: "زبان‌آموز دیمو",
            avatarIndex = prefs[Keys.AVATAR_INDEX] ?: 0,
            isDarkTheme = prefs[Keys.IS_DARK_THEME] ?: true,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            ttsSpeechRate = prefs[Keys.TTS_SPEECH_RATE] ?: 0.92f,
            dailyGoalXp = prefs[Keys.DAILY_GOAL_XP] ?: 50,
            lastRoute = prefs[Keys.LAST_ROUTE] ?: "home"
        )
    }

    suspend fun completeIntro(languageCode: String) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.HAS_COMPLETED_INTRO] = true
            prefs[Keys.SELECTED_LANGUAGE] = languageCode
        }
    }

    suspend fun setSelectedLanguage(languageCode: String) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.SELECTED_LANGUAGE] = languageCode
        }
    }

    suspend fun setNickname(nickname: String) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.NICKNAME] = nickname.trim().ifEmpty { "زبان‌آموز دیمو" }
        }
    }

    suspend fun setAvatarIndex(index: Int) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.AVATAR_INDEX] = index.coerceIn(0, 5)
        }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.IS_DARK_THEME] = enabled
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    suspend fun setTtsSpeechRate(rate: Float) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.TTS_SPEECH_RATE] = rate.coerceIn(0.6f, 1.3f)
        }
    }

    suspend fun setDailyGoalXp(xp: Int) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.DAILY_GOAL_XP] = xp.coerceIn(20, 300)
        }
    }

    suspend fun setLastRoute(route: String) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.LAST_ROUTE] = route
        }
    }

    suspend fun restoreFromBackup(
        selectedLanguageCode: String,
        nickname: String,
        avatarIndex: Int,
        isDarkTheme: Boolean,
        soundEnabled: Boolean,
        ttsSpeechRate: Float,
        dailyGoalXp: Int
    ) {
        context.dimoPrefsDataStore.edit { prefs ->
            prefs[Keys.HAS_COMPLETED_INTRO] = true
            prefs[Keys.SELECTED_LANGUAGE] = selectedLanguageCode
            prefs[Keys.NICKNAME] = nickname
            prefs[Keys.AVATAR_INDEX] = avatarIndex
            prefs[Keys.IS_DARK_THEME] = isDarkTheme
            prefs[Keys.SOUND_ENABLED] = soundEnabled
            prefs[Keys.TTS_SPEECH_RATE] = ttsSpeechRate
            prefs[Keys.DAILY_GOAL_XP] = dailyGoalXp
        }
    }
}
