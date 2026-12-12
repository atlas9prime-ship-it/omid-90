package com.example.learning

import com.example.data.content.CourseCatalog
import com.example.domain.model.Exercise
import com.example.domain.model.ExerciseType
import com.example.domain.model.VocabItem
import com.example.domain.model.WordPair
import kotlin.random.Random

object ExerciseGenerator {

    fun generateLessonExercises(
        languageCode: String,
        worldId: Int,
        unitIndex: Int,
        lessonIndex: Int,
        reviewVocabIds: List<String> = emptyList()
    ): List<Exercise> {
        val allVocab = CourseCatalog.getVocabularyForLanguage(languageCode)
        val worldVocab = CourseCatalog.getVocabularyForWorld(languageCode, worldId)
            .ifEmpty { allVocab }

        val seed = (worldId * 1009) + (unitIndex * 97) + (lessonIndex * 13)
        val rng = Random(seed)

        // Pick 5 core words for this lesson deterministically
        val startIdx = ((unitIndex - 1) * 3 + (lessonIndex - 1)) % worldVocab.size
        val rotated = worldVocab.drop(startIdx) + worldVocab.take(startIdx)
        val coreWords = rotated.take(minOf(6, rotated.size))

        // Build review words from previously learned/mistake vocab or earlier worlds
        val reviewPool = reviewVocabIds.mapNotNull { id ->
            allVocab.firstOrNull { it.id == id }
        }.ifEmpty {
            allVocab.filter { it.worldId < worldId }.ifEmpty { allVocab }
        }

        // Rotate across all 10 game types smoothly so no two consecutive exercises have the same type
        val pattern = listOf(
            ExerciseType.VOCAB_RECOGNITION,
            ExerciseType.IMAGE_MATCHING,
            ExerciseType.LISTENING_PRACTICE,
            ExerciseType.WORD_MATCHING,
            ExerciseType.SPELLING_CHALLENGE,
            ExerciseType.MISSING_WORD,
            ExerciseType.SENTENCE_BUILDING,
            ExerciseType.TRANSLATION_CHALLENGE,
            ExerciseType.LISTENING_RECOGNITION,
            ExerciseType.REVIEW_CHALLENGE
        )

        // Pick 7 distinct non-consecutive types per lesson based on lessonIndex so every lesson feels fresh
        val offset = (lessonIndex + unitIndex) % pattern.size
        val selectedTypes = (0 until 7).map { i ->
            pattern[(offset + i) % pattern.size]
        }

        return selectedTypes.mapIndexed { idx, type ->
            val vocab = if (type == ExerciseType.REVIEW_CHALLENGE && reviewPool.isNotEmpty()) {
                reviewPool[idx % reviewPool.size]
            } else {
                coreWords[idx % coreWords.size]
            }
            buildExercise(
                id = "ex_${languageCode}_${worldId}_${unitIndex}_${lessonIndex}_$idx",
                type = type,
                vocab = vocab,
                pool = allVocab,
                rng = rng
            )
        }
    }

    fun generateDailyChallenge(languageCode: String, seed: Int): List<Exercise> {
        val allVocab = CourseCatalog.getVocabularyForLanguage(languageCode)
        val rng = Random(seed)
        val shuffled = allVocab.shuffled(rng).take(7)
        val types = listOf(
            ExerciseType.VOCAB_RECOGNITION,
            ExerciseType.LISTENING_PRACTICE,
            ExerciseType.IMAGE_MATCHING,
            ExerciseType.WORD_MATCHING,
            ExerciseType.MISSING_WORD,
            ExerciseType.SPELLING_CHALLENGE,
            ExerciseType.SENTENCE_BUILDING
        )
        return shuffled.mapIndexed { index, vocab ->
            buildExercise(
                id = "daily_${seed}_$index",
                type = types[index % types.size],
                vocab = vocab,
                pool = allVocab,
                rng = rng
            )
        }
    }

    fun generateSmartReview(
        languageCode: String,
        priorityVocabIds: List<String>
    ): List<Exercise> {
        val allVocab = CourseCatalog.getVocabularyForLanguage(languageCode)
        val rng = Random(System.currentTimeMillis().toInt())
        val priority = priorityVocabIds.mapNotNull { id ->
            allVocab.firstOrNull { it.id == id }
        }
        val combined = (priority + allVocab.shuffled(rng)).distinctBy { it.id }.take(7)
        val reviewTypes = listOf(
            ExerciseType.REVIEW_CHALLENGE,
            ExerciseType.LISTENING_PRACTICE,
            ExerciseType.SPELLING_CHALLENGE,
            ExerciseType.WORD_MATCHING,
            ExerciseType.MISSING_WORD,
            ExerciseType.LISTENING_RECOGNITION,
            ExerciseType.TRANSLATION_CHALLENGE
        )
        return combined.mapIndexed { index, vocab ->
            buildExercise(
                id = "review_${index}_${vocab.id}",
                type = reviewTypes[index % reviewTypes.size],
                vocab = vocab,
                pool = allVocab,
                rng = rng
            )
        }
    }

