package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.CompositionLocalProvider
import com.example.domain.model.Exercise
import com.example.domain.model.ExerciseType
import com.example.ui.components.DimoGradientButton
import com.example.ui.components.EnglishWordText
import com.example.ui.components.VisualWordIllustrationCard
import com.example.ui.theme.DimoCyan
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoError
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSecondaryLavender
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWhite
import com.example.ui.theme.PlusJakartaFontFamily

@Composable
fun ExerciseGameContent(
    exercise: Exercise,
    isLocked: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onTapSound: () -> Unit,
    onSubmitAnswer: (isCorrect: Boolean, userAnswer: String) -> Unit
) {
    when (exercise.type) {
        ExerciseType.VOCAB_RECOGNITION,
        ExerciseType.REVIEW_CHALLENGE -> VocabRecognitionGame(
            exercise = exercise,
            isLocked = isLocked,
            onSpeak = onSpeak,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.IMAGE_MATCHING -> ImageMatchingGame(
            exercise = exercise,
            isLocked = isLocked,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.WORD_MATCHING -> WordMatchingGame(
            exercise = exercise,
            isLocked = isLocked,
            onTapSound = onTapSound,
            onSpeak = onSpeak,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.LISTENING_PRACTICE -> ListeningGame(
            exercise = exercise,
            isSentence = false,
            isLocked = isLocked,
            onSpeak = onSpeak,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.LISTENING_RECOGNITION -> ListeningGame(
            exercise = exercise,
            isSentence = true,
            isLocked = isLocked,
            onSpeak = onSpeak,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.SPELLING_CHALLENGE -> SpellingChallengeGame(
            exercise = exercise,
            isLocked = isLocked,
            onTapSound = onTapSound,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.SENTENCE_BUILDING,
        ExerciseType.TRANSLATION_CHALLENGE -> SentenceTileGame(
            exercise = exercise,
            isLocked = isLocked,
            onTapSound = onTapSound,
            onSubmitAnswer = onSubmitAnswer
        )

        ExerciseType.MISSING_WORD -> MissingWordGame(
            exercise = exercise,
            isLocked = isLocked,
            onSpeak = onSpeak,
            onSubmitAnswer = onSubmitAnswer
        )
    }
}

@Composable
private fun VocabRecognitionGame(
    exercise: Exercise,
    isLocked: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    var selected by remember(exercise.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (exercise.type == ExerciseType.REVIEW_CHALLENGE) {
            Surface(
                shape = CircleShape,
                color = DimoCyan.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, DimoCyan.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Psychology, contentDescription = null, tint = DimoCyan, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("مرور حافظه", style = MaterialTheme.typography.labelMedium, color = DimoCyan)
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EnglishWordText(
                    text = exercise.promptText,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = exercise.subPromptText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))
                AudioSpeakPill(
                    label = "شنیدن تلفظ",
                    onClick = { onSpeak(exercise.primaryVocab.word, false) }
                )
            }
        }

        ChoiceOptionsColumn(
            options = exercise.options,
            correctAnswer = exercise.correctAnswer,
            selected = selected,
            isLocked = isLocked,
            isEnglishOptions = false,
            onSelect = { choice ->
                selected = choice
                onSubmitAnswer(choice == exercise.correctAnswer, choice)
            }
        )
    }
}

@Composable
private fun ImageMatchingGame(
    exercise: Exercise,
    isLocked: Boolean,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    var selected by remember(exercise.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        VisualWordIllustrationCard(
            iconKey = exercise.primaryVocab.visualIconKey,
            category = exercise.primaryVocab.visualCategory,
            subtitleFa = exercise.promptText
        )

        ChoiceOptionsColumn(
            options = exercise.options,
            correctAnswer = exercise.correctAnswer,
            selected = selected,
            isLocked = isLocked,
            isEnglishOptions = true,
            onSelect = { choice ->
                selected = choice
                onSubmitAnswer(choice == exercise.correctAnswer, choice)
            }
        )
    }
}

@Composable
private fun ListeningGame(
    exercise: Exercise,
    isSentence: Boolean,
    isLocked: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    var selected by remember(exercise.id) { mutableStateOf<String?>(null) }

    LaunchedEffect(exercise.id) {
        onSpeak(exercise.promptText, false)
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, DimoPrimaryPurple.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(74.dp)
                        .clip(CircleShape)
                        .background(DimoPrimaryGradient)
                        .clickable { onSpeak(exercise.promptText, false) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GraphicEq,
                        contentDescription = "پخش تلفظ",
                        tint = DimoWhite,
                        modifier = Modifier.size(38.dp)
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = if (isSentence) "به جمله گوش بده و معنی آن را انتخاب کن" else "به واژه گوش بده و معنی آن را انتخاب کن",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    AudioSpeakPill(
                        label = "پخش عادی",
                        onClick = { onSpeak(exercise.promptText, false) }
                    )
                    AudioSpeakPill(
                        label = "پخش آهسته",
                        icon = Icons.Rounded.SlowMotionVideo,
                        onClick = { onSpeak(exercise.promptText, true) }
                    )
                }
            }
        }

        ChoiceOptionsColumn(
            options = exercise.options,
            correctAnswer = exercise.correctAnswer,
            selected = selected,
            isLocked = isLocked,
            isEnglishOptions = false,
            onSelect = { choice ->
                selected = choice
                onSubmitAnswer(choice == exercise.correctAnswer, choice)
            }
        )
    }
}

@Composable
private fun WordMatchingGame(
    exercise: Exercise,
    isLocked: Boolean,
    onTapSound: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    val leftItems = remember(exercise.id) { exercise.pairs.map { it.targetWord }.shuffled() }
    val rightItems = remember(exercise.id) { exercise.pairs.map { it.persianMeaning }.shuffled() }
    val matchedPairs = remember(exercise.id) { mutableStateListOf<String>() }
    var selectedWord by remember(exercise.id) { mutableStateOf<String?>(null) }
    var selectedMeaning by remember(exercise.id) { mutableStateOf<String?>(null) }
    var wrongFlash by remember(exercise.id) { mutableStateOf(false) }

    LaunchedEffect(selectedWord, selectedMeaning) {
        val w = selectedWord
        val m = selectedMeaning
        if (w != null && m != null) {
            val isMatch = exercise.pairs.any { it.targetWord == w && it.persianMeaning == m }
            if (isMatch) {
                onTapSound()
                matchedPairs.add(w)
                selectedWord = null
                selectedMeaning = null
                wrongFlash = false
                if (matchedPairs.size == exercise.pairs.size && !isLocked) {
                    onSubmitAnswer(true, "matched_all")
                }
            } else {
                wrongFlash = true
                kotlinx.coroutines.delay(450)
                selectedWord = null
                selectedMeaning = null
                wrongFlash = false
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "روی واژه انگلیسی و سپس معنی فارسی متناظر آن ضربه بزن (${matchedPairs.size}/${exercise.pairs.size})",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Persian meanings column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rightItems.forEach { meaning ->
                    val matchedWord = exercise.pairs.firstOrNull { it.persianMeaning == meaning }?.targetWord
                    val isMatched = matchedWord != null && matchedPairs.contains(matchedWord)
                    val isSelected = selectedMeaning == meaning
                    val borderColor = when {
                        isMatched -> DimoSuccess
                        isSelected && wrongFlash -> DimoError
                        isSelected -> DimoElectricBlue
                        else -> MaterialTheme.colorScheme.outline
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !isMatched && !isLocked) {
                                onTapSound()
                                selectedMeaning = meaning
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            isMatched -> DimoSuccess.copy(alpha = 0.16f)
                            isSelected -> DimoElectricBlue.copy(alpha = 0.16f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, borderColor)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                            Text(
                                text = meaning,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Target English words column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                leftItems.forEach { word ->
                    val isMatched = matchedPairs.contains(word)
                    val isSelected = selectedWord == word
                    val borderColor = when {
                        isMatched -> DimoSuccess
                        isSelected && wrongFlash -> DimoError
                        isSelected -> DimoPrimaryPurple
                        else -> MaterialTheme.colorScheme.outline
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !isMatched && !isLocked) {
                                onSpeak(word, false)
                                selectedWord = word
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            isMatched -> DimoSuccess.copy(alpha = 0.16f)
                            isSelected -> DimoPrimaryPurple.copy(alpha = 0.16f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, borderColor)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                            EnglishWordText(
                                text = word,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpellingChallengeGame(
    exercise: Exercise,
    isLocked: Boolean,
    onTapSound: () -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    val selectedIndices = remember(exercise.id) { mutableStateListOf<Int>() }
    val builtWord = selectedIndices.joinToString("") { exercise.tilePool[it] }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        VisualWordIllustrationCard(
            iconKey = exercise.primaryVocab.visualIconKey,
            category = exercise.primaryVocab.visualCategory,
            subtitleFa = "${exercise.promptText}  (${exercise.subPromptText})"
        )

        // Built letters box (LTR for English spelling)
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, DimoElectricBlue.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (builtWord.isEmpty()) "_ ".repeat(exercise.expectedSequence.size) else builtWord,
                        style = MaterialTheme.typography.headlineSmall.copy(fontFamily = PlusJakartaFontFamily),
                        fontWeight = FontWeight.Bold,
                        color = if (builtWord.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else DimoElectricBlue
                    )
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                exercise.tilePool.forEachIndexed { idx, letter ->
                    val isUsed = selectedIndices.contains(idx)
                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("spelling_tile_$idx")
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(enabled = !isUsed && !isLocked) {
                                onTapSound()
                                selectedIndices.add(idx)
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isUsed) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (isUsed) Color.Transparent else DimoPrimaryPurple.copy(alpha = 0.55f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = PlusJakartaFontFamily),
                                fontWeight = FontWeight.Bold,
                                color = if (isUsed) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                modifier = Modifier
                    .height(54.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(enabled = selectedIndices.isNotEmpty() && !isLocked) {
                        if (selectedIndices.isNotEmpty()) {
                            selectedIndices.removeAt(selectedIndices.lastIndex)
                        }
                    },
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Backspace, contentDescription = "پاک کردن حرف")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("حذف", style = MaterialTheme.typography.labelLarge)
                }
            }

            DimoGradientButton(
                text = "بررسی املا",
                onClick = {
                    val correct = builtWord.equals(exercise.correctAnswer, ignoreCase = true)
                    onSubmitAnswer(correct, builtWord)
                },
                enabled = builtWord.isNotEmpty() && !isLocked,
                modifier = Modifier.weight(1f),
                testTag = "check_spelling_button",
                leadingIcon = Icons.Rounded.Check
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceTileGame(
    exercise: Exercise,
    isLocked: Boolean,
    onTapSound: () -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    val selectedIndices = remember(exercise.id) { mutableStateListOf<Int>() }
    val assembled = selectedIndices.joinToString(" ") { exercise.tilePool[it] }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = exercise.promptText,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                if (exercise.type == ExerciseType.TRANSLATION_CHALLENGE) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = exercise.subPromptText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Constructed sentence box in LTR
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, DimoPrimaryPurple.copy(alpha = 0.5f))
            ) {
                FlowRow(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (selectedIndices.isEmpty()) {
                        Text(
                            text = "Tap words below to build the sentence...",
                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = PlusJakartaFontFamily),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        selectedIndices.forEachIndexed { pos, poolIdx ->
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(enabled = !isLocked) {
                                        onTapSound()
                                        selectedIndices.removeAt(pos)
                                    },
                                shape = RoundedCornerShape(12.dp),
                                color = DimoElectricBlue.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, DimoElectricBlue)
                            ) {
                                Text(
                                    text = exercise.tilePool[poolIdx],
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = PlusJakartaFontFamily),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                exercise.tilePool.forEachIndexed { idx, token ->
                    val used = selectedIndices.contains(idx)
                    Surface(
                        modifier = Modifier
                            .testTag("sentence_tile_$idx")
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(enabled = !used && !isLocked) {
                                onTapSound()
                                selectedIndices.add(idx)
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = if (used) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (used) Color.Transparent else MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = token,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            style = MaterialTheme.typography.titleSmall.copy(fontFamily = PlusJakartaFontFamily),
                            color = if (used) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f) else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        DimoGradientButton(
            text = "بررسی جمله",
            onClick = {
                val isCorrect = assembled.equals(exercise.correctAnswer, ignoreCase = true)
                onSubmitAnswer(isCorrect, assembled)
            },
            enabled = selectedIndices.isNotEmpty() && !isLocked,
            modifier = Modifier.fillMaxWidth(),
            testTag = "check_sentence_button",
            leadingIcon = Icons.Rounded.Check
        )
    }
}

@Composable
private fun MissingWordGame(
    exercise: Exercise,
    isLocked: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit
) {
    var selected by remember(exercise.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, DimoSecondaryLavender.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    EnglishWordText(
                        text = exercise.promptText,
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = exercise.subPromptText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                AudioSpeakPill(
                    label = "شنیدن جمله کامل",
                    onClick = { onSpeak(exercise.primaryVocab.exampleSentence, false) }
                )
            }
        }

        ChoiceOptionsColumn(
            options = exercise.options,
            correctAnswer = exercise.correctAnswer,
            selected = selected,
            isLocked = isLocked,
            isEnglishOptions = true,
            onSelect = { choice ->
                selected = choice
                onSubmitAnswer(choice.equals(exercise.correctAnswer, ignoreCase = true), choice)
            }
        )
    }
}

@Composable
private fun ChoiceOptionsColumn(
    options: List<String>,
    correctAnswer: String,
    selected: String?,
    isLocked: Boolean,
    isEnglishOptions: Boolean,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEachIndexed { idx, option ->
            val isThisSelected = selected == option
            val isCorrectOption = option.equals(correctAnswer, ignoreCase = true)
            val showOutcome = selected != null

            val borderColor = when {
                showOutcome && isCorrectOption -> DimoSuccess
                showOutcome && isThisSelected && !isCorrectOption -> DimoError
                isThisSelected -> DimoElectricBlue
                else -> MaterialTheme.colorScheme.outline
            }
            val bgColor = when {
                showOutcome && isCorrectOption -> DimoSuccess.copy(alpha = 0.16f)
                showOutcome && isThisSelected && !isCorrectOption -> DimoError.copy(alpha = 0.16f)
                else -> MaterialTheme.colorScheme.surface
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("option_button_$idx")
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(enabled = !isLocked) { onSelect(option) },
                shape = RoundedCornerShape(18.dp),
                color = bgColor,
                border = BorderStroke(if (showOutcome && (isCorrectOption || isThisSelected)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (isEnglishOptions) {
                        EnglishWordText(
                            text = option,
                            style = MaterialTheme.typography.titleMedium,
                            textAlign = TextAlign.Start
                        )
                    } else {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AudioSpeakPill(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector = Icons.AutoMirrored.Rounded.VolumeUp,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = DimoElectricBlue.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = DimoElectricBlue, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = DimoElectricBlue,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
