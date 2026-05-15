# Raitha-Varta

Raitha-Varta means "Farmer's Talk" in Kannada. It is a Kotlin Android app that converts weekly Krishi Vigyana Kendra advisories into high-contrast, swipeable 1-Minute Tip flash cards for Indian farmers.

## Folder Structure

```text
RaithaVarta/
??? app/
?   ??? src/main/
?       ??? AndroidManifest.xml
?       ??? java/com/raithavarta/
?       ?   ??? data/
?       ?   ?   ??? local/        # Room DB, DAOs, entities, seed data
?       ?   ?   ??? remote/       # Retrofit Gemini API models/service
?       ?   ?   ??? repository/   # Tip and Gemini repositories
?       ?   ??? domain/model/     # Feed UI models
?       ?   ??? di/               # Hilt modules
?       ?   ??? ui/               # Splash, flash cards, expert ask, settings
?       ??? res/
?           ??? layout/           # XML layouts
?           ??? drawable/         # Badge, scrim, fallback and launcher drawables
?           ??? values/           # English strings, colors, theme
?           ??? values-kn/        # Kannada localization
??? build.gradle
??? settings.gradle
??? README.md
```

## Tech Stack

- Kotlin
- Min SDK 24, Target SDK 34
- MVVM + Repository Pattern
- XML layouts with Material Design 3
- Vertical ViewPager2 flash-card feed
- Room offline-first database
- Glide image loading
- Retrofit + OkHttp networking
- Kotlin Coroutines + Flow
- Hilt dependency injection
- Gemini `gemini-1.5-flash` API
- English + Kannada localization

## Setup

1. Open this folder in Android Studio.
2. Let Gradle sync download dependencies.
3. Add your Gemini API key to `gradle.properties` in this project or your global Gradle properties:

```properties
GEMINI_API_KEY=your_google_ai_studio_key_here
```

4. Run the `app` configuration on an emulator or Android device.

## Gemini Integration

`GeminiRepository.kt` calls:

```text
https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent
```

It supports:

- Converting long KVK advisory text into one two-sentence farmer tip with Kannada translation.
- Leaf disease/pest image analysis using Gemini Vision-compatible inline image parts.
- Daily personalized tip generation from district, crop, and weather.

If the API key or network is unavailable, the app remains useful through Room seed tips and a safe KVK-confirmation fallback for image analysis.

## Seed Data

`DatabaseSeeder.kt` inserts 10 realistic bilingual flash cards covering paddy stem borer, paddy water/weeding, areca nut yellow leaf disease, areca fruit rot, coconut rhinoceros beetle, coconut irrigation, tomato early blight, staking, and late blight. It also adds a success story card with farmer name, village, photo URL, and yield increase.
