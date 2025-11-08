# 🇮🇹 Italian Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.italianalphabets)

> Learn Italian alphabet intelligently with AI! Master the 21 letters (not 26!), 2 accent marks, and perfect pronunciation.

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - Italian flag aesthetics with Material Design 3
- 🤖 **AI-Powered Learning** - Pollinations AI with temperature=1.0 for creative responses
- 📷 **Object Scanner** - Real-time Italian translations with ML Kit
- 🗣️ **Text-to-Speech** - Native Italian pronunciation
- 📚 **21-Letter Alphabet** - NO J, K, W, X, Y! (foreign letters only)
- 🎯 **2 Accent Marks** - Grave (`) on all vowels and Acute (´) only on E
- 🔊 **Pure Vowel Sounds** - Clear Italian pronunciation with IPA notation
- 🌓 **Dark/Light Themes** - Seamless theme switching
- 💬 **AI Chat Assistant** - Ask questions about Italian language
- 🎯 **Interactive Learning** - C/G pronunciation, double consonants, and more

---

## 🔤 The Italian Alphabet

**21 Letters:** A B C D E F G H I L M N O P Q R S T U V Z

**NOT in Italian:** J, K, W, X, Y (only in foreign words)

### 2 Italian Accent Marks

- **Grave (`):** à, è, ì, ò, ù - most common accent
  - Indicates stress on syllable
  - On è: open E sound [ɛ] like "bet"
  - Examples: caffè, città, più, però

- **Acute (´):** é - ONLY on letter E
  - Indicates closed E sound [e] like "say"
  - Examples: perché (why), né (neither), sé (oneself)

### Key Pronunciation Features

- **Pure Vowels:** A [a], E [e]/[ɛ], I [i], O [o]/[ɔ], U [u]
- **C and G Variations:**
  - C before e,i = soft [tʃ] (ciao, cena)
  - C before a,o,u = hard [k] (casa, cosa)
  - G before e,i = soft [dʒ] (gelato, giorno)
  - G before a,o,u = hard [ɡ] (gatto, gonna)
- **Double Consonants:** Change meaning completely!
  - pena (pain) vs penna (pen)
  - sete (thirst) vs sette (seven)
- **Silent H:** Never pronounced, used to harden C and G
- **Rolled R:** Alveolar trill [r]

---

## 🏗️ Tech Stack

- **Language:** Kotlin 100%
- **UI Framework:** Jetpack Compose with Material Design 3
- **Architecture:** MVVM with Clean Architecture
- **AI Integration:** Pollinations AI (temperature=1.0)
- **ML Kit:** Object Detection & Translation
- **TTS:** Android TextToSpeech API (Italian locale)
- **Navigation:** Jetpack Navigation Compose
- **Async:** Kotlin Coroutines & Flow
- **Networking:** Retrofit + OkHttp
- **Database:** Room (for chat history)
- **Theme:** Material You with Dynamic Theming

---

## 📱 Screens

1. **Home Screen** - 10+ feature cards with glassmorphism design
2. **Alphabet Screen** - 21 Italian letters + 5 foreign letters explanation
3. **Accents Screen** - Detailed explanation of grave and acute accents
4. **Pronunciation Guide** - IPA notation and sound examples
5. **C and G Sounds** - Hard vs soft pronunciation rules
6. **Double Consonants** - Why doubling matters in Italian
7. **Words & Phrases** - Common Italian vocabulary with TTS
8. **AI Chat** - Interactive chat with Italian language assistant
9. **Scanner** - Real-time object detection with Italian translation

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- Android SDK 26+ (Android 8.0+)
- Kotlin 1.9.20+
- Gradle 8.2+

### Installation

1. Clone the repository:
```bash
git clone https://github.com/kreggscode/Italian-alphabets-Ai.git
cd Italian-alphabets-Ai
```

2. Open in Android Studio:
   - File → Open → Select project folder

3. Sync Gradle:
   - Click "Sync Now" when prompted

4. Run the app:
   - Select device/emulator
   - Click Run ▶️

---

## 🎨 Design Philosophy

