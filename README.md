# AI Voice Studio

An open-source, offline-first Android voice production studio.

> **Status:** Early foundation scaffold. Features are being implemented incrementally; no voice-cloning or TTS model is bundled yet.

## Product direction

- Native Android application built with Kotlin and Jetpack Compose.
- Offline-first inference; no cloud inference API.
- Instant voice cloning and custom voice training are planned, subject to model, device, and license validation.
- Strict voice-identity protection for user-owned or explicitly consented samples.
- Multilingual workflow, including dedicated Kannada evaluation.
- Audio projects, emotion timeline, multi-speaker dialogue, and export tools.
- Local-first privacy, optional encrypted backups, and app authentication.

## Current implementation

This first commit establishes the Android application shell and CI build workflow. It is **not** a feature-complete voice studio.

## Build

Open the repository in a compatible Android Studio release, install Android SDK Platform 36, and sync the Gradle project.

The GitHub Actions workflow builds the debug APK on pushes and pull requests.

## Privacy and consent

Only use voice recordings that you own or have explicit permission to process. Model and dataset licenses must be checked independently before distribution.

## License

The repository license is to be finalized before public distribution of source or bundled assets.
