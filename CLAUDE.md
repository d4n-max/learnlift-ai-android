# LearnLift AI

Privacy-conscious Android study companion: guided onboarding, daily sessions, flashcards and adaptive quizzes for English, job interviews and IT/QA interviews. No account; progress lives on the device. In closed testing, not publicly launched. Package `com.learnliftai.app`, version 0.3.4 (versionCode 15).

`README.md` is the overview. `docs/` has specs and QA evidence (AI_*, BILLING_QA_CHECKLIST, CLOSED_TESTING_PLAN, DATA_SAFETY_*, DECISIONS, BUG_BACKLOG). `docs/CODEX_INSTRUCTIONS.md` held Codex rules: still valid where they don't conflict with this file.

## Stack
- Kotlin, Java 17, Jetpack Compose, Material 3; compileSdk/targetSdk 36, minSdk 24
- DataStore for progress and preferences; study content as versioned JSON in app assets
- Firebase Analytics; RevenueCat for premium packs
- Optional AI Coach through a Supabase Edge Function proxy (`supabase/functions/`), with a local fallback

## Commands (PowerShell)
- `.\gradlew.bat test`, `.\gradlew.bat lint`, `.\gradlew.bat assembleDebug`
- `node scripts/validate-study-content.mjs`: run after editing any study content JSON

## Layout
- `app/src/main/java/com/learnliftai/app/`: `ui/`, `viewmodel/`, `domain/`, `data/`, `notifications/`, `reviews/`
- `launch-video/`, `brag-output*/`, `marketing-assets/`: marketing renders, not app code

## Rules
- AI provider keys never go in the app: AI calls go only through the Supabase proxy.
- Analytics events must not contain learner answers or personal text.
- `local.properties`, `google-services.json` and signing files stay out of git.
- Never build a release, bump `versionCode` or touch Play Console without Daniel's explicit go-ahead.
