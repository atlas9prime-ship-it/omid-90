package com.example.data.content

import com.example.domain.model.AchievementDef
import com.example.domain.model.PartOfSpeech
import com.example.domain.model.VisualCategory
import com.example.domain.model.VocabItem
import com.example.domain.model.WorldCoverArt
import com.example.domain.model.WorldInfo

object CourseCatalog {

    val unitStageLabelsFa = listOf(
        "واژه‌های کلیدی",
        "شنیدار و تلفظ",
        "کاربرد در جمله",
        "تمرین ترکیبی",
        "ساختار و املا",
        "تثبیت حافظه",
        "گفتگوی کوتاه",
        "چالش سرعت",
        "مرور هوشمند",
        "آزمون پایان بخش"
    )

    val englishWorlds: List<WorldInfo> = listOf(
        WorldInfo(1, "اولین قدم‌ها", "شروع پرقدرت", "واژه‌های پایه برای ورود به دنیای انگلیسی", 0xFF2878FF, 0xFF7138F5, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(2, "سلام و احوالپرسی", "ارتباط اولیه", "آشنایی، ادب و احوالپرسی روزمره", 0xFF3B82F6, 0xFF8B5CF6, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(3, "خانواده و دوستان", "روابط انسانی", "نام اعضای خانواده و واژگان صمیمی", 0xFF6366F1, 0xFFA855F7, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(4, "خانه و زندگی", "محیط پیرامون", "وسایل منزل، اتاق‌ها و کارهای روزانه", 0xFF0EA5E9, 0xFF6366F1, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(5, "غذا و نوشیدنی", "سفره و طعم‌ها", "نام خوراکی‌ها، وعده‌ها و سفارش غذا", 0xFF2563EB, 0xFF9333EA, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(6, "رنگ‌ها و اشیا", "توصیف دنیای اطراف", "رنگ‌های اصلی و وسایل کاربردی روزمره", 0xFF38BDF8, 0xFF7138F5, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(7, "اعداد و زمان", "تقویم و ساعت", "شمارش، روزهای هفته، ماه‌ها و برنامه‌ریزی", 0xFF4F46E5, 0xFF7C3AED, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(8, "شهر و مکان‌ها", "گشت‌وگذار شهری", "آدرس‌پرسی و شناخت اماکن مهم شهر", 0xFF2878FF, 0xFF5B21B6, WorldCoverArt.TRAVEL, unitStageLabelsFa),
        WorldInfo(9, "سفر و گردشگری", "ماجراجویی جهانی", "فرودگاه، هتل، بلیط و مکالمات سفر", 0xFF0284C7, 0xFF7138F5, WorldCoverArt.TRAVEL, unitStageLabelsFa),
        WorldInfo(10, "خرید و فروشگاه", "انتخاب و پرداخت", "پرسیدن قیمت، تخفیف، سایز و خرید", 0xFF2563EB, 0xFFA78BFA, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(11, "احساسات و شخصیت", "دنیای درون", "بیان احساسات و توصیف ویژگی‌های شخصیتی", 0xFF7138F5, 0xFFEC4899, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(12, "مدرسه و آموزش", "مسیر دانش", "واژگان کلاس، امتحان، مطالعه و یادگیری", 0xFF2878FF, 0xFF06B6D4, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(13, "کار و شغل", "آینده حرفه‌ای", "محیط کار، جلسات، مهارت‌ها و اهداف", 0xFF1D4ED8, 0xFF7138F5, WorldCoverArt.EVERYDAY, unitStageLabelsFa),
        WorldInfo(14, "طبیعت و حیوانات", "سیاره زنده", "کوه‌ها، دریاها، آب‌وهوا و جانوران", 0xFF059669, 0xFF2878FF, WorldCoverArt.TRAVEL, unitStageLabelsFa),
        WorldInfo(15, "ورزش و سرگرمی", "انرژی و نشاط", "ورزش‌ها، موسیقی، هنر و اوقات فراغت", 0xFF2878FF, 0xFF8B5CF6, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(16, "ارتباطات روزمره", "گفتگوی روان", "پیام، تماس، بیان نظر و همدلی", 0xFF4338CA, 0xFF7138F5, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(17, "مکالمات کاربردی", "موقعیت‌های واقعی", "پیشنهاد دادن، تأیید کردن و هماهنگی", 0xFF0EA5E9, 0xFF7138F5, WorldCoverArt.TRAVEL, unitStageLabelsFa),
        WorldInfo(18, "گرامر و ساختار جمله", "معماری زبان", "حروف ربط، افعال کمکی و جمله‌سازی دقیق", 0xFF6D28D9, 0xFF2878FF, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(19, "اصطلاحات و عبارات پیشرفته", "بیان حرفه‌ای", "عبارات کلیدی برای سخن گفتن طبیعی‌تر", 0xFF2878FF, 0xFF9333EA, WorldCoverArt.COSMOS, unitStageLabelsFa),
        WorldInfo(20, "تسلط و مکالمات پیشرفته", "قله مهارت", "تسلط کامل در گفتگو، تحلیل و سخنوری", 0xFF7138F5, 0xFFF59E0B, WorldCoverArt.COSMOS, unitStageLabelsFa)
    )

    private val starterOtherLanguagesVocab: List<VocabItem> = listOf(
        // German (World 1)
        VocabItem("de_w1_1", "de", 1, "Hallo", "سلام", "هالو", "/haˈloː/", PartOfSpeech.PHRASE, "Hallo, mein Freund!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
        VocabItem("de_w1_2", "de", 1, "Danke", "ممنون", "دانکِه", "/ˈdaŋkə/", PartOfSpeech.PHRASE, "Danke für deine Hilfe.", "ممنون بابت کمکت.", VisualCategory.GREETING, "heart"),
        VocabItem("de_w1_3", "de", 1, "Wasser", "آب", "واسِر", "/ˈvasɐ/", PartOfSpeech.NOUN, "Ich trinke frisches Wasser.", "من آب تازه می‌نوشم.", VisualCategory.FOOD, "water"),
        VocabItem("de_w1_4", "de", 1, "Buch", "کتاب", "بوخ", "/buːx/", PartOfSpeech.NOUN, "Das Buch ist sehr gut.", "این کتاب بسیار خوب است.", VisualCategory.SCHOOL, "book"),
        VocabItem("de_w1_5", "de", 1, "Freund", "دوست", "فرویند", "/fʁɔʏnt/", PartOfSpeech.NOUN, "Er ist mein guter Freund.", "او دوست خوب من است.", VisualCategory.PEOPLE, "people"),
        VocabItem("de_w1_6", "de", 1, "lernen", "یاد گرفتن", "لِرنِن", "/ˈlɛʁnən/", PartOfSpeech.VERB, "Wir lernen jeden Tag Deutsch.", "ما هر روز آلمانی یاد می‌گیریم.", VisualCategory.SCHOOL, "lightbulb"),

        // French (World 1)
        VocabItem("fr_w1_1", "fr", 1, "Bonjour", "سلام", "بُنژور", "/bɔ̃.ʒuʁ/", PartOfSpeech.PHRASE, "Bonjour, mon ami!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
        VocabItem("fr_w1_2", "fr", 1, "Merci", "ممنون", "مِرسی", "/mɛʁ.si/", PartOfSpeech.PHRASE, "Merci beaucoup pour tout.", "خیلی ممنون بابت همه‌چیز.", VisualCategory.GREETING, "heart"),
        VocabItem("fr_w1_3", "fr", 1, "eau", "آب", "او", "/o/", PartOfSpeech.NOUN, "Je bois de l'eau fraîche.", "من آب خنک می‌نوشم.", VisualCategory.FOOD, "water"),
        VocabItem("fr_w1_4", "fr", 1, "livre", "کتاب", "لیور", "/livʁ/", PartOfSpeech.NOUN, "Ce livre est magnifique.", "این کتاب فوق‌العاده است.", VisualCategory.SCHOOL, "book"),
        VocabItem("fr_w1_5", "fr", 1, "ami", "دوست", "امی", "/a.mi/", PartOfSpeech.NOUN, "Tu es mon meilleur ami.", "تو بهترین دوست من هستی.", VisualCategory.PEOPLE, "people"),
        VocabItem("fr_w1_6", "fr", 1, "apprendre", "یاد گرفتن", "آپراندْر", "/a.pʁɑ̃dʁ/", PartOfSpeech.VERB, "J'aime apprendre le français.", "یادگیری فرانسوی را دوست دارم.", VisualCategory.SCHOOL, "lightbulb"),

        // Spanish (World 1)
        VocabItem("es_w1_1", "es", 1, "Hola", "سلام", "اُلا", "/ˈola/", PartOfSpeech.PHRASE, "Hola, mi amigo!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
        VocabItem("es_w1_2", "es", 1, "Gracias", "ممنون", "گراسیاس", "/ˈɡɾaθjas/", PartOfSpeech.PHRASE, "Muchas gracias por tu ayuda.", "خیلی ممنون بابت کمکت.", VisualCategory.GREETING, "heart"),
        VocabItem("es_w1_3", "es", 1, "agua", "آب", "آگوا", "/ˈaɣwa/", PartOfSpeech.NOUN, "Quiero beber agua fría.", "می‌خواهم آب خنک بنوشم.", VisualCategory.FOOD, "water"),
        VocabItem("es_w1_4", "es", 1, "libro", "کتاب", "لیبرو", "/ˈliβɾo/", PartOfSpeech.NOUN, "Leo un libro nuevo.", "من یک کتاب جدید می‌خوانم.", VisualCategory.SCHOOL, "book"),
        VocabItem("es_w1_5", "es", 1, "amigo", "دوست", "آمیگو", "/aˈmiɣo/", PartOfSpeech.NOUN, "Eres un gran amigo.", "تو یک دوست عالی هستی.", VisualCategory.PEOPLE, "people"),
        VocabItem("es_w1_6", "es", 1, "aprender", "یاد گرفتن", "آپرِندِر", "/apɾenˈdeɾ/", PartOfSpeech.VERB, "Quiero aprender español hoy.", "می‌خواهم امروز اسپانیایی یاد بگیرم.", VisualCategory.SCHOOL, "lightbulb"),

        // Italian (World 1)
        VocabItem("it_w1_1", "it", 1, "Ciao", "سلام", "چائو", "/ˈtʃa.o/", PartOfSpeech.PHRASE, "Ciao, amico mio!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
        VocabItem("it_w1_2", "it", 1, "Grazie", "ممنون", "گراتسیه", "/ˈɡrat.tsje/", PartOfSpeech.PHRASE, "Grazie per il tuo aiuto.", "ممنون بابت کمکت.", VisualCategory.GREETING, "heart"),
        VocabItem("it_w1_3", "it", 1, "acqua", "آب", "آکوا", "/ˈak.kwa/", PartOfSpeech.NOUN, "Bevo acqua fresca.", "آب خنک می‌نوشم.", VisualCategory.FOOD, "water"),
        VocabItem("it_w1_4", "it", 1, "libro", "کتاب", "لیبرو", "/ˈli.bro/", PartOfSpeech.NOUN, "Questo libro è bello.", "این کتاب زیباست.", VisualCategory.SCHOOL, "book"),
        VocabItem("it_w1_5", "it", 1, "amico", "دوست", "آمیکو", "/aˈmi.ko/", PartOfSpeech.NOUN, "Marco è un caro amico.", "مارکو یک دوست عزیز است.", VisualCategory.PEOPLE, "people"),
        VocabItem("it_w1_6", "it", 1, "imparare", "یاد گرفتن", "ایمپارارِه", "/im.paˈra.re/", PartOfSpeech.VERB, "Amo imparare l'italiano.", "عاشق یادگیری ایتالیایی هستم.", VisualCategory.SCHOOL, "lightbulb"),

        // Japanese (World 1)
        VocabItem("ja_w1_1", "ja", 1, "Konnichiwa", "سلام", "کُنیچیوا", "/kon.ni.tɕi.wa/", PartOfSpeech.PHRASE, "Konnichiwa, tomodachi!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
        VocabItem("ja_w1_2", "ja", 1, "Arigato", "ممنون", "آریگاتو", "/a.ɾi.ɡa.toː/", PartOfSpeech.PHRASE, "Arigato gozaimasu.", "بسیار سپاسگزارم.", VisualCategory.GREETING, "heart"),
        VocabItem("ja_w1_3", "ja", 1, "Mizu", "آب", "میزو", "/mi.zɯ/", PartOfSpeech.NOUN, "Mizu o kudasai.", "لطفاً آب بدهید.", VisualCategory.FOOD, "water"),
        VocabItem("ja_w1_4", "ja", 1, "Hon", "کتاب", "هُن", "/hoɴ/", PartOfSpeech.NOUN, "Kono hon wa omoshiroi desu.", "این کتاب جالب است.", VisualCategory.SCHOOL, "book"),
        VocabItem("ja_w1_5", "ja", 1, "Tomodachi", "دوست", "توموداچی", "/to.mo.da.tɕi/", PartOfSpeech.NOUN, "Anata wa ii tomodachi desu.", "تو دوست خوبی هستی.", VisualCategory.PEOPLE, "people"),
        VocabItem("ja_w1_6", "ja", 1, "Manabu", "یاد گرفتن", "مانابو", "/ma.na.bɯ/", PartOfSpeech.VERB, "Mainichi nihongo o manabu.", "هر روز ژاپنی یاد می‌گیرم.", VisualCategory.SCHOOL, "lightbulb")
    )

    val allEnglishVocab: List<VocabItem> by lazy {
        englishVocabWorlds1To10 + englishVocabWorlds11To20
    }

    fun getWorldsForLanguage(languageCode: String): List<WorldInfo> {
        return if (languageCode == "en") {
            englishWorlds
        } else {
            listOf(englishWorlds.first())
        }
    }

    fun getWorld(languageCode: String, worldId: Int): WorldInfo {
        val worlds = getWorldsForLanguage(languageCode)
        return worlds.firstOrNull { it.id == worldId } ?: worlds.first()
    }

    fun getVocabularyForLanguage(languageCode: String): List<VocabItem> {
        return if (languageCode == "en") {
            allEnglishVocab
        } else {
            starterOtherLanguagesVocab.filter { it.languageCode == languageCode }
        }
    }

    fun getVocabularyForWorld(languageCode: String, worldId: Int): List<VocabItem> {
        return getVocabularyForLanguage(languageCode).filter { it.worldId == worldId }
    }

    fun getVocabularyById(languageCode: String, vocabId: String): VocabItem? {
        return getVocabularyForLanguage(languageCode).firstOrNull { it.id == vocabId }
    }

    val achievements: List<AchievementDef> = listOf(
        AchievementDef(
            id = "first_lesson",
            titleFa = "اولین قدم طلایی",
            descriptionFa = "تکمیل اولین درس در مسیر یادگیری",
            targetCount = 1,
            badgeColorHex = 0xFF2878FF,
            iconKey = "rocket"
        ),
        AchievementDef(
            id = "words_100",
            titleFa = "شکارچی ۱۰۰ واژه",
            descriptionFa = "یادگیری یا تمرین ۱۰۰ واژه در دفترچه لغات",
            targetCount = 100,
            badgeColorHex = 0xFF7138F5,
            iconKey = "book"
        ),
        AchievementDef(
            id = "words_500",
            titleFa = "گنجینه ۵۰۰ واژه",
            descriptionFa = "تسلط بر ۵۰۰ واژه و مرور موفق",
            targetCount = 500,
            badgeColorHex = 0xFFA78BFA,
            iconKey = "library"
        ),
        AchievementDef(
            id = "first_world",
            titleFa = "فاتح اولین جهان",
            descriptionFa = "تکمیل تمام ۱۰۰ درس اولین جهان یادگیری",
            targetCount = 1,
            badgeColorHex = 0xFF10B981,
            iconKey = "planet"
        ),
        AchievementDef(
            id = "streak_7",
            titleFa = "شعله ۷ روزه",
            descriptionFa = "۷ روز متوالی تمرین بدون وقفه",
            targetCount = 7,
            badgeColorHex = 0xFFF59E0B,
            iconKey = "fire"
        ),
        AchievementDef(
            id = "streak_30",
            titleFa = "استاد ۳۰ روزه",
            descriptionFa = "۳۰ روز متوالی یادگیری مستمر",
            targetCount = 30,
            badgeColorHex = 0xFFFBBF24,
            iconKey = "crown"
        ),
        AchievementDef(
            id = "xp_1000",
            titleFa = "قهرمان ۱۰۰۰ امتیاز",
            descriptionFa = "کسب ۱۰۰۰ امتیاز XP در زبان فعال",
            targetCount = 1000,
            badgeColorHex = 0xFF22D3EE,
            iconKey = "bolt"
        ),
        AchievementDef(
            id = "perfect_lesson",
            titleFa = "دقت صددرصد",
            descriptionFa = "پایان یک درس بدون هیچ خطا",
            targetCount = 1,
            badgeColorHex = 0xFFEC4899,
            iconKey = "star"
        )
    )
}
