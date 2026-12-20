package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapter_progress")
data class ChapterProgressEntity(
    @PrimaryKey val chapterId: Int,
    val sectionsVisited: Int = 0,
    val totalSections: Int = 5,
    val isCompleted: Boolean = false,
    val lastOpenedEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val itemId: String,
    val itemType: String,
    val chapterId: Int,
    val title: String,
    val subtitle: String,
    val createdAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "test_attempts")
data class TestAttemptEntity(
    @PrimaryKey(autoGenerate = true) val attemptId: Long = 0L,
    val chapterId: Int, // 0 means Weak Topics / Mixed revision test
    val title: String,
    val score: Int,
    val total: Int,
    val percentage: Int,
    val completedAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "wrong_answers")
data class WrongAnswerEntity(
    @PrimaryKey val questionId: String,
    val chapterId: Int,
    val wrongCount: Int = 1,
    val lastMissedEpochMs: Long = System.currentTimeMillis(),
    val resolved: Boolean = false
)

@Entity(tableName = "study_logs")
data class StudyLogEntity(
    @PrimaryKey val dateKey: String, // YYYY-MM-DD
    val actionsCount: Int = 1,
    val questionsAnswered: Int = 0
)
