# Journey

Journey is an offline Android journal by Auriel. Capture a thought, browse your day on a timeline, or open a past entry to read and edit it. No account or network connection is required.

Built with Kotlin, Jetpack Compose and Room for Android 8.0 and later. Choose System, Light or Dark in Settings. Bundled Inter fonts keep type consistent while respecting Android text scaling.

[Original Journey](https://github.com/Rahuletto/journey) was created by **Rahul Marban (Rahuletto)**. His React Native app established the journal concept, writing flow and daily timeline that inspired this Kotlin and Jetpack Compose implementation.

![Journey launcher and controls in light and dark mode](design/icons.png)

## Using Journey

| Screen | What you can do |
| --- | --- |
| Journal | Write a thought, adjust the time if needed, then tap **Save entry**. Pull up the timeline to see the newest entries first. |
| History | Browse saved days by month and entry count. Pick a day to open its timeline. Tap **Today** on the journal to return to the current date. |
| Entry | Tap a timeline entry to read its full text or select a passage to copy. |
| Edit entry | Tap the pencil on the timeline or entry screen, or long-press a timeline entry. Change the text or time on a full screen, then tap **Save changes**. |
| Settings | Tap the sliders beside **History**. Choose **System**, **Light**, or **Dark**. Journey remembers your choice. **About** shows the version, credits, and licenses. |

### Leaving the editor

If you change the text or time, the toolbar Back button and Android Back both ask **Leave without saving?** Choose **Keep editing** to return to your draft or **Discard changes** to leave the saved entry untouched. If you restore the original text and time, Back exits immediately.

### Deleting an entry

Tap the trash icon on the timeline, entry screen, or editor. Check the date, time, and text preview before you confirm. **Cancel** keeps the entry and any edits in progress. **Delete** permanently removes the entry from this device.

## Local storage

Room stores saved entries in the app-private `journal.db` file. Each entry keeps its calendar date and local clock time across time zone changes. Text is encrypted with AES-GCM using an Android Keystore key. IDs, dates and times remain readable in the database.

Drafts are temporary. Clearing app data or uninstalling removes local entries. There is no cloud sync, recovery service or automatic import from Expo. The database starts empty.

## Build and test

Use JDK 17 or 21 and Android SDK 36. Set `ANDROID_HOME` or specify `sdk.dir` in `local.properties`. The application ID is `com.auriel.journey`.

```sh
./gradlew assembleDebug testDebugUnitTest
```

The debug APK is written to `build/outputs/apk/debug/Journey-debug.apk`. To install it on a connected device or running emulator, run `./gradlew installDebug`.

The tests cover editing and discarding changes, delete confirmation, theme persistence, typography, contrast, and Room storage. The file-backed Robolectric test uses a temporary AES key in place of Android Keystore.

## Release builds

Run `./gradlew assembleRelease` for the R8-optimized APK with resource shrinking. Gradle writes the APK to `build/outputs/apk/release/`. Keep the matching mapping file from `build/outputs/mapping/release/` for crash reports.

Gradle reads the ignored `keystore.properties` file at the project root. It expects `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`. The keystore path is relative to the properties file. Set `-PjourneySigningFile=/path/to/keystore.properties` for an external signing configuration. Without a signing file the release APK is unsigned. Back up the signing key and credentials securely for future updates.

## Project layout

Under `src/main/kotlin/com/auriel/journey/`, the model package defines entry editing rules, data contains Room and encryption, and ui contains the screens, ViewModel, theme and [reusable components](COMPONENTS.md). Keep versioned Room schemas in `schemas/` with their migrations.

## Icons and splash screen

The [icon set](ICONS.md) includes an adaptive launcher and seven controls. Download the [1024 px PNG](design/Journey-1024.png) or [16 square PNG sizes](design/Journey-icons.zip). The ZIP includes 32, 48, 64, 72, 96, 98, 120, 128, 144, 152, 180, 192, 256, 384, 512 and 1024 px. Run `python3 tools/export_icons.py` with rsvg-convert installed to regenerate the Android vectors and exports from `icons/`.

Regenerate the splash artwork with `python3 tools/export_splash.py`. It rasterizes `icons/journal.svg` at five Android densities. Android 12 and newer use the system splash screen. Earlier versions use a centered launch window with the same artwork.

## Credits and license

The new native Android implementation is licensed under [Apache 2.0](LICENSE). The original work is copyright © 2024 Rahul Marban under the [MIT license](LICENSE-original). The [original source](https://github.com/Rahuletto/journey) is available separately.

Journey bundles Inter Regular, Inter SemiBold and Inter Display Bold by the Inter Project Authors under the [SIL Open Font License 1.1](src/main/assets/Inter-LICENSE.txt). Android supplies fallback glyphs for unsupported scripts and emoji.
