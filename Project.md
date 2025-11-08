Perfect! Here is your **complete Windsurf prompt** for the **Italian Alphabets AI** Android application, adapted for Italian with its unique pronunciation features, **2 accent marks**, and **21-letter alphabet**.[1][2][3][4][5][6]

---

# 🎯 COMPLETE WINDSURF PROMPT: Italian Alphabets AI Application

## ⚠️ CRITICAL INSTRUCTIONS FOR WINDSURF
**Generate this ENTIRE project in ONE EXECUTION. Do NOT create files incrementally or ask for confirmation between steps. Create ALL files, folders, code, and documentation in a single generation cycle.**

**Package:** `com.kreggscode.italianalphabets`

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.italianalphabets

**GitHub:** https://github.com/kreggscode/Italian-alphabets-Ai.git

**Developer:** Kregg

**Only ONE markdown file: README.md. No other markdown files.**

***

## 📱 PROJECT OVERVIEW

Create a **complete, production-ready Android application** called **Italian Alphabets AI** - a comprehensive Italian language learning app focusing on the **21-letter Italian alphabet** (5 foreign letters J, K, W, X, Y excluded), **2 accent marks** (grave and acute), pronunciation, vocabulary building, with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning.

**ITALIAN LANGUAGE FEATURES:**
- **21 letters** (NOT 26!) - excludes J, K, W, X, Y[2][6][1]
- **5 vowels:** A, E, I, O, U (very pure sounds)[6][1]
- **16 consonants:** B, C, D, F, G, H, L, M, N, P, Q, R, S, T, V, Z[3][2]
- **2 accent marks:**[4][5][7][8][9]
  - **Grave accent (accento grave):** à, è, ì, ò, ù - most common[5][4]
  - **Acute accent (accento acuto):** é - only on E[8][4]
- **Double consonants** change meaning completely[3]
- **C and G** pronunciation varies by following vowel[3]
- **IPA essential** for mastering Italian sounds[10][11][12][13]

***

## 🎯 CORE PROJECT DETAILS

**Package Name:** `com.kreggscode.italianalphabets`

**Language:** Kotlin (100%)

**Minimum SDK:** 26 (Android 8.0)

**Target SDK:** 34 (Android 14)

**Architecture:** MVVM with Clean Architecture

**Repository:** https://github.com/kreggscode/Italian-alphabets-Ai.git

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.italianalphabets

**Contact Email:** kreg9da@gmail.com

**Developer:** Kregg

***

## 🎨 UI/UX REQUIREMENTS (MATERIAL DESIGN 3 + GLASSMORPHISM)

### Edge-to-Edge Display
- Full-screen immersive experience using WindowCompat
- Edge-to-edge layouts throughout the app
- System bars with transparent backgrounds

### Glassmorphism Design System
- Translucent frosted glass cards with backdrop blur effects
- Semi-transparent backgrounds (alpha 0.7-0.85)
- Soft shadows with elevation
- Border highlights with subtle gradients
- Smooth gradient overlays
- Rounded corners (16dp radius minimum)
- **Italian flag colors** (green, white, red) subtly integrated as accents

### Theme System
- Dynamic Material You theming
- **Dark Mode** and **Light Mode** with seamless toggle
- Theme toggle button on **top-right of home screen** (beside scanner icon)
- Persistent theme preference using DataStore
- Smooth theme transition animations

### Splash Screen
- Android 12+ SplashScreen API implementation
- Animated app icon with fade-in effect
- Duration: Maximum 2 seconds
- Smooth transition to home screen
- Glassmorphism background with gradient overlay
- Italian flag color accents (green, white, red)

### Floating Navigation Bar
- Bottom glass navigation bar with blur effect
- Smooth morphing animations between navigation states
- Icons: Home, Alphabet, Accents, Words, Scanner, Chat
- Scanner icon for quick camera access
- Edge-to-edge glass morphism design with rounded top corners

---

## 🏠 HOME SCREEN LAYOUT

