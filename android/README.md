# Nulltri for Android

Open `android/` as a project in Android Studio using JDK 17 and Android SDK 36. Run the `app` debug variant on an Android 9 or later device or emulator.

```powershell
cd android
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug :app:assembleRelease
```

On macOS or Linux, run the same Gradle tasks with `bash gradlew`. The Android CI workflow runs the same checks on Linux.

The debug app starts on Today with a labeled sample plan. Use the calendar to browse dates, tap a meal to see its guidance, and open the lunch alternatives. Narrow windows and large fonts use previous and next day controls. The sample plan uses the clinic’s São Paulo time zone as a stand-in for a schedule zone supplied by the clinic. English and Brazilian Portuguese follow the app’s locale.

The release build opens the empty schedule. The sample plan source and sample meal text are debug-only. The clinic backend, patient access, and outcome submission are pending. The schedule resolves recurring meals from effective-dated plan versions and passes the selected date, plan version, and meal slot to detail navigation.

The Loopr reference for this slice is `43071a5e594a1818fbb783fcb394619f2205cd89`. Meal scheduling and dated selection draw on the Today interaction. The Compose UI, icons, and sample content are new. [Nulltri implementation plan](../.migration/nulltri-implementation-plan.md) · [Loopr reference plan](../.migration/README.md)
