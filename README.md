# Farm labour attendance (offline queue and sync)

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

## What's new

**0.1.0** — first cut

- Works fully offline
- SQLite outbox of results
- WorkManager retry with exponential backoff
- Rows deleted only after a 2xx

**Unreleased** — planned

- Signed payloads
- Per-row retry counter and dead-letter state
- Sync status screen
- Batch posting

## About

Works with no signal at the packing shed and syncs decision results to your server whenever a connection appears. Records seasonal workers at a packing shed so payroll matches who actually turned up.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Getting started

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Plug in an arm64 phone and run the `app` configuration.
- **Try it:** Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Links

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
