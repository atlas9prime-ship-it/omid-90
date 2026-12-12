package com.example.data.local

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class BackupManager(
    private val context: Context,
    private val dao: DimoDao,
    private val prefsRepo: UserPreferencesRepository
) {
    suspend fun exportToUri(uri: Uri): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val prefs = prefsRepo.preferencesFlow.first()
            val root = JSONObject().apply {
                put("schemaVersion", 1)
                put("exportedAt", System.currentTimeMillis())
                put("preferences", JSONObject().apply {
                    put("selectedLanguageCode", prefs.selectedLanguageCode)
                    put("nickname", prefs.nickname)
                    put("avatarIndex", prefs.avatarIndex)
                    put("isDarkTheme", prefs.isDarkTheme)
                    put("soundEnabled", prefs.soundEnabled)
                    put("ttsSpeechRate", prefs.ttsSpeechRate.toDouble())
                    put("dailyGoalXp", prefs.dailyGoalXp)
                })
                put("languageProgress", JSONArray().apply {
                    dao.getAllLanguageProgressSync().forEach { item ->
                        put(JSONObject().apply {
                            put("languageCode", item.languageCode)
                            put("selectedLevel", item.selectedLevel)
                            put("currentWorldId", item.currentWorldId)
                            put("currentUnitIndex", item.currentUnitIndex)
                            put("currentLessonIndex", item.currentLessonIndex)
                            put("xp", item.xp)
                            put("updatedAt", item.updatedAt)
                        })
                    }
                })
                put("completedLessons", JSONArray().apply {
                    dao.getAllCompletedLessonsSync().forEach { item ->
                        put(JSONObject().apply {
                            put("id", item.id)
                            put("languageCode", item.languageCode)
                            put("worldId", item.worldId)
                            put("unitIndex", item.unitIndex)
                            put("lessonIndex", item.lessonIndex)
                            put("xpEarned", item.xpEarned)
                            put("accuracyPercent", item.accuracyPercent)
                            put("completedAt", item.completedAt)
                        })
                    }
                })
                put("vocabProgress", JSONArray().apply {
                    dao.getAllVocabProgressSync().forEach { item ->
                        put(JSONObject().apply {
                            put("id", item.id)
                            put("languageCode", item.languageCode)
                            put("vocabId", item.vocabId)
                            put("masteryLevel", item.masteryLevel)
                            put("correctCount", item.correctCount)
                            put("incorrectCount", item.incorrectCount)
                            put("isSaved", item.isSaved)
                            put("isDifficult", item.isDifficult)
                            put("lastReviewedAt", item.lastReviewedAt)
                            put("nextReviewAt", item.nextReviewAt)
                        })
                    }
                })
                put("mistakes", JSONArray().apply {
                    dao.getAllMistakesSync().forEach { item ->
                        put(JSONObject().apply {
                            put("languageCode", item.languageCode)
                            put("vocabId", item.vocabId)
                            put("exerciseType", item.exerciseType)
                            put("userAnswer", item.userAnswer)
                            put("correctAnswer", item.correctAnswer)
                            put("timestamp", item.timestamp)
                            put("resolved", item.resolved)
                        })
                    }
                })
                put("history", JSONArray().apply {
                    dao.getAllLearningHistorySync().forEach { item ->
                        put(JSONObject().apply {
                            put("languageCode", item.languageCode)
                            put("activityType", item.activityType)
                            put("titleFa", item.titleFa)
                            put("xpEarned", item.xpEarned)
                            put("timestamp", item.timestamp)
                        })
                    }
                })
                put("achievements", JSONArray().apply {
                    dao.getAchievementsSync().forEach { item ->
                        put(JSONObject().apply {
                            put("achievementId", item.achievementId)
                            put("unlockedAt", item.unlockedAt ?: JSONObject.NULL)
                            put("progressCurrent", item.progressCurrent)
                            put("progressTarget", item.progressTarget)
                        })
                    }
                })
                put("dailyActivity", JSONArray().apply {
                    dao.getAllDailyActivitiesSync().forEach { item ->
                        put(JSONObject().apply {
                            put("dateKey", item.dateKey)
                            put("xpEarned", item.xpEarned)
                            put("lessonsCompleted", item.lessonsCompleted)
                            put("exercisesCompleted", item.exercisesCompleted)
                        })
                    }
                })
            }

            context.contentResolver.openOutputStream(uri)?.use { stream ->
                stream.write(root.toString(2).toByteArray(Charsets.UTF_8))
            } ?: error("دسترسی به فایل برای ذخیره امکان‌پذیر نیست.")
        }
    }

    suspend fun importFromUri(uri: Uri): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val content = context.contentResolver.openInputStream(uri)?.use { stream ->
                stream.bufferedReader(Charsets.UTF_8).readText()
            } ?: error("خواندن فایل پشتیبان ناموفق بود.")

            val root = JSONObject(content)
            require(root.has("schemaVersion")) { "فرمت فایل پشتیبان معتبر نیست." }

            val langProgressList = buildList {
                val arr = root.optJSONArray("languageProgress") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        LanguageProgressEntity(
                            languageCode = o.getString("languageCode"),
                            selectedLevel = o.getString("selectedLevel"),
                            currentWorldId = o.getInt("currentWorldId"),
                            currentUnitIndex = o.getInt("currentUnitIndex"),
                            currentLessonIndex = o.getInt("currentLessonIndex"),
                            xp = o.getInt("xp"),
                            updatedAt = o.getLong("updatedAt")
                        )
                    )
                }
            }

            val completedList = buildList {
                val arr = root.optJSONArray("completedLessons") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        CompletedLessonEntity(
                            id = o.getString("id"),
                            languageCode = o.getString("languageCode"),
                            worldId = o.getInt("worldId"),
                            unitIndex = o.getInt("unitIndex"),
                            lessonIndex = o.getInt("lessonIndex"),
                            xpEarned = o.getInt("xpEarned"),
                            accuracyPercent = o.getInt("accuracyPercent"),
                            completedAt = o.getLong("completedAt")
                        )
                    )
                }
            }

            val vocabList = buildList {
                val arr = root.optJSONArray("vocabProgress") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        VocabProgressEntity(
                            id = o.getString("id"),
                            languageCode = o.getString("languageCode"),
                            vocabId = o.getString("vocabId"),
                            masteryLevel = o.getInt("masteryLevel"),
                            correctCount = o.getInt("correctCount"),
                            incorrectCount = o.getInt("incorrectCount"),
                            isSaved = o.getBoolean("isSaved"),
                            isDifficult = o.getBoolean("isDifficult"),
                            lastReviewedAt = o.getLong("lastReviewedAt"),
                            nextReviewAt = o.getLong("nextReviewAt")
                        )
                    )
                }
            }

            val mistakesList = buildList {
                val arr = root.optJSONArray("mistakes") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        MistakeLogEntity(
                            languageCode = o.getString("languageCode"),
                            vocabId = o.getString("vocabId"),
                            exerciseType = o.getString("exerciseType"),
                            userAnswer = o.getString("userAnswer"),
                            correctAnswer = o.getString("correctAnswer"),
                            timestamp = o.getLong("timestamp"),
                            resolved = o.optBoolean("resolved", false)
                        )
                    )
                }
            }

            val historyList = buildList {
                val arr = root.optJSONArray("history") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        LearningHistoryEntity(
                            languageCode = o.getString("languageCode"),
                            activityType = o.getString("activityType"),
                            titleFa = o.getString("titleFa"),
                            xpEarned = o.getInt("xpEarned"),
                            timestamp = o.getLong("timestamp")
                        )
                    )
                }
            }

            val achievementsList = buildList {
                val arr = root.optJSONArray("achievements") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        AchievementEntity(
                            achievementId = o.getString("achievementId"),
                            unlockedAt = if (o.isNull("unlockedAt")) null else o.getLong("unlockedAt"),
                            progressCurrent = o.getInt("progressCurrent"),
                            progressTarget = o.getInt("progressTarget")
                        )
                    )
                }
            }

            val dailyList = buildList {
                val arr = root.optJSONArray("dailyActivity") ?: JSONArray()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        DailyActivityEntity(
                            dateKey = o.getString("dateKey"),
                            xpEarned = o.getInt("xpEarned"),
                            lessonsCompleted = o.getInt("lessonsCompleted"),
                            exercisesCompleted = o.getInt("exercisesCompleted")
                        )
                    )
                }
            }

            dao.restoreFullSnapshot(
                languageProgress = langProgressList,
                completedLessons = completedList,
                vocabProgress = vocabList,
                mistakes = mistakesList,
                history = historyList,
                achievements = achievementsList,
                dailyActivities = dailyList
            )

            root.optJSONObject("preferences")?.let { p ->
                prefsRepo.restoreFromBackup(
                    selectedLanguageCode = p.optString("selectedLanguageCode", "en"),
                    nickname = p.optString("nickname", "زبان‌آموز دیمو"),
                    avatarIndex = p.optInt("avatarIndex", 0),
                    isDarkTheme = p.optBoolean("isDarkTheme", true),
                    soundEnabled = p.optBoolean("soundEnabled", true),
                    ttsSpeechRate = p.optDouble("ttsSpeechRate", 0.92).toFloat(),
                    dailyGoalXp = p.optInt("dailyGoalXp", 50)
                )
            }
            Unit
        }
    }
}
