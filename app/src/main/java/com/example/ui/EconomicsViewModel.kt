package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.ContentRepository
import com.example.data.local.BookmarkEntity
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.EconomicsDatabase
import com.example.data.local.StudyLogEntity
import com.example.data.local.TestAttemptEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsDataStore
import com.example.data.local.WrongAnswerEntity
import com.example.data.model.BookmarkType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

data class DashboardUiState(
    val chapterProgressMap: Map<Int, ChapterProgressEntity> = emptyMap(),
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val bookmarkedIds: Set<String> = emptySet(),
    val recentAttempts: List<TestAttemptEntity> = emptyList(),
    val activeWrongAnswers: List<WrongAnswerEntity> = emptyList(),
    val studyLogs: List<StudyLogEntity> = emptyList(),
    val prefs: UserPreferences = UserPreferences(),
    val completedChaptersCount: Int = 0,
    val inProgressChaptersCount: Int = 0,
    val notStartedChaptersCount: Int = 11,
    val overallCompletionPercent: Int = 0,
    val averageTestScore: Int = 0,
    val studyStreakDays: Int = 0
)

class EconomicsViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = EconomicsDatabase.getInstance(application).economicsDao()
    private val prefsStore = UserPrefsDataStore(application)

    val uiState: StateFlow<DashboardUiState> = combine(
        dao.observeChapterProgress(),
        dao.observeBookmarks(),
        dao.observeTestAttempts(),
        dao.observeActiveWrongAnswers(),
        combine(dao.observeStudyLogs(), prefsStore.preferencesFlow) { logs, prefs -> logs to prefs }
    ) { progressList, bookmarks, attempts, wrongAnswers, (logs, prefs) ->
        val progressMap = progressList.associateBy { it.chapterId }
        val completed = progressList.count { it.isCompleted }
        val inProgress = progressList.count { !it.isCompleted && it.sectionsVisited > 0 }
        val totalModules = ContentRepository.allChapters.size
        val notStarted = (totalModules - completed - inProgress).coerceAtLeast(0)
        val completionPct = ((progressList.sumOf {
            if (it.isCompleted) 100 else ((it.sectionsVisited.toFloat() / it.totalSections.coerceAtLeast(1)) * 90f).toInt()
        }) / totalModules.coerceAtLeast(1)).coerceIn(0, 100)
        val avgScore = if (attempts.isEmpty()) 0 else attempts.map { it.percentage }.average().toInt()

        DashboardUiState(
            chapterProgressMap = progressMap,
            bookmarks = bookmarks,
            bookmarkedIds = bookmarks.map { it.itemId }.toSet(),
            recentAttempts = attempts,
            activeWrongAnswers = wrongAnswers,
            studyLogs = logs,
            prefs = prefs,
            completedChaptersCount = completed,
            inProgressChaptersCount = inProgress,
            notStartedChaptersCount = notStarted,
            overallCompletionPercent = completionPct,
            averageTestScore = avgScore,
            studyStreakDays = computeStreak(logs)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState()
    )

    private fun computeStreak(logs: List<StudyLogEntity>): Int {
        if (logs.isEmpty()) return 0
        val activeDates = logs.map { it.dateKey }.toSet()
        var streak = 0
        var cursor = LocalDate.now()
        if (!activeDates.contains(cursor.toString())) {
            cursor = cursor.minusDays(1)
        }
        while (activeDates.contains(cursor.toString())) {
            streak++
            cursor = cursor.minusDays(1)
        }
        return streak
    }

    private suspend fun recordDailyActivity(questionsAdded: Int = 0) {
        val today = LocalDate.now().toString()
        val existing = dao.getStudyLog(today)
        if (existing == null) {
            dao.upsertStudyLog(StudyLogEntity(today, actionsCount = 1, questionsAnswered = questionsAdded))
        } else {
            dao.upsertStudyLog(
                existing.copy(
                    actionsCount = existing.actionsCount + 1,
                    questionsAnswered = existing.questionsAnswered + questionsAdded
                )
            )
        }
    }

    fun markChapterOpened(chapterId: Int, sectionIndex: Int = 0) {
        viewModelScope.launch {
            prefsStore.updateLastChapter(chapterId)
            val existing = dao.getChapterProgress(chapterId)
            val totalSections = 5
            val newVisited = maxOf(existing?.sectionsVisited ?: 0, sectionIndex + 1).coerceAtMost(totalSections)
            dao.upsertChapterProgress(
                ChapterProgressEntity(
                    chapterId = chapterId,
                    sectionsVisited = newVisited,
                    totalSections = totalSections,
                    isCompleted = existing?.isCompleted ?: false,
                    lastOpenedEpochMs = System.currentTimeMillis()
                )
            )
            recordDailyActivity()
        }
    }

    fun toggleChapterCompleted(chapterId: Int) {
        viewModelScope.launch {
            val existing = dao.getChapterProgress(chapterId)
            val nextCompleted = !(existing?.isCompleted ?: false)
            dao.upsertChapterProgress(
                ChapterProgressEntity(
                    chapterId = chapterId,
                    sectionsVisited = if (nextCompleted) 5 else (existing?.sectionsVisited ?: 1).coerceAtLeast(1),
                    totalSections = 5,
                    isCompleted = nextCompleted,
                    lastOpenedEpochMs = System.currentTimeMillis()
                )
            )
            recordDailyActivity()
        }
    }

    fun toggleBookmark(
        itemId: String,
        type: BookmarkType,
        chapterId: Int,
        title: String,
        subtitle: String
    ) {
        viewModelScope.launch {
            val alreadySaved = uiState.value.bookmarkedIds.contains(itemId)
            if (alreadySaved) {
                dao.deleteBookmark(itemId)
            } else {
                dao.upsertBookmark(
                    BookmarkEntity(
                        itemId = itemId,
                        itemType = type.label,
                        chapterId = chapterId,
                        title = title,
                        subtitle = subtitle,
                        createdAtEpochMs = System.currentTimeMillis()
                    )
                )
            }
            recordDailyActivity()
        }
    }

    fun removeBookmark(itemId: String) {
        viewModelScope.launch { dao.deleteBookmark(itemId) }
    }

    fun recordQuizAttempt(
        chapterId: Int,
        title: String,
        score: Int,
        total: Int,
        missedQuestionIds: List<String>,
        answeredCorrectIds: List<String>
    ) {
        viewModelScope.launch {
            val pct = if (total > 0) ((score * 100f) / total).toInt() else 0
            dao.insertTestAttempt(
                TestAttemptEntity(
                    chapterId = chapterId,
                    title = title,
                    score = score,
                    total = total,
                    percentage = pct,
                    completedAtEpochMs = System.currentTimeMillis()
                )
            )
            missedQuestionIds.forEach { qId ->
                val q = ContentRepository.questionById(qId)
                val qChapter = q?.chapterId ?: chapterId.coerceAtLeast(1)
                val existing = dao.getWrongAnswer(qId)
                dao.upsertWrongAnswer(
                    WrongAnswerEntity(
                        questionId = qId,
                        chapterId = qChapter,
                        wrongCount = (existing?.wrongCount ?: 0) + 1,
                        lastMissedEpochMs = System.currentTimeMillis(),
                        resolved = false
                    )
                )
            }
            answeredCorrectIds.forEach { qId ->
                dao.markWrongAnswerResolved(qId)
            }
            recordDailyActivity(questionsAdded = total)
        }
    }

    fun updateStudentName(name: String) {
        viewModelScope.launch { prefsStore.updateStudentName(name) }
    }

    fun updateTargetScore(score: Int) {
        viewModelScope.launch { prefsStore.updateTargetScore(score) }
    }

    fun updateReadingScale(scale: Float) {
        viewModelScope.launch { prefsStore.updateReadingScale(scale) }
    }

    fun updateDailyGoal(minutes: Int) {
        viewModelScope.launch { prefsStore.updateDailyGoal(minutes) }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            dao.clearChapterProgress()
            dao.clearBookmarks()
            dao.clearTestAttempts()
            dao.clearWrongAnswers()
            dao.clearStudyLogs()
            prefsStore.resetPreferences()
        }
    }
}
