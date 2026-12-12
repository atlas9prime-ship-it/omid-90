package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CourseCatalog
import com.example.ui.DimoMainUiState
import com.example.ui.components.DimoGradientProgressBar
import com.example.ui.theme.DimoCyan
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoGold
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWarning
import com.example.ui.theme.DimoWhite

@Composable
fun AchievementsScreen(uiState: DimoMainUiState) {
    val achievementMap = uiState.achievements.associateBy { it.achievementId }
    val learnedWords = uiState.vocabProgress.count { it.correctCount > 0 }
    val unlockedCount = uiState.achievements.count { it.unlockedAt != null }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "دستاوردها و پیشرفت",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            // Level Hero Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, DimoElectricBlue.copy(alpha = 0.55f))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(DimoPrimaryGradient),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${uiState.userLevel}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DimoWhite
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "سطح ${uiState.userLevel} • ${uiState.levelTitleFa}",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$unlockedCount از ${CourseCatalog.achievements.size} نشان دستاورد باز شده",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        DimoGradientProgressBar(
                            progress = uiState.levelProgressFraction,
                            height = 10.dp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "تا سطح بعدی: ${(150 - ((uiState.languageProgress?.xp ?: 0) % 150))} امتیاز XP",
                            style = MaterialTheme.typography.labelMedium,
                            color = DimoElectricBlue
                        )
                    }
                }
            }

            // Summary Stats Grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatSummaryBox(
                        title = "${uiState.languageProgress?.xp ?: 0}",
                        subtitle = "امتیاز کل",
                        icon = Icons.Rounded.Bolt,
                        tint = DimoGold,
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryBox(
                        title = "${uiState.currentStreak} روز",
                        subtitle = "زنجیره روزانه",
                        icon = Icons.Rounded.LocalFireDepartment,
                        tint = DimoWarning,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatSummaryBox(
                        title = "$learnedWords",
                        subtitle = "واژه یادگرفته‌شده",
                        icon = Icons.Rounded.MenuBook,
                        tint = DimoCyan,
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryBox(
                        title = "${uiState.completedLessons.size}",
                        subtitle = "درس تکمیل‌شده",
                        icon = Icons.Rounded.Verified,
                        tint = DimoSuccess,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Text(
                    text = "نشان‌های افتخار",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            items(CourseCatalog.achievements, key = { it.id }) { def ->
                val state = achievementMap[def.id]
                val isUnlocked = state?.unlockedAt != null
                val current = state?.progressCurrent ?: 0
                val target = def.targetCount.coerceAtLeast(1)
                val fraction = (current.toFloat() / target).coerceIn(0f, 1f)
                val badgeColor = Color(def.badgeColorHex)

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (isUnlocked) 1.5.dp else 1.dp,
                        color = if (isUnlocked) badgeColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (isUnlocked) {
                                        Brush.linearGradient(listOf(badgeColor, DimoPrimaryPurple))
                                    } else {
                                        Brush.linearGradient(
                                            listOf(
                                                MaterialTheme.colorScheme.surfaceVariant,
                                                MaterialTheme.colorScheme.surfaceVariant
                                            )
                                        )
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = achievementIcon(def.iconKey),
                                contentDescription = def.titleFa,
                                tint = if (isUnlocked) DimoWhite else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = def.titleFa,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isUnlocked) "باز شد" else "$current / $target",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUnlocked) DimoSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = def.descriptionFa,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            DimoGradientProgressBar(progress = fraction, height = 6.dp)
                        }
                    }
                }
            }

            if (uiState.history.isNotEmpty()) {
                item {
                    Text(
                        text = "تاریخچه فعالیت‌های اخیر",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(uiState.history.take(10), key = { it.id }) { item ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.History,
                                    contentDescription = null,
                                    tint = DimoElectricBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = item.titleFa,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Text(
                                text = "+${item.xpEarned} XP",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = DimoGold
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun StatSummaryBox(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tint.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = subtitle, tint = tint)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun achievementIcon(key: String): ImageVector = when (key) {
    "rocket" -> Icons.Rounded.RocketLaunch
    "book", "library" -> Icons.Rounded.MenuBook
    "planet" -> Icons.Rounded.Public
    "fire" -> Icons.Rounded.LocalFireDepartment
    "crown" -> Icons.Rounded.WorkspacePremium
    "bolt" -> Icons.Rounded.Bolt
    "star" -> Icons.Rounded.Star
    else -> Icons.Rounded.EmojiEvents
}
