package com.hellonote.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPrefsDataStore(private val context: Context) {

    private object Keys {
        val OVERLAY_ALPHA = floatPreferencesKey("overlay_alpha")
        val OVERLAY_TEXT_SIZE = floatPreferencesKey("overlay_text_size")
        val OVERLAY_POSITION = stringPreferencesKey("overlay_position") // TOP_RIGHT | TOP_LEFT | BOTTOM
        val OVERLAY_THEME_DARK = booleanPreferencesKey("overlay_theme_dark")
        val ACTIVE_TEMPLATE_ID = stringPreferencesKey("active_template_id")
        val DAILY_COUNT = intPreferencesKey("daily_count")
        val DAILY_RESET_MS = longPreferencesKey("daily_reset_ms")
        val IS_PREMIUM = booleanPreferencesKey("is_premium")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val SERVICE_ENABLED = booleanPreferencesKey("service_enabled")
    }

    val overlayAlpha: Flow<Float> = context.dataStore.data.map { it[Keys.OVERLAY_ALPHA] ?: 0.75f }
    val overlayTextSize: Flow<Float> = context.dataStore.data.map { it[Keys.OVERLAY_TEXT_SIZE] ?: 14f }
    val overlayPosition: Flow<String> = context.dataStore.data.map { it[Keys.OVERLAY_POSITION] ?: "TOP_RIGHT" }
    val overlayThemeDark: Flow<Boolean> = context.dataStore.data.map { it[Keys.OVERLAY_THEME_DARK] ?: true }
    val activeTemplateId: Flow<String> = context.dataStore.data.map { it[Keys.ACTIVE_TEMPLATE_ID] ?: "meeting" }
    val dailyCount: Flow<Int> = context.dataStore.data.map { it[Keys.DAILY_COUNT] ?: 0 }
    val dailyResetMs: Flow<Long> = context.dataStore.data.map { it[Keys.DAILY_RESET_MS] ?: 0L }
    val isPremium: Flow<Boolean> = context.dataStore.data.map { it[Keys.IS_PREMIUM] ?: false }
    val onboardingDone: Flow<Boolean> = context.dataStore.data.map { it[Keys.ONBOARDING_DONE] ?: false }
    val serviceEnabled: Flow<Boolean> = context.dataStore.data.map { it[Keys.SERVICE_ENABLED] ?: true }

    suspend fun setOverlayAlpha(v: Float) = context.dataStore.edit { it[Keys.OVERLAY_ALPHA] = v }
    suspend fun setOverlayTextSize(v: Float) = context.dataStore.edit { it[Keys.OVERLAY_TEXT_SIZE] = v }
    suspend fun setOverlayPosition(v: String) = context.dataStore.edit { it[Keys.OVERLAY_POSITION] = v }
    suspend fun setOverlayThemeDark(v: Boolean) = context.dataStore.edit { it[Keys.OVERLAY_THEME_DARK] = v }
    suspend fun setActiveTemplateId(v: String) = context.dataStore.edit { it[Keys.ACTIVE_TEMPLATE_ID] = v }
    suspend fun setIsPremium(v: Boolean) = context.dataStore.edit { it[Keys.IS_PREMIUM] = v }
    suspend fun setOnboardingDone(v: Boolean) = context.dataStore.edit { it[Keys.ONBOARDING_DONE] = v }
    suspend fun setServiceEnabled(v: Boolean) = context.dataStore.edit { it[Keys.SERVICE_ENABLED] = v }

    suspend fun incrementDailyCount(nowMs: Long) {
        context.dataStore.edit { prefs ->
            val resetMs = prefs[Keys.DAILY_RESET_MS] ?: 0L
            val midnight = todayMidnightMs(nowMs)
            if (resetMs < midnight) {
                prefs[Keys.DAILY_COUNT] = 1
                prefs[Keys.DAILY_RESET_MS] = midnight
            } else {
                prefs[Keys.DAILY_COUNT] = (prefs[Keys.DAILY_COUNT] ?: 0) + 1
            }
        }
    }

    private fun todayMidnightMs(nowMs: Long): Long {
        val cal = java.util.Calendar.getInstance()
        cal.timeInMillis = nowMs
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0)
        cal.set(java.util.Calendar.MINUTE, 0)
        cal.set(java.util.Calendar.SECOND, 0)
        cal.set(java.util.Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}
