# PairIP Block

Vector (libxposed API 102) module that blocks PairIP's License screen from system_server. Vocabulary: `GLOSSARY.md`. Decisions: `docs/adr/`.

## Git

- Commit and push to `main` yourself, without asking. Never ask the owner to review diffs, approve commits, or confirm a push.
- Commit as you go: one commit per coherent change, conventional message (`feat:`, `fix:`, `refactor:`, `docs:`, `ci:`, `test:`, `chore:`).
- Never commit signing keys, keystores, `local.properties` or tokens.

## Build

- Run Gradle with Android Studio's JDK: `JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"`. The Homebrew JDK is too new for AGP.
- `./gradlew test` for unit tests, `./gradlew assembleRelease` for the APK.

## Release

One-time setup (and token rotation): `scripts/setup-release-secrets.sh` creates the release keystore and sets the CI secrets. The owner runs it; it needs a browser.

1. Bump `versionCode` (+1) and `versionName` in `app/build.gradle.kts`, commit.
2. `git tag -a v<versionName> -m "<changelog>"` and push the tag. The tag must be annotated: its message becomes the release notes on both the source and store repos.
