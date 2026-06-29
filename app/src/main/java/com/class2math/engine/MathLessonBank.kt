package com.class2math.engine

import com.class2math.domain.model.LearningLanguage
import com.class2math.domain.model.MathQuestion
import com.class2math.domain.model.MathTopic

data class MathLessonTemplate(
    val id: Int,
    val title: String,
    val titleHi: String? = null,
    val titleTe: String? = null,
    val titleTa: String? = null,
    val titleKn: String? = null,
    val titleMl: String? = null,
    val topic: MathTopic,
    val questions: List<MathQuestion>
) {
    fun titleFor(language: LearningLanguage): String = when (language) {
        LearningLanguage.ENGLISH -> title
        LearningLanguage.HINDI -> titleHi ?: title
        LearningLanguage.TELUGU -> titleTe ?: title
        LearningLanguage.TAMIL -> titleTa ?: title
        LearningLanguage.KANNADA -> titleKn ?: title
        LearningLanguage.MALAYALAM -> titleMl ?: title
    }
}

object MathLessonBank {

    val all: List<MathLessonTemplate> = listOf(
        lesson(1, "Tens and Ones", "दहाई और इकाई", "పదులు మరియు ఒక్కలు", "பத்துகள் மற்றும் ஒன்றுகள்", "ಪದಗಳು ಮತ್ತು ಒಂದುಗಳು", "പതികളും യൂണിറ്റുകളും", MathTopic.PLACE_VALUE, placeValue(23)),
        lesson(2, "Build a Number", "संख्या बनाओ", "సంఖ్య నిర్మించు", "எண்ணை உருவாக்கு", "ಸಂಖ್ಯೆ ನಿರ್ಮಿಸಿ", "അക്കം നിർമ്മിക്കുക", MathTopic.PLACE_VALUE, placeValue(47)),
        lesson(3, "2-Digit Add: 12+5", "2 अंक जोड़: 12+5", "2 అంకెల కూడిక: 12+5", "2 இலக்க கூட்டல்: 12+5", "2 ಅಂಕಿ ಕೂಡಿಕೆ: 12+5", "2 അക്ക കൂട്ടൽ: 12+5", MathTopic.ADDITION, twoDigitAdd(12, 5)),
        lesson(4, "2-Digit Add: 24+13", "2 अंक जोड़: 24+13", "2 అంకెల కూడిక: 24+13", "2 இலக்க கூட்டல்: 24+13", "2 ಅಂಕಿ ಕೂಡಿಕೆ: 24+13", "2 അക്ക കൂട്ടൽ: 24+13", MathTopic.ADDITION, twoDigitAdd(24, 13)),
        lesson(5, "Add with Carry: 18+7", "कैरी के साथ जोड़", "క్యారీతో కూడిక", "கொண்டு வந்து கூட்டு", "ಕ್ಯಾರಿ ಜೊತೆ ಕೂಡಿಸಿ", "കാരിയോടെ കൂട്ടുക", MathTopic.ADDITION, twoDigitAdd(18, 7)),
        lesson(6, "2-Digit Subtract: 15−3", "2 अंक घटाव: 15−3", "2 అంకెల తీసివేత: 15−3", "2 இலக்க கழித்தல்: 15−3", "2 ಅಂಕಿ ವ್ಯವಕಲನ: 15−3", "2 അക്ക കുറയ്ക്കൽ: 15−3", MathTopic.SUBTRACTION, twoDigitSub(15, 3)),
        lesson(7, "2-Digit Subtract: 45−12", "2 अंक घटाव: 45−12", "2 అంకెల తీసివేత: 45−12", "2 இலக்க கழித்தல்: 45−12", "2 ಅಂಕಿ ವ್ಯವಕಲನ: 45−12", "2 അക്ക കുറയ്ക്കൽ: 45−12", MathTopic.SUBTRACTION, twoDigitSub(45, 12)),
        lesson(8, "Subtract with Borrow: 32−8", "उधार से घटाव", "అప్పుతో తీసివేత", "கடன் வாங்கி கழி", "ಸಾಲ ತೆಗೆದು ಕಡಿಮೆ", "കടം വാങ്ങി കുറയ്ക്കുക", MathTopic.SUBTRACTION, twoDigitSub(32, 8)),
        lesson(9, "Skip Count by 2s", "2 के गुणज गिनो", "2 ల గుణిజాలు", "2 இன் பலமாக எண்ணு", "2 ರ ಗುಣಾಕಾರ ಎಣಿಸಿ", "2 ന് ഗുണിച്ച് എണ്ണുക", MathTopic.SKIP_COUNTING, skipCount(2, 10)),
        lesson(10, "Skip Count by 5s", "5 के गुणज गिनो", "5 ల గుణిజాలు", "5 இன் பலமாக எண்ணு", "5 ರ ಗುಣಾಕಾರ ಎಣಿಸಿ", "5 ന് ഗുണിച്ച് എണ്ണുക", MathTopic.SKIP_COUNTING, skipCount(5, 25)),
        lesson(11, "Skip Count by 10s", "10 के गुणज गिनो", "10 ల గుణిజాలు", "10 இன் பலமாக எண்ணு", "10 ರ ಗುಣಾಕಾರ ಎಣಿಸಿ", "10 ന് ഗുണിച്ച് എണ്ണുക", MathTopic.SKIP_COUNTING, skipCount(10, 50)),
        lesson(12, "Rupee Coins ₹1, ₹2, ₹5", "रुपये के सिक्के", "రూపాయి నాణేలు", "ரூபா நாணயங்கள்", "ರೂಪಾಯಿ ನಾಣ್ಯಗಳು", "രൂപ നാണയങ്ങൾ", MathTopic.MONEY, coinValues()),
        lesson(13, "Count Rupees", "रुपये गिनो", "రూపాయిలు లెక్కించు", "ரூபாயை எண்ணு", "ರೂಪಾಯಿ ಎಣಿಸಿ", "രൂപ എണ്ണുക", MathTopic.MONEY, countRupees(7)),
        lesson(14, "Make ₹10", "₹10 बनाओ", "₹10 తయారు చేయి", "₹10 உருவாக்கு", "₹10 ಮಾಡಿ", "₹10 ഉണ്ടാക്കുക", MathTopic.MONEY, makeAmount(10)),
        lesson(15, "Time: O'Clock", "समय: बजे", "సమయం: గంటలు", "நேரம்: மணி", "ಸಮಯ: ಗಂಟೆ", "സമയം: മണി", MathTopic.TIME, oClock(3)),
        lesson(16, "Read the Clock", "घड़ी पढ़ो", "గడియారం చదవండి", "கடிகாரம் படியுங்கள்", "ಗಡಿಯಾರ ಓದಿ", "ക്ലോക്ക് വായിക്കുക", MathTopic.TIME, oClock(7)),
        lesson(17, "Longer or Shorter", "लंबा या छोटा", "పొడవు లేదా చిన్నది", "நீளமானது அல்லது குறுகியது", "ಉದ್ದ ಅಥವಾ ಚಿಕ್ಕದು", "നീളമോ ചെറുതോ", MathTopic.LENGTH, lengthCompare()),
        lesson(18, "Order by Length", "लंबाई से क्रम", "పొడవు క్రమం", "நீள வரிசை", "ಉದ್ದ ಕ್ರಮ", "നീള ക്രമം", MathTopic.LENGTH, lengthOrder()),
        lesson(19, "Word: Total Apples", "शब्द: कुल सेब", "పదం: మొత్తం ఆపిల్స్", "சொல்: மொத்த ஆப்பிள்கள்", "ಪದ: ಒಟ್ಟು ಸೇಬುಗಳು", "വാക്ക്: ആപ്പിളുകൾ", MathTopic.WORD_PROBLEM, wordAdd(15, 8, "🍎", "apples")),
        lesson(20, "Word: Left Over", "शब्द: बचे हुए", "పదం: మిగిలినవి", "சொல்: மீதமுள்ள", "ಪದ: ಉಳಿದವು", "വാക്ക്: ബാക്കിയുള്ള", MathTopic.WORD_PROBLEM, wordSub(20, 6, "📚", "books")),
        lesson(21, "Mixed Addition", "मिश्रित जोड़", "మిశ్రమ కూడిక", "கலப்பு கூட்டல்", "ಮಿಶ್ರ ಕೂಡಿಕೆ", "മിശ്ര കൂട്ടൽ", MathTopic.ADDITION, twoDigitAdd(35, 27)),
        lesson(22, "Mixed Subtraction", "मिश्रित घटाव", "మిశ్రమ తీసివేత", "கலப்பு கழித்தல்", "ಮಿಶ್ರ ವ್ಯವಕಲನ", "മിശ്ര കുറയ്ക്കൽ", MathTopic.SUBTRACTION, twoDigitSub(50, 23)),
        lesson(23, "Place Value Challenge", "स्थान मान चुनौती", "స్థాన విలువ సవాలు", "இட மதிப்பு சவால்", "ಸ್ಥಾನ ಮೌಲ್ಯ ಸವಾಲು", "സ്ഥാന മൂല്യം", MathTopic.PLACE_VALUE, placeValue(56)),
        lesson(24, "Mixed Word Problems", "मिश्रित शब्द समस्याएँ", "మిశ్రమ పద సమస్యలు", "கலப்பு சொல் பிரச்சினைகள்", "ಮಿಶ್ರ ಪದ ಪ್ರಶ್ನೆಗಳು", "മിശ്ര വാക്ക് പ്രശ്നങ്ങൾ", MathTopic.WORD_PROBLEM, wordAdd(12, 9, "🎈", "balloons"))
    )

