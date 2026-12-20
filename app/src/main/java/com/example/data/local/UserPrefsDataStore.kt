package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.economicsDataStore: DataStore<Preferences> by preferencesDataStore(name = "economics_pro_prefs")

data class UserPreferences(
    val studentName: String = "Scholar",
    val targetScorePercent: Int = 90,
    val lastChapterId: Int = 1,
    val readingScale: Float = 1.0f,
    val dailyMinutesGoal: Int = 45
)

class UserPrefsDataStore(private val context: Context) {
    private object Keys {
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val TARGET_SCORE = intPreferencesKey("target_score_percent")
        val LAST_CHAPTER_ID = intPreferencesKey("last_chapter_id")
        val READING_SCALE = floatPreferencesKey("reading_scale")
        val DAILY_MINUTES_GOAL = intPreferencesKey("daily_minutes_goal")
    }

    val preferencesFlow: Flow<UserPreferences> = context.economicsDataStore.data.map { prefs ->
        UserPreferences(
            studentName = prefs[Keys.STUDENT_NAME] ?: "Scholar",
            targetScorePercent = prefs[Keys.TARGET_SCORE] ?: 90,
            lastChapterId = prefs[Keys.LAST_CHAPTER_ID] ?: 1,
            readingScale = prefs[Keys.READING_SCALE] ?: 1.0f,
            dailyMinutesGoal = prefs[Keys.DAILY_MINUTES_GOAL] ?: 45
        )
    }

    suspend fun updateStudentName(name: String) {
        context.economicsDataStore.edit { it[Keys.STUDENT_NAME] = name.trim().ifEmpty { "Scholar" } }
    }

    suspend fun updateTargetScore(score: Int) {
        context.economicsDataStore.edit { it[Keys.TARGET_SCORE] = score.coerceIn(50, 100) }
    }

    suspend fun updateLastChapter(chapterId: Int) {
        context.economicsDataStore.edit { it[Keys.LAST_CHAPTER_ID] = chapterId.coerceIn(1, 11) }
    }

    suspend fun updateReadingScale(scale: Float) {
        context.economicsDataStore.edit { it[Keys.READING_SCALE] = scale.coerceIn(0.9f, 1.25f) }
    }

    suspend fun updateDailyGoal(minutes: Int) {
        context.economicsDataStore.edit { it[Keys.DAILY_MINUTES_GOAL] = minutes.coerceIn(15, 180) }
    }

    suspend fun resetPreferences() {
        context.economicsDataStore.edit { it.clear() }
    }
}
