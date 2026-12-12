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

val englishVocabWorlds1To10: List<VocabItem> = listOf(
    // World 1: اولین قدم‌ها
    en("en_w1_1", 1, "hello", "سلام", "هِلو", "/həˈloʊ/", PartOfSpeech.PHRASE, "Hello, my friend!", "سلام، دوست من!", VisualCategory.GREETING, "wave"),
    en("en_w1_2", 1, "yes", "بله", "یِس", "/jes/", PartOfSpeech.ADVERB, "Yes, I am ready.", "بله، من آماده‌ام.", VisualCategory.GREETING, "check"),
    en("en_w1_3", 1, "no", "نه", "نو", "/noʊ/", PartOfSpeech.ADVERB, "No, thank you.", "نه، متشکرم.", VisualCategory.GREETING, "close"),
    en("en_w1_4", 1, "please", "لطفاً", "پلیز", "/pliːz/", PartOfSpeech.PHRASE, "Water, please.", "لطفاً آب.", VisualCategory.GREETING, "sparkles"),
    en("en_w1_5", 1, "water", "آب", "واتِر", "/ˈwɔːtər/", PartOfSpeech.NOUN, "I drink fresh water.", "من آب تازه می‌نوشم.", VisualCategory.FOOD, "water"),
    en("en_w1_6", 1, "book", "کتاب", "بوک", "/bʊk/", PartOfSpeech.NOUN, "This is my book.", "این کتاب من است.", VisualCategory.SCHOOL, "book"),
    en("en_w1_7", 1, "name", "نام", "نِیم", "/neɪm/", PartOfSpeech.NOUN, "My name is Sara.", "نام من سارا است.", VisualCategory.PEOPLE, "badge"),
    en("en_w1_8", 1, "good", "خوب", "گود", "/ɡʊd/", PartOfSpeech.ADJECTIVE, "You are a good student.", "تو دانش‌آموز خوبی هستی.", VisualCategory.EMOTION, "thumb_up"),
    en("en_w1_9", 1, "friend", "دوست", "فرِند", "/frend/", PartOfSpeech.NOUN, "Ali is my best friend.", "علی بهترین دوست من است.", VisualCategory.PEOPLE, "people"),
    en("en_w1_10", 1, "learn", "یاد گرفتن", "لِرن", "/lɜːrn/", PartOfSpeech.VERB, "I learn English every day.", "من هر روز انگلیسی یاد می‌گیرم.", VisualCategory.SCHOOL, "lightbulb"),
    en("en_w1_11", 1, "day", "روز", "دِی", "/deɪ/", PartOfSpeech.NOUN, "Today is a sunny day.", "امروز یک روز آفتابی است.", VisualCategory.TIME_NUMBER, "sun"),
    en("en_w1_12", 1, "love", "دوست داشتن", "لاو", "/lʌv/", PartOfSpeech.VERB, "I love new languages.", "من زبان‌های جدید را دوست دارم.", VisualCategory.EMOTION, "heart"),

    // World 2: سلام و احوالپرسی
    en("en_w2_1", 2, "morning", "صبح", "مورنینگ", "/ˈmɔːrnɪŋ/", PartOfSpeech.NOUN, "Good morning to everyone.", "صبح بخیر به همه.", VisualCategory.GREETING, "sunrise"),
    en("en_w2_2", 2, "evening", "عصر / شب", "ایونینگ", "/ˈiːvnɪŋ/", PartOfSpeech.NOUN, "Good evening, how are you?", "عصر بخیر، حالت چطور است؟", VisualCategory.GREETING, "moon"),
    en("en_w2_3", 2, "thanks", "ممنون", "ثَنکس", "/θæŋks/", PartOfSpeech.PHRASE, "Thanks for your help!", "ممنون بابت کمکت!", VisualCategory.GREETING, "heart"),
    en("en_w2_4", 2, "sorry", "ببخشید / متأسفم", "ساری", "/ˈsɑːri/", PartOfSpeech.ADJECTIVE, "Sorry, I am late.", "ببخشید، دیر کردم.", VisualCategory.GREETING, "sentiment"),
    en("en_w2_5", 2, "welcome", "خوش آمدید", "وِلکام", "/ˈwelkəm/", PartOfSpeech.PHRASE, "Welcome to our home.", "به خانه ما خوش آمدید.", VisualCategory.GREETING, "home"),
    en("en_w2_6", 2, "goodbye", "خداحافظ", "گودبای", "/ˌɡʊdˈbaɪ/", PartOfSpeech.PHRASE, "Goodbye, see you tomorrow.", "خداحافظ، فردا می‌بینمت.", VisualCategory.GREETING, "wave"),
    en("en_w2_7", 2, "fine", "خوب / عالی", "فاین", "/faɪn/", PartOfSpeech.ADJECTIVE, "I am fine today.", "من امروز خوبم.", VisualCategory.EMOTION, "smile"),
    en("en_w2_8", 2, "meet", "ملاقات کردن", "میت", "/miːt/", PartOfSpeech.VERB, "Nice to meet you.", "از ملاقات شما خوشبختم.", VisualCategory.PEOPLE, "handshake"),
    en("en_w2_9", 2, "today", "امروز", "تودِی", "/təˈdeɪ/", PartOfSpeech.ADVERB, "How do you feel today?", "امروز چه حسی داری؟", VisualCategory.TIME_NUMBER, "calendar"),
    en("en_w2_10", 2, "soon", "به‌زودی", "سون", "/suːn/", PartOfSpeech.ADVERB, "See you very soon.", "به‌زودی می‌بینمت.", VisualCategory.TIME_NUMBER, "clock"),
    en("en_w2_11", 2, "excuse", "عذرخواهی کردن", "ایکس‌کیوز", "/ɪkˈskjuːz/", PartOfSpeech.VERB, "Excuse me, where is the exit?", "ببخشید، خروجی کجاست؟", VisualCategory.GREETING, "help"),
    en("en_w2_12", 2, "smile", "لبخند زدن", "اسمایل", "/smaɪl/", PartOfSpeech.VERB, "Please smile for the photo.", "لطفاً برای عکس لبخند بزن.", VisualCategory.EMOTION, "smile"),

    // World 3: خانواده و دوستان
    en("en_w3_1", 3, "family", "خانواده", "فَمیلی", "/ˈfæməli/", PartOfSpeech.NOUN, "My family lives in Shiraz.", "خانواده من در شیراز زندگی می‌کنند.", VisualCategory.PEOPLE, "family"),
    en("en_w3_2", 3, "mother", "مادر", "مادِر", "/ˈmʌðər/", PartOfSpeech.NOUN, "My mother cooks delicious food.", "مادرم غذای خوشمزه می‌پزد.", VisualCategory.PEOPLE, "person"),
    en("en_w3_3", 3, "father", "پدر", "فادِر", "/ˈfɑːðər/", PartOfSpeech.NOUN, "My father reads every night.", "پدرم هر شب کتاب می‌خواند.", VisualCategory.PEOPLE, "person"),
    en("en_w3_4", 3, "sister", "خواهر", "سیستِر", "/ˈsɪstər/", PartOfSpeech.NOUN, "My sister speaks two languages.", "خواهرم به دو زبان صحبت می‌کند.", VisualCategory.PEOPLE, "person"),
    en("en_w3_5", 3, "brother", "برادر", "برادِر", "/ˈbrʌðər/", PartOfSpeech.NOUN, "My brother plays football.", "برادرم فوتبال بازی می‌کند.", VisualCategory.PEOPLE, "person"),
    en("en_w3_6", 3, "child", "کودک / فرزند", "چایلد", "/tʃaɪld/", PartOfSpeech.NOUN, "The child plays in the park.", "کودک در پارک بازی می‌کند.", VisualCategory.PEOPLE, "child"),
    en("en_w3_7", 3, "parent", "والد", "پِرِنت", "/ˈperənt/", PartOfSpeech.NOUN, "Every parent loves their child.", "هر والدی فرزندش را دوست دارد.", VisualCategory.PEOPLE, "family"),
    en("en_w3_8", 3, "neighbor", "همسایه", "نِیبِر", "/ˈneɪbər/", PartOfSpeech.NOUN, "Our neighbor is very kind.", "همسایه ما بسیار مهربان است.", VisualCategory.PEOPLE, "home"),
    en("en_w3_9", 3, "together", "با هم", "توگِدِر", "/təˈɡeðər/", PartOfSpeech.ADVERB, "We study together every evening.", "ما هر عصر با هم درس می‌خوانیم.", VisualCategory.PEOPLE, "people"),
    en("en_w3_10", 3, "share", "به اشتراک گذاشتن", "شِر", "/ʃer/", PartOfSpeech.VERB, "Friends share happy moments.", "دوستان لحظه‌های شاد را به اشتراک می‌گذارند.", VisualCategory.PEOPLE, "share"),
    en("en_w3_11", 3, "trust", "اعتماد کردن", "تراست", "/trʌst/", PartOfSpeech.VERB, "I trust my close friends.", "من به دوستان صمیمی‌ام اعتماد دارم.", VisualCategory.EMOTION, "shield"),
    en("en_w3_12", 3, "guest", "مهمان", "گِست", "/ɡest/", PartOfSpeech.NOUN, "We have a guest tonight.", "امشب یک مهمان داریم.", VisualCategory.PEOPLE, "person"),

    // World 4: خانه و زندگی
    en("en_w4_1", 4, "house", "خانه", "هاوس", "/haʊs/", PartOfSpeech.NOUN, "Our house has a small garden.", "خانه ما یک باغچه کوچک دارد.", VisualCategory.HOME, "home"),
    en("en_w4_2", 4, "room", "اتاق", "روم", "/ruːm/", PartOfSpeech.NOUN, "My room is clean and bright.", "اتاق من تمیز و روشن است.", VisualCategory.HOME, "bed"),
    en("en_w4_3", 4, "kitchen", "آشپزخانه", "کیچِن", "/ˈkɪtʃɪn/", PartOfSpeech.NOUN, "Tea is ready in the kitchen.", "چای در آشپزخانه آماده است.", VisualCategory.HOME, "kitchen"),
    en("en_w4_4", 4, "window", "پنجره", "ویندو", "/ˈwɪndoʊ/", PartOfSpeech.NOUN, "Open the window for fresh air.", "پنجره را برای هوای تازه باز کن.", VisualCategory.HOME, "window"),
    en("en_w4_5", 4, "door", "دَر", "دور", "/dɔːr/", PartOfSpeech.NOUN, "Please close the front door.", "لطفاً در ورودی را ببند.", VisualCategory.HOME, "door"),
    en("en_w4_6", 4, "table", "میز", "تِیبِل", "/ˈteɪbəl/", PartOfSpeech.NOUN, "The lamp is on the table.", "چراغ روی میز است.", VisualCategory.HOME, "table"),
    en("en_w4_7", 4, "chair", "صندلی", "چِر", "/tʃer/", PartOfSpeech.NOUN, "Sit on this comfortable chair.", "روی این صندلی راحت بنشین.", VisualCategory.HOME, "chair"),
    en("en_w4_8", 4, "bed", "تخت‌خواب", "بِد", "/bed/", PartOfSpeech.NOUN, "I go to bed early.", "من زود به تخت‌خواب می‌روم.", VisualCategory.HOME, "bed"),
    en("en_w4_9", 4, "key", "کلید", "کی", "/kiː/", PartOfSpeech.NOUN, "Do not forget your house key.", "کلید خانه‌ات را فراموش نکن.", VisualCategory.HOME, "key"),
    en("en_w4_10", 4, "clean", "تمیز / تمیز کردن", "کلین", "/kliːn/", PartOfSpeech.VERB, "We clean the room on Fridays.", "ما جمعه‌ها اتاق را تمیز می‌کنیم.", VisualCategory.HOME, "sparkles"),
    en("en_w4_11", 4, "garden", "باغچه / باغ", "گاردِن", "/ˈɡɑːrdən/", PartOfSpeech.NOUN, "Flowers grow in the garden.", "گل‌ها در باغچه رشد می‌کنند.", VisualCategory.NATURE, "eco"),
    en("en_w4_12", 4, "lamp", "چراغ / لامپ", "لَمپ", "/læmp/", PartOfSpeech.NOUN, "Turn on the reading lamp.", "چراغ مطالعه را روشن کن.", VisualCategory.HOME, "lightbulb"),

    // World 5: غذا و نوشیدنی
    en("en_w5_1", 5, "bread", "نان", "برِد", "/bred/", PartOfSpeech.NOUN, "Fresh bread smells wonderful.", "نان تازه بوی فوق‌العاده‌ای دارد.", VisualCategory.FOOD, "bakery"),
    en("en_w5_2", 5, "coffee", "قهوه", "کافی", "/ˈkɔːfi/", PartOfSpeech.NOUN, "I drink hot coffee at breakfast.", "من در صبحانه قهوه داغ می‌نوشم.", VisualCategory.FOOD, "coffee"),
    en("en_w5_3", 5, "tea", "چای", "تی", "/tiː/", PartOfSpeech.NOUN, "Would you like a cup of tea?", "یک فنجان چای میل دارید؟", VisualCategory.FOOD, "tea"),
    en("en_w5_4", 5, "apple", "سیب", "اَپِل", "/ˈæpəl/", PartOfSpeech.NOUN, "An apple is a healthy snack.", "سیب یک میان‌وعده سالم است.", VisualCategory.FOOD, "apple"),
    en("en_w5_5", 5, "rice", "برنج", "رایس", "/raɪs/", PartOfSpeech.NOUN, "We eat rice with saffron.", "ما برنج را با زعفران می‌خوریم.", VisualCategory.FOOD, "restaurant"),
    en("en_w5_6", 5, "milk", "شیر", "میلک", "/mɪlk/", PartOfSpeech.NOUN, "Milk is full of calcium.", "شیر سرشار از کلسیم است.", VisualCategory.FOOD, "water"),
    en("en_w5_7", 5, "breakfast", "صبحانه", "برِکفَست", "/ˈbrekfəst/", PartOfSpeech.NOUN, "Breakfast gives us energy.", "صبحانه به ما انرژی می‌دهد.", VisualCategory.FOOD, "sunrise"),
    en("en_w5_8", 5, "dinner", "شام", "دینِر", "/ˈdɪnər/", PartOfSpeech.NOUN, "Dinner is served at eight.", "شام ساعت هشت سرو می‌شود.", VisualCategory.FOOD, "restaurant"),
    en("en_w5_9", 5, "sweet", "شیرین", "سوئیت", "/swiːt/", PartOfSpeech.ADJECTIVE, "This orange is very sweet.", "این پرتقال بسیار شیرین است.", VisualCategory.FOOD, "cake"),
    en("en_w5_10", 5, "cook", "آشپزی کردن", "کوک", "/kʊk/", PartOfSpeech.VERB, "I like to cook pasta.", "دوست دارم پاستا بپزم.", VisualCategory.FOOD, "kitchen"),
    en("en_w5_11", 5, "hungry", "گرسنه", "هانگری", "/ˈhʌŋɡri/", PartOfSpeech.ADJECTIVE, "I am hungry after school.", "بعد از مدرسه گرسنه هستم.", VisualCategory.FOOD, "restaurant"),
    en("en_w5_12", 5, "delicious", "خوشمزه", "دیلیشِس", "/dɪˈlɪʃəs/", PartOfSpeech.ADJECTIVE, "This soup tastes delicious.", "این سوپ طعم خوشمزه‌ای دارد.", VisualCategory.FOOD, "sparkles"),

    // World 6: رنگ‌ها و اشیا
    en("en_w6_1", 6, "blue", "آبی", "بلو", "/bluː/", PartOfSpeech.ADJECTIVE, "The sky is clear blue.", "آسمان آبیِ صاف است.", VisualCategory.COLOR_OBJECT, "palette"),
    en("en_w6_2", 6, "red", "قرمز", "رِد", "/red/", PartOfSpeech.ADJECTIVE, "She wears a red coat.", "او یک کت قرمز می‌پوشد.", VisualCategory.COLOR_OBJECT, "palette"),
    en("en_w6_3", 6, "green", "سبز", "گرین", "/ɡriːn/", PartOfSpeech.ADJECTIVE, "Green leaves cover the trees.", "برگ‌های سبز درختان را می‌پوشانند.", VisualCategory.COLOR_OBJECT, "eco"),
    en("en_w6_4", 6, "yellow", "زرد", "یِلو", "/ˈjeloʊ/", PartOfSpeech.ADJECTIVE, "The sunflower is bright yellow.", "گل آفتابگردان زردِ روشن است.", VisualCategory.COLOR_OBJECT, "sun"),
    en("en_w6_5", 6, "white", "سفید", "وایت", "/waɪt/", PartOfSpeech.ADJECTIVE, "Snow is pure white.", "برف سفیدِ خالص است.", VisualCategory.COLOR_OBJECT, "palette"),
    en("en_w6_6", 6, "black", "سیاه / مشکی", "بلَک", "/blæk/", PartOfSpeech.ADJECTIVE, "I write with a black pen.", "من با خودکار مشکی می‌نویسم.", VisualCategory.COLOR_OBJECT, "edit"),
    en("en_w6_7", 6, "phone", "تلفن همراه", "فون", "/foʊn/", PartOfSpeech.NOUN, "My phone battery is full.", "باتری گوشی من پر است.", VisualCategory.COLOR_OBJECT, "phone"),
    en("en_w6_8", 6, "bag", "کیف", "بَگ", "/bæɡ/", PartOfSpeech.NOUN, "Put the notebook in your bag.", "دفترچه را در کیفت بگذار.", VisualCategory.COLOR_OBJECT, "bag"),
    en("en_w6_9", 6, "watch", "ساعت مچی", "واچ", "/wɑːtʃ/", PartOfSpeech.NOUN, "His watch shows the exact time.", "ساعت او زمان دقیق را نشان می‌دهد.", VisualCategory.TIME_NUMBER, "watch"),
    en("en_w6_10", 6, "glasses", "عینک", "گلسِز", "/ˈɡlæsɪz/", PartOfSpeech.NOUN, "I need glasses to read.", "برای خواندن به عینک نیاز دارم.", VisualCategory.COLOR_OBJECT, "glasses"),
    en("en_w6_11", 6, "camera", "دوربین", "کَمِرا", "/ˈkæmrə/", PartOfSpeech.NOUN, "Take a picture with the camera.", "با دوربین عکس بگیر.", VisualCategory.COLOR_OBJECT, "camera"),
    en("en_w6_12", 6, "umbrella", "چتر", "آمبرِلا", "/ʌmˈbrelə/", PartOfSpeech.NOUN, "Bring an umbrella in the rain.", "در باران چتر همراه بیاور.", VisualCategory.COLOR_OBJECT, "umbrella"),

    // World 7: اعداد و زمان
    en("en_w7_1", 7, "one", "یک", "وان", "/wʌn/", PartOfSpeech.NUMBER, "I have one clear goal.", "من یک هدف روشن دارم.", VisualCategory.TIME_NUMBER, "numbers"),
    en("en_w7_2", 7, "ten", "ده", "تِن", "/ten/", PartOfSpeech.NUMBER, "Ten minutes remain in class.", "ده دقیقه از کلاس باقی مانده است.", VisualCategory.TIME_NUMBER, "numbers"),
    en("en_w7_3", 7, "hundred", "صد", "هاندرِد", "/ˈhʌndrəd/", PartOfSpeech.NUMBER, "One hundred people joined today.", "امروز صد نفر ملحق شدند.", VisualCategory.TIME_NUMBER, "numbers"),
    en("en_w7_4", 7, "hour", "ساعت (مدت زمان)", "آوِر", "/ˈaʊər/", PartOfSpeech.NOUN, "We walked for an hour.", "ما به مدت یک ساعت پیاده‌روی کردیم.", VisualCategory.TIME_NUMBER, "clock"),
    en("en_w7_5", 7, "minute", "دقیقه", "مینیت", "/ˈmɪnɪt/", PartOfSpeech.NOUN, "Wait just one minute.", "فقط یک دقیقه صبر کن.", VisualCategory.TIME_NUMBER, "clock"),
    en("en_w7_6", 7, "week", "هفته", "ویک", "/wiːk/", PartOfSpeech.NOUN, "There are seven days in a week.", "در یک هفته هفت روز وجود دارد.", VisualCategory.TIME_NUMBER, "calendar"),
    en("en_w7_7", 7, "month", "ماه", "مانث", "/mʌnθ/", PartOfSpeech.NOUN, "Next month we travel north.", "ماه آینده به شمال سفر می‌کنیم.", VisualCategory.TIME_NUMBER, "calendar"),
    en("en_w7_8", 7, "year", "سال", "ییر", "/jɪr/", PartOfSpeech.NOUN, "This year brings new skills.", "امسال مهارت‌های جدیدی می‌آورد.", VisualCategory.TIME_NUMBER, "calendar"),
    en("en_w7_9", 7, "tomorrow", "فردا", "تومارو", "/təˈmɑːroʊ/", PartOfSpeech.ADVERB, "We start a new unit tomorrow.", "فردا یک بخش جدید را شروع می‌کنیم.", VisualCategory.TIME_NUMBER, "sunrise"),
    en("en_w7_10", 7, "yesterday", "دیروز", "یِستِردِی", "/ˈjestərdeɪ/", PartOfSpeech.ADVERB, "Yesterday I finished five lessons.", "دیروز پنج درس را تمام کردم.", VisualCategory.TIME_NUMBER, "history"),
    en("en_w7_11", 7, "always", "همیشه", "آلوِیز", "/ˈɔːlweɪz/", PartOfSpeech.ADVERB, "Practice always improves memory.", "تمرین همیشه حافظه را تقویت می‌کند.", VisualCategory.TIME_NUMBER, "sparkles"),
    en("en_w7_12", 7, "early", "زود", "اِرلی", "/ˈɜːrli/", PartOfSpeech.ADVERB, "I wake up early every morning.", "من هر صبح زود بیدار می‌شوم.", VisualCategory.TIME_NUMBER, "alarm"),

    // World 8: شهر و مکان‌ها
    en("en_w8_1", 8, "city", "شهر", "سیتی", "/ˈsɪti/", PartOfSpeech.NOUN, "This city has historic bridges.", "این شهر پل‌های تاریخی دارد.", VisualCategory.CITY_PLACE, "city"),
    en("en_w8_2", 8, "street", "خیابان", "استریت", "/striːt/", PartOfSpeech.NOUN, "The bakery is on this street.", "نانوایی در همین خیابان است.", VisualCategory.CITY_PLACE, "map"),
    en("en_w8_3", 8, "hospital", "بیمارستان", "هاسپیتال", "/ˈhɑːspɪtəl/", PartOfSpeech.NOUN, "The hospital is near the square.", "بیمارستان نزدیک میدان است.", VisualCategory.CITY_PLACE, "hospital"),
    en("en_w8_4", 8, "library", "کتابخانه", "لایبرِری", "/ˈlaɪbreri/", PartOfSpeech.NOUN, "I study quietly in the library.", "من در کتابخانه در سکوت مطالعه می‌کنم.", VisualCategory.CITY_PLACE, "book"),
    en("en_w8_5", 8, "station", "ایستگاه", "استِیشِن", "/ˈsteɪʃən/", PartOfSpeech.NOUN, "Meet me at the train station.", "در ایستگاه قطار همدیگر را ببینیم.", VisualCategory.CITY_PLACE, "train"),
    en("en_w8_6", 8, "museum", "موزه", "میوزیِم", "/mjuˈziːəm/", PartOfSpeech.NOUN, "The museum opens at nine.", "موزه ساعت نه باز می‌شود.", VisualCategory.CITY_PLACE, "museum"),
    en("en_w8_7", 8, "bridge", "پل", "بریج", "/brɪdʒ/", PartOfSpeech.NOUN, "We walked across the stone bridge.", "از روی پل سنگی عبور کردیم.", VisualCategory.CITY_PLACE, "map"),
    en("en_w8_8", 8, "park", "پارک", "پارک", "/pɑːrk/", PartOfSpeech.NOUN, "Families relax in the green park.", "خانواده‌ها در پارک سبز استراحت می‌کنند.", VisualCategory.NATURE, "park"),
    en("en_w8_9", 8, "bank", "بانک", "بَنک", "/bæŋk/", PartOfSpeech.NOUN, "The bank is across the road.", "بانک آن طرف جاده است.", VisualCategory.CITY_PLACE, "bank"),
    en("en_w8_10", 8, "corner", "گوشه / نبش", "کورنِر", "/ˈkɔːrnər/", PartOfSpeech.NOUN, "Turn left at the next corner.", "در نبش بعدی به چپ بپیچ.", VisualCategory.CITY_PLACE, "direction"),
    en("en_w8_11", 8, "center", "مرکز", "سِنتِر", "/ˈsentər/", PartOfSpeech.NOUN, "The market is in the city center.", "بازار در مرکز شهر است.", VisualCategory.CITY_PLACE, "city"),
    en("en_w8_12", 8, "crowded", "شلوغ", "کراودِد", "/ˈkraʊdɪd/", PartOfSpeech.ADJECTIVE, "The metro is crowded at noon.", "مترو در ظهر شلوغ است.", VisualCategory.CITY_PLACE, "people"),

    // World 9: سفر و گردشگری
    en("en_w9_1", 9, "travel", "سفر کردن", "ترَوِل", "/ˈtrævəl/", PartOfSpeech.VERB, "I love to travel by train.", "دوست دارم با قطار سفر کنم.", VisualCategory.TRAVEL, "flight"),
    en("en_w9_2", 9, "airport", "فرودگاه", "اِرپورت", "/ˈerpɔːrt/", PartOfSpeech.NOUN, "We arrived at the airport early.", "ما زود به فرودگاه رسیدیم.", VisualCategory.TRAVEL, "flight"),
    en("en_w9_3", 9, "ticket", "بلیط", "تیکِت", "/ˈtɪkɪt/", PartOfSpeech.NOUN, "Keep your boarding ticket safe.", "بلیط پروازت را در جای امن نگه دار.", VisualCategory.TRAVEL, "ticket"),
    en("en_w9_4", 9, "passport", "گذرنامه", "پَسپورت", "/ˈpæspɔːrt/", PartOfSpeech.NOUN, "Show your passport at the gate.", "گذرنامه خود را در گیت نشان دهید.", VisualCategory.TRAVEL, "badge"),
    en("en_w9_5", 9, "hotel", "هتل", "هوتِل", "/hoʊˈtel/", PartOfSpeech.NOUN, "Our hotel overlooks the sea.", "هتل ما رو به دریاست.", VisualCategory.TRAVEL, "hotel"),
    en("en_w9_6", 9, "map", "نقشه", "مَپ", "/mæp/", PartOfSpeech.NOUN, "Check the map before driving.", "قبل از رانندگی نقشه را بررسی کن.", VisualCategory.TRAVEL, "map"),
    en("en_w9_7", 9, "luggage", "چمدان / بار سفر", "لاگِج", "/ˈlʌɡɪdʒ/", PartOfSpeech.NOUN, "My luggage is light today.", "چمدان من امروز سبک است.", VisualCategory.TRAVEL, "luggage"),
    en("en_w9_8", 9, "flight", "پرواز", "فلایت", "/flaɪt/", PartOfSpeech.NOUN, "The flight takes two hours.", "پرواز دو ساعت طول می‌کشد.", VisualCategory.TRAVEL, "flight"),
    en("en_w9_9", 9, "journey", "سفر طولانی / مسیر", "جِرنی", "/ˈdʒɜːrni/", PartOfSpeech.NOUN, "Every journey starts with one step.", "هر سفری با یک قدم آغاز می‌شود.", VisualCategory.TRAVEL, "compass"),
    en("en_w9_10", 9, "arrive", "رسیدن", "اَرایو", "/əˈraɪv/", PartOfSpeech.VERB, "We arrive in Tehran tonight.", "امشب به تهران می‌رسیم.", VisualCategory.TRAVEL, "location"),
    en("en_w9_11", 9, "guide", "راهنما", "گاید", "/ɡaɪd/", PartOfSpeech.NOUN, "The tour guide explained the history.", "راهنمای تور تاریخچه را توضیح داد.", VisualCategory.TRAVEL, "compass"),
    en("en_w9_12", 9, "explore", "کاوش کردن", "ایکسپلور", "/ɪkˈsplɔːr/", PartOfSpeech.VERB, "Let us explore the old town.", "بیایید شهر قدیمی را کاوش کنیم.", VisualCategory.TRAVEL, "compass"),

    // World 10: خرید و فروشگاه
    en("en_w10_1", 10, "shop", "فروشگاه / خرید کردن", "شاپ", "/ʃɑːp/", PartOfSpeech.NOUN, "This shop sells local crafts.", "این فروشگاه صنایع دستی محلی می‌فروشد.", VisualCategory.SHOPPING, "shop"),
    en("en_w10_2", 10, "price", "قیمت", "پرایس", "/praɪs/", PartOfSpeech.NOUN, "What is the price of this jacket?", "قیمت این ژاکت چقدر است؟", VisualCategory.SHOPPING, "tag"),
    en("en_w10_3", 10, "discount", "تخفیف", "دیسکانت", "/ˈdɪskaʊnt/", PartOfSpeech.NOUN, "There is a twenty percent discount.", "بیست درصد تخفیف وجود دارد.", VisualCategory.SHOPPING, "percent"),
    en("en_w10_4", 10, "receipt", "رسید خرید", "ریسیت", "/rɪˈsiːt/", PartOfSpeech.NOUN, "Keep the receipt just in case.", "برای اطمینان رسید را نگه دار.", VisualCategory.SHOPPING, "receipt"),
    en("en_w10_5", 10, "money", "پول", "مانی", "/ˈmʌni/", PartOfSpeech.NOUN, "Save money for important goals.", "برای هدف‌های مهم پول پس‌انداز کن.", VisualCategory.SHOPPING, "wallet"),
    en("en_w10_6", 10, "cheap", "ارزان", "چیپ", "/tʃiːp/", PartOfSpeech.ADJECTIVE, "Fresh fruit is cheap in summer.", "میوه تازه در تابستان ارزان است.", VisualCategory.SHOPPING, "tag"),
    en("en_w10_7", 10, "expensive", "گران", "ایکسپِنسیو", "/ɪkˈspensɪv/", PartOfSpeech.ADJECTIVE, "That leather coat is expensive.", "آن پالتو چرمی گران است.", VisualCategory.SHOPPING, "wallet"),
    en("en_w10_8", 10, "size", "اندازه / سایز", "سایز", "/saɪz/", PartOfSpeech.NOUN, "Do you have a medium size?", "سایز متوسط دارید؟", VisualCategory.SHOPPING, "checkroom"),
    en("en_w10_9", 10, "buy", "خریدن", "بای", "/baɪ/", PartOfSpeech.VERB, "I want to buy a gift.", "می‌خواهم یک هدیه بخرم.", VisualCategory.SHOPPING, "cart"),
    en("en_w10_10", 10, "pay", "پرداخت کردن", "پِی", "/peɪ/", PartOfSpeech.VERB, "Can I pay by card?", "می‌توانم با کارت پرداخت کنم؟", VisualCategory.SHOPPING, "card"),
    en("en_w10_11", 10, "choose", "انتخاب کردن", "چوز", "/tʃuːz/", PartOfSpeech.VERB, "Choose the color you like best.", "رنگی را که بیشتر دوست داری انتخاب کن.", VisualCategory.SHOPPING, "check"),
    en("en_w10_12", 10, "market", "بازار", "مارکِت", "/ˈmɑːrkɪt/", PartOfSpeech.NOUN, "The morning market is lively.", "بازار صبح پرجنب‌وجوش است.", VisualCategory.SHOPPING, "shop")
)
