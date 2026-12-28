# Quest Modding

Quest Modding is a companion launcher and firmware compatibility display for Meta Quest headsets.

## Singularity integration

Quest Modding detects the headset model and reads the installed incremental firmware build. It displays a preliminary comparison against the published Singularity v1.0.13 maximum builds:

| Headset | Device code | Published maximum |
|---|---|---:|
| Quest 2 | `hollywood` | `52371960014100150` |
| Quest 3 | `eureka` | `52433670036000520` |
| Quest 3S | `panther` | `3814840024700610` |

A build at or below a ceiling is **not a guarantee** of compatibility. Confirm the exact build in the official Singularity release notes before proceeding.

- Official source and releases: https://github.com/Lumince/singularity
- Official installation guide: https://github.com/Lumince/singularity/wiki/Install-%26-Setup-Guide

The **Open Singularity / Get Official APK** button launches Singularity if it is installed. Otherwise it opens the official releases page. Install the official APK from that project; Quest Modding does not bundle, modify, or redistribute its exploit.

## Important limitations

Quest Modding itself does not exploit the headset, grant root, unlock the bootloader, patch boot images, or flash firmware. Actual root is performed by the upstream Singularity application, only where its own implementation supports the exact headset and firmware.

Do not treat the compatibility display as proof of root. Verify root independently after following the upstream project's current instructions.

## Build

Open the repository's **Actions** tab, select **Build Quest Modding APK**, open the latest successful run, and download the `QuestModding-debug-apk` artifact.

Debug APKs are test builds and are not signed with your private release keystore.


## Windows ADB wireless pairing

The repository includes `tools/Run-Quest-Pairing.bat` (one-click launcher) and `tools/quest-adb-pair.ps1` (pairing script), a Windows PowerShell helper for the standard Android ADB wireless-debugging pairing flow. It does not bypass Android security or grant root.

1. Install the official [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) and make sure `adb` is available in PowerShell.
2. Put the headset and PC on the same Wi-Fi network.
3. On the headset, open **Settings → System → Developer → Wireless debugging** and enable it.
4. Choose **Pair device with pairing code**. Keep that screen open.
5. On Windows, double-click `tools/Run-Quest-Pairing.bat` for the one-click launcher, or open PowerShell in the repository and run:
   ```powershell
   powershell -ExecutionPolicy Bypass -File .\tools\quest-adb-pair.ps1
   ```
6. Enter the IP address and port shown on the pairing-code screen, then the six-digit code.
7. Enter the IP address and port shown on the main Wireless debugging screen (the connect port is different from the pairing port).

The helper checks `adb devices` and reports success only if the headset appears with state `device`. If it fails, confirm both devices are on the same network, Wireless debugging is still enabled, and you are using the current ports. Pairing may need to be repeated after changing networks or revoking debugging authorizations.
