package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CourseCatalog
import com.example.data.local.VocabProgressEntity
import com.example.domain.model.VocabItem
import com.example.ui.DimoMainUiState
import com.example.ui.components.DimoGradientButton
import com.example.ui.components.EnglishWordText
import com.example.ui.theme.DimoCyan
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWarning
import com.example.ui.theme.PlusJakartaFontFamily

private enum class VocabFilter(val titleFa: String) {
    ALL("همه لغات"),
    SAVED("نشان‌شده‌ها"),
    LEARNED("یادگرفته‌شده"),
    DIFFICULT("کلمات سخت"),
    HISTORY("تاریخچه مرور")
}

@Composable
fun VocabNotebookScreen(
    uiState: DimoMainUiState,
    onSpeak: (String) -> Unit,
    onToggleSaved: (String) -> Unit,
    onToggleDifficult: (String) -> Unit,
    onStartSmartReview: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf(VocabFilter.ALL) }
    var searchQuery by remember { mutableStateOf("") }

    val allVocab = remember(uiState.activeLanguage.code) {
        CourseCatalog.getVocabularyForLanguage(uiState.activeLanguage.code)
    }
    val progressMap = remember(uiState.vocabProgress) {
        uiState.vocabProgress.associateBy { it.vocabId }
    }

    val filteredList = remember(allVocab, progressMap, selectedFilter, searchQuery) {
        val q = searchQuery.trim().lowercase()
        val byFilter = when (selectedFilter) {
            VocabFilter.ALL -> allVocab
            VocabFilter.SAVED -> allVocab.filter { progressMap[it.id]?.isSaved == true }
            VocabFilter.LEARNED -> allVocab.filter { (progressMap[it.id]?.correctCount ?: 0) > 0 }
            VocabFilter.DIFFICULT -> allVocab.filter { progressMap[it.id]?.isDifficult == true }
            VocabFilter.HISTORY -> allVocab
                .filter { (progressMap[it.id]?.lastReviewedAt ?: 0L) > 0L }
                .sortedByDescending { progressMap[it.id]?.lastReviewedAt ?: 0L }
        }
        if (q.isEmpty()) {
            byFilter
        } else {
            byFilter.filter {
                it.word.lowercase().contains(q) ||
                    it.persianTranslation.contains(q) ||
                    it.exampleSentence.lowercase().contains(q)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "دفترچه لغات من",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${allVocab.size} واژه آموزشی • ${uiState.vocabProgress.count { it.isSaved }} نشان‌شده • ${uiState.vocabProgress.count { it.isDifficult }} واژه سخت",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                DimoGradientButton(
                    text = "شروع مرور هوشمند واژگان",
                    onClick = onStartSmartReview,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "start_smart_review_button",
                    leadingIcon = Icons.Rounded.Psychology
                )
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("vocab_search_input"),
                    placeholder = { Text("جستجو به فارسی یا انگلیسی...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "جستجو") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "پاک کردن جستجو")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp)
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(VocabFilter.entries) { filter ->
                        val active = filter == selectedFilter
                        FilterChip(
                            selected = active,
                            onClick = { selectedFilter = filter },
                            modifier = Modifier.testTag("vocab_filter_${filter.name.lowercase()}"),
                            label = { Text(filter.titleFa) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DimoElectricBlue.copy(alpha = 0.2f),
                                selectedLabelColor = DimoElectricBlue
                            )
                        )
                    }
                }
            }

            if (filteredList.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = DimoElectricBlue,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "واژه‌ای در این بخش پیدا نشد",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "درس‌ها را تمرین کن یا واژه‌های دلخواهت را نشان‌گذاری کن.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredList, key = { it.id }) { item ->
                    VocabNotebookCard(
                        item = item,
                        progress = progressMap[item.id],
                        onSpeak = { onSpeak(item.word) },
                        onSpeakExample = { onSpeak(item.exampleSentence) },
                        onToggleSaved = { onToggleSaved(item.id) },
                        onToggleDifficult = { onToggleDifficult(item.id) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun VocabNotebookCard(
    item: VocabItem,
    progress: VocabProgressEntity?,
    onSpeak: () -> Unit,
    onSpeakExample: () -> Unit,
    onToggleSaved: () -> Unit,
    onToggleDifficult: () -> Unit
) {
    val isSaved = progress?.isSaved == true
    val isDifficult = progress?.isDifficult == true
    val mastery = progress?.masteryLevel ?: 0

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (isDifficult) DimoWarning.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        EnglishWordText(
                            text = item.word,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = CircleShape,
                            color = DimoPrimaryPurple.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = item.partOfSpeech.titleFa,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = DimoPrimaryPurple
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${item.persianTranslation}  •  تلفظ: ${item.pronunciationFa}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = DimoCyan
                    )
                    Text(
                        text = item.phonetic,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = PlusJakartaFontFamily),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "تلفظ واژه",
                            tint = DimoElectricBlue
                        )
                    }
                    IconButton(onClick = onToggleDifficult) {
                        Icon(
                            imageVector = if (isDifficult) Icons.Rounded.WarningAmber else Icons.Rounded.ErrorOutline,
                            contentDescription = "نشان‌گذاری به‌عنوان سخت",
                            tint = if (isDifficult) DimoWarning else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onToggleSaved) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = "ذخیره در دفترچه",
                            tint = if (isSaved) DimoElectricBlue else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSpeakExample),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    EnglishWordText(
                        text = item.exampleSentence,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.examplePersian,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (progress != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "تسلط: سطح $mastery از ۵",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (mastery >= 3) DimoSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "درست: ${progress.correctCount}  |  غلط: ${progress.incorrectCount}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
