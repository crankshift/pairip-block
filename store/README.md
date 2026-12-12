# PairIP Block

A [Vector](https://github.com/JingMatrix/Vector) module that stops PairIP's **"Get this app from Play"** screen from opening, for every app, from a single System Framework scope.

Play apps protected by PairIP show that screen when Play licensing fails. On a rooted or modified device this happens easily, for example after changing your Play Integrity Fix fingerprint. PairIP Block refuses to start the screen (`com.pairip.licensecheck.LicenseActivity`) in system_server, so the app keeps running and you don't have to reinstall it from Play. It's the same approach Infinity-X ROM uses for its "Block PairIP license verification" toggle.

## Block, not bypass

The licensing failure is still there; only the screen is blocked. So:

- In-app purchases and other features that need a real licence may still fail.
- Some apps exit on their own when licensing fails, without showing the screen. This module can't help with those.

For a per-app approach that patches PairIP inside each app, see [pairipfix](https://github.com/ahmedmani/pairipfix).

## Requirements

- Android 11 or later
- Vector 2.2 or later (libxposed API 102)

## Install

1. Install the APK from [Releases](https://github.com/crankshift/pairip-block/releases) or the Vector module store.
2. Enable it in Vector. The scope is **System Framework** and is set automatically.
3. Reboot.

Blocked launches are logged in Vector's log as `PairIPBlock: Blocked License screen for <package>`.

## Build

```sh
JAVA_HOME="/path/to/jdk-21-or-25" ./gradlew test assembleRelease
```

## Licence

GPL-3.0. See [LICENSE](LICENSE).
