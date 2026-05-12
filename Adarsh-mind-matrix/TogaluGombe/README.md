# Togalu-Gombe — Karnataka Shadow Puppetry App

> **MindMatrix VTU Internship — Project Scenario 39**
> *Android App Development using GenAI — Togalu-Gombe (State Pride)*

A native Android application celebrating **Togalu-Gombe**, the traditional leather shadow-puppetry art form of Karnataka. The app guides audiences through live performances, lets them explore digitised puppets, connect with master artists, and learn the heritage of this UNESCO-recognised folk tradition.

---

## ✨ Features

| Feature | Description |
| --- | --- |
| **Live Assist** | Scene-by-scene guided tour of two epics (Ramayana and Mahabharata) with bilingual narration and ambient background music. Swipe between scenes during a live performance. |
| **Puppet Gallery** | Browse the cast of characters with high-resolution, pinch-to-zoom puppet images, lore, and symbolism. |
| **Artist Connect** | Book hands-on workshops with master puppeteers and buy authentic miniature puppets. All bookings are stored locally. |
| **History Feed** | Curated, embedded video clips on the heritage of Togalu-Gombe, powered by Media3 ExoPlayer. |
| **Bilingual UI** | Full English ⇄ Kannada (ಕನ್ನಡ) toggle, applied app-wide via `AppCompatDelegate.setApplicationLocales`. |
| **Dark Theme** | Permanent dark theme honouring the traditional shadow-screen aesthetic. |

---

## 🧱 Tech Stack

- **Language:** Kotlin 2.0.20
- **UI:** Jetpack Compose (Material 3) + Compose BOM `2024.09.03`
- **Architecture:** Clean Architecture (data / domain / presentation) + MVVM
- **DI:** Hilt 2.51.1
- **Persistence:** Room 2.6.1 (single source of truth — no network backend)
- **Media:** AndroidX Media3 ExoPlayer 1.4.1
- **Image loading:** Coil 2.7.0
- **Navigation:** Navigation-Compose
- **Preferences:** DataStore-Preferences
- **Build:** AGP 8.5.2, Gradle 8.7, JDK 17

**SDK targets:** `minSdk 24`, `compileSdk 34`, `targetSdk 34`.

---

## 📐 Architecture

```
presentation  →  domain  →  data
   (Compose UI,        (Use cases,       (Room DB,
    ViewModels)         Models,            Repositories,
                        Repo interfaces)   DataStore)
```

- ViewModels depend only on **use cases** — never on repositories or DAOs directly.
- Domain models are pure Kotlin; persistence types (`*Entity`) never leak above the data layer.
- All list streams are exposed as `Flow` and converted to `StateFlow` via `stateIn(WhileSubscribed)` inside ViewModels.

---

## 📁 Project Structure

