# Shishu-Sneh

**Your Baby's First Year Companion**

Shishu-Sneh is a Kotlin + Jetpack Compose Android app for maternal and infant healthcare support in rural and semi-urban India. It helps new mothers keep a simple offline record of baby growth, vaccination dates, feeding guidance and developmental milestones during the baby's first year.

## Problem Statement

Many first-time mothers need clear, local, offline-friendly guidance after childbirth. Paper immunization cards can be misplaced, growth records may not be visualized, and milestone concerns can be noticed late. Shishu-Sneh brings these basics into one calm, mother-friendly mobile experience.

## Features

- First-launch onboarding for mother and baby profile
- Home dashboard with baby age, next vaccine, latest growth, feeding tip and milestone progress
- Growth tracker for monthly weight, height and head circumference
- MPAndroidChart line chart for weight and height trends
- Indian infant immunization schedule with BCG, OPV, Hepatitis B, Pentavalent, Rotavirus, IPV, MR/MMR and boosters
- WorkManager reminders one day before vaccination due dates
- Daily feeding and weekly milestone reminder workers
- Feeding guide with breastfeeding, complementary feeding and mother hydration tips
- Milestone checklist with completion progress
- Room database for offline-first local storage
- Material 3 pastel UI with light and dark mode support
- English, Hindi and Kannada string resource examples
- Optional PDF baby profile report export
- Emergency health tips section

## Tech Stack

- Kotlin
- Jetpack Compose + Material 3
- MVVM + Repository pattern
- Room Database
- Hilt dependency injection
- WorkManager
- Navigation Compose
- MPAndroidChart
- Android PDF APIs + FileProvider

## Architecture

```text
ui/screens       Compose screens for onboarding, dashboard and modules
ui/components    Reusable rounded cards, fields, empty states and chart bridge
viewmodel        StateFlow-backed ViewModels
data/entity      Room entities
data/dao         Room DAO interfaces
data/repository  Single app repository
data/sample      Vaccination, feeding and milestone seed data
worker           WorkManager workers and notification helper
utils            Date, growth status and PDF export helpers
navigation       Bottom navigation destinations
di               Hilt module for database and DAOs
```

## Database Design

- `BabyProfileEntity`: mother name, baby name, gender, DOB, birth weight and birth height
- `GrowthRecordEntity`: month, weight, height, head circumference and record date
- `VaccinationRecordEntity`: vaccine name, due date, disease prevented and completion status
- `FeedingTipEntity`: age range, category and tip text
- `MilestoneEntity`: title, description, target weeks and completion state

## Sample Vaccination Dataset

The app seeds vaccines from `SampleData.kt`, including:

- BCG, OPV 0 and Hepatitis B birth dose at birth
- OPV, Pentavalent, Rotavirus and PCV doses at 6, 10 and 14 weeks
- IPV at 14 weeks
- Measles-Rubella, JE, Vitamin A and MMR around 9 months
- DPT booster, OPV booster and MR booster around 16 months

Dates are generated automatically from the baby's date of birth.

## Screenshots

Add screenshots after running the app:

- `screenshots/onboarding.png`
- `screenshots/home.png`
- `screenshots/growth.png`
- `screenshots/vaccines.png`
- `screenshots/feeding.png`
- `screenshots/milestones.png`

## How To Run

1. Open this folder in Android Studio.
2. Let Gradle sync dependencies from Google Maven, Maven Central and JitPack.
3. Install Android SDK Platform 36.
4. Run the `app` configuration on an emulator or Android device.
5. On Android 13+, allow notification permission to receive reminders.

The project uses `minSdk = 24` and `targetSdk = 36`.

## Notes

- The workspace used to generate this project does not currently expose a local Android SDK or Gradle executable, so a full build could not be run here.
- `gradle/wrapper/gradle-wrapper.properties` is included for the intended Gradle version. If Android Studio asks, generate or refresh the wrapper from Android Studio/Gradle.
- MPAndroidChart is resolved from JitPack.

## Future Scope

- Add ASHA/ANM contact directory and nearby health centre mapping
- Add mother medicine reminders
- Add richer Kannada and Hindi localization for every screen label
- Add WHO growth percentile reference bands
- Add encrypted backup and restore
- Add voice prompts for low-literacy users
- Add printable full baby health report with growth charts and vaccine status
