# Audit LearnLift AI – Android 16 / Play policy (17 Dec 2026)

## Play policy: "App must target Android 16 (API level 36)"
- Codul e deja conform: `compileSdk = 36`, `targetSdk = 36` (commit d8dd42b, 5 Sep 2026), versionCode 14 / 0.3.4.
- Mesajul din Play spune că "highest non-compliant target API level is 35": deci în Play Console există încă un **bundle activ** (de regulă pe Production, sau pe un track de testare) construit înainte de d8dd42b.
- Fix: urcă build-ul cu targetSdk 36 (versionCode 15; 14 e deja folosit în Play) pe **Production** (după closed testing) și asigură-te că niciun track activ nu mai servește bundle-ul vechi cu API 35. După rollout Play trimite confirmarea.
- Necesită go-ahead explicit de la Daniel (release + Play Console).

## Schimbări Android 16 verificate în cod
| Zonă | Status |
|---|---|
| Edge-to-edge obligatoriu (opt-out eliminat la API 36) | **Fixat în acest PR**: `enableEdgeToEdge()` în `MainActivity`. Fără el, `windowLightStatusBar=false` lăsa iconițele status bar albe peste fundalul deschis (invizibile). Toate ecranele folosesc deja `innerPadding` din `Scaffold`, deci layout-ul e safe. |
| Predictive back (onBackPressed nu mai e apelat) | OK: se folosește doar Compose `BackHandler`. |
| Ecrane mari (orientare/resizability ignorate la sw≥600dp) | OK: nu există `screenOrientation` sau `resizeableActivity` fixate. De testat vizual pe tabletă/foldable. |
| Alarme / notificări | OK: `setInexactRepeating`, fără exact alarms; `POST_NOTIFICATIONS` verificat la runtime; PendingIntent-uri `FLAG_IMMUTABLE`. |
| Receivere exportate | OK: ambele `exported=false`. |

## Securitate / privacy
- Fără chei AI în app; apelurile merg prin proxy-ul Supabase. Secrete (`google-services.json`, keystore, `local.properties`) sunt în `.gitignore` și nu sunt urmărite în git.
- Log-urile de debug sunt sub `BuildConfig.DEBUG`; analytics trimite doar enum-uri (sursă, plan, rezultat), fără răspunsuri ale userului.
- **Risc mediu – proxy AI**: funcția `ai-coach` acceptă cereri fără autentificare, iar rate-limit-ul e un `Map` în memorie per instanță, pe IP (`x-forwarded-for`). La cold start/instanțe multiple se resetează, deci un abuz poate genera costuri OpenAI. Recomandat: limită persistentă (tabel Supabase sau KV), un header de app (de ex. Play Integrity token) și un plafon de buget în contul OpenAI.

## Recomandări (neaplicate, necesită build + test local)
1. Activează R8 pentru release (`isMinifyEnabled = true`, `isShrinkResources = true`) cu reguli keep pentru RevenueCat/Firebase; reduce APK-ul și ascunde codul.
2. Actualizează Compose (acum `ui 1.6.6` / `material3 1.2.1`, din 2024) la Compose BOM curent, plus `activity-compose` și `core-ktx`. Rulează testele și QA vizual după.
3. `android:allowBackup="true"` fără reguli: adaugă `dataExtractionRules`/`fullBackupContent` ca să alegi explicit ce DataStore se salvează (progresul e util; cache-ul RevenueCat nu).
4. Din tema XML, `statusBarColor`/`navigationBarColor` sunt ignorate pe API 35+; pot fi scoase la următorul cleanup.
5. Next: cerința din 2027 va fi probabil API 37 (Android 17); planifică upgrade-ul până în vara 2027.

## Verificare
Containerul de audit nu are Android SDK, deci `gradlew test/lint/assembleDebug` nu au rulat aici. De rulat local înainte de merge, plus verificare vizuală pe un emulator API 36 (light + dark mode, navigare cu gesturi și cu 3 butoane).
