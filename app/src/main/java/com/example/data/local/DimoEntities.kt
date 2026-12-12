package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "language_progress")
data class LanguageProgressEntity(
    @PrimaryKey val languageCode: String,
    val selectedLevel: String,
    val currentWorldId: Int,
    val currentUnitIndex: Int,
    val currentLessonIndex: Int,
    val xp: Int,
    val updatedAt: Long
)

@Entity(tableName = "completed_lessons")
data class CompletedLessonEntity(
    @PrimaryKey val id: String,
    val languageCode: String,
    val worldId: Int,
    val unitIndex: Int,
    val lessonIndex: Int,
    val xpEarned: Int,
    val accuracyPercent: Int,
    val completedAt: Long
)

@Entity(tableName = "vocab_progress")
data class VocabProgressEntity(
    @PrimaryKey val id: String,
    val languageCode: String,
    val vocabId: String,
    val masteryLevel: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val isSaved: Boolean,
    val isDifficult: Boolean,
    val lastReviewedAt: Long,
    val nextReviewAt: Long
)

@Entity(tableName = "mistake_logs")
data class MistakeLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val languageCode: String,
    val vocabId: String,
    val exerciseType: String,
    val userAnswer: String,
    val correctAnswer: String,
    val timestamp: Long,
    val resolved: Boolean = false
)

@Entity(tableName = "learning_history")
data class LearningHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val languageCode: String,
    val activityType: String,
    val titleFa: String,
    val xpEarned: Int,
    val timestamp: Long
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val achievementId: String,
    val unlockedAt: Long?,
    val progressCurrent: Int,
    val progressTarget: Int
)

@Entity(tableName = "daily_activity")
data class DailyActivityEntity(
    @PrimaryKey val dateKey: String,
    val xpEarned: Int,
    val lessonsCompleted: Int,
    val exercisesCompleted: Int
)
