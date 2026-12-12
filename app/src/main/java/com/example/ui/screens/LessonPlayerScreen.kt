package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.ExerciseFeedback
import com.example.ui.LessonSessionState
import com.example.ui.components.DimoGradientButton
import com.example.ui.components.DimoGradientProgressBar
import com.example.ui.components.DimoMascotAvatar
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoError
import com.example.ui.theme.DimoGold
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWarning

@Composable
fun LessonPlayerScreen(
    session: LessonSessionState,
    savedVocabIds: Set<String>,
    onSpeak: (String, Boolean) -> Unit,
    onTapSound: () -> Unit,
    onToggleSaveVocab: (String) -> Unit,
    onSubmitAnswer: (Boolean, String) -> Unit,
    onAdvance: () -> Unit,
    onClose: () -> Unit
) {
    BackHandler { onClose() }

    if (session.isFinished) {
        LessonCompletionCelebration(
            session = session,
            onDone = onClose
        )
        return
    }

    val exercise = session.currentExercise ?: return
    val isBookmarked = savedVocabIds.contains(exercise.primaryVocab.id)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
        ) {
            // Top Arena Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.testTag("lesson_close_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = "خروج از درس")
                }

                DimoGradientProgressBar(
                    progress = session.progressFraction,
                    height = 10.dp,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Surface(
                    shape = CircleShape,
                    color = DimoGold.copy(alpha = 0.16f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = "امتیاز این درس",
                            tint = DimoGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "+${session.earnedXpInSession}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = DimoGold
                        )
                    }
                }

                IconButton(
                    onClick = { onToggleSaveVocab(exercise.primaryVocab.id) },
                    modifier = Modifier.testTag("lesson_bookmark_vocab_button")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "ذخیره در دفترچه لغات",
                        tint = if (isBookmarked) DimoElectricBlue else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Exercise Header Tag & Combo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = exercise.type.titleFa,
                        style = MaterialTheme.typography.labelLarge,
                        color = DimoElectricBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = exercise.type.instructionFa,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                if (session.comboCount >= 2) {
                    Surface(
                        shape = CircleShape,
                        color = DimoWarning.copy(alpha = 0.16f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = DimoWarning,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${session.comboCount}x",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = DimoWarning
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable Game Body
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp)
            ) {
                ExerciseGameContent(
                    exercise = exercise,
                    isLocked = session.feedback != null,
                    onSpeak = onSpeak,
                    onTapSound = onTapSound,
                    onSubmitAnswer = onSubmitAnswer
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Immediate Feedback Panel
            AnimatedVisibility(
                visible = session.feedback != null,
                enter = fadeIn() + slideInVertically { it / 2 }
            ) {
                session.feedback?.let { fb ->
                    FeedbackBanner(
                        feedback = fb,
                        isLastExercise = session.currentIndex + 1 >= session.exercises.size,
                        onContinue = onAdvance
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedbackBanner(
    feedback: ExerciseFeedback,
    isLastExercise: Boolean,
    onContinue: () -> Unit
) {
    val accent = if (feedback.isCorrect) DimoSuccess else DimoError

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (feedback.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Info,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (feedback.isCorrect) "آفرین! پاسخ درست بود" else "نیاز به مرور بیشتر",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                }
                if (feedback.xpGained > 0) {
                    Surface(
                        shape = CircleShape,
                        color = DimoGold.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "+${feedback.xpGained} XP",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = DimoGold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = feedback.messageFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(14.dp))

            DimoGradientButton(
                text = if (isLastExercise) "مشاهده نتیجه درس" else "ادامه",
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth(),
                testTag = "lesson_continue_button"
            )
        }
    }
}

@Composable
private fun LessonCompletionCelebration(
    session: LessonSessionState,
    onDone: () -> Unit
) {
    val total = session.exercises.size.coerceAtLeast(1)
    val accuracy = ((session.correctCount * 100f) / total).toInt().coerceIn(0, 100)
    val summary = session.rewardSummary
    val totalEarned = session.earnedXpInSession + (summary?.totalBonusXp ?: 30)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        DimoPrimaryPurple.copy(alpha = 0.18f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .safeDrawingPadding()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DimoMascotAvatar(size = 132.dp, floatAnimate = true)
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "تبریک! درس با موفقیت تمام شد",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = session.titleFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, DimoGold.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "+$totalEarned XP",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = DimoGold
                        )
                        Text(
                            text = "امتیاز کسب‌شده",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, DimoSuccess.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "$accuracy٪",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = DimoSuccess
                        )
                        Text(
                            text = "دقت پاسخ‌ها",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (summary != null && (summary.unitBonusXp > 0 || summary.worldBonusXp > 0)) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = DimoElectricBlue.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, DimoElectricBlue)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (summary.unitBonusXp > 0) {
                            Text(
                                text = "پاداش تکمیل بخش: +${summary.unitBonusXp} XP",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = DimoElectricBlue
                            )
                        }
                        if (summary.worldBonusXp > 0) {
                            Text(
                                text = "پاداش فتح جهان: +${summary.worldBonusXp} XP",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = DimoGold
                            )
                        }
                    }
                }
            }

            if (summary != null && summary.newlyUnlockedAchievements.isNotEmpty()) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = DimoPrimaryPurple.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, DimoPrimaryPurple)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = DimoGold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "دستاورد جدید باز شد!",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = summary.newlyUnlockedAchievements.joinToString(" • "),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))
            DimoGradientButton(
                text = "بازگشت و ادامه مسیر",
                onClick = onDone,
                modifier = Modifier.fillMaxWidth(),
                testTag = "lesson_celebration_done_button"
            )
        }
    }
}
