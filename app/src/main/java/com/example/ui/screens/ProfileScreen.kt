package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.domain.model.SupportedLanguage
import com.example.ui.DimoMainUiState
import com.example.ui.components.AvatarBadge
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoSecondaryLavender
import com.example.ui.theme.PlusJakartaFontFamily

@Composable
fun ProfileScreen(
    uiState: DimoMainUiState,
    onUpdateNickname: (String) -> Unit,
    onUpdateAvatar: (Int) -> Unit,
    onSwitchLanguage: (SupportedLanguage) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onToggleDarkTheme: (Boolean) -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onUpdateTtsRate: (Float) -> Unit,
    onExportBackup: (Uri) -> Unit,
    onImportBackup: (Uri) -> Unit
) {
    var showNicknameDialog by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) onExportBackup(uri)
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) onImportBackup(uri)
    }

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
                    text = "پروفایل و تنظیمات",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            // Local Profile Card (No Registration)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AvatarBadge(avatarIndex = uiState.prefs.avatarIndex, size = 64.dp)
                                Spacer(modifier = Modifier.width(14.dp))
                                Column {
                                    Text(
                                        text = uiState.prefs.nickname,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "پروفایل محلی آفلاین • سطح ${uiState.userLevel}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            IconButton(
                                onClick = { showNicknameDialog = true },
                                modifier = Modifier.testTag("edit_nickname_button")
                            ) {
                                Icon(Icons.Rounded.Edit, contentDescription = "ویرایش نام کاربری")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "انتخاب آواتار",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            (0..5).forEach { idx ->
                                AvatarBadge(
                                    avatarIndex = idx,
                                    size = 46.dp,
                                    selected = uiState.prefs.avatarIndex == idx,
                                    onClick = { onUpdateAvatar(idx) }
                                )
                            }
                        }
                    }
                }
            }

            // Language Switcher with Independent Progress
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Translate, contentDescription = null, tint = DimoElectricBlue)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "زبان یادگیری فعال",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        val progressByLang = uiState.allLanguageProgress.associateBy { it.languageCode }
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            SupportedLanguage.entries.forEach { lang ->
                                val active = lang == uiState.activeLanguage
                                val langXp = progressByLang[lang.code]?.xp ?: 0
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("profile_lang_${lang.code}")
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSwitchLanguage(lang) },
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (active) DimoElectricBlue.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                    border = BorderStroke(1.dp, if (active) DimoElectricBlue else Color.Transparent)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(text = lang.flagEmoji)
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = "${lang.titleFa} (${lang.nativeTitle})",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                        Text(
                                            text = "$langXp XP",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (active) DimoElectricBlue else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Daily Goal & Theme & Audio Settings
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "هدف روزانه (XP)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(30, 50, 100, 150).forEach { xpGoal ->
                                FilterChip(
                                    selected = uiState.prefs.dailyGoalXp == xpGoal,
                                    onClick = { onUpdateDailyGoal(xpGoal) },
                                    label = { Text("$xpGoal") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = DimoElectricBlue.copy(alpha = 0.2f),
                                        selectedLabelColor = DimoElectricBlue
                                    )
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = DimoSecondaryLavender)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("حالت تاریک دیمو", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                    Text("پس‌زمینه سرمه‌ای تیره یا روشن", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Switch(
                                checked = uiState.prefs.isDarkTheme,
                                onCheckedChange = onToggleDarkTheme,
                                modifier = Modifier.testTag("theme_switch")
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = DimoElectricBlue)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("افکت‌های صوتی بازی", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                    Text("پخش صدای پاسخ درست و پاداش‌ها", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Switch(
                                checked = uiState.prefs.soundEnabled,
                                onCheckedChange = onToggleSound,
                                modifier = Modifier.testTag("sound_switch")
                            )
                        }

                        Column {
                            Text(
                                text = "سرعت تلفظ صوتی: ${String.format("%.1fx", uiState.prefs.ttsSpeechRate)}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Slider(
                                value = uiState.prefs.ttsSpeechRate,
                                onValueChange = onUpdateTtsRate,
                                valueRange = 0.6f..1.25f
                            )
                        }
                    }
                }
            }

            // Local Backup & Restore (Offline SAF)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "پشتیبان‌گیری و بازیابی محلی",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "تمام پیشرفت‌ها به‌صورت خودکار روی دستگاه ذخیره می‌شوند. برای انتقال یا اطمینان بیشتر می‌توانید فایل پشتیبان بسازید.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { exportLauncher.launch("dimo_learning_backup.json") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("export_backup_button")
                            ) {
                                Icon(Icons.Rounded.Backup, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("ذخیره پشتیبان")
                            }
                            OutlinedButton(
                                onClick = { importLauncher.launch(arrayOf("application/json")) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("import_backup_button")
                            ) {
                                Icon(Icons.Rounded.Restore, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("بازیابی فایل")
                            }
                        }
                    }
                }
            }

            // Official Brand Tagline Footer
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "DIMO Learning — Learn. Practice. Grow.",
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = PlusJakartaFontFamily),
                        color = DimoSecondaryLavender,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "نسخه ۱.۰ • یادگیری آفلاین و بدون نیاز به حساب کاربری",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (showNicknameDialog) {
        var draft by remember(uiState.prefs.nickname) { mutableStateOf(uiState.prefs.nickname) }
        AlertDialog(
            onDismissRequest = { showNicknameDialog = false },
            title = { Text("نام نمایشی شما", fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    singleLine = true,
                    label = { Text("نام دلخواه") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdateNickname(draft)
                        showNicknameDialog = false
                    }
                ) {
                    Text("ذخیره")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNicknameDialog = false }) {
                    Text("انصراف")
                }
            }
        )
    }
}
