package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Games
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.domain.model.KnowledgeLevel
import com.example.domain.model.SupportedLanguage
import com.example.ui.components.DimoGradientButton
import com.example.ui.components.DimoLogoBadge
import com.example.ui.components.DimoMascotAvatar
import com.example.ui.theme.DimoCardDark
import com.example.ui.theme.DimoDarkNavy
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSecondaryLavender
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWhite
import com.example.ui.theme.PlusJakartaFontFamily
import kotlinx.coroutines.delay

@Composable
fun ReturningSplashScreen() {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(DimoDarkNavy, Color(0xFF0E1542), DimoDarkNavy)
                )
            )
            .safeDrawingPadding(),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + scaleIn(initialScale = 0.85f)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                DimoLogoBadge(size = 104.dp, animated = true)
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "DIMO Learning",
                    style = MaterialTheme.typography.headlineMedium.copy(fontFamily = PlusJakartaFontFamily),
                    fontWeight = FontWeight.Bold,
                    color = DimoWhite
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Learn. Practice. Grow.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = PlusJakartaFontFamily),
                    color = DimoSecondaryLavender
                )
            }
        }
    }
}

@Composable
fun FirstLaunchIntroScreen(
    onFinishIntro: (SupportedLanguage, KnowledgeLevel, Boolean) -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    var selectedLanguage by remember { mutableStateOf(SupportedLanguage.ENGLISH) }
    var selectedLevel by remember { mutableStateOf(KnowledgeLevel.BEGINNER) }
    var mascotVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(220)
        mascotVisible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(DimoDarkNavy, Color(0xFF10184B), DimoDarkNavy)
                )
            )
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top progress & back
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (step > 0) {
                    IconButton(
                        onClick = { step-- },
                        modifier = Modifier.testTag("intro_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "بازگشت",
                            tint = DimoWhite
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.size(48.dp))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    (0..3).forEach { idx ->
                        Box(
                            modifier = Modifier
                                .height(6.dp)
                                .width(if (idx == step) 28.dp else 10.dp)
                                .clip(CircleShape)
                                .background(
                                    if (idx <= step) DimoPrimaryGradient else Brush.linearGradient(
                                        listOf(Color(0xFF2B356B), Color(0xFF2B356B))
                                    )
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.size(48.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = step,
                modifier = Modifier.weight(1f),
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "intro_step"
            ) { currentStep ->
                when (currentStep) {
                    0 -> CinematicWelcomeStep(mascotVisible = mascotVisible)
                    1 -> OnboardingHowItWorksStep()
                    2 -> LanguageChoiceStep(
                        selected = selectedLanguage,
                        onSelect = { selectedLanguage = it }
                    )
                    else -> LevelChoiceStep(
                        selected = selectedLevel,
                        onSelect = { selectedLevel = it }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (step) {
                0 -> DimoGradientButton(
                    text = "بزن بریم!",
                    onClick = { step = 1 },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "intro_start_button",
                    leadingIcon = Icons.Rounded.PlayArrow
                )
                1 -> DimoGradientButton(
                    text = "انتخاب زبان یادگیری",
                    onClick = { step = 2 },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "intro_next_language_button"
                )
                2 -> DimoGradientButton(
                    text = "تعیین سطح دانش",
                    onClick = { step = 3 },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "intro_next_level_button"
                )
                else -> Column(modifier = Modifier.fillMaxWidth()) {
                    DimoGradientButton(
                        text = "شروع اولین درس",
                        onClick = { onFinishIntro(selectedLanguage, selectedLevel, true) },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "intro_start_first_lesson_button",
                        leadingIcon = Icons.Rounded.PlayArrow
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    TextButton(
                        onClick = { onFinishIntro(selectedLanguage, selectedLevel, false) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("intro_go_home_button")
                    ) {
                        Text(
                            text = "ورود به صفحه خانه",
                            color = DimoSecondaryLavender,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CinematicWelcomeStep(mascotVisible: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DimoLogoBadge(size = 86.dp, animated = true)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "DIMO Learning",
            style = MaterialTheme.typography.titleLarge.copy(fontFamily = PlusJakartaFontFamily),
            fontWeight = FontWeight.Bold,
            color = DimoSecondaryLavender
        )
        Spacer(modifier = Modifier.height(22.dp))

        AnimatedVisibility(
            visible = mascotVisible,
            enter = fadeIn() + slideInVertically { it / 2 } + scaleIn(initialScale = 0.75f)
        ) {
            DimoMascotAvatar(size = 152.dp, floatAnimate = true)
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "به دنیای جدید یادگیری زبان خوش اومدی!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = DimoWhite,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "هر روز یک قدم به تسلط نزدیک‌تر شو.",
            style = MaterialTheme.typography.titleMedium,
            color = DimoSecondaryLavender,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = DimoCardDark,
            border = BorderStroke(1.dp, DimoElectricBlue.copy(alpha = 0.35f))
        ) {
            Text(
                text = "کاملاً آفلاین، بدون نیاز به ثبت‌نام، با بازی‌های کوتاه و جذاب",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = DimoWhite.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun OnboardingHowItWorksStep() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DimoMascotAvatar(size = 96.dp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "دیمو چطور کمکت می‌کنه؟",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = DimoWhite,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))

        IntroFeatureCard(
            icon = Icons.Rounded.Games,
            title = "۱۰ مدل بازی تعاملی و کوتاه",
            description = "از تطبیق تصویر و شنیدار تا ساخت جمله و املا، بدون خستگی یاد بگیر.",
            accent = DimoElectricBlue
        )
        Spacer(modifier = Modifier.height(12.dp))
        IntroFeatureCard(
            icon = Icons.Rounded.Psychology,
            title = "مرور هوشمند و دفترچه لغات",
            description = "اشتباهاتت ذخیره می‌شن و با تکرار بافاصله در حافظه بلندمدت می‌مونن.",
            accent = DimoPrimaryPurple
        )
        Spacer(modifier = Modifier.height(12.dp))
        IntroFeatureCard(
            icon = Icons.Rounded.EmojiEvents,
            title = "۲۰ جهان یادگیری و امتیاز XP",
            description = "با هر پاسخ درست و درس کامل، سطح تو بالا می‌ره و مدال‌های جدید باز می‌شن.",
            accent = DimoSecondaryLavender
        )
    }
}

@Composable
private fun IntroFeatureCard(
    icon: ImageVector,
    title: String,
    description: String,
    accent: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = DimoCardDark,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = accent)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DimoWhite
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = DimoWhite.copy(alpha = 0.78f)
                )
            }
        }
    }
}

@Composable
private fun LanguageChoiceStep(
    selected: SupportedLanguage,
    onSelect: (SupportedLanguage) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "کدوم زبان رو می‌خوای یاد بگیری؟",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = DimoWhite,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "پیشرفت هر زبان به‌صورت مستقل روی دستگاه ذخیره می‌شه.",
            style = MaterialTheme.typography.bodyMedium,
            color = DimoSecondaryLavender,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(SupportedLanguage.entries) { lang ->
                val isSelected = lang == selected
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("intro_lang_${lang.code}")
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelect(lang) },
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) Color(0xFF1E295E) else DimoCardDark,
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) DimoElectricBlue else Color(0xFF283266)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = lang.flagEmoji, style = MaterialTheme.typography.displaySmall)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = lang.titleFa,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = DimoWhite
                        )
                        Text(
                            text = lang.nativeTitle,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = PlusJakartaFontFamily),
                            color = DimoSecondaryLavender
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = CircleShape,
                            color = if (lang.isFullCourse) DimoSuccess.copy(alpha = 0.2f) else DimoPrimaryPurple.copy(alpha = 0.25f)
                        ) {
                            Text(
                                text = if (lang.isFullCourse) "دوره کامل ۲۰ جهان" else "مقدماتی • جهان ۱",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (lang.isFullCourse) DimoSuccess else DimoSecondaryLavender
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LevelChoiceStep(
    selected: KnowledgeLevel,
    onSelect: (KnowledgeLevel) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "سطح فعلی خودت رو چطور می‌بینی؟",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = DimoWhite,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "مسیر یادگیری متناسب با انتخابت تنظیم می‌شه.",
            style = MaterialTheme.typography.bodyMedium,
            color = DimoSecondaryLavender,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        KnowledgeLevel.entries.forEach { level ->
            val isSelected = level == selected
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .testTag("intro_level_${level.code}")
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onSelect(level) },
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) Color(0xFF1E295E) else DimoCardDark,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) DimoElectricBlue else Color(0xFF283266)
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) DimoPrimaryGradient else Brush.linearGradient(
                                    listOf(Color(0xFF232C5D), Color(0xFF232C5D))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = DimoWhite
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = level.titleFa,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = DimoWhite
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = level.descriptionFa,
                            style = MaterialTheme.typography.bodySmall,
                            color = DimoWhite.copy(alpha = 0.78f)
                        )
                    }
                }
            }
        }
    }
}
