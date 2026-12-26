# Source reconstruction (work in progress)

This directory contains a **new, documented Java reconstruction scaffold** based on the behavior and class names visible in the supplied APK/DEX archive.

It is not the original Android Studio project and is not claimed to be byte-for-byte or behaviorally identical to the released APK. The original source files and Gradle project were not present in the archive. The initial scaffold is intentionally read-only: it inspects the Wi-Fi country-code output where the device exposes it and does not change regulatory settings.

## Contents

- `app/src/main/java/lab/sadek/syriawifi/MainActivity.java` — minimal inspection screen.
- `app/src/main/java/lab/sadek/syriawifi/RootShell.java` — bounded read-only command helper.
- `app/src/main/java/lab/sadek/syriawifi/WifiCountry.java` — country-code parser.
- `app/src/main/res/layout/activity_main.xml` — Android layout.
- `app/src/main/AndroidManifest.xml` — app manifest.

The GitHub Languages chart will now be based on actual source files in this repository, not a manually overridden language label. Build and device compatibility still need to be verified in Android Studio.