    fun byIndex(index: Int): MathLessonTemplate = all[index.coerceIn(0, all.lastIndex)]

    fun byId(id: Int): MathLessonTemplate = all.first { it.id == id }

    private fun lesson(
        id: Int,
        title: String,
        titleHi: String,
        titleTe: String,
        titleTa: String,
        titleKn: String,
        titleMl: String,
        topic: MathTopic,
        questions: List<MathQuestion>
    ): MathLessonTemplate = MathLessonTemplate(id, title, titleHi, titleTe, titleTa, titleKn, titleMl, topic, questions)

    private fun placeValue(n: Int): List<MathQuestion> {
        val tens = n / 10
        val ones = n % 10
        return listOf(
            q(
                1, "How many tens in $n?",
                "$n में कितने दहाई?", "$n లో ఎన్ని పదులు?", "$n இல் எத்தனை பத்துகள்?", "$n ನಲ್ಲಿ ಎಷ್ಟು ಪದಗಳು?", "$n ൽ എത്ര പതികൾ?",
                equation = "$n = ? tens + $ones", options = listOf("$tens", "$ones", "${tens + 1}", "${tens - 1}"), correct = 0
            ),
            q(
                2, "$n has how many ones?",
                "$n में कितनी इकाई?", "$n లో ఎన్ని ఒక్కలు?", "$n இல் எத்தனை ஒன்றுகள்?", "$n ನಲ್ಲಿ ಎಷ್ಟು ಒಂದುಗಳು?", "$n ൽ എത്ര യൂണിറ്റുകൾ?",
                equation = "$tens tens + ? ones = $n", options = listOf("$ones", "$tens", "0", "10"), correct = 0
            )
        )
    }

