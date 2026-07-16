# VoiceLine Android MVP

A native Kotlin + Jetpack Compose implementation of the approved VoiceLine mobile identity and MVP journeys. It is a real linked UI—not a set of screenshots—and runs with sample data before external services are configured.

## Included journeys

- Entry: splash, welcome, role selection and sign-in
- Client: home, provider discovery, appointments, messages and profile
- Consultation: device check, runtime permissions, waiting room, live call controls, network fallback, safety support and completion
- Provider: dashboard, session briefing, provider call controls and clinical notes
- Admin: overview, provider verification, safety centre and service controls
- Architecture seam for a native Daily.co implementation
- Backend contract for appointments, private meeting tokens, care plans and role controls

## Run in Android Studio

1. Install the latest stable Android Studio and Android SDK 35.
2. Open this `voiceline-android` directory as a project.
3. Allow Gradle sync to finish.
4. Select the `app` configuration and a phone/emulator running Android 8.0 or later.
5. Run the `debug` build.
6. On the role screen, select **Explore demo app** or use any role and **Continue in demo mode**.

Command-line build on macOS/Linux:

```bash
chmod +x gradlew
./gradlew :app:assembleDebug
```

Windows:

```bat
gradlew.bat :app:assembleDebug
```

The bootstrap scripts download Gradle 8.9 on first use. Android dependencies are downloaded during the first Gradle sync.

## Google AI Studio

Import the project as a native Android Kotlin/Compose app. Ask the agent to preserve:

- package `org.voiceline.app`
- the `VideoCallEngine` interface
- the cobalt/yellow/black VoiceLine tokens
- role-based routes in `VoiceLineApp.kt`
- demo mode until production services are configured

Use Android Studio for final signing, device debugging and Play release builds.

## Activate real video calls

1. Create a Daily domain and configure private rooms.
2. Add Daily's current native Android SDK dependency from its official quickstart.
3. Implement `DailyVideoCallEngine` behind `VideoCallEngine`.
4. Build the `/call-access` backend endpoint described in `docs/BACKEND_CONTRACT.md`.
5. Fetch a short-lived participant meeting token immediately before joining.
6. Render Daily participant video tracks inside the existing live-call layout.

Do not place a Daily API key in `BuildConfig`, resources, source control or `local.properties`. Only the server may use it.

## Activate Firebase

The demo intentionally excludes Firebase plugins so it builds without credentials. When ready:

1. Create separate development and production Firebase projects.
2. Add `google-services.json` locally; it is ignored by Git.
3. Add Authentication, Firestore, Cloud Messaging and Crashlytics dependencies.
4. Replace demo repositories with authenticated repository implementations.
5. Enforce client/provider/admin access in backend rules and server functions—not only in navigation.

## Important before a real pilot

- Complete privacy, safeguarding, consent and clinical-governance review for every launch country.
- Establish emergency and escalation protocols that match the user's location.
- Threat-model account recovery, shared devices, notification previews and provider access.
- Test on low-bandwidth networks and provide audio/chat fallback.
- Add accessibility, localization, unit, navigation and device tests.

This build is an MVP foundation, not a substitute for regulatory, privacy or clinical review.