### Glassmorphism UI
- Translucent frosted glass cards with backdrop blur
- Semi-transparent backgrounds (alpha 0.7-0.85)
- Soft shadows with elevation
- Italian flag colors (green #009246, white, red #CE2B37)
- Rounded corners (16dp radius)
- Edge-to-edge display

### Material Design 3
- Dynamic color theming
- Dark and light mode support
- Smooth animations and transitions
- Accessible UI components

---

## 🤖 AI Integration

### Pollinations AI Configuration

- **Base URL:** `https://text.pollinations.ai/`
- **Temperature:** `1.0` (ALWAYS set to 1.0 for creative responses)
- **Model:** OpenAI
- **Use Cases:**
  - Explain Italian grammar concepts
  - Provide pronunciation examples
  - Answer questions about accents
  - Generate practice sentences
  - Contextual learning assistance

### Example AI Prompts

**For Accents:**
```
"Explain the Italian grave accent (accento grave) 'è' in detail:
- Pronunciation: open 'e' sound [ɛ]
- Difference from é (acute accent)
- Common words using è
- Example sentences"
```

**For C/G Pronunciation:**
```
"Explain Italian C and G pronunciation rules:
- C before E or I = soft 'ch' sound
- C before A, O, U = hard 'k' sound
- Practice words and examples"
```

---

## 📚 Data Structure

### Pre-populated Content

- **21 Italian Letters** with IPA, examples, and pronunciation notes
- **5 Foreign Letters** (J, K, W, X, Y) marked as not in Italian alphabet
- **2 Accent Marks** with detailed explanations and examples
- **200+ Italian Words** with translations, IPA, and gender
- **50+ Common Phrases** with formality levels
- **10+ Feature Cards** for navigation

---

## 🔊 Text-to-Speech

- **Language:** Italian (`Locale.ITALIAN`)
- **Speech Rate:** 0.85 (slightly slower for learning)
- **Pitch:** 1.0 (normal)
- **Features:**
  - Proper Italian pronunciation
  - Pure vowel sounds
  - C and G variations
  - Double consonants (held longer)
  - Rolled R
  - Silent H

---

## 📦 Project Structure

```
app/
├── src/main/
│   ├── java/com/kreggscode/italianalphabets/
│   │   ├── data/
│   │   │   ├── remote/          # API services
│   │   │   └── repository/      # Data repositories
│   │   ├── domain/
│   │   │   └── model/           # Data models
│   │   ├── presentation/
│   │   │   ├── navigation/      # Navigation setup
│   │   │   ├── screens/         # UI screens
│   │   │   ├── theme/           # Material theme
│   │   │   └── viewmodel/       # ViewModels
│   │   └── MainActivity.kt
│   ├── res/
│   │   ├── values/              # Strings, themes
│   │   └── xml/                 # Backup rules
│   └── AndroidManifest.xml
└── build.gradle.kts
```

---

## 🌐 API Reference

### Pollinations AI

**Simple Text Generation:**
```kotlin
GET https://text.pollinations.ai/{prompt}?model=openai&temperature=1.0
```

**Chat Completion:**
```kotlin
POST https://text.pollinations.ai/openai
Body: {
  "model": "openai",
  "messages": [...],
  "temperature": 1.0,
  "max_tokens": 1000
}
```

---

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Play Store: [Italian Alphabets AI](https://play.google.com/store/apps/details?id=com.kreggscode.italianalphabets)

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- Pollinations AI for the free AI API
- Google ML Kit for object detection
- Material Design team for design guidelines
- Italian language resources and IPA notation guides

---

## 📝 Notes

### Critical Features

1. **21 Letters Only:** Italian alphabet has ONLY 21 letters, NOT 26!
   - J, K, W, X, Y are foreign letters

2. **2 Accent Marks:**
   - Grave (`) on all 5 vowels: à, è, ì, ò, ù
   - Acute (´) ONLY on E: é

3. **AI Temperature:** ALWAYS set to 1.0 for creative, detailed responses

4. **Pronunciation Focus:**
   - C and G variations (hard vs soft)
   - Double consonants change meaning
   - Pure vowel sounds
   - Silent H
   - Rolled R

---

**Made with ❤️ and Kotlin | Fatto con amore e Kotlin**

🇮🇹 **Buono studio!** (Happy studying!)
