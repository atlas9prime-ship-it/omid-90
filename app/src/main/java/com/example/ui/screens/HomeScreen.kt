package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CourseCatalog
import com.example.domain.model.SupportedLanguage
import com.example.ui.DimoMainUiState
import com.example.ui.components.DimoGradientButton
import com.example.ui.components.DimoGradientProgressBar
import com.example.ui.components.DimoMascotAvatar
import com.example.ui.components.DimoStatPill
import com.example.ui.components.WorldCoverBannerImage
import com.example.ui.theme.DimoCyan
import com.example.ui.theme.DimoDarkNavy
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoGold
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWarning
import com.example.ui.theme.DimoWhite

@Composable
fun HomeScreen(
    uiState: DimoMainUiState,
    onContinueLearning: () -> Unit,
    onStartDailyChallenge: () -> Unit,
    onStartVocabReview: () -> Unit,
    onOpenLearningPath: () -> Unit,
    onSwitchLanguage: (SupportedLanguage) -> Unit
) {
    var showLanguageDialog by remember { mutableStateOf(false) }

    val worlds = CourseCatalog.getWorldsForLanguage(uiState.activeLanguage.code)
    val currentWorldId = (uiState.languageProgress?.currentWorldId ?: 1).coerceIn(1, worlds.size)
    val currentUnit = uiState.languageProgress?.currentUnitIndex ?: 1
    val currentLesson = uiState.languageProgress?.currentLessonIndex ?: 1
    val currentWorld = CourseCatalog.getWorld(uiState.activeLanguage.code, currentWorldId)

    val totalLessonsInCourse = worlds.sumOf { it.totalLessons }.coerceAtLeast(1)
    val completedCount = uiState.completedLessons.size
    val overallCourseProgress = (completedCount.toFloat() / totalLessonsInCourse).coerceIn(0f, 1f)
    val worldCompleted = uiState.completedLessons.count { it.worldId == currentWorldId }
    val worldProgress = (worldCompleted.toFloat() / currentWorld.totalLessons).coerceIn(0f, 1f)

    val dailyGoalXp = uiState.prefs.dailyGoalXp.coerceAtLeast(1)
    val dailyGoalProgress = (uiState.todayXp.toFloat() / dailyGoalXp).coerceIn(0f, 1f)
    val unresolvedMistakesCount = uiState.mistakes.count { !it.resolved }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header with Mascot Greeting + Language Switcher
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        DimoMascotAvatar(size = 64.dp, floatAnimate = true)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "سلام، ${uiState.prefs.nickname}!",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "دیمو: آماده یک تمرین کوتاه و پرانرژی هستی؟",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .testTag("home_language_chip")
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showLanguageDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = uiState.activeLanguage.flagEmoji)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = uiState.activeLanguage.titleFa,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                            Icon(
                                imageVector = Icons.Rounded.ExpandMore,
                                contentDescription = "تغییر زبان",
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Gamification Stats Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DimoStatPill(
                        icon = Icons.Rounded.Star,
                        valueText = "سطح ${uiState.userLevel}",
                        labelText = uiState.levelTitleFa,
                        tint = DimoElectricBlue,
                        modifier = Modifier.weight(1f)
                    )
                    DimoStatPill(
                        icon = Icons.Rounded.Bolt,
                        valueText = "${uiState.languageProgress?.xp ?: 0}",
                        labelText = "مجموع XP",
                        tint = DimoGold,
                        modifier = Modifier.weight(1f)
                    )
                    DimoStatPill(
                        icon = Icons.Rounded.LocalFireDepartment,
                        valueText = "${uiState.currentStreak} روز",
                        labelText = "زنجیره روزانه",
                        tint = DimoWarning,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Daily Goal Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "هدف یادگیری امروز",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${uiState.todayXp} از $dailyGoalXp XP",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (dailyGoalProgress >= 1f) DimoSuccess else DimoElectricBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        DimoGradientProgressBar(progress = dailyGoalProgress, height = 10.dp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (dailyGoalProgress >= 1f) {
                                "آفرین! هدف امروزت کامل شد."
                            } else {
                                "فقط ${dailyGoalXp - uiState.todayXp} امتیاز تا تکمیل هدف روزانه باقی مونده."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Hero Current World + Continue Learning Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, DimoElectricBlue.copy(alpha = 0.55f))
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                        ) {
                            WorldCoverBannerImage(
                                coverArt = currentWorld.coverArt,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                Color.Transparent,
                                                DimoDarkNavy.copy(alpha = 0.88f)
                                            )
                                        )
                                    )
                            )
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(14.dp),
                                shape = CircleShape,
                                color = DimoDarkNavy.copy(alpha = 0.78f),
                                border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.6f))
                            ) {
                                Text(
                                    text = "جهان ${currentWorld.id} از ${worlds.size}",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DimoWhite
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = currentWorld.titleFa,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DimoWhite
                                )
                                Text(
                                    text = "بخش $currentUnit • درس $currentLesson",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFC4B5FD)
                                )
                            }
                        }

                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "پیشرفت این جهان",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${(worldProgress * 100).toInt()}٪ ($worldCompleted/${currentWorld.totalLessons})",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DimoElectricBlue
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            DimoGradientProgressBar(progress = worldProgress, height = 9.dp)
                            Spacer(modifier = Modifier.height(16.dp))
                            DimoGradientButton(
                                text = "ادامه یادگیری",
                                onClick = onContinueLearning,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "continue_learning_button",
                                leadingIcon = Icons.Rounded.PlayArrow
                            )
                        }
                    }
                }
            }

            // Quick Actions: Daily Challenge & Vocab Review
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        title = "چالش روزانه",
                        subtitle = "۷ تمرین ترکیبی و سریع",
                        badgeText = "+۳۰ XP",
                        icon = Icons.Rounded.AutoAwesome,
                        accentColor = DimoPrimaryPurple,
                        testTag = "daily_challenge_card",
                        onClick = onStartDailyChallenge,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "مرور لغات",
                        subtitle = if (unresolvedMistakesCount > 0) {
                            "$unresolvedMistakesCount واژه نیازمند مرور"
                        } else {
                            "تثبیت واژه‌های یادگرفته‌شده"
                        },
                        badgeText = "هوشمند",
                        icon = Icons.Rounded.Psychology,
                        accentColor = DimoCyan,
                        testTag = "vocab_review_quick_card",
                        onClick = onStartVocabReview,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Overall Course Progress Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("overall_progress_card")
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { onOpenLearningPath() },
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(DimoPrimaryGradient),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = DimoWhite
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "پیشرفت کل دوره ${uiState.activeLanguage.titleFa}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${(overallCourseProgress * 100).toInt()}٪",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = DimoElectricBlue
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            DimoGradientProgressBar(progress = overallCourseProgress, height = 8.dp)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "$completedCount از $totalLessonsInCourse درس تکمیل شده • مشاهده مسیر کامل",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("انتخاب زبان یادگیری", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SupportedLanguage.entries.forEach { lang ->
                        val active = lang == uiState.activeLanguage
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    onSwitchLanguage(lang)
                                    showLanguageDialog = false
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = if (active) DimoElectricBlue.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(
                                1.dp,
                                if (active) DimoElectricBlue else Color.Transparent
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = lang.flagEmoji)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = lang.titleFa,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = if (lang.isFullCourse) "۲۰ جهان کامل" else "جهان ۱ (مقدماتی)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (active) {
                                    Text(
                                        text = "فعال",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DimoElectricBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text("بستن")
                }
            }
        )
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .testTag(testTag)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accentColor.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = accentColor)
                }
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = badgeText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                minLines = 2
            )
        }
    }
}
