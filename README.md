# LSPosed Patch Template

A minimal, ready-to-build **LSPosed runtime patch module** template.

No APK repacking and no re-signing: the module is loaded into the target process
by LSPosed, resolves classes/methods with reflection or
[DexKit](https://github.com/LuckyPray/DexKit), and hooks them with the Xposed API.

## Quick start

1. Change the module identity
   - `app/build.gradle.kts`: `namespace` / `applicationId`
   - `settings.gradle.kts`: `rootProject.name`
   - `app/src/main/resources/META-INF/xposed/java_init.list`: entry class
2. Set the target app
   - `app/src/main/resources/META-INF/xposed/scope.list`: one package per line
   - `app/src/main/java/dev/lsposed/template/patch/Patches.kt`: `TARGET_PACKAGE`
3. Write a patch
   - Add a class extending `Patch` (see `SamplePatch.kt`)
   - Register it in `Patches.kt`

## Project layout

```
app/
  src/main/java/dev/lsposed/template/
    MainHook.kt            libxposed entry point (onPackageReady)
    PatchEngine.kt         host class loading + reflective lookup helpers
    SettingsActivity.kt    placeholder settings screen
    patch/
      Patch.kt             patch abstraction
      Patches.kt           package -> patches registry
      SamplePatch.kt       example patch
    util/Logger.kt         Xposed log wrapper
  src/main/resources/META-INF/xposed/
    module.prop            minApiVersion / targetApiVersion / staticScope
    scope.list              target packages
    java_init.list          entry class
```

## Build

| Component | Version |
|---|---|
| Gradle | 9.8.1 (wrapper) |
| Android Gradle Plugin | 9.5.1 |
| JDK | 21 |
| compileSdk | 37.2 (`release(37) { minorApiLevel = 2 }`) |
| minSdk | 27 |
| libxposed | 102.0.0 |
| DexKit | 2.3.0 |

CI (`.github/workflows/build.yml`) builds `assembleDebug` and `assembleRelease`,
uploads the APKs as artifacts and attaches them to `v*` tags.

Release builds are unsigned. Add your own keystore via environment variables and
a `release` signingConfig if you need signed output.

## Notes

- `META-INF/xposed/*` must be kept in the APK; the packaging block already merges it.
- `module.prop` uses `minApiVersion=101` / `staticScope=true`.
- DexKit is included as a dependency but unused by the sample patch.

## License

GPL-3.0. See `LICENSE` and `NOTICE`.