    private fun twoDigitAdd(a: Int, b: Int): List<MathQuestion> {
        val sum = a + b
        return listOf(
            q(
                1, "$a + $b = ?",
                "$a + $b = ?", "$a + $b = ?", "$a + $b = ?", "$a + $b = ?", "$a + $b = ?",
                equation = "$a + $b = ?", options = listOf("$sum", "${sum + 1}", "${sum - 1}", "${sum + 10}"), correct = 0
            ),
            q(
                2, "Add $a and $b",
                "$a और $b जोड़ो", "$a మరియు $b కూడించు", "$a மற்றும் $b கூட்டு", "$a ಮತ್ತು $b ಕೂಡಿಸಿ", "$a ഉം $b ഉം കൂട്ടുക",
                equation = "$a + $b", options = listOf("$sum", "$a", "$b", "100"), correct = 0
            )
        )
    }

    private fun twoDigitSub(a: Int, b: Int): List<MathQuestion> {
        val diff = a - b
        return listOf(
            q(
                1, "$a − $b = ?",
                "$a − $b = ?", "$a − $b = ?", "$a − $b = ?", "$a − $b = ?", "$a − $b = ?",
                equation = "$a − $b = ?", options = listOf("$diff", "${diff + 1}", "${diff - 1}", "$a"), correct = 0
            ),
            q(
                2, "Take $b from $a",
                "$a में से $b घटाओ", "$a నుండి $b తీసివేయి", "$a இல் $b கழி", "$a ನಿಂದ $b ಕಡಿಮೆ", "$a ൽ നിന്ന് $b കുറയ്ക്കുക",
                equation = "$a − $b", options = listOf("$diff", "$b", "$a", "0"), correct = 0
            )
        )
    }

