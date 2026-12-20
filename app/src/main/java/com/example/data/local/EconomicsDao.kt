package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EconomicsDao {
    @Query("SELECT * FROM chapter_progress ORDER BY chapterId ASC")
    fun observeChapterProgress(): Flow<List<ChapterProgressEntity>>

    @Query("SELECT * FROM chapter_progress WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getChapterProgress(chapterId: Int): ChapterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChapterProgress(progress: ChapterProgressEntity)

    @Query("SELECT * FROM bookmarks ORDER BY createdAtEpochMs DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE itemId = :itemId")
    suspend fun deleteBookmark(itemId: String)

    @Query("SELECT * FROM test_attempts ORDER BY completedAtEpochMs DESC LIMIT 40")
    fun observeTestAttempts(): Flow<List<TestAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestAttempt(attempt: TestAttemptEntity)

    @Query("SELECT * FROM wrong_answers WHERE resolved = 0 ORDER BY wrongCount DESC, lastMissedEpochMs DESC")
    fun observeActiveWrongAnswers(): Flow<List<WrongAnswerEntity>>

    @Query("SELECT * FROM wrong_answers WHERE questionId = :questionId LIMIT 1")
    suspend fun getWrongAnswer(questionId: String): WrongAnswerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWrongAnswer(item: WrongAnswerEntity)

    @Query("UPDATE wrong_answers SET resolved = 1 WHERE questionId = :questionId")
    suspend fun markWrongAnswerResolved(questionId: String)

    @Query("SELECT * FROM study_logs ORDER BY dateKey DESC LIMIT 30")
    fun observeStudyLogs(): Flow<List<StudyLogEntity>>

    @Query("SELECT * FROM study_logs WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getStudyLog(dateKey: String): StudyLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyLog(log: StudyLogEntity)

    @Query("DELETE FROM chapter_progress")
    suspend fun clearChapterProgress()

    @Query("DELETE FROM bookmarks")
    suspend fun clearBookmarks()

    @Query("DELETE FROM test_attempts")
    suspend fun clearTestAttempts()

    @Query("DELETE FROM wrong_answers")
    suspend fun clearWrongAnswers()

    @Query("DELETE FROM study_logs")
    suspend fun clearStudyLogs()
}
