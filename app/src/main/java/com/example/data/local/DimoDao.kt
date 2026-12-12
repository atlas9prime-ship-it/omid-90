package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface DimoDao {

    @Query("SELECT * FROM language_progress")
    fun observeAllLanguageProgress(): Flow<List<LanguageProgressEntity>>

    @Query("SELECT * FROM language_progress WHERE languageCode = :languageCode")
    fun observeLanguageProgress(languageCode: String): Flow<LanguageProgressEntity?>

    @Query("SELECT * FROM language_progress WHERE languageCode = :languageCode")
    suspend fun getLanguageProgress(languageCode: String): LanguageProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLanguageProgress(progress: LanguageProgressEntity)

    @Query("SELECT * FROM completed_lessons WHERE languageCode = :languageCode ORDER BY completedAt DESC")
    fun observeCompletedLessons(languageCode: String): Flow<List<CompletedLessonEntity>>

    @Query("SELECT * FROM completed_lessons WHERE languageCode = :languageCode")
    suspend fun getCompletedLessonsSync(languageCode: String): List<CompletedLessonEntity>

    @Query("SELECT * FROM completed_lessons")
    suspend fun getAllCompletedLessonsSync(): List<CompletedLessonEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCompletedLesson(lesson: CompletedLessonEntity)

    @Query("SELECT * FROM vocab_progress WHERE languageCode = :languageCode")
    fun observeVocabProgress(languageCode: String): Flow<List<VocabProgressEntity>>

    @Query("SELECT * FROM vocab_progress WHERE languageCode = :languageCode AND vocabId = :vocabId")
    suspend fun getVocabProgress(languageCode: String, vocabId: String): VocabProgressEntity?

    @Query("SELECT * FROM vocab_progress WHERE languageCode = :languageCode")
    suspend fun getVocabProgressListSync(languageCode: String): List<VocabProgressEntity>

    @Query("SELECT * FROM vocab_progress")
    suspend fun getAllVocabProgressSync(): List<VocabProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVocabProgress(vocab: VocabProgressEntity)

    @Query("SELECT * FROM mistake_logs WHERE languageCode = :languageCode ORDER BY timestamp DESC")
    fun observeMistakes(languageCode: String): Flow<List<MistakeLogEntity>>

    @Query("SELECT * FROM mistake_logs WHERE languageCode = :languageCode AND resolved = 0 ORDER BY timestamp DESC")
    suspend fun getUnresolvedMistakesSync(languageCode: String): List<MistakeLogEntity>

    @Query("SELECT * FROM mistake_logs")
    suspend fun getAllMistakesSync(): List<MistakeLogEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(mistake: MistakeLogEntity)

    @Query("UPDATE mistake_logs SET resolved = 1 WHERE languageCode = :languageCode AND vocabId = :vocabId")
    suspend fun resolveMistakesForVocab(languageCode: String, vocabId: String)

    @Query("SELECT * FROM learning_history ORDER BY timestamp DESC LIMIT 50")
    fun observeLearningHistory(): Flow<List<LearningHistoryEntity>>

    @Query("SELECT * FROM learning_history")
    suspend fun getAllLearningHistorySync(): List<LearningHistoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLearningHistory(history: LearningHistoryEntity)

    @Query("SELECT * FROM achievements")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Query("SELECT * FROM achievements")
    suspend fun getAchievementsSync(): List<AchievementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAchievement(achievement: AchievementEntity)

    @Query("SELECT * FROM daily_activity ORDER BY dateKey DESC")
    fun observeDailyActivities(): Flow<List<DailyActivityEntity>>

    @Query("SELECT * FROM daily_activity WHERE dateKey = :dateKey")
    suspend fun getDailyActivity(dateKey: String): DailyActivityEntity?

    @Query("SELECT * FROM daily_activity ORDER BY dateKey DESC")
    suspend fun getAllDailyActivitiesSync(): List<DailyActivityEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyActivity(activity: DailyActivityEntity)

    @Query("SELECT * FROM language_progress")
    suspend fun getAllLanguageProgressSync(): List<LanguageProgressEntity>

    @Query("DELETE FROM language_progress")
    suspend fun clearLanguageProgress()

    @Query("DELETE FROM completed_lessons")
    suspend fun clearCompletedLessons()

    @Query("DELETE FROM vocab_progress")
    suspend fun clearVocabProgress()

    @Query("DELETE FROM mistake_logs")
    suspend fun clearMistakeLogs()

    @Query("DELETE FROM learning_history")
    suspend fun clearLearningHistory()

    @Query("DELETE FROM achievements")
    suspend fun clearAchievements()

    @Query("DELETE FROM daily_activity")
    suspend fun clearDailyActivity()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllLanguageProgress(items: List<LanguageProgressEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllCompletedLessons(items: List<CompletedLessonEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllVocabProgress(items: List<VocabProgressEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllMistakes(items: List<MistakeLogEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllHistory(items: List<LearningHistoryEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllAchievements(items: List<AchievementEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllDailyActivities(items: List<DailyActivityEntity>)

    @Transaction
    suspend fun restoreFullSnapshot(
        languageProgress: List<LanguageProgressEntity>,
        completedLessons: List<CompletedLessonEntity>,
        vocabProgress: List<VocabProgressEntity>,
        mistakes: List<MistakeLogEntity>,
        history: List<LearningHistoryEntity>,
        achievements: List<AchievementEntity>,
        dailyActivities: List<DailyActivityEntity>
    ) {
        clearLanguageProgress()
        clearCompletedLessons()
        clearVocabProgress()
        clearMistakeLogs()
        clearLearningHistory()
        clearAchievements()
        clearDailyActivity()

        insertAllLanguageProgress(languageProgress)
        insertAllCompletedLessons(completedLessons)
        insertAllVocabProgress(vocabProgress)
        insertAllMistakes(mistakes)
        insertAllHistory(history)
        insertAllAchievements(achievements)
        insertAllDailyActivities(dailyActivities)
    }
}
