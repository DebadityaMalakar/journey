# Journey

Journey is an offline Android journal by Auriel. Capture a thought, browse your day on a timeline, or open a past entry to read and edit it. No account or network connection is required.

Built with Kotlin, Jetpack Compose and Room for Android 8.0 and later. Light and dark themes follow the device setting. Bundled Inter fonts keep type consistent while respecting Android text scaling.

[Original Journey](https://github.com/Rahuletto/journey) was created by **Rahul Marban (Rahuletto)**. His React Native app established the journal concept, writing flow and daily timeline that inspired this Kotlin and Jetpack Compose implementation.

![Journey launcher and controls in light and dark mode](design/icons.png)

## Screens

- **Journal** — Write a thought, optionally set its time and tap Save entry. Drag up the timeline to see the selected day, newest first. Tap the calendar to change days.
- **History** — Browse saved days grouped by month. Select a day to open its timeline or choose Today to return to the current day.
- **Entry** — Tap a timeline entry to read or select its full text. Edit its text or time, or confirm deletion.

## Local storage

Room stores saved entries in the app-private journal.db file. Each entry keeps its calendar date and local clock time across time zone changes. Text is encrypted with AES-GCM using an Android Keystore key. IDs, dates and times remain readable in the database.

Drafts are temporary. Clearing app data or uninstalling removes local entries. There is no cloud sync, recovery service or automatic import from Expo. The database starts empty.

## Build and test

Use JDK 17 or 21 and Android SDK 36. Set ANDROID_HOME or specify sdk.dir in local.properties. The app runs on Android 8.0 or later under com.auriel.journey.

```sh
./gradlew assembleDebug testDebugUnitTest
./gradlew installDebug
```

The debug APK is written to `build/outputs/apk/debug/Journey-debug.apk`. The file-backed Robolectric test uses a temporary AES key in place of Android Keystore.

## Release builds

Run `./gradlew assembleRelease` for the R8-optimized APK with resource shrinking. Keep the matching mapping file from `build/outputs/mapping/release/` for crash reports.

Gradle reads the ignored `keystore.properties` file at the project root. It expects storeFile, storePassword, keyAlias and keyPassword. The keystore path is relative to the properties file. Set `-PjourneySigningFile=/path/to/keystore.properties` for an external signing configuration. Without a signing file the release APK is unsigned. Back up the signing key and credentials securely for future updates.

## Project layout

Under `src/main/kotlin/com/auriel/journey/`, the model package defines entry editing rules, data contains Room and encryption, and ui contains the screens, ViewModel, theme and [reusable components](COMPONENTS.md). Keep versioned Room schemas in `schemas/` with their migrations.

The [icon set](ICONS.md) includes an adaptive launcher and six controls. Download the [1024 px PNG](design/Journey-1024.png) or [16 square PNG sizes](design/Journey-icons.zip). The ZIP includes 32, 48, 64, 72, 96, 98, 120, 128, 144, 152, 180, 192, 256, 384, 512 and 1024 px. Run `python3 tools/export_icons.py` with rsvg-convert installed to regenerate the Android vectors and exports from `icons/`.

## Credits and license

The new native Android implementation is licensed under [Apache 2.0](LICENSE). The original work is copyright © 2024 Rahul Marban under the [MIT license](LICENSE-original). The [original source](https://github.com/Rahuletto/journey) is available separately.

Journey bundles Inter Regular, Inter SemiBold and Inter Display Bold by the Inter Project Authors under the [SIL Open Font License 1.1](src/main/assets/Inter-LICENSE.txt). Android supplies fallback glyphs for unsupported scripts and emoji.