    private fun buildExercise(
        id: String,
        type: ExerciseType,
        vocab: VocabItem,
        pool: List<VocabItem>,
        rng: Random
    ): Exercise {
        val distractors = pool.filter { it.id != vocab.id }.shuffled(rng).take(3)

        return when (type) {
            ExerciseType.VOCAB_RECOGNITION,
            ExerciseType.REVIEW_CHALLENGE -> {
                val options = (listOf(vocab.persianTranslation) + distractors.map { it.persianTranslation })
                    .distinct()
                    .shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.word,
                    subPromptText = "${vocab.phonetic}  •  ${vocab.partOfSpeech.titleFa}",
                    options = options,
                    correctAnswer = vocab.persianTranslation,
                    explanationFa = "«${vocab.word}» به معنی «${vocab.persianTranslation}» است. مثال: ${vocab.exampleSentence}"
                )
            }

            ExerciseType.IMAGE_MATCHING -> {
                val options = (listOf(vocab.word) + distractors.map { it.word })
                    .distinct()
                    .shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.persianTranslation,
                    subPromptText = vocab.partOfSpeech.titleFa,
                    options = options,
                    correctAnswer = vocab.word,
                    explanationFa = "این تصویر نشانه واژه «${vocab.word}» (${vocab.persianTranslation}) است."
                )
            }

            ExerciseType.WORD_MATCHING -> {
                val group = (listOf(vocab) + distractors).distinctBy { it.id }.take(4)
                val pairs = group.map { WordPair(it.id, it.word, it.persianTranslation) }
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = "جفت‌سازی ۴ واژه",
                    subPromptText = "روی واژه و سپس معنی فارسی آن ضربه بزن",
                    pairs = pairs,
                    explanationFa = "آفرین! تمام جفت‌های واژه و معنی به‌درستی متصل شدند."
                )
            }

            ExerciseType.LISTENING_PRACTICE -> {
                val options = (listOf(vocab.persianTranslation) + distractors.map { it.persianTranslation })
                    .distinct()
                    .shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.word,
                    subPromptText = "تلفظ: ${vocab.pronunciationFa}",
                    options = options,
                    correctAnswer = vocab.persianTranslation,
                    explanationFa = "صدای پخش‌شده واژه «${vocab.word}» به معنی «${vocab.persianTranslation}» بود."
                )
            }

            ExerciseType.SPELLING_CHALLENGE -> {
                val cleanLetters = vocab.word.filter { it.isLetter() }.lowercase()
                val extraCount = if (cleanLetters.length <= 5) 2 else 1
                val alphabet = ('a'..'z').toList()
                val extras = List(extraCount) { alphabet[rng.nextInt(alphabet.size)] }
                val tiles = (cleanLetters.toList() + extras).map { it.toString() }.shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.persianTranslation,
                    subPromptText = "${vocab.phonetic}  •  ${cleanLetters.length} حرف",
                    correctAnswer = cleanLetters,
                    tilePool = tiles,
                    expectedSequence = cleanLetters.map { it.toString() },
                    explanationFa = "املای درست واژه «${vocab.persianTranslation}» برابر با «$cleanLetters» است."
                )
            }

            ExerciseType.SENTENCE_BUILDING -> {
                val tokens = tokenizeSentence(vocab.exampleSentence)
                val scrambled = tokens.shuffled(rng).let {
                    if (it == tokens && tokens.size > 1) it.reversed() else it
                }
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.examplePersian,
                    subPromptText = vocab.exampleSentence,
                    correctAnswer = tokens.joinToString(" "),
                    tilePool = scrambled,
                    expectedSequence = tokens,
                    explanationFa = "ترتیب درست جمله: «${vocab.exampleSentence}» (${vocab.examplePersian})"
                )
            }

            ExerciseType.MISSING_WORD -> {
                val regex = Regex("\\b${Regex.escape(vocab.word)}\\b", RegexOption.IGNORE_CASE)
                val blanked = if (regex.containsMatchIn(vocab.exampleSentence)) {
                    regex.replace(vocab.exampleSentence, "______")
                } else {
                    "I practice ______ every day."
                }
                val options = (listOf(vocab.word) + distractors.map { it.word })
                    .distinct()
                    .shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = blanked,
                    subPromptText = vocab.examplePersian,
                    options = options,
                    correctAnswer = vocab.word,
                    explanationFa = "واژه درست در جمله: «${vocab.word}» (${vocab.persianTranslation})"
                )
            }

            ExerciseType.TRANSLATION_CHALLENGE -> {
                val tokens = tokenizeSentence(vocab.exampleSentence)
                val distractorWords = distractors.map { it.word }.take(2)
                val tilePool = (tokens + distractorWords).shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.examplePersian,
                    subPromptText = "با انتخاب واژه‌ها جمله را به انگلیسی ترجمه کن",
                    correctAnswer = tokens.joinToString(" "),
                    tilePool = tilePool,
                    expectedSequence = tokens,
                    explanationFa = "ترجمه درست: «${vocab.exampleSentence}»"
                )
            }

            ExerciseType.LISTENING_RECOGNITION -> {
                val options = (listOf(vocab.examplePersian) + distractors.map { it.examplePersian })
                    .distinct()
                    .shuffled(rng)
                Exercise(
                    id = id,
                    type = type,
                    primaryVocab = vocab,
                    promptText = vocab.exampleSentence,
                    subPromptText = "به جمله انگلیسی گوش بده",
                    options = options,
                    correctAnswer = vocab.examplePersian,
                    explanationFa = "متن جمله: «${vocab.exampleSentence}» — معنی: «${vocab.examplePersian}»"
                )
            }
        }
    }

    private fun tokenizeSentence(sentence: String): List<String> {
        return sentence
            .replace("!", "")
            .replace("?", "")
            .replace(".", "")
            .replace(",", "")
            .replace(";", "")
            .trim()
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }
    }
}