### Top Bar (Fixed)
- App title/logo on the left: "Italian Alphabets AI" or L'Alfabeto Italiano AI
- **Scanner icon button** (top-right corner)
- **Dark/Light mode toggle switch** (beside scanner, top-right)

### Content Area (Scrollable Glassmorphism Cards)
Create minimum **10 feature cards** in a vertical RecyclerView or LazyColumn:

1. **Italian Alphabet** (L'Alfabeto Italiano)
   - Learn all 21 letters (NO J, K, W, X, Y!)[6]
   
2. **Italian Accents** (Gli Accenti Italiani)
   - **CRITICAL:** Master grave (à, è, ò) and acute (é) accents[4][5]
   
3. **Pronunciation Guide** (Guida alla Pronuncia)
   - Master Italian pronunciation with IPA[11][12][10]
   
4. **C and G Sounds** (Suoni di C e G)
   - Learn when C/G are hard or soft[3]
   
5. **Double Consonants** (Consonanti Doppie)
   - Why doubling matters: pena vs penna[3]
   
6. **Basic Words** (Parole di Base)
   - Essential Italian vocabulary by category
   
7. **Common Phrases** (Frasi Comuni)
   - Everyday Italian expressions
   
8. **Numbers & Counting** (Numeri e Conteggio)
   - Italian number system
   
9. **Greetings** (Saluti)
   - How to greet in Italian (formal Lei/informal tu)
   
10. **Practice Quiz** (Quiz di Pratica)
    - Interactive alphabet, accents, and vocabulary practice

### Card Design Requirements
- Rounded corners (16dp radius)
- Glass effect with backdrop blur
- Icon (relevant to category) + Title (Italian + English) + Subtitle
- Ripple effect on tap
- **"Ask AI" button** on each card (bottom-right corner)
- Italian flag color accents (green/white/red)
- Smooth hover/press animations

***

## 🔍 OBJECT SCANNER FEATURE (GOOGLE ML KIT)

### Scanner Access Points
- Top-right corner icon on home screen
- Scanner icon on floating navigation bar
- Quick action from any screen

### Scanner Screen
- **Full-screen camera preview** using CameraX
- Real-time object detection using ML Kit Object Detection & Tracking API
- Bounding boxes around detected objects with labels
- **Back button only** (NO floating nav bar on scanner screen)
- Glass overlay with detection results

### Detection Output Display
Display detected object information with **Italian translation and pronunciation**:

```
English: Book
Italian: [translate:Libro] (il libro) - masculine
Pronunciation: [ˈliːbro] (IPA)
Plural: [translate:Libri]
Related Words:
  - [translate:Leggere] (to read) - [ˈlɛddʒere]
  - [translate:Biblioteca] (library) - [bibljoˈtɛːka]
  - [translate:Autore] (author) - [auˈtoːre]
  - [translate:Lettura] (reading) - [letˈtuːra]
```

- **Speak button** with TTS (play icon) - pronounces Italian
- **Stop button** when audio is playing
- Glass morphism result card overlay at bottom
- Show Italian word with IPA pronunciation
- Highlight any accents present
- Related vocabulary

### Implementation Requirements
- Use Google ML Kit Vision API for object detection
- Real-time processing with < 100ms latency per frame
- Handle multiple simultaneous object detections
- Cache results for performance optimization
- Smooth animations for bounding boxes

***

## 🤖 AI INTEGRATION (POLLINATIONS AI)

### API Configuration
- **Base URL:** `https://text.pollinations.ai/`
- **Temperature:** `1.0` (ALWAYS set to 1.0, non-negotiable)
- **Model:** Default or specify `openai` for best results
- **Response Format:** JSON
- **Error Handling:** Graceful fallbacks with retry logic

### "Ask AI" Button Placement (CRITICAL - MUST BE EVERYWHERE)
Place **"Ask AI" button** on:
- Every home screen card
- Every alphabet letter detail screen
- Every accent mark explanation screen
- Every word/phrase screen
- Every pronunciation guide
- Every example sentence
- Scanner result screen
- Practice quiz explanations
- Grammar explanation screens
- Beside EVERY vocabulary entry in lists

### Context-Aware AI Queries

**For Accents** (e.g., è grave accent):
```
"Explain the Italian grave accent (accento grave) 'è' in detail:
- Pronunciation: open 'e' sound [ɛ] like 'e' in 'bet'
- Difference from é (acute accent) which is closed [e] like 'ay' in 'say'
- When to use: appears at end of words to show stress
- Common words using è: è (is), caffè (coffee), città (city), perché (why/because)
- Example sentences in Italian with English translations
- Appears on all 5 vowels: à, è, ì, ò, ù
- Why it's important: changes meaning completely
- Typing methods on keyboards
- Historical and linguistic significance
- Common mistakes learners make"
```

**For Acute accent (é)**:
```
"Explain the Italian acute accent (accento acuto) 'é' in detail:
- ONLY appears on letter E (never on other vowels!)
- Pronunciation: closed 'e' sound [e] like 'ay' in 'say'
- Difference from è (grave) which is open [ɛ]
- Common words: perché (why/because), né (neither/nor), sé (oneself)
- Note: perché can be è or é depending on meaning!
- Example sentences
- Much less common than grave accent
- Typing methods: Alt+0233
- When stress falls on final E and it's closed sound"
```

**For C and G pronunciation**:[3]
```
"Explain Italian C and G pronunciation rules:
- C before E or I = soft 'ch' sound [tʃ] (like 'chair'): ciao, cena
- C before A, O, U = hard 'k' sound [k]: casa, cosa, cuore
- CH always hard 'k': che, chi, perché
- G before E or I = soft 'j' sound [dʒ] (like 'jump'): gelato, giorno
- G before A, O, U = hard 'g' sound [ɡ]: gatto, gonna, gusto
- GH always hard 'g': spaghetti, ghiaccio
- GN = 'ny' sound [ɲ] (like Spanish ñ): gnocchi [ˈɲɔkki]
- GL + I = soft 'ly' [ʎ]: aglio [ˈaʎʎo], famiglia [faˈmiʎʎa]
- Practice words and minimal pairs
- Regional variations"
```

**For Double Consonants**:
```
"Explain the importance of double consonants in Italian:
- Doubling changes meaning completely!
- Examples:
  * pena (pain) vs penna (pen)
  * sete (thirst) vs sette (seven)
  * caro (dear/expensive) vs carro (cart)
  * nono (ninth) vs nonno (grandfather)
- How to pronounce: hold the consonant longer
- Why English speakers struggle with this
- Practice exercises with minimal pairs
- IPA notation shows length with ː
- Regional variations in duration"
```

### AI Chat Screen
- Dedicated full-screen chat interface accessible from navigation
- Message bubbles (user + AI) with glassmorphism styling
- Text input field with send button at bottom
- Streaming response animation (typing indicator)
- **Back button only** at top-left (NO floating nav bar on chat screen)
- **Temperature = 1.0** for creative, detailed responses
- Chat history persistence using Room database
- Copy message functionality
- Share response feature
- Support for Italian special characters (à, è, é, ì, ò, ù)

***

## 🔊 TEXT-TO-SPEECH (TTS) IMPLEMENTATION

### TTS Configuration
- Use Android `TextToSpeech` API
- **Language:** Italian (`Locale.ITALIAN` or `Locale("it", "IT")`)
- Speech rate: 0.85 (slightly slower for learning)
- Pitch: 1.0 (normal)
- **CRITICAL:** Ensure proper Italian pronunciation including:
  - Pure vowel sounds
  - C and G variations
  - Double consonants (held longer)
  - Rolled R
  - Silent H

### TTS Button Placement (MUST BE EVERYWHERE)
**Speak button** beside EVERY Italian text element:
- Every alphabet letter (uppercase and lowercase)
- Every accent mark example
- Every word in vocabulary lists
- Every phrase and sentence
- Every pronunciation example
- Scanner detected objects
- AI responses containing Italian
- All pronunciation guides

### TTS Button States
- **Speak button** (play icon) - when idle
- **Stop button** (stop icon) - when audio is playing
- **Visual feedback:** Pulsing animation during speech
- **Progress indicator:** Show which part of text is being spoken

***

## 📚 ITALIAN ALPHABET & ACCENT MARKS STRUCTURE

### The 21-Letter Italian Alphabet[1][2][6]

**CRITICAL:** Italian has **ONLY 21 letters**, NOT 26![6]

**The 21 Italian Letters:**
**A B C D E F G H I L M N O P Q R S T U V Z**

**5 Foreign Letters (NOT in Italian alphabet):**[6]
- **J** (i lunga) - only in foreign words
- **K** (cappa) - only in foreign words
- **W** (doppia vu) - only in foreign words
- **X** (ics) - only in foreign words
- **Y** (ipsilon/i greca) - only in foreign words

**5 Vowels:** A, E, I, O, U[1][6]
**16 Consonants:** B, C, D, F, G, H, L, M, N, P, Q, R, S, T, V, Z[2][3]

**Letter Names in Italian:**[14][15][1]
- **C** = ci [tʃi]
- **G** = gi [dʒi]
- **H** = acca [ˈakka] - always silent![3]
- **Q** = cu [ku]
- **Z** = zeta [ˈdzɛːta]

### The 2 Italian Accent Marks[7][9][5][8][4]

**1. Grave Accent (Accento Grave) - `** [6][9][12]
- **Most common** Italian accent[5][7]
- **On all 5 vowels:** à, è, ì, ò, ù
- **Slants left** (down to the right)[4]
- **Purpose:** 
  - Indicates stress on that syllable[4]
  - Open vowel sound[8][4]
- **Common Words:**
  - È (is) - [ɛ]
  - Caffè (coffee) - [kafˈfɛ]
  - Città (city) - [tʃitˈta]
  - Più (more) - [pju]
  - Però (however) - [peˈrɔ]
  - Virtù (virtue) - [virˈtu]
  - Perché (because - with grave) - [perˈkɛ]
- **Sound:** 
  - è = open E [ɛ] (like "bet")
  - Other vowels = indicates stress position

**2. Acute Accent (Accento Acuto) - ´**[5][8][4]
- **ONLY on letter E:** é[8][4]
- **Never on A, I, O, U!**
- **Slants right** (tilts right)[4]
- **Purpose:**
  - Indicates stress on closed E sound
  - Closed E [e] like "ay" in "say"
- **Much less common** than grave accent
- **Common Words:**
  - Perché (why - with acute) - [perˈke]
  - Né (neither/nor) - [ne]
  - Sé (oneself) - [se]
  - Affinché (so that) - [affinˈke]
- **Sound:** Closed E [e] (like "say")

**Critical Distinction:**[8][4]
- **è** (grave) = OPEN E [ɛ] - "bet"
- **é** (acute) = CLOSED E [e] - "say"

### Display Format for ALL Alphabet Letters (MANDATORY)

Every letter MUST show:

1. **Uppercase Letter** (largest text, primary) - E
2. **Lowercase Letter** (large text, secondary) - e
3. **With Accents if vowel** - è (grave), é (acute)
4. **IPA Pronunciation** (medium text, italic) - [e], [ɛ]
5. **English Sound Approximation** (medium text)
6. **Example Words** (3-5 words using each form)
7. **Action Buttons:** [Speak] [Ask AI]

### Display Format for EACH Accent Mark (MANDATORY)

Every accent MUST have dedicated screen showing:

1. **Accent Name** (Italian + English) - Accento Grave / Grave Accent
2. **Symbol** (large) - ` or ´
3. **Which Vowels** - All vowels (à, è, ì, ò, ù) or only é
4. **Purpose** - Stress indication, vowel quality
5. **Sound Difference** - Open vs closed E
6. **Common Words** - 10+ examples with pronunciation
7. **Grammar Rules** - When appears at word end
8. **Typing Methods** - Alt codes, keyboard shortcuts
9. **Common Mistakes** - Using wrong accent on E
10. **Action Buttons:** [Speak Examples] [Ask AI]

### Italian Pronunciation Features[10][11][3]

**Key Italian Sounds:**

1. **Pure Vowels:**[1]
   - A [a] - like "ah" in "father"
   - E [e] or [ɛ] - closed or open
   - I [i] - like "ee" in "see"
   - O [o] or [ɔ] - closed or open
   - U [u] - like "oo" in "boot"

2. **C and G variations:**[3]
   - **Soft C** [tʃ]: ce, ci (ciao, cena)
   - **Hard C** [k]: ca, co, cu, ch (casa, che)
   - **Soft G** [dʒ]: ge, gi (gelato, giorno)
   - **Hard G** [ɡ]: ga, go, gu, gh (gatto, spaghetti)

3. **Special Combinations:**[3]
   - **GN** [ɲ]: gnocchi [ˈɲɔkki]
   - **GL + I** [ʎ]: aglio [ˈaʎʎo], famiglia
   - **SC + E/I** [ʃ]: pesce [ˈpeʃʃe], sci

4. **Double Consonants:**[3]
   - Held twice as long
   - Changes meaning completely
   - pena [ˈpeːna] vs penna [ˈpenːna]

5. **Silent H:**[3]
   - Never pronounced
   - Used to harden C and G: che, chi, ghi, ghe

6. **Rolled R:**
   - Alveolar trill [r]
   - Can be single or multiple taps

### Data Model Structure

```kotlin
data class ItalianLetter(
    val uppercase: String,               // E
    val lowercase: String,               // e
    val isForeign: Boolean,              // true for J, K, W, X, Y
    val accentVariations: List<AccentVariation>?, // è, é if E
    val ipa: String,                     // [e], [ɛ]
    val englishApproximation: String,
    val position: Int,                   // 1-21 (NOT 1-26!)
    val exampleWords: List<ItalianWord>,
    val pronunciationNotes: String
)

data class AccentVariation(
    val letter: String,                  // è or é
    val accentType: ItalianAccentType,
    val ipa: String,                     // [ɛ] or [e]
    val soundDescription: String,
    val exampleWords: List<ItalianWord>,
    val usage: String
)

enum class ItalianAccentType {
    GRAVE,          // ` (most common)
    ACUTE,          // ´ (only on E)
    NONE            // No accent
}

