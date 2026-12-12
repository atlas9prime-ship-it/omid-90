package com.example.data.repository

import com.example.data.content.CourseCatalog
import com.example.data.local.AchievementEntity
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.DailyActivityEntity
import com.example.data.local.DimoDao
import com.example.data.local.LanguageProgressEntity
import com.example.data.local.LearningHistoryEntity
import com.example.data.local.MistakeLogEntity
import com.example.data.local.VocabProgressEntity
import com.example.domain.model.KnowledgeLevel
import com.example.domain.model.LessonRef
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class LessonRewardSummary(
    val baseLessonXp: Int,
    val unitBonusXp: Int,
    val worldBonusXp: Int,
    val newlyUnlockedAchievements: List<String>
) {
    val totalBonusXp: Int get() = baseLessonXp + unitBonusXp + worldBonusXp
}

class DimoRepository(private val dao: DimoDao) {

    fun observeAllLanguageProgress(): Flow<List<LanguageProgressEntity>> =
        dao.observeAllLanguageProgress()

    fun observeLanguageProgress(languageCode: String): Flow<LanguageProgressEntity?> =
        dao.observeLanguageProgress(languageCode)

    fun observeCompletedLessons(languageCode: String): Flow<List<CompletedLessonEntity>> =
        dao.observeCompletedLessons(languageCode)

    fun observeVocabProgress(languageCode: String): Flow<List<VocabProgressEntity>> =
        dao.observeVocabProgress(languageCode)

    fun observeMistakes(languageCode: String): Flow<List<MistakeLogEntity>> =
        dao.observeMistakes(languageCode)

    fun observeLearningHistory(): Flow<List<LearningHistoryEntity>> =
        dao.observeLearningHistory()

    fun observeAchievements(): Flow<List<AchievementEntity>> =
        dao.observeAchievements()

    fun observeDailyActivities(): Flow<List<DailyActivityEntity>> =
        dao.observeDailyActivities()

