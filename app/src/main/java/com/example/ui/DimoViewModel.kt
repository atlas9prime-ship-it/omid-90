package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.DimoAudioManager
import com.example.data.content.CourseCatalog
import com.example.data.local.AchievementEntity
import com.example.data.local.BackupManager
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.DailyActivityEntity
import com.example.data.local.DimoDatabase
import com.example.data.local.LanguageProgressEntity
import com.example.data.local.LearningHistoryEntity
import com.example.data.local.MistakeLogEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.VocabProgressEntity
import com.example.data.repository.DimoRepository
import com.example.data.repository.LessonRewardSummary
import com.example.domain.model.Exercise
import com.example.domain.model.KnowledgeLevel
import com.example.domain.model.LessonRef
import com.example.domain.model.LessonSessionMode
import com.example.domain.model.SupportedLanguage
import com.example.learning.ExerciseGenerator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ExerciseFeedback(
    val isCorrect: Boolean,
    val messageFa: String,
    val xpGained: Int
)

data class LessonSessionState(
    val isActive: Boolean = false,
    val mode: LessonSessionMode = LessonSessionMode.STANDARD_LESSON,
    val lessonRef: LessonRef? = null,
    val titleFa: String = "",
    val exercises: List<Exercise> = emptyList(),
    val currentIndex: Int = 0,
    val correctCount: Int = 0,
    val earnedXpInSession: Int = 0,
    val comboCount: Int = 0,
    val feedback: ExerciseFeedback? = null,
    val rewardSummary: LessonRewardSummary? = null,
    val isFinished: Boolean = false
) {
    val currentExercise: Exercise? get() = exercises.getOrNull(currentIndex)
    val progressFraction: Float
        get() = if (exercises.isEmpty()) 0f else (currentIndex + if (feedback != null) 1 else 0).toFloat() / exercises.size
}

