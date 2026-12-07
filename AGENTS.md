# LitePDF agent guide

Read `README.md`, `ROADMAP.md`, and `HANDOFF.md` before changing code.

## Product constraints

- Keep the app Android-native: Kotlin, Jetpack Compose, Android platform APIs.
- Optimize for low memory use, fast startup, offline reading, and battery efficiency.
- Preserve adaptive layouts for both phones and tablets; use width-based breakpoints instead of device-name checks.
- The visual direction may be inspired by SumatraPDF's compact reader workflow, but do not copy its name, logo, assets, or source code.
- Do not add Internet, analytics, advertising, or broad storage permissions.
- Prefer the existing repository, ViewModel, Room, DataStore, and `PdfEngine` abstractions over rewrites.

## Verification

Use JDK 17 or 21 and a local Android SDK. JDK 25 is not compatible with this Gradle version. For a low-power verification run:

```powershell
.\gradlew.bat testDebugUnitTest assembleDebug --no-daemon --max-workers=1
```

Do not start an emulator unless the user explicitly requests it. Keep `HANDOFF.md` current when handing work between Codex and Antigravity.