    private fun skipCount(step: Int, target: Int): List<MathQuestion> {
        val prev = target - step
        return listOf(
            q(
                1, "Count by $step: $prev, ?, $target",
                "$step के गुणज: $prev, ?, $target", "$step ల: $prev, ?, $target", "$step இன்: $prev, ?, $target", "$step ರ: $prev, ?, $target", "$step ന്: $prev, ?, $target",
                equation = "$prev + $step = ?", options = listOf("${prev + step}", "$prev", "$target", "${target + step}"), correct = 0
            ),
            q(
                2, "What comes after $prev when counting by $step?",
                "$step के गुणज में $prev के बाद?", "$step ల $prev తర్వాత?", "$step இல் $prev க்கு பிறகு?", "$step ರಲ್ಲಿ $prev ನಂತರ?", "$step ൽ $prev കഴിഞ്ഞ്?",
                options = listOf("${prev + step}", "$prev", "$target", "${prev - step}"), correct = 0
            )
        )
    }

    private fun coinValues(): List<MathQuestion> = listOf(
        q(
            1, "Which coin is ₹5?",
            "₹5 का सिक्का कौन सा?", "₹5 నాణెం ఏది?", "₹5 நாணயம் எது?", "₹5 ನಾಣ್ಯ ಯಾವುದು?", "₹5 നാണയം ഏതാണ്?",
            visualEmoji = "🪙", options = listOf("₹5", "₹1", "₹2", "₹10"), correct = 0
        ),
        q(
            2, "₹2 + ₹2 + ₹1 = ?",
            "₹2 + ₹2 + ₹1 = ?", "₹2 + ₹2 + ₹1 = ?", "₹2 + ₹2 + ₹1 = ?", "₹2 + ₹2 + ₹1 = ?", "₹2 + ₹2 + ₹1 = ?",
            equation = "₹2 + ₹2 + ₹1 = ?", options = listOf("₹5", "₹4", "₹6", "₹3"), correct = 0
        )
    )

    private fun countRupees(total: Int): List<MathQuestion> = listOf(
        q(
            1, "How much money? ₹5 + ₹2",
            "कितने रुपये? ₹5 + ₹2", "ఎంత డబ్బు? ₹5 + ₹2", "எவ்வளவு? ₹5 + ₹2", "ಎಷ್ಟು? ₹5 + ₹2", "എത്ര? ₹5 + ₹2",
            visualEmoji = "💰", options = listOf("₹7", "₹5", "₹2", "₹10"), correct = 0
        ),
        q(
            2, "₹$total is how many rupees?",
            "₹$total कितने रुपये?", "₹$total ఎన్ని రూపాయిలు?", "₹$total எத்தனை ரூபா?", "₹$total ಎಷ್ಟು ರೂಪಾಯಿ?", "₹$total എത്ര രൂപ?",
            options = listOf("$total", "${total + 1}", "${total - 1}", "10"), correct = 0
        )
    )

    private fun makeAmount(target: Int): List<MathQuestion> = listOf(
        q(
            1, "Which makes ₹$target?",
            "₹$target कैसे बनाएँ?", "₹$target ఎలా?", "₹$target எப்படி?", "₹$target ಹೇಗೆ?", "₹$target എങ്ങനെ?",
            options = listOf("₹5 + ₹5", "₹2 + ₹2", "₹1 + ₹1", "₹5 + ₹2"), correct = 0
        ),
        q(
            2, "₹5 + ₹5 = ?",
            "₹5 + ₹5 = ?", "₹5 + ₹5 = ?", "₹5 + ₹5 = ?", "₹5 + ₹5 = ?", "₹5 + ₹5 = ?",
            equation = "₹5 + ₹5 = ?", options = listOf("₹10", "₹5", "₹15", "₹7"), correct = 0
        )
    )

    private fun oClock(hour: Int): List<MathQuestion> = listOf(
        q(
            1, "What time is it? Clock shows $hour o'clock",
            "कितने बजे? $hour बजे", "ఎన్ని గంటలు? $hour గంటలు", "எத்தனை மணி? $hour மணி", "ಎಷ್ಟು ಗಂಟೆ? $hour ಗಂಟೆ", "എത്ര മണി? $hour മണി",
            visualEmoji = "🕐", equation = "$hour:00", options = listOf("$hour o'clock", "${hour + 1} o'clock", "${hour - 1} o'clock", "12 o'clock"), correct = 0
        ),
        q(
            2, "The short hand points to $hour. What time?",
            "घंटे की सुई $hour पर। कितने बजे?", "గంట సూచిక $hour వద్ద", "மணி கை $hour இல்", "ಗಂಟೆ ಸೂಚಿ $hour ನಲ್ಲಿ", "മണിക്കാത്തി $hour ൽ",
            visualEmoji = "⏰", options = listOf("$hour:00", "$hour:30", "${hour + 1}:00", "6:00"), correct = 0
        )
    )