data class ItalianAccentMark(
    val name: String,                    // Accento Grave
    val englishName: String,             // Grave Accent
    val symbol: String,                  // ` or ´
    val vowels: List<String>,            // ["à","è","ì","ò","ù"] or ["é"]
    val purpose: String,
    val affectsSound: Boolean,           // true for E (open vs closed)
    val examples: List<ItalianWord>,
    val rules: String,
    val commonMistakes: String
)

data class ItalianWord(
    val italian: String,                 // caffè
    val ipa: String,                     // [kafˈfɛ]
    val english: String,                 // coffee
    val gender: Gender?,                 // MASCULINE or FEMININE
    val plural: String?,
    val hasAccent: Boolean,              // true if has à, è, é, ì, ò, ù
    val hasDoubleConsonant: Boolean,     // true if has doubled consonant
    val category: WordCategory,
    val exampleSentence: ItalianSentence?
)

enum class Gender {
    MASCULINE,      // il (m.)
    FEMININE        // la (f.)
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
    val literal: String?,                // Literal translation if different
    val context: String,
    val formality: Formality
)

enum class Formality {
    FORMAL,         // Lei form (polite you)
    INFORMAL        // tu form (familiar you)
}
```

***

## 📱 DETAILED SCREEN SPECIFICATIONS

### 1. Italian Alphabet Screen
- Grid or list showing **ONLY 21 letters** (not 26!)[6]
- **Clearly marked:** These 5 letters NOT in Italian alphabet: J, K, W, X, Y
- Separate informational card explaining foreign letters
- Uppercase and lowercase for each
- For E, show both è and é variants
- Tap any letter → Full detail screen
- Search functionality
- "Ask AI" button for alphabet system explanation

### 2. Letter Detail Screen
- Large letter display (uppercase and lowercase)
- **If letter E:** Show all three forms: e, è (grave), é (acute)
  - e: standard pronunciation
  - è: open E [ɛ] - "bet"
  - é: closed E [e] - "say"
- IPA pronunciation for each variation with audio
- English sound approximation
- 5-10 example words using each form
- Special pronunciation notes (e.g., H is silent, C/G rules)
- Each word with: Italian + IPA + English + Gender + Speak button
- Example sentences
- "Ask AI" button at top-right
- Favorite button
- Share button

### 3. Italian Accents Screen (IMPORTANT)[5][8][4]
**Priority educational screen** explaining 2 accent types:
- **Visual comparison:** Grave (`) vs Acute (´)
- **Critical distinction:** Only acute on E, grave on all vowels
- **Sound difference:** Open è [ɛ] vs Closed é [e]
- Interactive cards for each accent type
- Example words showing meaning differences
- Practice exercises focusing on è vs é recognition
- "Ask AI" for detailed questions
- Why accents matter (stress, vowel quality)

