package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.CourseCatalog
import com.example.data.local.DimoDatabase
import com.example.data.repository.DimoRepository
import com.example.domain.model.ExerciseType
import com.example.domain.model.KnowledgeLevel
import com.example.domain.model.LessonRef
import com.example.domain.model.SupportedLanguage
import com.example.learning.ExerciseGenerator
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DimoLearningEngineTest {

    private lateinit var database: DimoDatabase
    private lateinit var repository: DimoRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, DimoDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = DimoRepository(database.dimoDao())
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun `english course has 20 worlds with 10 units and 100 lessons each`() {
        val worlds = CourseCatalog.getWorldsForLanguage("en")
        assertEquals(20, worlds.size)
        worlds.forEach { world ->
            assertEquals(10, world.unitTitlesFa.size)
            assertEquals(100, world.totalLessons)
            val vocab = CourseCatalog.getVocabularyForWorld("en", world.id)
            assertTrue("World ${world.id} should have vocab", vocab.size >= 12)
        }
        assertEquals(6, SupportedLanguage.entries.size)
    }

    @Test
    fun `exercise generator covers all 10 game types without consecutive repeats`() {
        val generatedTypes = mutableSetOf<ExerciseType>()
        for (lesson in 1..10) {
            val exercises = ExerciseGenerator.generateLessonExercises("en", 1, 1, lesson)
            assertEquals(7, exercises.size)
            for (i in 0 until exercises.size - 1) {
                assertFalse(
                    "Consecutive duplicate exercise type in lesson $lesson",
                    exercises[i].type == exercises[i + 1].type
                )
            }
            exercises.forEach { ex ->
                generatedTypes.add(ex.type)
                when (ex.type) {
                    ExerciseType.WORD_MATCHING -> assertEquals(4, ex.pairs.size)
                    ExerciseType.SPELLING_CHALLENGE,
                    ExerciseType.SENTENCE_BUILDING,
                    ExerciseType.TRANSLATION_CHALLENGE -> assertTrue(ex.tilePool.isNotEmpty())
                    else -> assertTrue(ex.options.contains(ex.correctAnswer))
                }
            }
        }
        assertEquals(ExerciseType.entries.toSet(), generatedTypes)
    }

    @Test
    fun `repository awards XP records mistakes and unlocks achievements`() = runTest {
        repository.initializeLanguage("en", KnowledgeLevel.BEGINNER)

        val gained = repository.recordExerciseOutcome(
            languageCode = "en",
            vocabId = "en_w1_1",
            exerciseTypeName = ExerciseType.VOCAB_RECOGNITION.name,
            isCorrect = true,
            userAnswer = "سلام",
            correctAnswer = "سلام"
        )
        assertEquals(10, gained)

        val zeroGained = repository.recordExerciseOutcome(
            languageCode = "en",
            vocabId = "en_w1_2",
            exerciseTypeName = ExerciseType.VOCAB_RECOGNITION.name,
            isCorrect = false,
            userAnswer = "نه",
            correctAnswer = "بله"
        )
        assertEquals(0, zeroGained)

        val mistakes = repository.observeMistakes("en").first()
        assertEquals(1, mistakes.size)
        assertEquals("en_w1_2", mistakes.first().vocabId)

        val summary = repository.completeLesson(
            lessonRef = LessonRef("en", 1, 1, 1),
            sessionTitleFa = "اولین درس",
            accuracyPercent = 85,
            exerciseXpAlreadyEarned = 10
        )
        assertEquals(30, summary.baseLessonXp)
        assertTrue(summary.newlyUnlockedAchievements.isNotEmpty())

        val langProgress = repository.observeLanguageProgress("en").first()
        assertNotNull(langProgress)
        assertEquals(40, langProgress!!.xp)
        assertEquals(2, langProgress.currentLessonIndex)
    }
}