data class DimoMainUiState(
    val isLoaded: Boolean = false,
    val prefs: UserPreferences = UserPreferences(),
    val activeLanguage: SupportedLanguage = SupportedLanguage.ENGLISH,
    val languageProgress: LanguageProgressEntity? = null,
    val allLanguageProgress: List<LanguageProgressEntity> = emptyList(),
    val completedLessons: List<CompletedLessonEntity> = emptyList(),
    val vocabProgress: List<VocabProgressEntity> = emptyList(),
    val mistakes: List<MistakeLogEntity> = emptyList(),
    val history: List<LearningHistoryEntity> = emptyList(),
    val achievements: List<AchievementEntity> = emptyList(),
    val dailyActivities: List<DailyActivityEntity> = emptyList(),
    val currentStreak: Int = 0,
    val todayXp: Int = 0,
    val userLevel: Int = 1,
    val levelTitleFa: String = "نوآموز",
    val levelProgressFraction: Float = 0f,
    val statusMessage: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
class DimoViewModel(application: Application) : AndroidViewModel(application) {

    private val database = DimoDatabase.getInstance(application)
    private val dao = database.dimoDao()
    private val prefsRepo = UserPreferencesRepository(application)
    private val repository = DimoRepository(dao)
    private val backupManager = BackupManager(application, dao, prefsRepo)
    val audioManager = DimoAudioManager(application)

    private val _statusMessage = MutableStateFlow<String?>(null)
    private val _lessonSession = MutableStateFlow(LessonSessionState())
    val lessonSession: StateFlow<LessonSessionState> = _lessonSession.asStateFlow()

    val uiState: StateFlow<DimoMainUiState> = prefsRepo.preferencesFlow
        .flatMapLatest { prefs ->
            val lang = SupportedLanguage.fromCode(prefs.selectedLanguageCode)
            audioManager.updateSettings(
                soundEnabled = prefs.soundEnabled,
                speechRate = prefs.ttsSpeechRate,
                locale = lang.ttsLocale
            )
            val coreFlow = combine(
                repository.observeLanguageProgress(lang.code),
                repository.observeAllLanguageProgress(),
                repository.observeCompletedLessons(lang.code),
                repository.observeVocabProgress(lang.code),
                repository.observeMistakes(lang.code)
            ) { lp, allLp, lessons, vocab, mistakes ->
                Tuple5(lp, allLp, lessons, vocab, mistakes)
            }
            val metaFlow = combine(
                repository.observeLearningHistory(),
                repository.observeAchievements(),
                repository.observeDailyActivities(),
                _statusMessage
            ) { history, achievements, daily, statusMsg ->
                Tuple4(history, achievements, daily, statusMsg)
            }
            combine(coreFlow, metaFlow) { core, meta ->
                val xp = core.first?.xp ?: 0
                val level = 1 + (xp / 150)
                val levelProgress = (xp % 150) / 150f
                val todayKey = DimoRepository.todayDateKey()
                val todayXp = meta.third.firstOrNull { it.dateKey == todayKey }?.xpEarned ?: 0
                DimoMainUiState(
                    isLoaded = true,
                    prefs = prefs,
                    activeLanguage = lang,
                    languageProgress = core.first,
                    allLanguageProgress = core.second,
                    completedLessons = core.third,
                    vocabProgress = core.fourth,
                    mistakes = core.fifth,
                    history = meta.first,
                    achievements = meta.second,
                    dailyActivities = meta.third,
                    currentStreak = DimoRepository.calculateStreak(meta.third),
                    todayXp = todayXp,
                    userLevel = level,
                    levelTitleFa = levelTitleFor(level),
                    levelProgressFraction = levelProgress,
                    statusMessage = meta.fourth
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DimoMainUiState()
        )

    init {
        viewModelScope.launch {
            repository.ensureAchievementSeeded()
        }
    }

    fun completeFirstLaunchSetup(
        language: SupportedLanguage,
        level: KnowledgeLevel,
        startImmediately: Boolean
    ) {
        viewModelScope.launch {
            repository.initializeLanguage(language.code, level)
            prefsRepo.completeIntro(language.code)
            if (startImmediately) {
                val worldId = level.startingWorldId.coerceIn(1, CourseCatalog.getWorldsForLanguage(language.code).size)
                startLesson(LessonRef(language.code, worldId, 1, 1))
            }
        }
    }

    fun switchLanguage(language: SupportedLanguage) {
        viewModelScope.launch {
            repository.ensureLanguageInitialized(language.code)
            prefsRepo.setSelectedLanguage(language.code)
        }
    }

    fun updateNickname(name: String) {
        viewModelScope.launch { prefsRepo.setNickname(name) }
    }

    fun updateAvatar(index: Int) {
        viewModelScope.launch { prefsRepo.setAvatarIndex(index) }
    }

    fun toggleTheme(isDark: Boolean) {
        viewModelScope.launch { prefsRepo.setDarkTheme(isDark) }
    }

    fun toggleSound(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setSoundEnabled(enabled) }
    }

    fun updateTtsSpeed(rate: Float) {
        viewModelScope.launch { prefsRepo.setTtsSpeechRate(rate) }
    }

    fun updateDailyGoal(xp: Int) {
        viewModelScope.launch { prefsRepo.setDailyGoalXp(xp) }
    }

    fun saveLastRoute(route: String) {
        viewModelScope.launch { prefsRepo.setLastRoute(route) }
    }

    fun toggleVocabSaved(vocabId: String) {
        viewModelScope.launch {
            repository.toggleVocabSaved(uiState.value.activeLanguage.code, vocabId)
        }
    }

    fun toggleVocabDifficult(vocabId: String) {
        viewModelScope.launch {
            repository.toggleVocabDifficult(uiState.value.activeLanguage.code, vocabId)
        }
    }

    fun startCurrentLesson() {
        val state = uiState.value
        val lp = state.languageProgress
        val ref = LessonRef(
            languageCode = state.activeLanguage.code,
            worldId = lp?.currentWorldId ?: 1,
            unitIndex = lp?.currentUnitIndex ?: 1,
            lessonIndex = lp?.currentLessonIndex ?: 1
        )
        startLesson(ref)
    }

    fun startLesson(ref: LessonRef) {
        viewModelScope.launch {
            val priorityIds = repository.getPriorityReviewVocabIds(ref.languageCode)
            val exercises = ExerciseGenerator.generateLessonExercises(
                languageCode = ref.languageCode,
                worldId = ref.worldId,
                unitIndex = ref.unitIndex,
                lessonIndex = ref.lessonIndex,
                reviewVocabIds = priorityIds
            )
            val world = CourseCatalog.getWorld(ref.languageCode, ref.worldId)
            val title = "${world.titleFa} • بخش ${ref.unitIndex} • درس ${ref.lessonIndex}"
            _lessonSession.value = LessonSessionState(
                isActive = true,
                mode = LessonSessionMode.STANDARD_LESSON,
                lessonRef = ref,
                titleFa = title,
                exercises = exercises
            )
        }
    }

    fun startDailyChallenge() {
        val langCode = uiState.value.activeLanguage.code
        val seed = DimoRepository.todayDateKey().hashCode()
        val exercises = ExerciseGenerator.generateDailyChallenge(langCode, seed)
        _lessonSession.value = LessonSessionState(
            isActive = true,
            mode = LessonSessionMode.DAILY_CHALLENGE,
            lessonRef = null,
            titleFa = "چالش روزانه دیمو",
            exercises = exercises
        )
    }

    fun startSmartReview() {
        viewModelScope.launch {
            val langCode = uiState.value.activeLanguage.code
            val priorityIds = repository.getPriorityReviewVocabIds(langCode)
            val exercises = ExerciseGenerator.generateSmartReview(langCode, priorityIds)
            _lessonSession.value = LessonSessionState(
                isActive = true,
                mode = LessonSessionMode.SMART_REVIEW,
                lessonRef = null,
                titleFa = "مرور هوشمند واژگان",
                exercises = exercises
            )
        }
    }

    fun submitExerciseResult(isCorrect: Boolean, userAnswer: String) {
        val session = _lessonSession.value
        val exercise = session.currentExercise ?: return
        if (session.feedback != null) return

        if (isCorrect) audioManager.playCorrect() else audioManager.playIncorrect()

        viewModelScope.launch {
            val langCode = session.lessonRef?.languageCode ?: uiState.value.activeLanguage.code
            val xpGained = repository.recordExerciseOutcome(
                languageCode = langCode,
                vocabId = exercise.primaryVocab.id,
                exerciseTypeName = exercise.type.name,
                isCorrect = isCorrect,
                userAnswer = userAnswer,
                correctAnswer = exercise.correctAnswer.ifEmpty { exercise.primaryVocab.persianTranslation }
            )
            val praise = listOf(
                "عالی بود! همین‌طور ادامه بده.",
                "دقیق و سریع! آفرین.",
                "فوق‌العاده! یک قدم به تسلط نزدیک‌تر شدی.",
                "درست گفتی! حافظه‌ات عالی کار می‌کنه."
            ).random()

            _lessonSession.update { cur ->
                cur.copy(
                    correctCount = cur.correctCount + if (isCorrect) 1 else 0,
                    earnedXpInSession = cur.earnedXpInSession + xpGained,
                    comboCount = if (isCorrect) cur.comboCount + 1 else 0,
                    feedback = ExerciseFeedback(
                        isCorrect = isCorrect,
                        messageFa = if (isCorrect) praise else exercise.explanationFa,
                        xpGained = xpGained
                    )
                )
            }
        }
    }

    fun advanceExercise() {
        val session = _lessonSession.value
        if (session.currentIndex + 1 < session.exercises.size) {
            _lessonSession.update {
                it.copy(currentIndex = it.currentIndex + 1, feedback = null)
            }
        } else {
            finishLessonSession()
        }
    }

    private fun finishLessonSession() {
        val session = _lessonSession.value
        if (session.isFinished) return
        audioManager.playCelebration()
        viewModelScope.launch {
            val total = session.exercises.size.coerceAtLeast(1)
            val accuracy = ((session.correctCount * 100f) / total).toInt().coerceIn(0, 100)
            val summary = repository.completeLesson(
                lessonRef = session.lessonRef,
                sessionTitleFa = session.titleFa,
                accuracyPercent = accuracy,
                exerciseXpAlreadyEarned = session.earnedXpInSession
            )
            _lessonSession.update {
                it.copy(
                    isFinished = true,
                    feedback = null,
                    rewardSummary = summary
                )
            }
        }
    }

    fun closeLessonSession() {
        _lessonSession.value = LessonSessionState()
    }

    fun exportBackup(uri: Uri) {
        viewModelScope.launch {
            val result = backupManager.exportToUri(uri)
            _statusMessage.value = if (result.isSuccess) {
                "نسخه پشتیبان با موفقیت ذخیره شد."
            } else {
                "خطا در ذخیره‌سازی نسخه پشتیبان."
            }
        }
    }

    fun importBackup(uri: Uri) {
        viewModelScope.launch {
            val result = backupManager.importFromUri(uri)
            _statusMessage.value = if (result.isSuccess) {
                "اطلاعات و پیشرفت شما با موفقیت بازیابی شد."
            } else {
                "فایل پشتیبان معتبر نیست یا خوانده نشد."
            }
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.shutdown()
    }

    private fun levelTitleFor(level: Int): String = when {
        level <= 2 -> "نوآموز پرانرژی"
        level <= 5 -> "جوینده واژه‌ها"
        level <= 10 -> "مسافر زبان"
        level <= 20 -> "سخنور ماهر"
        else -> "استاد دیمو"
    }

    private data class Tuple4<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
    private data class Tuple5<A, B, C, D, E>(val first: A, val second: B, val third: C, val fourth: D, val fifth: E)
}
