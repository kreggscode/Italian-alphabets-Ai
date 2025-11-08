package com.kreggscode.italianalphabets.domain.model

data class ItalianLetter(
    val uppercase: String,
    val lowercase: String,
    val isForeign: Boolean = false,
    val accentVariations: List<AccentVariation>? = null,
    val ipa: String,
    val englishApproximation: String,
    val position: Int,
    val exampleWords: List<ItalianWord>,
    val pronunciationNotes: String
)

data class AccentVariation(
    val letter: String,
    val accentType: ItalianAccentType,
    val ipa: String,
    val soundDescription: String,
    val exampleWords: List<ItalianWord>,
    val usage: String
)

enum class ItalianAccentType {
    GRAVE,    // ` (most common)
    ACUTE,    // ´ (only on E)
    NONE      // No accent
}

data class ItalianAccentMark(
    val name: String,
    val englishName: String,
    val symbol: String,
    val vowels: List<String>,
    val purpose: String,
    val affectsSound: Boolean,
    val examples: List<ItalianWord>,
    val rules: String,
    val commonMistakes: String
)

data class ItalianWord(
    val italian: String,
    val ipa: String,
    val english: String,
    val gender: Gender? = null,
    val plural: String? = null,
    val hasAccent: Boolean = false,
    val hasDoubleConsonant: Boolean = false,
    val category: WordCategory,
    val exampleSentence: ItalianSentence? = null
)

enum class Gender {
    MASCULINE,  // il (m.)
    FEMININE    // la (f.)
}

enum class WordCategory {
    NOUN,
    VERB,
    ADJECTIVE,
    ADVERB,
    PHRASE,
    NUMBER,
    GREETING
}

data class ItalianSentence(
    val italian: String,
    val ipa: String,
    val english: String,
    val literal: String? = null,
    val context: String,
    val formality: Formality
)

enum class Formality {
    FORMAL,     // Lei form (polite you)
    INFORMAL    // tu form (familiar you)
}

data class FeatureCard(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: String,
    val route: String
)
