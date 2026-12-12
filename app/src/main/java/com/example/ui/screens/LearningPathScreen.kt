package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.CourseCatalog
import com.example.domain.model.LessonRef
import com.example.domain.model.WorldInfo
import com.example.ui.DimoMainUiState
import com.example.ui.components.DimoGradientProgressBar
import com.example.ui.components.WorldCoverBannerImage
import com.example.ui.theme.DimoDarkNavy
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWhite

@Composable
fun LearningPathScreen(
    uiState: DimoMainUiState,
    onStartLesson: (LessonRef) -> Unit
) {
    val worlds = CourseCatalog.getWorldsForLanguage(uiState.activeLanguage.code)
    var selectedWorld by remember { mutableStateOf<WorldInfo?>(null) }

    if (selectedWorld != null) {
        BackHandler { selectedWorld = null }
    }

    AnimatedContent(
        targetState = selectedWorld,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "path_world_switch"
    ) { world ->
        if (world == null) {
            WorldsOverviewList(
                uiState = uiState,
                worlds = worlds,
                onSelectWorld = { selectedWorld = it }
            )
        } else {
            WorldUnitsDetailView(
                uiState = uiState,
                world = world,
                onBack = { selectedWorld = null },
                onStartLesson = onStartLesson
            )
        }
    }
}

