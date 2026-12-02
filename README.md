# KndroidTV

KndroidTV is a TCL-tested Android TV launcher based on [Nava TV by aboodmohd](https://github.com/aboodmohd/-Nava-TV). It keeps the remote-first navigation, on-screen search keyboard, light and dark themes, and Quick Settings.

Home shows only favorites. **Hold OK** on a Home favorite to open the arrange grid, move it with the D-pad, and press **OK** to save the order or **Back** to cancel. In **All Apps**, select any app and press OK to open it or change its favorite status. The Home header shows RAM and internal storage usage, a larger date and clock, and the name and picture of a locally configured YouTube profile. Press OK on the profile badge to see the saved handle. Without a configured picture, the badge lets you choose a device Google account. **India (Asia)** is available in Region without changing the TV's time zone.

In **Quick Settings**, press OK on **Bluetooth** to toggle it, or hold OK to open the TV's Bluetooth menu. KndroidTV asks before turning Bluetooth off because a Bluetooth remote can disconnect.

## Screenshots

![KndroidTV Home on a TCL G06 with favorites, RAM, and storage readouts](docs/images/tcl-home.webp)

*Captured on the TCL G06. The account badge is anonymized.*

| Search | Quick Settings |
| --- | --- |
| ![Search results and the on-screen keyboard](docs/images/search.webp) | ![Quick Settings with Wi-Fi, appearance, and volume controls](docs/images/quick-settings.webp) |

## Install

Build `build/kndroidtv.apk` using the [steps below](#build). The [upstream releases](https://github.com/aboodmohd/-Nava-TV/releases) do not include this customization. The APK supports Android 8.0 and newer. With ADB connected to your TV, run:

```sh
adb install -r build/kndroidtv.apk
adb shell cmd package set-home-activity --user 0 tv.nava.home/.MainActivity
```

Press Home on the remote to open KndroidTV. Some TV firmware restricts changing the default launcher. The package ID is unchanged so a build signed with the same key can update in place.

## Compatibility

The upstream launcher was tested on an **Expressluck StarSat 4K TV running Android TV 14**. This customization was tested on a **TCL G06 running Android TV 11**. The APK can install on Android 8.0 or later.

KndroidTV is a standalone launcher. Like upstream Nava TV, it leaves app packages and debloating to the TV owner; it does not require [CleanYourTV](https://github.com/Gathin23/cleanyourtv).

## Permissions and privacy

- `ACCESS_NETWORK_STATE` lets Quick Settings show whether the TV is connected by Wi-Fi or Ethernet.
- Bluetooth permissions let KndroidTV show the adapter state and toggle it on Android 12 and earlier. Android 13 and newer require changing Bluetooth in system settings, so the tile opens that menu instead.
- Favorites, appearance, region, and any saved playlist URL stay in local app preferences.
- KndroidTV includes no analytics or telemetry and requests no internet permission. Web search, YouTube search, and Google Play are handed off to other apps, which handle the network connection.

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

The `android-14` directory name comes from the Linux Build Tools archive. Run `./build.sh` to produce `build/kndroidtv.apk`. The build generates a local signing key in `build/nava.keystore` on first use. Keep that key for future updates to your installation. A locally built APK uses your own signing key and cannot update a release signed with a different key.

For a private build with a YouTube badge, include `youtube-avatar.png` (a square crop) and `youtube-profile.txt` (display name on line one, optional `@handle` on line two) in the APK's assets. These are a snapshot, not a live YouTube connection. Do not publish or commit your personal profile assets or an APK containing them.

## License

KndroidTV's source code and written documentation are available under the [MIT License](LICENSE). The wallpaper, screenshots, and third-party app marks are outside that license.
