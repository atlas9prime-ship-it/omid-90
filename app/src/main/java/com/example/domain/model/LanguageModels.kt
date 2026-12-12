package com.example.domain.model

import java.util.Locale

enum class SupportedLanguage(
    val code: String,
    val titleFa: String,
    val nativeTitle: String,
    val flagEmoji: String,
    val ttsLocale: Locale,
    val isFullCourse: Boolean,
    val worldCount: Int
) {
    ENGLISH(
        code = "en",
        titleFa = "انگلیسی",
        nativeTitle = "English",
        flagEmoji = "🇬🇧",
        ttsLocale = Locale.US,
        isFullCourse = true,
        worldCount = 20
    ),
    GERMAN(
        code = "de",
        titleFa = "آلمانی",
        nativeTitle = "Deutsch",
        flagEmoji = "🇩🇪",
        ttsLocale = Locale.GERMAN,
        isFullCourse = false,
        worldCount = 1
    ),
    FRENCH(
        code = "fr",
        titleFa = "فرانسوی",
        nativeTitle = "Français",
        flagEmoji = "🇫🇷",
        ttsLocale = Locale.FRENCH,
        isFullCourse = false,
        worldCount = 1
    ),
    SPANISH(
        code = "es",
        titleFa = "اسپانیایی",
        nativeTitle = "Español",
        flagEmoji = "🇪🇸",
        ttsLocale = Locale("es", "ES"),
        isFullCourse = false,
        worldCount = 1
    ),
    ITALIAN(
        code = "it",
        titleFa = "ایتالیایی",
        nativeTitle = "Italiano",
        flagEmoji = "🇮🇹",
        ttsLocale = Locale.ITALIAN,
        isFullCourse = false,
        worldCount = 1
    ),
    JAPANESE(
        code = "ja",
        titleFa = "ژاپنی",
        nativeTitle = "日本語",
        flagEmoji = "🇯🇵",
        ttsLocale = Locale.JAPANESE,
        isFullCourse = false,
        worldCount = 1
    );

    companion object {
        fun fromCode(code: String): SupportedLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class KnowledgeLevel(
    val code: String,
    val titleFa: String,
    val descriptionFa: String,
    val startingWorldId: Int
) {
    BEGINNER(
        code = "beginner",
        titleFa = "تازه‌کار (از صفر)",
        descriptionFa = "شروع از اولین قدم‌ها و واژگان پایه",
        startingWorldId = 1
    ),
    ELEMENTARY(
        code = "elementary",
        titleFa = "مقدماتی",
        descriptionFa = "آشنایی با سلام، اعداد و عبارات ساده",
        startingWorldId = 3
    ),
    INTERMEDIATE(
        code = "intermediate",
        titleFa = "متوسط",
        descriptionFa = "آماده برای مکالمات روزمره و سفر",
        startingWorldId = 7
    ),
    ADVANCED(
        code = "advanced",
        titleFa = "پیشرفته",
        descriptionFa = "تمرکز بر اصطلاحات، گرامر و تسلط کامل",
        startingWorldId = 14
    );

    companion object {
        fun fromCode(code: String): KnowledgeLevel =
            entries.firstOrNull { it.code == code } ?: BEGINNER
    }
}

enum class PartOfSpeech(val titleFa: String) {
    NOUN("اسم"),
    VERB("فعل"),
    ADJECTIVE("صفت"),
    ADVERB("قید"),
    PHRASE("عبارت"),
    PRONOUN("ضمیر"),
    NUMBER("عدد"),
    PREPOSITION("حرف اضافه")
}

enum class VisualCategory {
    GREETING,
    PEOPLE,
    HOME,
    FOOD,
    COLOR_OBJECT,
    TIME_NUMBER,
    CITY_PLACE,
    TRAVEL,
    SHOPPING,
    EMOTION,
    SCHOOL,
    WORK,
    NATURE,
    SPORT,
    COMMUNICATION,
    GRAMMAR
}

data class VocabItem(
    val id: String,
    val languageCode: String,
    val worldId: Int,
    val word: String,
    val persianTranslation: String,
    val pronunciationFa: String,
    val phonetic: String,
    val partOfSpeech: PartOfSpeech,
    val exampleSentence: String,
    val examplePersian: String,
    val visualCategory: VisualCategory,
    val visualIconKey: String
)

enum class WorldCoverArt {
    COSMOS,
    EVERYDAY,
    TRAVEL
}

data class WorldInfo(
    val id: Int,
    val titleFa: String,
    val subtitleFa: String,
    val descriptionFa: String,
    val accentStartHex: Long,
    val accentEndHex: Long,
    val coverArt: WorldCoverArt,
    val unitTitlesFa: List<String>
) {
    val totalLessons: Int get() = unitTitlesFa.size * 10
}

data class LessonRef(
    val languageCode: String,
    val worldId: Int,
    val unitIndex: Int,
    val lessonIndex: Int
) {
    val key: String get() = "${languageCode}_${worldId}_${unitIndex}_${lessonIndex}"
}

enum class ExerciseType(val titleFa: String, val instructionFa: String) {
    VOCAB_RECOGNITION("تشخیص واژه", "معنی فارسی درست این واژه را انتخاب کن:"),
    IMAGE_MATCHING("تطبیق تصویر", "کدام واژه با تصویر زیر مطابقت دارد؟"),
    WORD_MATCHING("جفت‌سازی واژه‌ها", "هر واژه را به معنی درست آن وصل کن:"),
    LISTENING_PRACTICE("تمرین شنیداری", "به تلفظ گوش بده و معنی درست را انتخاب کن:"),
    SPELLING_CHALLENGE("چالش املا", "با حروف زیر، واژه انگلیسی درست را بساز:"),
    SENTENCE_BUILDING("ساخت جمله", "واژه‌ها را مرتب کن تا جمله درست ساخته شود:"),
    MISSING_WORD("جای خالی", "واژه مناسب برای جای خالی را انتخاب کن:"),
    TRANSLATION_CHALLENGE("چالش ترجمه", "این جمله فارسی را به انگلیسی ترجمه کن:"),
    LISTENING_RECOGNITION("درک شنیداری جمله", "به جمله گوش بده و معنی فارسی آن را انتخاب کن:"),
    REVIEW_CHALLENGE("چالش مرور", "مرور واژگان قبلی برای تثبیت در حافظه:")
}

data class WordPair(
    val vocabId: String,
    val targetWord: String,
    val persianMeaning: String
)

data class Exercise(
    val id: String,
    val type: ExerciseType,
    val primaryVocab: VocabItem,
    val promptText: String,
    val subPromptText: String = "",
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val pairs: List<WordPair> = emptyList(),
    val tilePool: List<String> = emptyList(),
    val expectedSequence: List<String> = emptyList(),
    val explanationFa: String
)

enum class LessonSessionMode {
    STANDARD_LESSON,
    DAILY_CHALLENGE,
    SMART_REVIEW
}

data class AchievementDef(
    val id: String,
    val titleFa: String,
    val descriptionFa: String,
    val targetCount: Int,
    val badgeColorHex: Long,
    val iconKey: String
)