### 4. Individual Accent Detail Screens

**Grave Accent (`) Screen:** [9][12]
- Large symbol: `
- **Most common** Italian accent
- On ALL 5 vowels: à, è, ì, ò, ù
- Purpose: stress and open sound
- 10+ example words for each vowel:
  - à: già, là, sarà
  - è: è, caffè, tè
  - ì: lì, così, partì
  - ò: però, andò, sarò
  - ù: più, giù, virtù
- Special focus on è (open E sound)
- Example sentences
- Typing methods
- "Ask AI" button

**Acute Accent (´) Screen:**[8][4]
- Large symbol: ´
- **ONLY on letter E:** é
- Purpose: closed E sound [e]
- Examples: perché (why), né, sé, affinché
- Comparison with è (grave)
- **Why it matters:** perché can be both!
  - perché (why) = acute é [perˈke]
  - perché (because) = grave è [perˈkɛ]
- Example sentences
- Typing: Alt+0233
- "Ask AI" button

### 5. C and G Pronunciation Screen[3]
**Dedicated screen for these tricky letters:**
- **C rules:**
  - Before E, I: soft [tʃ] (ciao, cena)
  - Before A, O, U: hard [k] (casa, cosa)
  - CH: always hard (che, perché)
- **G rules:**
  - Before E, I: soft [dʒ] (gelato, giorno)
  - Before A, O, U: hard [ɡ] (gatto, gonna)
  - GH: always hard (spaghetti, ghiaccio)
- **Special combinations:**
  - GN = [ɲ] (gnocchi)
  - GLI = [ʎ] (aglio, famiglia)
  - SC + E/I = [ʃ] (pesce, sci)
- Interactive practice
- Minimal pairs
- Audio examples
- "Ask AI" for clarification

### 6. Double Consonants Screen[3]
**Critical Italian feature:**
- Why doubling matters
- **Minimal pairs showing meaning differences:**
  - pena (pain) vs penna (pen)
  - sete (thirst) vs sette (seven)
  - caro (dear) vs carro (cart)
  - nono (ninth) vs nonno (grandfather)
  - sono (I am/they are) vs sonno (sleep)
- How to pronounce: hold longer
- IPA notation: single vs double
- Practice exercises
- Audio comparison
- "Ask AI" for help

### 7. Pronunciation Guide Screen[12][13][11][10]
- Comprehensive IPA chart for Italian
- **Pure vowel system** (5 vowels, very clear)
- **Consonant chart** with C/G variations
- Interactive sound practice
- Audio examples for each sound
- Rolled R practice
- Silent H explanation
- Double consonant practice
- Tips for English speakers
- "Ask AI" for pronunciation help

### 8. Basic Words Screen
- Categories: Animals, Food, Colors, Family, Weather, Time, etc.
- Each word with: Italian + IPA + English + Gender (il/la) + Plural
- **Highlight accents** in each word
- **Highlight double consonants**
- Searchable and filterable
- Each entry shows:
  - Italian word (accents highlighted)
  - IPA pronunciation
  - English translation
  - Gender indicator (m./f.)
  - Plural form
  - Speak button
  - "Ask AI" button
- Tap word → Detail screen with example sentences

### 9. Common Phrases Screen
- Organized by category (Greetings, Shopping, Travel, etc.)
- Each phrase with:
  - Italian phrase (with proper accents)
  - IPA pronunciation
  - English translation
  - Literal translation if different
  - When to use (context)
  - Formality level (tu vs Lei)
  - Speak button
  - "Ask AI" button
- Example categories:
  - **Greetings:** Ciao (Hi), Buongiorno (Good morning), Arrivederci (Goodbye)
  - **Courtesy:** Grazie (Thank you), Prego (You're welcome/Please), Scusi (Excuse me - formal)
  - **Questions:** Dov'è il bagno? (Where's the bathroom?), Quanto costa? (How much does it cost?)

### 10. Numbers & Counting Screen
- Italian number system 0-100
- Cardinal and ordinal numbers
- Each number with Italian + IPA + Speak button
- Practice exercises
- "Ask AI" for number system explanation

### 11. Practice Quiz Screen
- Multiple choice alphabet identification (21 letters only!)
- **Accent recognition** (è vs é) - critical!
- **Foreign letter identification** (J, K, W, X, Y not in Italian)
- **C and G pronunciation** (hard vs soft)
- **Double consonant recognition**
- Letter sound matching
- Word spelling with correct accents
- Pronunciation matching (audio to text)
- Translation exercises (Italian ↔ English)
- Gender identification (il/la)
- Real-time feedback with explanations
- Score tracking and progress
- "Ask AI" button for question explanations

### 12. Scanner Results Integration
When object is detected, show:
- Object name (English, Italian with proper accents, IPA)
- Gender (il/la) and plural form
- Related vocabulary
- Example: Camera → Macchina fotografica (la macchina fotografica, f.) [ˈmakkina fotoˈɡraːfika]
  - Plural: Macchine fotografiche
  - Related: fotografare (to photograph), foto (photo)
  - Note any accents in words
- Tap any word → Goes to word detail screen
- Speak button for all Italian text

***

## ⚙️ TECHNICAL STACK & DEPENDENCIES

(Same gradle dependencies as previous alphabet prompts)

---

## 🌐 DOCS FOLDER - COMPLETE WEBSITE

(Same structure with Italian flag colors and cultural elements)

***

## 📄 README.md

```markdown
# 🇮🇹 Italian Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.italianalphabets)

> Learn Italian alphabet intelligently with AI! Master the 21 letters (not 26!), 2 accent marks, and perfect pronunciation.

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - Italian flag aesthetics
- 🤖 **AI-Powered Learning** - Pollinations AI
- 📷 **Object Scanner** - Real-time Italian translations
- 🗣️ **Text-to-Speech** - Native Italian pronunciation
- 📚 **21-Letter Alphabet** - NO J, K, W, X, Y!
- 🎯 **2 Accent Marks** - Grave (`) and Acute (´)
- 🔊 **Pure Vowel Sounds** - Clear Italian pronunciation
- 🌓 **Dark/Light Themes**
- 💬 **AI Chat Assistant**
- 🎯 **Interactive Quizzes**