    suspend fun initializeLanguage(languageCode: String, level: KnowledgeLevel) {
        val existing = dao.getLanguageProgress(languageCode)
        val worlds = CourseCatalog.getWorldsForLanguage(languageCode)
        val startWorld = level.startingWorldId.coerceIn(1, worlds.size)
        if (existing == null) {
            dao.upsertLanguageProgress(
                LanguageProgressEntity(
                    languageCode = languageCode,
                    selectedLevel = level.code,
                    currentWorldId = startWorld,
                    currentUnitIndex = 1,
                    currentLessonIndex = 1,
                    xp = 0,
                    updatedAt = System.currentTimeMillis()
                )
            )
        } else {
            dao.upsertLanguageProgress(
                existing.copy(
                    selectedLevel = level.code,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
        ensureAchievementSeeded()
    }

    suspend fun ensureLanguageInitialized(languageCode: String) {
        if (dao.getLanguageProgress(languageCode) == null) {
            initializeLanguage(languageCode, KnowledgeLevel.BEGINNER)
        }
    }

    suspend fun ensureAchievementSeeded() {
        val existing = dao.getAchievementsSync().associateBy { it.achievementId }
        CourseCatalog.achievements.forEach { def ->
            if (!existing.containsKey(def.id)) {
                dao.upsertAchievement(
                    AchievementEntity(
                        achievementId = def.id,
                        unlockedAt = null,
                        progressCurrent = 0,
                        progressTarget = def.targetCount
                    )
                )
            }
        }
    }

    suspend fun recordExerciseOutcome(
        languageCode: String,
        vocabId: String,
        exerciseTypeName: String,
        isCorrect: Boolean,
        userAnswer: String,
        correctAnswer: String
    ): Int {
        ensureLanguageInitialized(languageCode)
        val now = System.currentTimeMillis()
        val key = "${languageCode}_$vocabId"
        val currentVocab = dao.getVocabProgress(languageCode, vocabId)

        val nextMastery = if (isCorrect) {
            ((currentVocab?.masteryLevel ?: 0) + 1).coerceAtMost(5)
        } else {
            ((currentVocab?.masteryLevel ?: 1) - 1).coerceAtLeast(0)
        }
        val reviewDelayHours = when (nextMastery) {
            0 -> 4L
            1 -> 12L
            2 -> 24L
            3 -> 72L
            4 -> 168L
            else -> 336L
        }

        dao.upsertVocabProgress(
            VocabProgressEntity(
                id = key,
                languageCode = languageCode,
                vocabId = vocabId,
                masteryLevel = nextMastery,
                correctCount = (currentVocab?.correctCount ?: 0) + if (isCorrect) 1 else 0,
                incorrectCount = (currentVocab?.incorrectCount ?: 0) + if (isCorrect) 0 else 1,
                isSaved = currentVocab?.isSaved ?: false,
                isDifficult = if (!isCorrect) true else (currentVocab?.isDifficult ?: false && nextMastery < 3),
                lastReviewedAt = now,
                nextReviewAt = now + reviewDelayHours * 3600_000L
            )
        )

        if (!isCorrect) {
            dao.insertMistake(
                MistakeLogEntity(
                    languageCode = languageCode,
                    vocabId = vocabId,
                    exerciseType = exerciseTypeName,
                    userAnswer = userAnswer,
                    correctAnswer = correctAnswer,
                    timestamp = now,
                    resolved = false
                )
            )
        } else {
            dao.resolveMistakesForVocab(languageCode, vocabId)
        }

        val earnedXp = if (isCorrect) 10 else 0
        if (earnedXp > 0) {
            addXpAndDailyStats(
                languageCode = languageCode,
                xpToAdd = earnedXp,
                lessonsIncrement = 0,
                exercisesIncrement = 1
            )
        } else {
            addXpAndDailyStats(
                languageCode = languageCode,
                xpToAdd = 0,
                lessonsIncrement = 0,
                exercisesIncrement = 1
            )
        }
        evaluateAchievements(languageCode = languageCode, wasPerfectLesson = false)
        return earnedXp
    }

    suspend fun completeLesson(
        lessonRef: LessonRef?,
        sessionTitleFa: String,
        accuracyPercent: Int,
        exerciseXpAlreadyEarned: Int
    ): LessonRewardSummary {
        val languageCode = lessonRef?.languageCode ?: "en"
        ensureLanguageInitialized(languageCode)
        val now = System.currentTimeMillis()
        val baseLessonXp = 30
        var unitBonusXp = 0
        var worldBonusXp = 0

        if (lessonRef != null) {
            val completedBefore = dao.getCompletedLessonsSync(languageCode)
            val alreadyCompleted = completedBefore.any { it.id == lessonRef.key }

            dao.upsertCompletedLesson(
                CompletedLessonEntity(
                    id = lessonRef.key,
                    languageCode = languageCode,
                    worldId = lessonRef.worldId,
                    unitIndex = lessonRef.unitIndex,
                    lessonIndex = lessonRef.lessonIndex,
                    xpEarned = exerciseXpAlreadyEarned + baseLessonXp,
                    accuracyPercent = accuracyPercent,
                    completedAt = now
                )
            )

            val allCompletedAfter = dao.getCompletedLessonsSync(languageCode)
            val unitCompletedLessons = allCompletedAfter.count {
                it.worldId == lessonRef.worldId && it.unitIndex == lessonRef.unitIndex
            }
            val wasUnitCompleteBefore = completedBefore.count {
                it.worldId == lessonRef.worldId && it.unitIndex == lessonRef.unitIndex
            } >= 10

            if (!wasUnitCompleteBefore && unitCompletedLessons >= 10) {
                unitBonusXp = 100
            }

            val worldCompletedLessons = allCompletedAfter.count { it.worldId == lessonRef.worldId }
            val wasWorldCompleteBefore = completedBefore.count {
                it.worldId == lessonRef.worldId
            } >= 100

            if (!wasWorldCompleteBefore && worldCompletedLessons >= 100) {
                worldBonusXp = 500
            }

            // Advance cursor if user completed their current frontier lesson
            val langProgress = dao.getLanguageProgress(languageCode)
            if (langProgress != null && !alreadyCompleted) {
                val nextRef = computeNextLesson(lessonRef)
                dao.upsertLanguageProgress(
                    langProgress.copy(
                        currentWorldId = nextRef.worldId,
                        currentUnitIndex = nextRef.unitIndex,
                        currentLessonIndex = nextRef.lessonIndex,
                        updatedAt = now
                    )
                )
            }
        }

        val totalBonus = baseLessonXp + unitBonusXp + worldBonusXp
        addXpAndDailyStats(
            languageCode = languageCode,
            xpToAdd = totalBonus,
            lessonsIncrement = 1,
            exercisesIncrement = 0
        )

        dao.insertLearningHistory(
            LearningHistoryEntity(
                languageCode = languageCode,
                activityType = if (lessonRef != null) "lesson" else "challenge",
                titleFa = sessionTitleFa,
                xpEarned = exerciseXpAlreadyEarned + totalBonus,
                timestamp = now
            )
        )

        val unlocked = evaluateAchievements(
            languageCode = languageCode,
            wasPerfectLesson = accuracyPercent == 100
        )

        return LessonRewardSummary(
            baseLessonXp = baseLessonXp,
            unitBonusXp = unitBonusXp,
            worldBonusXp = worldBonusXp,
            newlyUnlockedAchievements = unlocked
        )
    }

    suspend fun toggleVocabSaved(languageCode: String, vocabId: String) {
        val now = System.currentTimeMillis()
        val existing = dao.getVocabProgress(languageCode, vocabId)
        dao.upsertVocabProgress(
            existing?.copy(isSaved = !existing.isSaved)
                ?: VocabProgressEntity(
                    id = "${languageCode}_$vocabId",
                    languageCode = languageCode,
                    vocabId = vocabId,
                    masteryLevel = 0,
                    correctCount = 0,
                    incorrectCount = 0,
                    isSaved = true,
                    isDifficult = false,
                    lastReviewedAt = 0L,
                    nextReviewAt = now
                )
        )
    }

    suspend fun toggleVocabDifficult(languageCode: String, vocabId: String) {
        val now = System.currentTimeMillis()
        val existing = dao.getVocabProgress(languageCode, vocabId)
        dao.upsertVocabProgress(
            existing?.copy(isDifficult = !existing.isDifficult)
                ?: VocabProgressEntity(
                    id = "${languageCode}_$vocabId",
                    languageCode = languageCode,
                    vocabId = vocabId,
                    masteryLevel = 0,
                    correctCount = 0,
                    incorrectCount = 0,
                    isSaved = false,
                    isDifficult = true,
                    lastReviewedAt = 0L,
                    nextReviewAt = now
                )
        )
    }

    suspend fun getPriorityReviewVocabIds(languageCode: String): List<String> {
        val now = System.currentTimeMillis()
        val mistakes = dao.getUnresolvedMistakesSync(languageCode).map { it.vocabId }
        val dueVocab = dao.getVocabProgressListSync(languageCode)
            .filter { it.isDifficult || it.nextReviewAt <= now }
            .sortedBy { it.masteryLevel }
            .map { it.vocabId }
        return (mistakes + dueVocab).distinct()
    }

    private suspend fun addXpAndDailyStats(
        languageCode: String,
        xpToAdd: Int,
        lessonsIncrement: Int,
        exercisesIncrement: Int
    ) {
        val now = System.currentTimeMillis()
        val current = dao.getLanguageProgress(languageCode)
        if (current != null && xpToAdd > 0) {
            dao.upsertLanguageProgress(
                current.copy(xp = current.xp + xpToAdd, updatedAt = now)
            )
        }

        val todayKey = todayDateKey()
        val daily = dao.getDailyActivity(todayKey)
        dao.upsertDailyActivity(
            DailyActivityEntity(
                dateKey = todayKey,
                xpEarned = (daily?.xpEarned ?: 0) + xpToAdd,
                lessonsCompleted = (daily?.lessonsCompleted ?: 0) + lessonsIncrement,
                exercisesCompleted = (daily?.exercisesCompleted ?: 0) + exercisesIncrement
            )
        )
    }

    private suspend fun evaluateAchievements(
        languageCode: String,
        wasPerfectLesson: Boolean
    ): List<String> {
        ensureAchievementSeeded()
        val now = System.currentTimeMillis()
        val completedLessons = dao.getCompletedLessonsSync(languageCode)
        val vocabList = dao.getVocabProgressListSync(languageCode)
        val langProgress = dao.getLanguageProgress(languageCode)
        val dailyList = dao.getAllDailyActivitiesSync()
        val streak = calculateStreak(dailyList)
        val learnedWordsCount = vocabList.count { it.correctCount > 0 }
        val completedWorldsCount = (1..20).count { wId ->
            completedLessons.count { it.worldId == wId } >= 100
        }

        val currentAchievements = dao.getAchievementsSync().associateBy { it.achievementId }
        val newlyUnlocked = mutableListOf<String>()

        CourseCatalog.achievements.forEach { def ->
            val prev = currentAchievements[def.id]
            val currentValue = when (def.id) {
                "first_lesson" -> completedLessons.size.coerceAtLeast(if (prev?.unlockedAt != null) 1 else 0)
                "words_100" -> learnedWordsCount
                "words_500" -> learnedWordsCount
                "first_world" -> completedWorldsCount
                "streak_7" -> streak
                "streak_30" -> streak
                "xp_1000" -> langProgress?.xp ?: 0
                "perfect_lesson" -> if (wasPerfectLesson || prev?.unlockedAt != null) 1 else 0
                else -> prev?.progressCurrent ?: 0
            }

            val isNowUnlocked = prev?.unlockedAt != null || currentValue >= def.targetCount
            if (prev?.unlockedAt == null && isNowUnlocked) {
                newlyUnlocked.add(def.titleFa)
            }

            dao.upsertAchievement(
                AchievementEntity(
                    achievementId = def.id,
                    unlockedAt = prev?.unlockedAt ?: if (isNowUnlocked) now else null,
                    progressCurrent = currentValue.coerceAtMost(def.targetCount),
                    progressTarget = def.targetCount
                )
            )
        }
        return newlyUnlocked
    }

    private fun computeNextLesson(current: LessonRef): LessonRef {
        val maxWorlds = CourseCatalog.getWorldsForLanguage(current.languageCode).size
        return when {
            current.lessonIndex < 10 -> current.copy(lessonIndex = current.lessonIndex + 1)
            current.unitIndex < 10 -> current.copy(unitIndex = current.unitIndex + 1, lessonIndex = 1)
            current.worldId < maxWorlds -> current.copy(worldId = current.worldId + 1, unitIndex = 1, lessonIndex = 1)
            else -> current
        }
    }

    companion object {
        fun todayDateKey(): String {
            val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            return fmt.format(Date())
        }

        fun calculateStreak(activities: List<DailyActivityEntity>): Int {
            val activeDates = activities.filter { it.xpEarned > 0 || it.lessonsCompleted > 0 || it.exercisesCompleted > 0 }
                .map { it.dateKey }
                .toSet()
            if (activeDates.isEmpty()) return 0

            val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val cal = Calendar.getInstance()
            val today = fmt.format(cal.time)
            if (!activeDates.contains(today)) {
                cal.add(Calendar.DAY_OF_YEAR, -1)
                if (!activeDates.contains(fmt.format(cal.time))) {
                    return 0
                }
            }

            var streak = 0
            while (activeDates.contains(fmt.format(cal.time))) {
                streak++
                cal.add(Calendar.DAY_OF_YEAR, -1)
            }
            return streak
        }
    }
}
