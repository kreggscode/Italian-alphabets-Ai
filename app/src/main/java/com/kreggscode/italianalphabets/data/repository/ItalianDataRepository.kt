package com.kreggscode.italianalphabets.data.repository

import com.kreggscode.italianalphabets.domain.model.*

object ItalianDataRepository {
    
    // The 21 Italian letters (NOT 26!)
    fun getItalianAlphabet(): List<ItalianLetter> = listOf(
        ItalianLetter(
            uppercase = "A",
            lowercase = "a",
            ipa = "[a]",
            englishApproximation = "Like 'ah' in 'father'",
            position = 1,
            exampleWords = listOf(
                ItalianWord("amore", "[aˈmoːre]", "love", Gender.MASCULINE, "amori", category = WordCategory.NOUN),
                ItalianWord("acqua", "[ˈakkwa]", "water", Gender.FEMININE, "acque", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("amico", "[aˈmiːko]", "friend", Gender.MASCULINE, "amici", category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Pure vowel sound, always pronounced the same"
        ),
        ItalianLetter(
            uppercase = "B",
            lowercase = "b",
            ipa = "[b]",
            englishApproximation = "Like 'b' in 'book'",
            position = 2,
            exampleWords = listOf(
                ItalianWord("bello", "[ˈbɛllo]", "beautiful", category = WordCategory.ADJECTIVE, hasDoubleConsonant = true),
                ItalianWord("buono", "[ˈbwɔːno]", "good", category = WordCategory.ADJECTIVE),
                ItalianWord("bambino", "[bamˈbiːno]", "child", Gender.MASCULINE, "bambini", category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Pronounced like English 'b'"
        ),
        ItalianLetter(
            uppercase = "C",
            lowercase = "c",
            ipa = "[k] or [tʃ]",
            englishApproximation = "Hard 'k' before a,o,u; soft 'ch' before e,i",
            position = 3,
            exampleWords = listOf(
                ItalianWord("ciao", "[tʃaʊ]", "hello/bye", category = WordCategory.GREETING),
                ItalianWord("casa", "[ˈkaːza]", "house", Gender.FEMININE, "case", category = WordCategory.NOUN),
                ItalianWord("cena", "[ˈtʃeːna]", "dinner", Gender.FEMININE, "cene", category = WordCategory.NOUN),
                ItalianWord("città", "[tʃitˈta]", "city", Gender.FEMININE, hasAccent = true, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "C before e,i = soft [tʃ]; before a,o,u = hard [k]; CH = always hard"
        ),
        ItalianLetter(
            uppercase = "D",
            lowercase = "d",
            ipa = "[d]",
            englishApproximation = "Like 'd' in 'dog'",
            position = 4,
            exampleWords = listOf(
                ItalianWord("donna", "[ˈdɔnna]", "woman", Gender.FEMININE, "donne", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("due", "[ˈduːe]", "two", category = WordCategory.NUMBER),
                ItalianWord("dove", "[ˈdoːve]", "where", category = WordCategory.ADVERB)
            ),
            pronunciationNotes = "Pronounced like English 'd'"
        ),
        ItalianLetter(
            uppercase = "E",
            lowercase = "e",
            ipa = "[e] or [ɛ]",
            englishApproximation = "Closed [e] like 'say' or open [ɛ] like 'bet'",
            position = 5,
            accentVariations = listOf(
                AccentVariation(
                    letter = "è",
                    accentType = ItalianAccentType.GRAVE,
                    ipa = "[ɛ]",
                    soundDescription = "Open E sound, like 'e' in 'bet'",
                    exampleWords = listOf(
                        ItalianWord("è", "[ɛ]", "is", category = WordCategory.VERB, hasAccent = true),
                        ItalianWord("caffè", "[kafˈfɛ]", "coffee", Gender.MASCULINE, hasAccent = true, category = WordCategory.NOUN),
                        ItalianWord("tè", "[tɛ]", "tea", Gender.MASCULINE, hasAccent = true, category = WordCategory.NOUN)
                    ),
                    usage = "Indicates stress and open E sound"
                ),
                AccentVariation(
                    letter = "é",
                    accentType = ItalianAccentType.ACUTE,
                    ipa = "[e]",
                    soundDescription = "Closed E sound, like 'ay' in 'say'",
                    exampleWords = listOf(
                        ItalianWord("perché", "[perˈke]", "why", category = WordCategory.ADVERB, hasAccent = true),
                        ItalianWord("né", "[ne]", "neither/nor", category = WordCategory.ADVERB, hasAccent = true),
                        ItalianWord("sé", "[se]", "oneself", category = WordCategory.NOUN, hasAccent = true)
                    ),
                    usage = "ONLY on E, indicates stress and closed E sound"
                )
            ),
            exampleWords = listOf(
                ItalianWord("essere", "[ˈɛssere]", "to be", category = WordCategory.VERB, hasDoubleConsonant = true),
                ItalianWord("estate", "[eˈstaːte]", "summer", Gender.FEMININE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Can be open [ɛ] or closed [e]. Grave accent (è) = open, acute accent (é) = closed"
        ),
        ItalianLetter(
            uppercase = "F",
            lowercase = "f",
            ipa = "[f]",
            englishApproximation = "Like 'f' in 'fish'",
            position = 6,
            exampleWords = listOf(
                ItalianWord("famiglia", "[faˈmiʎʎa]", "family", Gender.FEMININE, "famiglie", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("fare", "[ˈfaːre]", "to do/make", category = WordCategory.VERB),
                ItalianWord("felice", "[feˈliːtʃe]", "happy", category = WordCategory.ADJECTIVE)
            ),
            pronunciationNotes = "Pronounced like English 'f'"
        ),
        ItalianLetter(
            uppercase = "G",
            lowercase = "g",
            ipa = "[ɡ] or [dʒ]",
            englishApproximation = "Hard 'g' before a,o,u; soft 'j' before e,i",
            position = 7,
            exampleWords = listOf(
                ItalianWord("gelato", "[dʒeˈlaːto]", "ice cream", Gender.MASCULINE, "gelati", category = WordCategory.NOUN),
                ItalianWord("gatto", "[ˈɡatto]", "cat", Gender.MASCULINE, "gatti", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("giorno", "[ˈdʒorno]", "day", Gender.MASCULINE, "giorni", category = WordCategory.NOUN),
                ItalianWord("grazie", "[ˈɡrattsje]", "thank you", category = WordCategory.PHRASE)
            ),
            pronunciationNotes = "G before e,i = soft [dʒ]; before a,o,u = hard [ɡ]; GH = always hard; GN = [ɲ]; GLI = [ʎ]"
        ),
        ItalianLetter(
            uppercase = "H",
            lowercase = "h",
            ipa = "silent",
            englishApproximation = "Always silent",
            position = 8,
            exampleWords = listOf(
                ItalianWord("ho", "[ɔ]", "I have", category = WordCategory.VERB),
                ItalianWord("hai", "[ai]", "you have", category = WordCategory.VERB),
                ItalianWord("hotel", "[oˈtɛl]", "hotel", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "NEVER pronounced! Used to harden C and G: che, chi, ghe, ghi"
        ),
        ItalianLetter(
            uppercase = "I",
            lowercase = "i",
            ipa = "[i]",
            englishApproximation = "Like 'ee' in 'see'",
            position = 9,
            exampleWords = listOf(
                ItalianWord("io", "[ˈiːo]", "I", category = WordCategory.NOUN),
                ItalianWord("italiano", "[itaˈljaːno]", "Italian", Gender.MASCULINE, category = WordCategory.ADJECTIVE),
                ItalianWord("inverno", "[inˈvɛrno]", "winter", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Pure vowel sound, like English 'ee'"
        ),
        ItalianLetter(
            uppercase = "L",
            lowercase = "l",
            ipa = "[l]",
            englishApproximation = "Like 'l' in 'love'",
            position = 10,
            exampleWords = listOf(
                ItalianWord("libro", "[ˈliːbro]", "book", Gender.MASCULINE, "libri", category = WordCategory.NOUN),
                ItalianWord("latte", "[ˈlatte]", "milk", Gender.MASCULINE, hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("luna", "[ˈluːna]", "moon", Gender.FEMININE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Pronounced like English 'l'"
        ),
        ItalianLetter(
            uppercase = "M",
            lowercase = "m",
            ipa = "[m]",
            englishApproximation = "Like 'm' in 'mother'",
            position = 11,
            exampleWords = listOf(
                ItalianWord("mamma", "[ˈmamma]", "mom", Gender.FEMININE, "mamme", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("mare", "[ˈmaːre]", "sea", Gender.MASCULINE, "mari", category = WordCategory.NOUN),
                ItalianWord("molto", "[ˈmolto]", "very/much", category = WordCategory.ADVERB)
            ),
            pronunciationNotes = "Pronounced like English 'm'"
        ),
        ItalianLetter(
            uppercase = "N",
            lowercase = "n",
            ipa = "[n]",
            englishApproximation = "Like 'n' in 'no'",
            position = 12,
            exampleWords = listOf(
                ItalianWord("notte", "[ˈnɔtte]", "night", Gender.FEMININE, "notti", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("nonno", "[ˈnɔnno]", "grandfather", Gender.MASCULINE, "nonni", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("nuovo", "[ˈnwɔːvo]", "new", category = WordCategory.ADJECTIVE)
            ),
            pronunciationNotes = "Pronounced like English 'n'"
        ),
        ItalianLetter(
            uppercase = "O",
            lowercase = "o",
            ipa = "[o] or [ɔ]",
            englishApproximation = "Closed [o] like 'go' or open [ɔ] like 'off'",
            position = 13,
            exampleWords = listOf(
                ItalianWord("oggi", "[ˈɔddʒi]", "today", category = WordCategory.ADVERB, hasDoubleConsonant = true),
                ItalianWord("ora", "[ˈoːra]", "now/hour", Gender.FEMININE, "ore", category = WordCategory.NOUN),
                ItalianWord("otto", "[ˈɔtto]", "eight", category = WordCategory.NUMBER, hasDoubleConsonant = true)
            ),
            pronunciationNotes = "Can be open [ɔ] or closed [o]"
        ),
        ItalianLetter(
            uppercase = "P",
            lowercase = "p",
            ipa = "[p]",
            englishApproximation = "Like 'p' in 'pen'",
            position = 14,
            exampleWords = listOf(
                ItalianWord("pane", "[ˈpaːne]", "bread", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("penna", "[ˈpenna]", "pen", Gender.FEMININE, "penne", hasDoubleConsonant = true, category = WordCategory.NOUN),
                ItalianWord("piccolo", "[ˈpikkolo]", "small", category = WordCategory.ADJECTIVE, hasDoubleConsonant = true)
            ),
            pronunciationNotes = "Pronounced like English 'p'"
        ),
        ItalianLetter(
            uppercase = "Q",
            lowercase = "q",
            ipa = "[k]",
            englishApproximation = "Always followed by 'u', sounds like 'kw'",
            position = 15,
            exampleWords = listOf(
                ItalianWord("quando", "[ˈkwando]", "when", category = WordCategory.ADVERB),
                ItalianWord("quattro", "[ˈkwattro]", "four", category = WordCategory.NUMBER, hasDoubleConsonant = true),
                ItalianWord("questo", "[ˈkwesto]", "this", category = WordCategory.ADJECTIVE)
            ),
            pronunciationNotes = "Always followed by U, pronounced [kw]"
        ),
        ItalianLetter(
            uppercase = "R",
            lowercase = "r",
            ipa = "[r]",
            englishApproximation = "Rolled/trilled 'r'",
            position = 16,
            exampleWords = listOf(
                ItalianWord("rosso", "[ˈrosso]", "red", category = WordCategory.ADJECTIVE, hasDoubleConsonant = true),
                ItalianWord("Roma", "[ˈroːma]", "Rome", Gender.FEMININE, category = WordCategory.NOUN),
                ItalianWord("ristorante", "[ristoˈrante]", "restaurant", Gender.MASCULINE, "ristoranti", category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Alveolar trill, rolled R sound"
        ),
        ItalianLetter(
            uppercase = "S",
            lowercase = "s",
            ipa = "[s] or [z]",
            englishApproximation = "Like 's' in 'sun' or 'z' in 'zoo'",
            position = 17,
            exampleWords = listOf(
                ItalianWord("sole", "[ˈsoːle]", "sun", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("sera", "[ˈseːra]", "evening", Gender.FEMININE, category = WordCategory.NOUN),
                ItalianWord("sette", "[ˈsɛtte]", "seven", category = WordCategory.NUMBER, hasDoubleConsonant = true)
            ),
            pronunciationNotes = "Can be voiceless [s] or voiced [z] depending on position"
        ),
        ItalianLetter(
            uppercase = "T",
            lowercase = "t",
            ipa = "[t]",
            englishApproximation = "Like 't' in 'top'",
            position = 18,
            exampleWords = listOf(
                ItalianWord("tavola", "[ˈtaːvola]", "table", Gender.FEMININE, "tavole", category = WordCategory.NOUN),
                ItalianWord("tutto", "[ˈtutto]", "everything", category = WordCategory.ADJECTIVE, hasDoubleConsonant = true),
                ItalianWord("tre", "[tre]", "three", category = WordCategory.NUMBER)
            ),
            pronunciationNotes = "Pronounced like English 't'"
        ),
        ItalianLetter(
            uppercase = "U",
            lowercase = "u",
            ipa = "[u]",
            englishApproximation = "Like 'oo' in 'boot'",
            position = 19,
            exampleWords = listOf(
                ItalianWord("uno", "[ˈuːno]", "one", category = WordCategory.NUMBER),
                ItalianWord("uomo", "[ˈwɔːmo]", "man", Gender.MASCULINE, "uomini", category = WordCategory.NOUN),
                ItalianWord("ultimo", "[ˈultimo]", "last", category = WordCategory.ADJECTIVE)
            ),
            pronunciationNotes = "Pure vowel sound, like English 'oo'"
        ),
        ItalianLetter(
            uppercase = "V",
            lowercase = "v",
            ipa = "[v]",
            englishApproximation = "Like 'v' in 'voice'",
            position = 20,
            exampleWords = listOf(
                ItalianWord("vino", "[ˈviːno]", "wine", Gender.MASCULINE, "vini", category = WordCategory.NOUN),
                ItalianWord("verde", "[ˈverde]", "green", category = WordCategory.ADJECTIVE),
                ItalianWord("vita", "[ˈviːta]", "life", Gender.FEMININE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Pronounced like English 'v'"
        ),
        ItalianLetter(
            uppercase = "Z",
            lowercase = "z",
            ipa = "[ts] or [dz]",
            englishApproximation = "Like 'ts' in 'cats' or 'ds' in 'lids'",
            position = 21,
            exampleWords = listOf(
                ItalianWord("zio", "[ˈtsiːo]", "uncle", Gender.MASCULINE, "zii", category = WordCategory.NOUN),
                ItalianWord("zero", "[ˈdzɛːro]", "zero", category = WordCategory.NUMBER),
                ItalianWord("zucchero", "[ˈtsukkero]", "sugar", Gender.MASCULINE, hasDoubleConsonant = true, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "Can be voiceless [ts] or voiced [dz]"
        )
    )
    
    // Foreign letters NOT in Italian alphabet
    fun getForeignLetters(): List<ItalianLetter> = listOf(
        ItalianLetter(
            uppercase = "J",
            lowercase = "j",
            isForeign = true,
            ipa = "[dʒ]",
            englishApproximation = "Like 'j' in 'jump' (only in foreign words)",
            position = 0,
            exampleWords = listOf(
                ItalianWord("jeans", "[dʒins]", "jeans", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("jolly", "[ˈdʒɔlli]", "joker", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "NOT in Italian alphabet! Only appears in foreign words"
        ),
        ItalianLetter(
            uppercase = "K",
            lowercase = "k",
            isForeign = true,
            ipa = "[k]",
            englishApproximation = "Like 'k' in 'kite' (only in foreign words)",
            position = 0,
            exampleWords = listOf(
                ItalianWord("karate", "[kaˈrate]", "karate", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("kiwi", "[ˈkiːwi]", "kiwi", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "NOT in Italian alphabet! Only appears in foreign words"
        ),
        ItalianLetter(
            uppercase = "W",
            lowercase = "w",
            isForeign = true,
            ipa = "[v] or [w]",
            englishApproximation = "Like 'v' or 'w' (only in foreign words)",
            position = 0,
            exampleWords = listOf(
                ItalianWord("weekend", "[ˈwiːkɛnd]", "weekend", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("water", "[ˈvater]", "toilet", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "NOT in Italian alphabet! Only appears in foreign words"
        ),
        ItalianLetter(
            uppercase = "X",
            lowercase = "x",
            isForeign = true,
            ipa = "[ks]",
            englishApproximation = "Like 'x' in 'box' (only in foreign words)",
            position = 0,
            exampleWords = listOf(
                ItalianWord("taxi", "[ˈtaksi]", "taxi", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("extra", "[ˈɛkstra]", "extra", category = WordCategory.ADJECTIVE)
            ),
            pronunciationNotes = "NOT in Italian alphabet! Only appears in foreign words"
        ),
        ItalianLetter(
            uppercase = "Y",
            lowercase = "y",
            isForeign = true,
            ipa = "[i] or [j]",
            englishApproximation = "Like 'y' in 'yes' (only in foreign words)",
            position = 0,
            exampleWords = listOf(
                ItalianWord("yoga", "[ˈjɔːɡa]", "yoga", Gender.MASCULINE, category = WordCategory.NOUN),
                ItalianWord("yacht", "[jɔt]", "yacht", Gender.MASCULINE, category = WordCategory.NOUN)
            ),
            pronunciationNotes = "NOT in Italian alphabet! Only appears in foreign words"
        )
    )
    
    fun getAccentMarks(): List<ItalianAccentMark> = listOf(
        ItalianAccentMark(
            name = "Accento Grave",
            englishName = "Grave Accent",
            symbol = "`",
            vowels = listOf("à", "è", "ì", "ò", "ù"),
            purpose = "Indicates stress on that syllable and open vowel sound (especially for è)",
            affectsSound = true,
            examples = listOf(
                ItalianWord("è", "[ɛ]", "is", category = WordCategory.VERB, hasAccent = true),
                ItalianWord("caffè", "[kafˈfɛ]", "coffee", Gender.MASCULINE, hasAccent = true, category = WordCategory.NOUN),
                ItalianWord("città", "[tʃitˈta]", "city", Gender.FEMININE, hasAccent = true, category = WordCategory.NOUN),
                ItalianWord("più", "[pju]", "more", category = WordCategory.ADVERB, hasAccent = true),
                ItalianWord("però", "[peˈrɔ]", "however", category = WordCategory.ADVERB, hasAccent = true)
            ),
            rules = "Most common Italian accent. Appears on all 5 vowels at word end to show stress. On è, indicates open E sound [ɛ].",
            commonMistakes = "Confusing è (grave, open) with é (acute, closed)"
        ),
        ItalianAccentMark(
            name = "Accento Acuto",
            englishName = "Acute Accent",
            symbol = "´",
            vowels = listOf("é"),
            purpose = "Indicates stress and closed E sound [e] - ONLY on letter E",
            affectsSound = true,
            examples = listOf(
                ItalianWord("perché", "[perˈke]", "why/because", category = WordCategory.ADVERB, hasAccent = true),
                ItalianWord("né", "[ne]", "neither/nor", category = WordCategory.ADVERB, hasAccent = true),
                ItalianWord("sé", "[se]", "oneself", category = WordCategory.NOUN, hasAccent = true)
            ),
            rules = "ONLY appears on letter E (never on A, I, O, U!). Indicates closed E sound [e] like 'say'. Much less common than grave accent.",
            commonMistakes = "Using acute accent on vowels other than E, or using grave when acute is needed"
        )
    )
    
    fun getFeatureCards(): List<FeatureCard> = listOf(
        FeatureCard("alphabet", "L'Alfabeto Italiano", "Learn all 21 letters", "alphabet", "alphabet"),
        FeatureCard("accents", "Gli Accenti Italiani", "Master grave (`) and acute (´) accents", "accents", "accents"),
        FeatureCard("pronunciation", "Guida alla Pronuncia", "Master Italian pronunciation with IPA", "pronunciation", "pronunciation"),
        FeatureCard("cg_sounds", "Suoni di C e G", "Learn when C/G are hard or soft", "cg", "cg_sounds"),
        FeatureCard("double", "Consonanti Doppie", "Why doubling matters", "double", "double_consonants"),
        FeatureCard("words", "Parole di Base", "Essential Italian vocabulary", "words", "words"),
        FeatureCard("phrases", "Frasi Comuni", "Everyday Italian expressions", "phrases", "phrases"),
        FeatureCard("numbers", "Numeri e Conteggio", "Italian number system", "numbers", "numbers"),
        FeatureCard("greetings", "Saluti", "How to greet in Italian", "greetings", "greetings"),
        FeatureCard("quiz", "Quiz di Pratica", "Test your knowledge", "quiz", "quiz")
    )
    
    fun getCommonPhrases(): List<ItalianWord> = listOf(
        ItalianWord("Ciao", "[tʃaʊ]", "Hello/Bye", category = WordCategory.GREETING),
        ItalianWord("Buongiorno", "[bwonˈdʒorno]", "Good morning", category = WordCategory.GREETING),
        ItalianWord("Buonasera", "[bwonaˈseːra]", "Good evening", category = WordCategory.GREETING),
        ItalianWord("Buonanotte", "[bwonaˈnɔtte]", "Good night", category = WordCategory.GREETING),
        ItalianWord("Arrivederci", "[arriːveˈdertʃi]", "Goodbye", category = WordCategory.GREETING),
        ItalianWord("Grazie", "[ˈɡrattsje]", "Thank you", category = WordCategory.PHRASE),
        ItalianWord("Prego", "[ˈpreːɡo]", "You're welcome/Please", category = WordCategory.PHRASE),
        ItalianWord("Scusi", "[ˈskuːzi]", "Excuse me (formal)", category = WordCategory.PHRASE),
        ItalianWord("Per favore", "[per faˈvoːre]", "Please", category = WordCategory.PHRASE),
        ItalianWord("Sì", "[si]", "Yes", category = WordCategory.PHRASE),
        ItalianWord("No", "[nɔ]", "No", category = WordCategory.PHRASE),
        ItalianWord("Come stai?", "[ˈkoːme stai]", "How are you? (informal)", category = WordCategory.PHRASE),
        ItalianWord("Bene, grazie", "[ˈbɛːne ˈɡrattsje]", "Fine, thank you", category = WordCategory.PHRASE),
        ItalianWord("Mi chiamo...", "[mi ˈkjaːmo]", "My name is...", category = WordCategory.PHRASE),
        ItalianWord("Piacere", "[pjaˈtʃeːre]", "Nice to meet you", category = WordCategory.PHRASE)
    )
}