```
TogaluGombe/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/mindmatrix/togalugombe/
│       │   ├── TogaluGombeApp.kt          ← @HiltAndroidApp, seeds DB
│       │   ├── MainActivity.kt            ← single Activity, hosts NavGraph
│       │   ├── data/
│       │   │   ├── local/{AppDatabase, DatabaseSeeder, dao/, entity/}
│       │   │   ├── repository/Repositories.kt
│       │   │   └── preferences/PreferencesManager.kt
│       │   ├── domain/{model, repository, usecase}/
│       │   ├── di/AppModule.kt            ← DatabaseModule + RepositoryModule
│       │   ├── presentation/
│       │   │   ├── theme/{Color, Type, Theme}.kt
│       │   │   ├── navigation/{Screen, AppNavGraph}.kt
│       │   │   ├── components/{AppTopBar, ZoomableImage}.kt
│       │   │   └── screens/
│       │   │       ├── home/HomeScreen.kt
│       │   │       ├── liveassist/{LiveAssistViewModel, LiveAssistScreen}.kt
│       │   │       ├── gallery/{PuppetViewModels, PuppetGalleryScreen, PuppetDetailScreen}.kt
│       │   │       ├── artistconnect/{ArtistConnectViewModel, ArtistConnectScreen}.kt
│       │   │       ├── historyfeed/{HistoryFeedViewModel, HistoryFeedScreen}.kt
│       │   │       └── settings/{SettingsViewModel, SettingsScreen}.kt
│       │   └── util/{LocaleHelper, Validators}.kt
│       └── res/
│           ├── values/{strings, colors, themes}.xml
│           ├── values-kn/strings.xml          ← Kannada translations
│           ├── values-night/themes.xml
│           ├── drawable/, mipmap-anydpi-v26/, xml/
├── gradle/
│   ├── libs.versions.toml                  ← version catalog
│   └── wrapper/gradle-wrapper.properties
├── build.gradle.kts                        ← top-level
├── settings.gradle.kts
├── gradle.properties
└── local.properties                        ← your SDK path
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio Iguana (2023.2.1)** or newer (Hedgehog will work but Iguana is recommended for Compose tooling parity)
- **JDK 17** (bundled with recent Android Studio releases)
- **Android SDK 34** with Build-Tools `34.x`
- An emulator or physical device running **API 24 (Android 7.0)** or higher

### Steps

1. **Clone / unzip** the project into a directory (the existing path is `C:\New folder\TogaluGombe`).
2. **Open** the project root in Android Studio. The IDE will:
   - Auto-generate `local.properties` with your `sdk.dir`.
   - Auto-provision `gradle/wrapper/gradle-wrapper.jar` (see caveat below).
   - Run **Gradle Sync** automatically — this downloads all dependencies (~100 MB on first run).
3. Once sync completes, select the **`app`** run configuration and your target device, then click **Run ▶**.
4. On first launch, the app seeds the Room database with two epics, six puppets, four products, and three history videos. Subsequent launches skip seeding.

### ⚠️ Gradle Wrapper Caveat

The binary file `gradle/wrapper/gradle-wrapper.jar` is **not** included in this generated project (the build environment that produced it could not write binary files). You have two equally easy options:

- **Option A (recommended):** Just open the project in Android Studio. It will detect the missing JAR and regenerate it automatically during the first sync.
- **Option B:** If you have Gradle installed system-wide, run this from the project root:
  ```bash
  gradle wrapper --gradle-version 8.7
  ```

Either route produces the exact same working wrapper.

---

## 🌐 Bilingual Support

- Strings live in `res/values/strings.xml` (English, default) and `res/values-kn/strings.xml` (Kannada).
- Domain entities themselves are bilingual: every textual field is stored as both `*En` and `*Kn` so puppet names, scene narrations, etc., switch instantly without re-fetching.
- Language preference is persisted in DataStore and applied via `AppCompatDelegate.setApplicationLocales` so even system dialogs and TTS pick up the chosen locale.

---

## 🗃️ Database Schema (Room v1)

| Table | Purpose | Notable columns |
| --- | --- | --- |
| `plays` | The two epics on offer | `id`, `nameEn`, `nameKn`, `coverImageUrl`, `descriptionEn`, `descriptionKn` |
| `scenes` | Ordered scenes belonging to a play | `id`, `playId` (FK→plays, CASCADE), `orderIndex`, `titleEn`, `titleKn`, `narrationEn`, `narrationKn`, `imageUrl`, `musicUrl` |
| `puppets` | Character roster | `id`, `nameEn`, `nameKn`, `imageUrl`, `powersEn/Kn`, `symbolismEn/Kn` |
| `products` | Workshops & miniatures | `id`, `type` (`WORKSHOP` / `MINIATURE`), `priceInRupees`, `nameEn/Kn`, `descriptionEn/Kn`, `imageUrl` |
| `bookings` | Local-only customer bookings | `id`, `productId`, `customerName`, `phone`, `quantity`, `createdAt` |
| `history_feed` | Cultural video posts | `id`, `titleEn/Kn`, `descriptionEn/Kn`, `videoUrl`, `thumbnailUrl` |

A single `INTEGER PRIMARY KEY AUTOINCREMENT` column drives every table; foreign keys cascade to keep scenes consistent with their plays.

---

## 🧪 Stated Assumptions

The PDF brief left a few things open. The decisions taken here are:

1. **Puppet Scan = tappable thumbnail grid.** The PDF describes a *simulated* scan, so no camera or ML is wired in.
2. **No authentication.** Single-user, offline-first.
3. **Bookings are local-only.** No payment gateway integration.
4. **Seed content is illustrative.** 2 plays · 8 scenes · 6 puppets · 4 products · 3 videos.
5. **Video / music URLs are public placeholders** (Google sample MP4s, UIC sample WAVs) — easily replaced once final assets are produced.
6. **No separate web backend.** Room serves as the single source of truth.

---

## 📜 License

This is an academic / internship deliverable produced for **MindMatrix VTU Internship Program — Project 39**. Reference assets (Wikimedia images, Google sample videos) are used under their respective public licenses; replace before any commercial release.