@Composable
private fun WorldsOverviewList(
    uiState: DimoMainUiState,
    worlds: List<WorldInfo>,
    onSelectWorld: (WorldInfo) -> Unit
) {
    val frontierWorldId = uiState.languageProgress?.currentWorldId ?: 1

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "مسیر یادگیری ${uiState.activeLanguage.titleFa}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${worlds.size} جهان • هر جهان ۱۰ بخش و ۱۰۰ درس تعاملی",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(worlds, key = { it.id }) { world ->
                val worldCompleted = uiState.completedLessons.filter { it.worldId == world.id }
                val completedCount = worldCompleted.size
                val worldXp = worldCompleted.sumOf { it.xpEarned }
                val progress = (completedCount.toFloat() / world.totalLessons).coerceIn(0f, 1f)
                val isCompleted = completedCount >= world.totalLessons
                val isUnlocked = world.id <= frontierWorldId || completedCount > 0
                val isCurrent = world.id == frontierWorldId

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("world_card_${world.id}")
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onSelectWorld(world) },
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (isCurrent) 2.dp else 1.dp,
                        color = when {
                            isCompleted -> DimoSuccess
                            isCurrent -> DimoElectricBlue
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                        }
                    )
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(106.dp)
                        ) {
                            WorldCoverBannerImage(
                                coverArt = world.coverArt,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                Color(world.accentStartHex).copy(alpha = 0.78f),
                                                Color(world.accentEndHex).copy(alpha = 0.55f),
                                                DimoDarkNavy.copy(alpha = 0.85f)
                                            )
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "جهان ${world.id.toString().padStart(2, '0')} • ${world.subtitleFa}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFFE0E7FF)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = world.titleFa,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = DimoWhite
                                    )
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = DimoDarkNavy.copy(alpha = 0.72f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = when {
                                                isCompleted -> Icons.Rounded.Verified
                                                isUnlocked -> Icons.Rounded.PlayArrow
                                                else -> Icons.Rounded.Lock
                                            },
                                            contentDescription = null,
                                            tint = when {
                                                isCompleted -> DimoSuccess
                                                isUnlocked -> DimoWhite
                                                else -> Color(0xFF94A3B8)
                                            },
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = when {
                                                isCompleted -> "تکمیل"
                                                isCurrent -> "در حال یادگیری"
                                                isUnlocked -> "باز"
                                                else -> "قفل"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DimoWhite
                                        )
                                    }
                                }
                            }
                        }

                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = world.descriptionFa,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "$completedCount / ${world.totalLessons} درس",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${(progress * 100).toInt()}٪ • $worldXp XP",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DimoElectricBlue
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            DimoGradientProgressBar(progress = progress, height = 7.dp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WorldUnitsDetailView(
    uiState: DimoMainUiState,
    world: WorldInfo,
    onBack: () -> Unit,
    onStartLesson: (LessonRef) -> Unit
) {
    val completedSet = uiState.completedLessons
        .filter { it.worldId == world.id }
        .map { "${it.unitIndex}_${it.lessonIndex}" }
        .toSet()

    val currentWorldId = uiState.languageProgress?.currentWorldId ?: 1
    val currentUnitIndex = uiState.languageProgress?.currentUnitIndex ?: 1
    val currentLessonIndex = uiState.languageProgress?.currentLessonIndex ?: 1
    var feedbackHint by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("world_detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "بازگشت به جهان‌ها"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "جهان ${world.id}: ${world.titleFa}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "۱۰ بخش آموزشی • ۱۰۰ درس تعاملی",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (feedbackHint != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = DimoPrimaryPurple.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, DimoPrimaryPurple.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = feedbackHint!!,
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            items((1..10).toList(), key = { it }) { unitIndex ->
                val unitTitle = world.unitTitlesFa.getOrElse(unitIndex - 1) { "بخش $unitIndex" }
                val unitDone = (1..10).count { completedSet.contains("${unitIndex}_$it") }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "بخش $unitIndex: $unitTitle",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$unitDone از ۱۰ درس تکمیل شده",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (unitDone == 10) {
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = "بخش تکمیل‌شده",
                                    tint = DimoSuccess
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Winding Drops-style 2 rows of 5 nodes
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            listOf(1..5, 6..10).forEach { range ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    range.forEach { lessonIndex ->
                                        val isCompleted = completedSet.contains("${unitIndex}_$lessonIndex")
                                        val isFrontier = world.id == currentWorldId &&
                                            unitIndex == currentUnitIndex &&
                                            lessonIndex == currentLessonIndex
                                        val isBeforeFrontier = world.id < currentWorldId ||
                                            (world.id == currentWorldId && unitIndex < currentUnitIndex) ||
                                            (world.id == currentWorldId && unitIndex == currentUnitIndex && lessonIndex <= currentLessonIndex)
                                        val prevCompleted = lessonIndex == 1 && unitIndex == 1 && world.id <= currentWorldId ||
                                            completedSet.contains("${unitIndex}_${lessonIndex - 1}") ||
                                            (lessonIndex == 1 && completedSet.contains("${unitIndex - 1}_10"))
                                        val isUnlocked = isCompleted || isFrontier || isBeforeFrontier || prevCompleted

                                        val verticalShift = if (lessonIndex % 2 == 0) (-4).dp else 4.dp

                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier
                                                .offset(y = verticalShift)
                                                .testTag("lesson_node_${world.id}_${unitIndex}_$lessonIndex")
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable {
                                                    if (isUnlocked) {
                                                        onStartLesson(
                                                            LessonRef(
                                                                languageCode = uiState.activeLanguage.code,
                                                                worldId = world.id,
                                                                unitIndex = unitIndex,
                                                                lessonIndex = lessonIndex
                                                            )
                                                        )
                                                    } else {
                                                        feedbackHint = "برای باز شدن درس $lessonIndex از بخش $unitIndex، ابتدا درس قبلی را تکمیل کن."
                                                    }
                                                }
                                                .padding(4.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(50.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        when {
                                                            isCompleted -> Brush.linearGradient(
                                                                listOf(DimoSuccess, Color(0xFF059669))
                                                            )
                                                            isFrontier -> DimoPrimaryGradient
                                                            isUnlocked -> Brush.linearGradient(
                                                                listOf(
                                                                    DimoElectricBlue.copy(alpha = 0.25f),
                                                                    DimoPrimaryPurple.copy(alpha = 0.25f)
                                                                )
                                                            )
                                                            else -> Brush.linearGradient(
                                                                listOf(
                                                                    MaterialTheme.colorScheme.surfaceVariant,
                                                                    MaterialTheme.colorScheme.surfaceVariant
                                                                )
                                                            )
                                                        }
                                                    )
                                                    .border(
                                                        width = if (isFrontier) 2.5.dp else 1.dp,
                                                        color = when {
                                                            isFrontier -> DimoWhite
                                                            isCompleted -> DimoSuccess
                                                            isUnlocked -> DimoElectricBlue
                                                            else -> MaterialTheme.colorScheme.outline
                                                        },
                                                        shape = CircleShape
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                when {
                                                    isCompleted -> Icon(
                                                        imageVector = Icons.Rounded.CheckCircle,
                                                        contentDescription = "تکمیل‌شده",
                                                        tint = DimoWhite,
                                                        modifier = Modifier.size(22.dp)
                                                    )
                                                    isUnlocked -> Text(
                                                        text = "$lessonIndex",
                                                        style = MaterialTheme.typography.titleMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = if (isFrontier) DimoWhite else MaterialTheme.colorScheme.onSurface
                                                    )
                                                    else -> Icon(
                                                        imageVector = Icons.Rounded.Lock,
                                                        contentDescription = "قفل",
                                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "درس $lessonIndex",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isFrontier) DimoElectricBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