    private fun lengthCompare(): List<MathQuestion> = listOf(
        q(
            1, "Which pencil is LONGER?",
            "कौन सी पेंसिल लंबी?", "ఏ పెన్సిల్ పొడవు?", "எந்த பென்சில் நீளமானது?", "ಏ ಪೆನ್ಸಿಲ್ ಉದ್ದ?", "ഏത് പെൻസിൽ നീളമുള്ളത്?",
            visualEmoji = "✏️", options = listOf("12 cm", "8 cm", "Same", "5 cm"), correct = 0
        ),
        q(
            2, "Which rope is SHORTER?",
            "कौन सी रस्सी छोटी?", "ఏ తాడు చిన్నది?", "எந்த கயிறு குறுகியது?", "ಏ ಹಗ್ಗ ಚಿಕ್ಕದು?", "ഏത് കയർ ചെറുത്?",
            options = listOf("5 m", "10 m", "15 m", "20 m"), correct = 0
        )
    )

    private fun lengthOrder(): List<MathQuestion> = listOf(
        q(
            1, "Order: 3 cm, 7 cm, 5 cm — smallest?",
            "क्रम: सबसे छोटा?", "క్రమం: చిన్నది?", "வரிசை: சிறியது?", "ಕ್ರಮ: ಚಿಕ್ಕದು?", "ക്രമം: ചെറിയത്?",
            options = listOf("3 cm", "7 cm", "5 cm", "10 cm"), correct = 0
        ),
        q(
            2, "Which is the LONGEST?",
            "सबसे लंबा कौन?", "అత్యంత పొడవు?", "நீளமானது?", "ಅತ್ಯಂತ ಉದ್ದ?", "ഏറ്റവും നീളമുള്ളത്?",
            options = listOf("15 cm", "9 cm", "6 cm", "3 cm"), correct = 0
        )
    )

    private fun wordAdd(a: Int, b: Int, emoji: String, noun: String): List<MathQuestion> {
        val sum = a + b
        return listOf(
            q(
                1, "$a $noun and $b more $noun. How many in all?",
                "$a $noun और $b और। कुल कितने?", "$a $noun మరియు $b మరిన్ని। మొత్తం?", "$a $noun + $b மேலும்। மொத்தம்?", "$a $noun + $b ಇನ್ನಷ್ಟು। ಒಟ್ಟು?", "$a $noun + $b കൂടി। മൊത്തം?",
                visualCount = a, visualEmoji = emoji, equation = "$a + $b = ?", options = listOf("$sum", "$a", "$b", "100"), correct = 0
            ),
            q(
                2, "Total = $a + $b",
                "कुल = $a + $b", "మొత్తం = $a + $b", "மொத்தம் = $a + $b", "ಒಟ್ಟು = $a + $b", "മൊത്തം = $a + $b",
                visualEmoji = emoji, options = listOf("$sum", "${sum + 1}", "${sum - 1}", "0"), correct = 0
            )
        )
    }

    private fun wordSub(total: Int, taken: Int, emoji: String, noun: String): List<MathQuestion> {
        val left = total - taken
        return listOf(
            q(
                1, "$total $noun, give away $taken. How many left?",
                "$total $noun, $taken दिए। कितने बचे?", "$total $noun, $taken ఇచ్చారు। ఎన్ని?", "$total $noun, $taken கொடு। மீதம்?", "$total $noun, $taken ಕೊಡಿ। ಉಳಿದಿದೆ?", "$total $noun, $taken നൽകി। ബാക്കി?",
                visualCount = total, visualEmoji = emoji, options = listOf("$left", "$total", "$taken", "0"), correct = 0
            ),
            q(
                2, "$total − $taken = ?",
                "$total − $taken = ?", "$total − $taken = ?", "$total − $taken = ?", "$total − $taken = ?", "$total − $taken = ?",
                equation = "$total − $taken = ?", options = listOf("$left", "$total", "$taken", "10"), correct = 0
            )
        )
    }

    private fun q(
        id: Int,
        promptEn: String,
        promptHi: String,
        promptTe: String,
        promptTa: String,
        promptKn: String,
        promptMl: String,
        visualCount: Int? = null,
        equation: String? = null,
        visualEmoji: String = "🍎",
        options: List<String>,
        correct: Int
    ): MathQuestion = MathQuestion(
        id = id,
        promptEn = promptEn,
        promptHi = promptHi,
        promptTe = promptTe,
        promptTa = promptTa,
        promptKn = promptKn,
        promptMl = promptMl,
        visualCount = visualCount,
        equation = equation,
        visualEmoji = visualEmoji,
        options = options,
        correctIndex = correct
    )
}
