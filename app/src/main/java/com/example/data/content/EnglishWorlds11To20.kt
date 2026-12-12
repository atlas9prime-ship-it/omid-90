package com.example.data.content

import com.example.domain.model.PartOfSpeech
import com.example.domain.model.VisualCategory
import com.example.domain.model.VocabItem

private fun en(
    id: String,
    worldId: Int,
    word: String,
    fa: String,
    pronFa: String,
    ipa: String,
    pos: PartOfSpeech,
    exEn: String,
    exFa: String,
    cat: VisualCategory,
    icon: String
) = VocabItem(
    id = id,
    languageCode = "en",
    worldId = worldId,
    word = word,
    persianTranslation = fa,
    pronunciationFa = pronFa,
    phonetic = ipa,
    partOfSpeech = pos,
    exampleSentence = exEn,
    examplePersian = exFa,
    visualCategory = cat,
    visualIconKey = icon
)

val englishVocabWorlds11To20: List<VocabItem> = listOf(
    // World 11: احساسات و شخصیت
    en("en_w11_1", 11, "happy", "خوشحال", "هَپی", "/ˈhæpi/", PartOfSpeech.ADJECTIVE, "I feel happy about my progress.", "از پیشرفتم احساس خوشحالی می‌کنم.", VisualCategory.EMOTION, "smile"),
    en("en_w11_2", 11, "calm", "آرام", "کام", "/kɑːm/", PartOfSpeech.ADJECTIVE, "Stay calm during the exam.", "در طول امتحان آرام بمان.", VisualCategory.EMOTION, "spa"),
    en("en_w11_3", 11, "brave", "شجاع", "برِیو", "/breɪv/", PartOfSpeech.ADJECTIVE, "Be brave when speaking aloud.", "هنگام بلند صحبت کردن شجاع باش.", VisualCategory.EMOTION, "shield"),
    en("en_w11_4", 11, "curious", "کنجکاو", "کیوریِس", "/ˈkjʊriəs/", PartOfSpeech.ADJECTIVE, "Curious minds learn much faster.", "ذهن‌های کنجکاو خیلی سریع‌تر یاد می‌گیرند.", VisualCategory.EMOTION, "lightbulb"),
    en("en_w11_5", 11, "proud", "مفتخر / سربلند", "پراود", "/praʊd/", PartOfSpeech.ADJECTIVE, "We are proud of your effort.", "ما به تلاش تو افتخار می‌کنیم.", VisualCategory.EMOTION, "trophy"),
    en("en_w11_6", 11, "patient", "صبور", "پِیشِنت", "/ˈpeɪʃənt/", PartOfSpeech.ADJECTIVE, "Learning requires a patient mind.", "یادگیری نیازمند ذهنی صبور است.", VisualCategory.EMOTION, "clock"),
    en("en_w11_7", 11, "kind", "مهربان", "کایند", "/kaɪnd/", PartOfSpeech.ADJECTIVE, "A kind word brightens the day.", "یک سخن مهربان روز را روشن می‌کند.", VisualCategory.EMOTION, "heart"),
    en("en_w11_8", 11, "honest", "صادق", "آنِست", "/ˈɑːnɪst/", PartOfSpeech.ADJECTIVE, "Honest feedback helps us grow.", "بازخورد صادقانه به رشد ما کمک می‌کند.", VisualCategory.EMOTION, "verified"),
    en("en_w11_9", 11, "excited", "هیجان‌زده", "ایکسایتِد", "/ɪkˈsaɪtɪd/", PartOfSpeech.ADJECTIVE, "She is excited about the trip.", "او برای سفر هیجان‌زده است.", VisualCategory.EMOTION, "sparkles"),
    en("en_w11_10", 11, "confident", "بااعتمادبه‌نفس", "کانفیدِنت", "/ˈkɑːnfɪdənt/", PartOfSpeech.ADJECTIVE, "Practice makes you more confident.", "تمرین اعتمادبه‌نفس شما را بیشتر می‌کند.", VisualCategory.EMOTION, "star"),
    en("en_w11_11", 11, "grateful", "سپاسگزار", "گرِیتفول", "/ˈɡreɪtfəl/", PartOfSpeech.ADJECTIVE, "I am grateful for good health.", "بابت سلامتی سپاسگزارم.", VisualCategory.EMOTION, "heart"),
    en("en_w11_12", 11, "creative", "خلاق", "کری‌اِیتیو", "/kriˈeɪtɪv/", PartOfSpeech.ADJECTIVE, "Artists have creative ideas.", "هنرمندان ایده‌های خلاقانه‌ای دارند.", VisualCategory.EMOTION, "palette"),

    // World 12: مدرسه و آموزش
    en("en_w12_1", 12, "teacher", "معلم", "تیچِر", "/ˈtiːtʃər/", PartOfSpeech.NOUN, "Our teacher explains clearly.", "معلم ما با وضوح توضیح می‌دهد.", VisualCategory.SCHOOL, "school"),
    en("en_w12_2", 12, "student", "دانش‌آموز / دانشجو", "استودِنت", "/ˈstuːdənt/", PartOfSpeech.NOUN, "Every student writes notes.", "هر دانش‌آموزی یادداشت برمی‌دارد.", VisualCategory.SCHOOL, "person"),
    en("en_w12_3", 12, "lesson", "درس", "لِسِن", "/ˈlesən/", PartOfSpeech.NOUN, "Today's lesson covers verbs.", "درس امروز افعال را پوشش می‌دهد.", VisualCategory.SCHOOL, "book"),
    en("en_w12_4", 12, "exam", "امتحان / آزمون", "اِگزَم", "/ɪɡˈzæm/", PartOfSpeech.NOUN, "Review notes before the exam.", "قبل از امتحان یادداشت‌ها را مرور کن.", VisualCategory.SCHOOL, "quiz"),
    en("en_w12_5", 12, "question", "سؤال / پرسش", "کوئِسچِن", "/ˈkwestʃən/", PartOfSpeech.NOUN, "Ask a question if unsure.", "اگر مطمئن نیستی سؤال بپرس.", VisualCategory.SCHOOL, "help"),
    en("en_w12_6", 12, "answer", "پاسخ / جواب", "اَنسِر", "/ˈænsər/", PartOfSpeech.NOUN, "Find the best answer quickly.", "بهترین پاسخ را سریع پیدا کن.", VisualCategory.SCHOOL, "check"),
    en("en_w12_7", 12, "notebook", "دفترچه", "نوت‌بوک", "/ˈnoʊtbʊk/", PartOfSpeech.NOUN, "Write new words in your notebook.", "واژه‌های جدید را در دفترچه‌ات بنویس.", VisualCategory.SCHOOL, "book"),
    en("en_w12_8", 12, "science", "علم / علوم", "سایِنس", "/ˈsaɪəns/", PartOfSpeech.NOUN, "Science explains how nature works.", "علم توضیح می‌دهد طبیعت چگونه کار می‌کند.", VisualCategory.SCHOOL, "science"),
    en("en_w12_9", 12, "history", "تاریخ", "هیستوری", "/ˈhɪstəri/", PartOfSpeech.NOUN, "History teaches valuable lessons.", "تاریخ درس‌های ارزشمندی می‌آموزد.", VisualCategory.SCHOOL, "history"),
    en("en_w12_10", 12, "practice", "تمرین کردن", "پرَکتیس", "/ˈpræktɪs/", PartOfSpeech.VERB, "Practice speaking for ten minutes.", "ده دقیقه صحبت کردن را تمرین کن.", VisualCategory.SCHOOL, "repeat"),
    en("en_w12_11", 12, "understand", "فهمیدن / درک کردن", "آندِراستَند", "/ˌʌndərˈstænd/", PartOfSpeech.VERB, "Now I understand this rule.", "حالا این قانون را می‌فهمم.", VisualCategory.SCHOOL, "lightbulb"),
    en("en_w12_12", 12, "knowledge", "دانش", "نالِج", "/ˈnɑːlɪdʒ/", PartOfSpeech.NOUN, "Reading expands our knowledge.", "مطالعه دانش ما را گسترش می‌دهد.", VisualCategory.SCHOOL, "school"),

    // World 13: کار و شغل
    en("en_w13_1", 13, "career", "حرفه / مسیر شغلی", "کَریِر", "/kəˈrɪr/", PartOfSpeech.NOUN, "She built a successful career.", "او یک مسیر شغلی موفق ساخت.", VisualCategory.WORK, "work"),
    en("en_w13_2", 13, "office", "دفتر کار", "آفیس", "/ˈɔːfɪs/", PartOfSpeech.NOUN, "Our office is on the fourth floor.", "دفتر ما در طبقه چهارم است.", VisualCategory.WORK, "building"),
    en("en_w13_3", 13, "meeting", "جلسه", "میتینگ", "/ˈmiːtɪŋ/", PartOfSpeech.NOUN, "The team meeting starts at ten.", "جلسه تیم ساعت ده شروع می‌شود.", VisualCategory.WORK, "people"),
    en("en_w13_4", 13, "project", "پروژه", "پراجِکت", "/ˈprɑːdʒekt/", PartOfSpeech.NOUN, "We finished the design project.", "پروژه طراحی را به پایان رساندیم.", VisualCategory.WORK, "folder"),
    en("en_w13_5", 13, "engineer", "مهندس", "اِنجینیِر", "/ˌendʒɪˈnɪr/", PartOfSpeech.NOUN, "The engineer tested the software.", "مهندس نرم‌افزار را آزمایش کرد.", VisualCategory.WORK, "code"),
    en("en_w13_6", 13, "manager", "مدیر", "مَنیجِر", "/ˈmænɪdʒər/", PartOfSpeech.NOUN, "The manager thanked the team.", "مدیر از تیم تشکر کرد.", VisualCategory.WORK, "badge"),
    en("en_w13_7", 13, "goal", "هدف", "گول", "/ɡoʊl/", PartOfSpeech.NOUN, "Set a clear weekly goal.", "یک هدف هفتگی روشن تعیین کن.", VisualCategory.WORK, "target"),
    en("en_w13_8", 13, "team", "تیم / گروه", "تیم", "/tiːm/", PartOfSpeech.NOUN, "Our team works well together.", "تیم ما به‌خوبی با هم کار می‌کند.", VisualCategory.WORK, "people"),
    en("en_w13_9", 13, "schedule", "برنامه زمانی", "اسکِجول", "/ˈskedʒuːl/", PartOfSpeech.NOUN, "Check your schedule before noon.", "برنامه زمانی‌ات را قبل از ظهر چک کن.", VisualCategory.WORK, "calendar"),
    en("en_w13_10", 13, "develop", "توسعه دادن", "دیوِلُپ", "/dɪˈveləp/", PartOfSpeech.VERB, "We develop mobile applications.", "ما اپلیکیشن‌های موبایل توسعه می‌دهیم.", VisualCategory.WORK, "code"),
    en("en_w13_11", 13, "success", "موفقیت", "ساکسِس", "/səkˈses/", PartOfSpeech.NOUN, "Consistency is the key to success.", "تداوم کلید موفقیت است.", VisualCategory.WORK, "trophy"),
    en("en_w13_12", 13, "skill", "مهارت", "اسکیل", "/skɪl/", PartOfSpeech.NOUN, "Communication is a vital skill.", "ارتباط برقرار کردن یک مهارت حیاتی است.", VisualCategory.WORK, "star"),

    // World 14: طبیعت و حیوانات
    en("en_w14_1", 14, "mountain", "کوه", "ماونتِن", "/ˈmaʊntən/", PartOfSpeech.NOUN, "Snow covers the high mountain.", "برف قله کوه بلند را پوشانده است.", VisualCategory.NATURE, "landscape"),
    en("en_w14_2", 14, "river", "رودخانه", "ریوِر", "/ˈrɪvər/", PartOfSpeech.NOUN, "Clear water flows in the river.", "آب زلال در رودخانه جاری است.", VisualCategory.NATURE, "water"),
    en("en_w14_3", 14, "forest", "جنگل", "فارِست", "/ˈfɔːrɪst/", PartOfSpeech.NOUN, "Birds sing inside the forest.", "پرندگان درون جنگل آواز می‌خوانند.", VisualCategory.NATURE, "eco"),
    en("en_w14_4", 14, "ocean", "اقیانوس", "اوشِن", "/ˈoʊʃən/", PartOfSpeech.NOUN, "Whales swim across the ocean.", "نهنگ‌ها در اقیانوس شنا می‌کنند.", VisualCategory.NATURE, "water"),
    en("en_w14_5", 14, "bird", "پرنده", "بِرد", "/bɜːrd/", PartOfSpeech.NOUN, "A small bird landed nearby.", "یک پرنده کوچک این نزدیکی نشست.", VisualCategory.NATURE, "bird"),
    en("en_w14_6", 14, "horse", "اسب", "هورس", "/hɔːrs/", PartOfSpeech.NOUN, "The horse runs across the field.", "اسب در دشت می‌دود.", VisualCategory.NATURE, "pets"),
    en("en_w14_7", 14, "weather", "آب‌وهوا", "وِدِر", "/ˈweðər/", PartOfSpeech.NOUN, "Spring weather feels pleasant.", "آب‌وهوای بهار دلپذیر است.", VisualCategory.NATURE, "sun"),
    en("en_w14_8", 14, "rain", "باران", "رِین", "/reɪn/", PartOfSpeech.NOUN, "Gentle rain cools the earth.", "باران ملایم زمین را خنک می‌کند.", VisualCategory.NATURE, "umbrella"),
    en("en_w14_9", 14, "star", "ستاره", "استار", "/stɑːr/", PartOfSpeech.NOUN, "Every star shines at night.", "هر ستاره‌ای در شب می‌درخشد.", VisualCategory.NATURE, "star"),
    en("en_w14_10", 14, "planet", "سیاره", "پلَنِت", "/ˈplænɪt/", PartOfSpeech.NOUN, "Protect our green planet.", "از سیاره سبز خود محافظت کنید.", VisualCategory.NATURE, "globe"),
    en("en_w14_11", 14, "flower", "گل", "فلاوِر", "/ˈflaʊər/", PartOfSpeech.NOUN, "This flower blooms in spring.", "این گل در بهار شکوفه می‌دهد.", VisualCategory.NATURE, "flower"),
    en("en_w14_12", 14, "wind", "باد", "ویند", "/wɪnd/", PartOfSpeech.NOUN, "A cool wind blows from the sea.", "باد خنکی از سمت دریا می‌وزد.", VisualCategory.NATURE, "air"),

    // World 15: ورزش و سرگرمی
    en("en_w15_1", 15, "sport", "ورزش", "اسپورت", "/spɔːrt/", PartOfSpeech.NOUN, "Swimming is a great sport.", "شنا یک ورزش عالی است.", VisualCategory.SPORT, "sports"),
    en("en_w15_2", 15, "run", "دویدن", "ران", "/rʌn/", PartOfSpeech.VERB, "I run every morning in the park.", "من هر صبح در پارک می‌دوم.", VisualCategory.SPORT, "run"),
    en("en_w15_3", 15, "swim", "شنا کردن", "سوئیم", "/swɪm/", PartOfSpeech.VERB, "They swim at the sports club.", "آن‌ها در باشگاه ورزشی شنا می‌کنند.", VisualCategory.SPORT, "water"),
    en("en_w15_4", 15, "music", "موسیقی", "میوزیک", "/ˈmjuːzɪk/", PartOfSpeech.NOUN, "Soft music helps me focus.", "موسیقی ملایم به تمرکزم کمک می‌کند.", VisualCategory.SPORT, "music"),
    en("en_w15_5", 15, "movie", "فیلم", "مووی", "/ˈmuːvi/", PartOfSpeech.NOUN, "We watched an inspiring movie.", "ما یک فیلم الهام‌بخش تماشا کردیم.", VisualCategory.SPORT, "movie"),
    en("en_w15_6", 15, "game", "بازی", "گِیم", "/ɡeɪm/", PartOfSpeech.NOUN, "Chess is a strategic game.", "شطرنج یک بازی استراتژیک است.", VisualCategory.SPORT, "gamepad"),
    en("en_w15_7", 15, "win", "برنده شدن", "وین", "/wɪn/", PartOfSpeech.VERB, "Fair players deserve to win.", "بازیکنان منصف شایسته بردن هستند.", VisualCategory.SPORT, "trophy"),
    en("en_w15_8", 15, "train", "تمرین ورزشی کردن", "ترِین", "/treɪn/", PartOfSpeech.VERB, "Athletes train with discipline.", "ورزشکاران با نظم تمرین می‌کنند.", VisualCategory.SPORT, "fitness"),
    en("en_w15_9", 15, "hobby", "سرگرمی", "هابی", "/ˈhɑːbi/", PartOfSpeech.NOUN, "Photography is my favorite hobby.", "عکاسی سرگرمی مورد علاقه من است.", VisualCategory.SPORT, "camera"),
    en("en_w15_10", 15, "paint", "نقاشی کردن", "پِینت", "/peɪnt/", PartOfSpeech.VERB, "She likes to paint landscapes.", "او دوست دارد منظره نقاشی کند.", VisualCategory.SPORT, "palette"),
    en("en_w15_11", 15, "energy", "انرژی", "اِنِرجی", "/ˈenərdʒi/", PartOfSpeech.NOUN, "Exercise boosts daily energy.", "ورزش انرژی روزانه را افزایش می‌دهد.", VisualCategory.SPORT, "bolt"),
    en("en_w15_12", 15, "champion", "قهرمان", "چَمپیِن", "/ˈtʃæmpiən/", PartOfSpeech.NOUN, "The champion lifted the trophy.", "قهرمان جام را بالا برد.", VisualCategory.SPORT, "trophy"),

    // World 16: ارتباطات روزمره
    en("en_w16_1", 16, "message", "پیام", "مِسِج", "/ˈmesɪdʒ/", PartOfSpeech.NOUN, "Send me a message later.", "بعداً برایم یک پیام بفرست.", VisualCategory.COMMUNICATION, "chat"),
    en("en_w16_2", 16, "call", "تماس گرفتن", "کال", "/kɔːl/", PartOfSpeech.VERB, "I will call you this evening.", "امشب با تو تماس می‌گیرم.", VisualCategory.COMMUNICATION, "phone"),
    en("en_w16_3", 16, "listen", "گوش دادن", "لیسِن", "/ˈlɪsən/", PartOfSpeech.VERB, "Listen carefully to the pronunciation.", "با دقت به تلفظ گوش بده.", VisualCategory.COMMUNICATION, "headphones"),
    en("en_w16_4", 16, "speak", "صحبت کردن", "اسپیک", "/spiːk/", PartOfSpeech.VERB, "Try to speak clearly and slowly.", "سعی کن واضح و شمرده صحبت کنی.", VisualCategory.COMMUNICATION, "mic"),
    en("en_w16_5", 16, "explain", "توضیح دادن", "ایکسپلِین", "/ɪkˈspleɪn/", PartOfSpeech.VERB, "Could you explain that again?", "ممکن است دوباره آن را توضیح دهید؟", VisualCategory.COMMUNICATION, "chat"),
    en("en_w16_6", 16, "agree", "موافق بودن", "اَگری", "/əˈɡriː/", PartOfSpeech.VERB, "I completely agree with your point.", "کاملاً با نکته شما موافقم.", VisualCategory.COMMUNICATION, "thumb_up"),
    en("en_w16_7", 16, "invite", "دعوت کردن", "اینوایت", "/ɪnˈvaɪt/", PartOfSpeech.VERB, "Let us invite them to dinner.", "بیایید آن‌ها را به شام دعوت کنیم.", VisualCategory.COMMUNICATION, "mail"),
    en("en_w16_8", 16, "opinion", "نظر / دیدگاه", "اُپینیِن", "/əˈpɪnjən/", PartOfSpeech.NOUN, "Everyone has a useful opinion.", "هر کسی نظر مفیدی دارد.", VisualCategory.COMMUNICATION, "chat"),
    en("en_w16_9", 16, "reply", "پاسخ دادن", "ریپلای", "/rɪˈplaɪ/", PartOfSpeech.VERB, "Please reply as soon as possible.", "لطفاً در اسرع وقت پاسخ بده.", VisualCategory.COMMUNICATION, "reply"),
    en("en_w16_10", 16, "discuss", "بحث و گفتگو کردن", "دیسکاس", "/dɪˈskʌs/", PartOfSpeech.VERB, "We discuss books every weekend.", "ما هر آخر هفته درباره کتاب‌ها گفتگو می‌کنیم.", VisualCategory.COMMUNICATION, "forum"),
    en("en_w16_11", 16, "promise", "قول دادن", "پرامیس", "/ˈprɑːmɪs/", PartOfSpeech.VERB, "I promise to practice daily.", "قول می‌دهم هر روز تمرین کنم.", VisualCategory.COMMUNICATION, "verified"),
    en("en_w16_12", 16, "news", "خبر / اخبار", "نیوز", "/nuːz/", PartOfSpeech.NOUN, "That is wonderful news!", "این خبر فوق‌العاده‌ای است!", VisualCategory.COMMUNICATION, "newspaper"),

    // World 17: مکالمات کاربردی
    en("en_w17_1", 17, "recommend", "توصیه کردن", "رِکامِند", "/ˌrekəˈmend/", PartOfSpeech.VERB, "What dish do you recommend?", "چه غذایی را پیشنهاد می‌کنید؟", VisualCategory.COMMUNICATION, "thumb_up"),
    en("en_w17_2", 17, "confirm", "تأیید کردن", "کانفِرم", "/kənˈfɜːrm/", PartOfSpeech.VERB, "Please confirm your reservation.", "لطفاً رزرو خود را تأیید کنید.", VisualCategory.COMMUNICATION, "check"),
    en("en_w17_3", 17, "prefer", "ترجیح دادن", "پریفِر", "/prɪˈfɜːr/", PartOfSpeech.VERB, "I prefer tea over coffee.", "من چای را به قهوه ترجیح می‌دهم.", VisualCategory.COMMUNICATION, "star"),
    en("en_w17_4", 17, "available", "در دسترس / موجود", "اَوِیلِبِل", "/əˈveɪləbəl/", PartOfSpeech.ADJECTIVE, "Is this seat available?", "آیا این صندلی خالی است؟", VisualCategory.COMMUNICATION, "check"),
    en("en_w17_5", 17, "certainly", "البته / حتماً", "سِرتِنلی", "/ˈsɜːrtənli/", PartOfSpeech.ADVERB, "Certainly, I can help you.", "البته، می‌توانم کمکتان کنم.", VisualCategory.COMMUNICATION, "sparkles"),
    en("en_w17_6", 17, "moment", "لحظه", "مومِنت", "/ˈmoʊmənt/", PartOfSpeech.NOUN, "Just a moment, please.", "لطفاً فقط یک لحظه.", VisualCategory.TIME_NUMBER, "clock"),
    en("en_w17_7", 17, "deliver", "تحویل دادن", "دیلیوِر", "/dɪˈlɪvər/", PartOfSpeech.VERB, "They deliver packages on time.", "آن‌ها بسته‌ها را به‌موقع تحویل می‌دهند.", VisualCategory.SHOPPING, "shipping"),
    en("en_w17_8", 17, "describe", "توصیف کردن", "دیسکرایب", "/dɪˈskraɪb/", PartOfSpeech.VERB, "Can you describe the place?", "می‌توانید آن مکان را توصیف کنید؟", VisualCategory.COMMUNICATION, "edit"),
    en("en_w17_9", 17, "helpful", "مفید / یاری‌رسان", "هِلپ‌فول", "/ˈhelpfəl/", PartOfSpeech.ADJECTIVE, "Your advice was very helpful.", "توصیه شما بسیار مفید بود.", VisualCategory.EMOTION, "help"),
    en("en_w17_10", 17, "arrange", "هماهنگ کردن", "اَرِینج", "/əˈreɪndʒ/", PartOfSpeech.VERB, "Let us arrange a meeting tomorrow.", "بیایید فردا یک جلسه هماهنگ کنیم.", VisualCategory.WORK, "calendar"),
    en("en_w17_11", 17, "possible", "ممکن", "پاسیبِل", "/ˈpɑːsəbəl/", PartOfSpeech.ADJECTIVE, "Everything is possible with practice.", "با تمرین همه‌چیز ممکن است.", VisualCategory.EMOTION, "bolt"),
    en("en_w17_12", 17, "direction", "مسیر / جهت", "دایرِکشِن", "/dəˈrekʃən/", PartOfSpeech.NOUN, "Which direction should we walk?", "به کدام سمت باید برویم؟", VisualCategory.TRAVEL, "direction"),

    // World 18: گرامر و ساختار جمله
    en("en_w18_1", 18, "although", "اگرچه", "آلذو", "/ɔːlˈðoʊ/", PartOfSpeech.PREPOSITION, "Although it rained, we walked.", "اگرچه باران بارید، پیاده‌روی کردیم.", VisualCategory.GRAMMAR, "grammar"),
    en("en_w18_2", 18, "because", "زیرا / چون", "بیکاز", "/bɪˈkɔːz/", PartOfSpeech.PREPOSITION, "I smile because I am learning.", "لبخند می‌زنم چون در حال یادگیری‌ام.", VisualCategory.GRAMMAR, "grammar"),
    en("en_w18_3", 18, "however", "با این حال", "هاواِوِر", "/haʊˈevər/", PartOfSpeech.ADVERB, "It is challenging; however, it works.", "چالش‌برانگیز است؛ با این حال نتیجه می‌دهد.", VisualCategory.GRAMMAR, "grammar"),
    en("en_w18_4", 18, "already", "قبلاً / هم‌اکنون", "آلرِدی", "/ɔːlˈredi/", PartOfSpeech.ADVERB, "I have already finished that unit.", "من قبلاً آن بخش را تمام کرده‌ام.", VisualCategory.GRAMMAR, "check"),
    en("en_w18_5", 18, "between", "بین / میان", "بیتوین", "/bɪˈtwiːn/", PartOfSpeech.PREPOSITION, "Choose between these two paths.", "بین این دو مسیر انتخاب کن.", VisualCategory.GRAMMAR, "compare"),
    en("en_w18_6", 18, "during", "در طول / هنگام", "دیورینگ", "/ˈdʊrɪŋ/", PartOfSpeech.PREPOSITION, "Stay focused during the lesson.", "در طول درس متمرکز بمان.", VisualCategory.GRAMMAR, "clock"),
    en("en_w18_7", 18, "should", "باید", "شود", "/ʃʊd/", PartOfSpeech.VERB, "You should review difficult words.", "باید واژه‌های سخت را مرور کنی.", VisualCategory.GRAMMAR, "lightbulb"),
    en("en_w18_8", 18, "could", "توانستن (محترمانه)", "کود", "/kʊd/", PartOfSpeech.VERB, "Could you repeat that sentence?", "ممکن است آن جمله را تکرار کنید؟", VisualCategory.GRAMMAR, "repeat"),
    en("en_w18_9", 18, "neither", "هیچ‌یک از دو", "نایدِر", "/ˈniːðər/", PartOfSpeech.PRONOUN, "Neither option is difficult.", "هیچ‌یک از دو گزینه سخت نیست.", VisualCategory.GRAMMAR, "compare"),
    en("en_w18_10", 18, "therefore", "بنابراین", "ذِرفور", "/ˈðerfɔːr/", PartOfSpeech.ADVERB, "She studied daily; therefore, she succeeded.", "او هر روز درس خواند؛ بنابراین موفق شد.", VisualCategory.GRAMMAR, "arrow"),
    en("en_w18_11", 18, "whenever", "هر زمان که", "وِن‌اِوِر", "/wenˈevər/", PartOfSpeech.ADVERB, "Practice whenever you have time.", "هر زمان وقت داشتی تمرین کن.", VisualCategory.GRAMMAR, "clock"),
    en("en_w18_12", 18, "unless", "مگر اینکه", "آنلِس", "/ənˈles/", PartOfSpeech.PREPOSITION, "We will go unless it storms.", "خواهیم رفت مگر اینکه طوفان شود.", VisualCategory.GRAMMAR, "grammar"),

    // World 19: اصطلاحات و عبارات پیشرفته
    en("en_w19_1", 19, "breakthrough", "پیشرفت بزرگ", "برِیک‌ثرو", "/ˈbreɪkθruː/", PartOfSpeech.NOUN, "Consistent study brings a breakthrough.", "مطالعه مستمر پیشرفتی بزرگ می‌آورد.", VisualCategory.COMMUNICATION, "bolt"),
    en("en_w19_2", 19, "milestone", "نقطه عطف", "مایل‌استون", "/ˈmaɪlstoʊn/", PartOfSpeech.NOUN, "Finishing this world is a milestone.", "پایان دادن این جهان یک نقطه عطف است.", VisualCategory.WORK, "flag"),
    en("en_w19_3", 19, "perspective", "دیدگاه / چشم‌انداز", "پِرسپِکتیو", "/pərˈspektɪv/", PartOfSpeech.NOUN, "Travel gives you a fresh perspective.", "سفر دیدگاه تازه‌ای به شما می‌دهد.", VisualCategory.EMOTION, "compass"),
    en("en_w19_4", 19, "momentum", "شتاب و حرکت رو به جلو", "مومِنتُم", "/moʊˈmentəm/", PartOfSpeech.NOUN, "Keep your daily learning momentum.", "شتاب یادگیری روزانه‌ات را حفظ کن.", VisualCategory.SPORT, "bolt"),
    en("en_w19_5", 19, "resilience", "تاب‌آوری / انعطاف‌پذیری", "ریزیلیِنس", "/rɪˈzɪliəns/", PartOfSpeech.NOUN, "Resilience turns mistakes into growth.", "تاب‌آوری اشتباهات را به رشد تبدیل می‌کند.", VisualCategory.EMOTION, "shield"),
    en("en_w19_6", 19, "elaborate", "با جزئیات توضیح دادن", "اِلَبِرِیت", "/ɪˈlæbəreɪt/", PartOfSpeech.VERB, "Please elaborate on your idea.", "لطفاً درباره ایده‌ات بیشتر توضیح بده.", VisualCategory.COMMUNICATION, "chat"),
    en("en_w19_7", 19, "efficient", "کارآمد", "ایفیشِنت", "/ɪˈfɪʃənt/", PartOfSpeech.ADJECTIVE, "Short sessions are very efficient.", "جلسات کوتاه بسیار کارآمد هستند.", VisualCategory.WORK, "sparkles"),
    en("en_w19_8", 19, "authentic", "اصیل / واقعی", "آثِنتیک", "/ɔːˈθentɪk/", PartOfSpeech.ADJECTIVE, "Practice with authentic conversations.", "با مکالمات واقعی تمرین کن.", VisualCategory.COMMUNICATION, "verified"),
    en("en_w19_9", 19, "emphasize", "تأکید کردن", "اِمفِسایز", "/ˈemfəsaɪz/", PartOfSpeech.VERB, "I want to emphasize daily review.", "می‌خواهم بر مرور روزانه تأکید کنم.", VisualCategory.COMMUNICATION, "star"),
    en("en_w19_10", 19, "strategy", "راهبرد / استراتژی", "استرَتِجی", "/ˈstrætədʒi/", PartOfSpeech.NOUN, "Spaced repetition is a smart strategy.", "تکرار با فاصله یک راهبرد هوشمندانه است.", VisualCategory.WORK, "target"),
    en("en_w19_11", 19, "clarify", "شفاف‌سازی کردن", "کلَریفای", "/ˈklærəfaɪ/", PartOfSpeech.VERB, "Let me clarify the main concept.", "اجازه بده مفهوم اصلی را شفاف کنم.", VisualCategory.COMMUNICATION, "lightbulb"),
    en("en_w19_12", 19, "achieve", "دستیابی پیدا کردن", "اَچیو", "/əˈtʃiːv/", PartOfSpeech.VERB, "You can achieve fluency step by step.", "گام‌به‌گام می‌توانی به تسلط برسی.", VisualCategory.WORK, "trophy"),

    // World 20: تسلط و مکالمات پیشرفته
    en("en_w20_1", 20, "fluency", "تسلط و روانی زبان", "فلوئِنسی", "/ˈfluːənsi/", PartOfSpeech.NOUN, "Daily speaking builds true fluency.", "صحبت روزانه تسلط واقعی می‌سازد.", VisualCategory.COMMUNICATION, "mic"),
    en("en_w20_2", 20, "articulate", "سلیس و شیوا", "آرتیکیولِیت", "/ɑːrˈtɪkjəleɪt/", PartOfSpeech.ADJECTIVE, "She is an articulate speaker.", "او سخنوری شیوا و مسلط است.", VisualCategory.COMMUNICATION, "sparkles"),
    en("en_w20_3", 20, "nuance", "ظرافت معنایی", "نیوآنس", "/ˈnuːɑːns/", PartOfSpeech.NOUN, "Notice the subtle nuance in tone.", "به ظرافت معنایی در لحن توجه کن.", VisualCategory.GRAMMAR, "palette"),
    en("en_w20_4", 20, "consensus", "اجماع / توافق همگانی", "کانسِنسِس", "/kənˈsensəs/", PartOfSpeech.NOUN, "The committee reached a consensus.", "کمیته به یک اجماع رسید.", VisualCategory.WORK, "handshake"),
    en("en_w20_5", 20, "negotiate", "مذاکره کردن", "نیگوشی‌اِیت", "/nɪˈɡoʊʃieɪt/", PartOfSpeech.VERB, "Leaders negotiate peaceful solutions.", "رهبران برای راه‌حل‌های صلح‌آمیز مذاکره می‌کنند.", VisualCategory.WORK, "handshake"),
    en("en_w20_6", 20, "innovative", "نوآورانه", "اینوِیتیو", "/ˈɪnəveɪtɪv/", PartOfSpeech.ADJECTIVE, "Their innovative approach solved it.", "رویکرد نوآورانه آن‌ها مسئله را حل کرد.", VisualCategory.WORK, "lightbulb"),
    en("en_w20_7", 20, "coherent", "منسجم", "کوهیرِنت", "/koʊˈhɪrənt/", PartOfSpeech.ADJECTIVE, "Write a clear and coherent essay.", "یک مقاله روشن و منسجم بنویس.", VisualCategory.GRAMMAR, "book"),
    en("en_w20_8", 20, "synthesize", "ترکیب و جمع‌بندی کردن", "سینثِسایز", "/ˈsɪnθəsaɪz/", PartOfSpeech.VERB, "Synthesize ideas from multiple sources.", "ایده‌ها را از منابع گوناگون جمع‌بندی کن.", VisualCategory.SCHOOL, "science"),
    en("en_w20_9", 20, "eloquent", "بلیغ / رسا", "اِلوکوئِنت", "/ˈeləkwənt/", PartOfSpeech.ADJECTIVE, "He delivered an eloquent speech.", "او سخنرانی بسیار رسایی ارائه کرد.", VisualCategory.COMMUNICATION, "mic"),
    en("en_w20_10", 20, "mastery", "تسلط کامل", "مَستِری", "/ˈmæstəri/", PartOfSpeech.NOUN, "Welcome to the pinnacle of mastery.", "به اوج تسلط کامل خوش آمدی.", VisualCategory.WORK, "trophy"),
    en("en_w20_11", 20, "comprehend", "عمیقاً درک کردن", "کامپریهند", "/ˌkɑːmprɪˈhend/", PartOfSpeech.VERB, "You comprehend complex ideas easily.", "ایده‌های پیچیده را به‌آسانی درک می‌کنی.", VisualCategory.SCHOOL, "lightbulb"),
    en("en_w20_12", 20, "inspire", "الهام بخشیدن", "اینسپایر", "/ɪnˈspaɪər/", PartOfSpeech.VERB, "Great stories inspire millions.", "داستان‌های بزرگ به میلیون‌ها نفر الهام می‌بخشند.", VisualCategory.EMOTION, "star")
)
