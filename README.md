# Quest Modding

Android app project for identifying Meta Quest headset models.

## Current functionality
- Identifies Quest 2, Quest 3, and Quest 3S using Android build properties.
- Uses application ID `com.questmodding.root`.
- Builds a debug APK with GitHub Actions.

## Important limitation
This project is a clean Android compatibility app. The device profile is read-only: it does not flash firmware, unlock bootloaders, obtain root, or adapt any exploit. The old decompiled APK is not a complete Gradle source project and has not been merged into this build.

## Get the APK
Open the repository's **Actions** tab, select **Build Quest Modding APK**, open the latest successful run, and download the `QuestModding-debug-apk` artifact.

Debug APKs are test builds and are not signed with your private release keystore.