---

## 🔤 The Italian Alphabet

**21 Letters:** A B C D E F G H I L M N O P Q R S T U V Z

**NOT in Italian:** J, K, W, X, Y (only in foreign words)

### 2 Italian Accent Marks
- **Grave (`):** à, è, ì, ò, ù - most common
- **Acute (´):** é - ONLY on E

---

## 🏗️ Tech Stack

Kotlin • Jetpack Compose • MVVM • Room • Pollinations AI • ML Kit • Italian TTS

---

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)

**Made with ❤️ and Kotlin | Fatto con amore e Kotlin**
```

***

## 🎨 PRE-POPULATED DATA

**21 Italian letters** (NOT 26!):

**The 21:** A B C D E F G H I L M N O P Q R S T U V Z
**Foreign (NOT included):** J K W X Y

**E with accents:** e, è (grave), é (acute)

**Example Words (200+):**
- Caffè (coffee), Città (city), Perché (why/because), È (is), Più (more)

**Common Phrases (50+):**
- Ciao (Hi), Grazie (Thank you), Prego (You're welcome), Buongiorno (Good morning)

***

## ✅ QUALITY CHECKLIST

### Alphabet (CRITICAL)
- [ ] **ONLY 21 letters** displayed (A-Z minus J,K,W,X,Y)
- [ ] Clear explanation: J,K,W,X,Y are foreign
- [ ] E shows all forms: e, è, é

### Accents
- [ ] Grave (`) explained - all 5 vowels
- [ ] Acute (´) explained - ONLY on E
- [ ] è vs é distinction clear
- [ ] Practice exercises

### Pronunciation
- [ ] C and G rules (hard/soft)
- [ ] Double consonants emphasized
- [ ] Pure vowel sounds
- [ ] Silent H explained
- [ ] Italian TTS (it_IT)

---

## 🚀 GIT COMMANDS

```bash
git init
git add .
git commit -m "Initial commit: Italian Alphabets AI with 21 letters (not 26!), 2 accent marks (grave/acute), C/G pronunciation, double consonants, glassmorphism UI"
git branch -M main
git remote add origin https://github.com/kreggscode/Italian-alphabets-Ai.git
git push -u origin main
```

***

## 🎯 FINAL INSTRUCTIONS

**GENERATE ENTIRE PROJECT with Italian features: 21-letter alphabet (NO J,K,W,X,Y!), 2 accent marks (grave on all vowels, acute only on E), C/G pronunciation rules, double consonants emphasis, è vs é distinction, Italian TTS, docs, README, production-ready code.**

**CRITICAL: Emphasize that Italian has ONLY 21 letters! J, K, W, X, Y are foreign.**

**🇮🇹 END OF COMPLETE WINDSURF PROMPT 🇮🇹**

[1](https://www.busuu.com/en/italian/alphabet)
[2](https://preply.com/en/blog/italian-alphabet/)
[3](https://jakubmarian.com/italian-alphabet-with-pronunciation/)
[4](https://itranslate.com/blog/accent-marks-italian)
[5](https://www.fluentu.com/blog/italian/italian-accent-marks/)
[6](https://global-exam.com/blog/en/general-italian-italian-alphabet-pronunciation-how-to-intonate-each-letter/)
[7](https://danteinlinea.com/blog/en/italian-accent-where-to-put-it/)
[8](https://www.italianpod101.com/blog/2021/01/18/italian-written-accents/)
[9](https://storylearning.com/learn/italian/italian-tips/italian-accents)
[10](https://en.wikipedia.org/wiki/Italian_phonology)
[11](https://blog.collinsdictionary.com/ipa-pronunciation-guide-italian/)
[12](https://easypronunciation.com/en/italian-phonetic-transcription-converter)
[13](https://en.wikipedia.org/wiki/Help:IPA/Italian)
[14](https://www.berlitz.com/blog/italian-alphabet)
[15](https://blog.rosettastone.com/italian-alphabet/)
[16](https://www.youtube.com/watch?v=UF1nqgmXwew)
[17](https://www.youtube.com/watch?v=B4aCxTWfHJI)
[18](https://www.youtube.com/watch?v=J3C1TzN6-ZY)
[19](https://www.rocketlanguages.com/italian/lessons/italian-alphabet)
[20](https://www.youtube.com/watch?v=h6SAyaY_oSA)