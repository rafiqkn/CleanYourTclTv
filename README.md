# Nava TV

This is a TCL-tested customization of [Nava TV by aboodmohd](https://github.com/aboodmohd/-Nava-TV), a remote-first Android TV launcher with an on-screen search keyboard, light and dark themes, and Quick Settings.

Home shows only favorites. In **All Apps**, select any app and press OK to open it or change its favorite status. The Home header shows RAM and internal storage usage, a larger date and clock, and the name and picture of a locally configured YouTube profile. Press OK on the profile badge to see the saved handle. Without a configured picture, the badge lets you choose a device Google account. **India (Asia)** is available in Nava's Region setting without changing the TV's time zone.

## Screenshots

![Nava Home on a TCL G06 with favorites, RAM, and storage readouts](docs/images/tcl-home.webp)

*Captured on the TCL G06. The account badge is anonymized.*

| Search | Quick Settings |
| --- | --- |
| ![Search results and the on-screen keyboard](docs/images/search.webp) | ![Quick Settings with Wi-Fi, appearance, and volume controls](docs/images/quick-settings.webp) |

## Install

Build `nava-tv.apk` using the [steps below](#build). The [upstream releases](https://github.com/aboodmohd/-Nava-TV/releases) do not include this customization. The APK supports Android 8.0 and newer. With ADB connected to your TV, run:

```sh
adb install -r nava-tv.apk
adb shell cmd package set-home-activity --user 0 tv.nava.home/.MainActivity
```

Press Home on the remote to open Nava TV. Some TV firmware restricts changing the default launcher.

## Compatibility

The upstream launcher was tested on an **Expressluck StarSat 4K TV running Android TV 14**. This customization was tested on a **TCL G06 running Android TV 11**. The APK can install on Android 8.0 or later.

Nava TV is a standalone launcher built after setting up [CleanYourTV](https://github.com/Gathin23/cleanyourtv) on the StarSat. It leaves app packages and debloating to the TV owner.

## Permissions and privacy

- `ACCESS_NETWORK_STATE` lets Quick Settings show whether the TV is connected by Wi-Fi or Ethernet.
- Favorites, appearance, region, and any saved playlist URL stay in local app preferences.
- Nava TV includes no analytics or telemetry and requests no internet permission. If you select a web search, YouTube search, or Google Play, Nava TV hands the request to that app. The receiving app handles the network connection.

## Build

On Linux, `build.sh` uses a JDK, Android SDK Platform 34, Android Build Tools 34.0.0, and R8 8.13.17. Set `NAVA_BUILD_TOOLS` to a directory with this layout. The default is `~/.local/share/nava-build`.

```text
jdk-21/bin/
android-34/android.jar
android-14/aapt2
android-14/apksigner
android-14/zipalign
r8.jar
```

The `android-14` directory name comes from the Linux Build Tools archive. Run `./build.sh` to produce `build/nava-tv.apk`. The build generates a local signing key in `build/nava.keystore` on first use. Keep that key for future updates to your installation. A locally built APK uses your own signing key and cannot update a release signed with a different key.

For a private build with a YouTube badge, include `youtube-avatar.png` (a square crop) and `youtube-profile.txt` (display name on line one, optional `@handle` on line two) in the APK's assets. These are a snapshot, not a live YouTube connection. Do not publish or commit your personal profile assets or an APK containing them.

## License

Nava TV's source code and written documentation are available under the [MIT License](LICENSE). The wallpaper, screenshots, and third-party app marks are outside that license.
