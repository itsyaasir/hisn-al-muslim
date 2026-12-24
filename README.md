<div align="center">

<img src="design/readme/hero.webp" alt="Hisn Al-Muslim running on an Android phone and an iPhone" width="100%">

<br><br>

# Hisn Al-Muslim

A calm app for reading, revisiting and keeping close the daily adhkar from _Hisnul Muslim_.<br>
133 collections and 290 adhkar, fully offline, on Android and iOS.

<a href="https://github.com/itsyaasir/hisn-al-muslim/releases/latest"><img src="https://img.shields.io/github/v/release/itsyaasir/hisn-al-muslim?logo=github&labelColor=12332c&color=1f6b5c" alt="Latest release"></a>
<img src="https://img.shields.io/badge/Android-7.0%2B-1f6b5c?logo=android&logoColor=white&labelColor=12332c" alt="Android 7.0 or later">
<img src="https://img.shields.io/badge/iOS-16%2B-1f6b5c?logo=apple&logoColor=white&labelColor=12332c" alt="iOS 16 or later">
<a href="https://www.gnu.org/licenses/gpl-3.0.html"><img src="https://img.shields.io/badge/license-GPL%20v3-1f6b5c?logo=gnu&labelColor=12332c" alt="GPL v3 license"></a>

</div>

## Screenshots

In each picture, Android is on the left and iPhone is on the right.

<p align="center">
  <img src="design/readme/reading.webp" alt="The dhikr reader with Arabic text, its meaning and a counter" width="49%">
  <img src="design/readme/search.webp" alt="Search results for the word sleep" width="49%">
</p>
<p align="center">
  <img src="design/readme/widgets.webp" alt="Home screen widgets: dhikr of the day and daily adhkar" width="49%">
  <img src="design/readme/favorites.webp" alt="Saved adhkar on the Favorites screen" width="49%">
</p>
<p align="center">
  <img src="design/readme/themes.webp" alt="Appearance settings in two dark color schemes" width="49%">
  <img src="design/readme/arabic.webp" alt="The home screen in Arabic, laid out right to left" width="49%">
</p>

## Features

**Reading**

- Swipe through each collection, with a counter for repeated adhkar
- Choose the Arabic font and size, and show or hide transliteration, translation and references
- Copy a dhikr, or share it as text or as an image

**Finding your way back**

- Search titles, translations, transliteration and Arabic text
- Save favorites, and pick up where you left off from History
- See a new reflection on the home screen every day

**Through the day**

- Morning, evening, sleeping and repeating reminders
- Home screen widgets for the dhikr of the day and the daily adhkar

**Made to fit you**

- Light, dark and pure black themes, with a choice of color schemes
- Colors that match your wallpaper, on Android
- English and Arabic, with a full right-to-left layout

## Download

- **Android:** get the latest signed APK from [Releases](https://github.com/itsyaasir/hisn-al-muslim/releases/latest).
- **iOS:** not on the App Store yet. You can [build it from source](#build-from-source).

## Build from source

The app is built with Kotlin Multiplatform and Compose Multiplatform. Both platforms share the same screens, data and logic.

| Folder | What it holds |
| --- | --- |
| `shared/` | Screens, navigation, database, settings, strings and fonts |
| `app/` | The Android app: reminders and Glance widgets |
| `iosApp/` | The iOS app: a Swift shell and WidgetKit widgets |
| `baselineprofile/` | Startup profile and benchmarks for Android |

### Set up once

You need JDK 17 or later, the Android SDK, and [Gradle](https://gradle.org/install/) to create the wrapper. For iOS you also need a Mac with Xcode.

1. Create `key.properties` in the project root. These placeholders are enough for debug builds; a release build needs your own keystore.

   ```properties
   storeFile=release.jks
   storePassword=placeholder
   keyAlias=placeholder
   keyPassword=placeholder
   ```

2. Create the Gradle wrapper:

   ```sh
   gradle wrapper --gradle-version 9.6.0
   ```

### Android

```sh
./gradlew :app:installDebug
```

### iOS

Open `iosApp/iosApp.xcodeproj` in Xcode, pick a simulator and run the `iosApp` scheme. Xcode builds the shared Kotlin code for you.

The Xcode project is generated from `iosApp/project.yml`. If you change that file, run `xcodegen` inside `iosApp/`.

### Tests

```sh
./gradlew :shared:allTests :app:testDebugUnitTest
```

## License

Copyright (C) 2026 Yasir Shariff

Licensed under the [GNU General Public License v3.0 or later](https://www.gnu.org/licenses/gpl-3.0.html).
