# AI Voice Studio — Technical Design Document v1.0

**Status:** Draft based on approved PRD v1.0  
**Platform:** Android native  
**Application ID:** com.stylesheet48.aivoicestudio  
**Primary language:** Kotlin

## 1. Design principles

1. Offline-first: inference and user-data processing happen on-device after model installation.
2. Capability-driven AI: the app advertises only capabilities verified for the selected model and device.
3. Modular boundaries: UI, domain logic, persistence, AI runtimes, and audio processing remain independently testable.
4. Privacy by default: no hidden upload, telemetry, or voice-sample transfer.
5. Resilient execution: long-running work is checkpointed where supported and recovered after process death.
6. Honest compatibility: model, language, device, and quality claims require reproducible tests.

## 2. Logical architecture

Presentation (Compose + ViewModels)
→ Domain (use cases, entities, policies)
→ Data interfaces (repositories)
→ Data implementations (Room, DataStore, app-private files)

Separate execution adapters:
- AI runtime adapters: TTS, voice cloning, ASR/transcription, alignment, emotion/style capabilities.
- Audio engine: capture, decode, transform, mix, render, export.
- Background scheduler: WorkManager and eligible user-initiated foreground execution.

Dependencies point inward. Domain code must not depend on Android UI, a specific model vendor, or storage implementation.

## 3. Android module/package boundaries

Initial single Gradle app module; package boundaries:
- core/common: result types, errors, dispatchers, utilities
- core/database: Room database, entities, migrations
- core/storage: private files, import/export, checksums
- core/task: task state machine, queue policy, history
- domain/voice: voice profile and sample use cases
- domain/project: projects, scripts, timeline use cases
- ai/api: capability contracts and model metadata
- ai/runtime: runtime-specific adapters
- audio/capture: recording and permission handling
- audio/processing: editing, mixing, rendering
- feature/dashboard
- feature/voices
- feature/clone
- feature/training
- feature/script
- feature/emotion
- feature/audio
- feature/models
- feature/tasks
- feature/settings

Split into Gradle modules only when build time, dependency isolation, or native runtime integration justifies it.

## 4. Domain contracts

Core entities:
- VoiceProfile: id, displayName, createdAt, languageTags, modelId, sample references, consent declaration, validation state.
- VoiceSample: id, voiceProfileId, localUri, durationMs, sampleRate, channels, checksum, transcript status.
- AiProject: id, title, createdAt, updatedAt, project format version.
- ScriptDocument: id, projectId, languageTag, ordered segments.
- ScriptSegment: id, text, speakerId, emotion, intensity, speakingStyle, speed, pitch, pauseAfterMs.
- ModelRecord: id, version, source, codeLicense, weightLicense, checksum, installedPath, supported capabilities, language tags, runtime requirements, verification status.
- AiTask: persistent task identity, type, state, priority, progress, timestamps, checkpoint reference, error classification.

Use stable IDs and explicit schema versions. Avoid storing raw voice samples as database blobs; store private file references and metadata.

## 5. Persistence and file layout

Room is the source of truth for structured entities and task state. DataStore stores non-relational preferences. Files remain under app-private storage by default.

Proposed app-private layout:
- files/voices/{voiceId}/samples/
- files/voices/{voiceId}/profiles/
- files/models/{modelId}/{version}/
- files/projects/{projectId}/
- files/exports/
- files/backups/
- cache/ for regenerable temporary artifacts

Database migrations are mandatory for every schema change. External folders are accessed only through Android's user-selected Storage Access Framework grants.

## 6. AI capability interface

Each installed model is described by a manifest containing:
- model identifier and version
- source URL and provenance
- code license and weight license as separate fields
- SHA-256 checksum
- runtime and ABI requirements
- memory/storage estimates supplied by trusted metadata
- supported tasks, languages, and controls
- model limitations and attribution requirements

Runtime adapters expose capability checks before execution. A feature is disabled with an explanation when unsupported. Model import/download must verify checksum, available storage, license metadata, and runtime compatibility before activation.

No specific cloning or Kannada support is assumed by this design. Candidate models require separate license, conversion, runtime, and device validation.

## 7. Audio pipeline

Capture → format inspection → quality checks → optional denoise/trim → transcript/alignment → model input preparation → inference → post-processing → preview → project timeline → export.

Audio processing should use streaming/chunked buffers where possible to avoid loading long recordings entirely into memory. Export profiles include WAV, MP3, and SRT; codec availability and quality settings must be tested on supported Android versions.

All edits should be non-destructive where practical. Project metadata references source media and edit operations; rendered output is a separate artifact.

## 8. Background task execution

Persist task state before scheduling work. Use WorkManager for deferrable persistent work. Use a foreground service only when the work is user-initiated, long-running, and permitted by the target Android version's service rules.

Task transitions are validated by the domain state machine. Queue ordering: High, Normal, Low, with FIFO within a priority. Resource-aware concurrency is adaptive. Retry policy remains a product decision and must not be hard-coded until selected.

Completed, failed, and cancelled history is retained for seven days. Queued and running tasks are never removed by history cleanup. Notifications use generic privacy-preserving text and expose supported actions.

## 9. Security and privacy design

- Store voice data in app-private storage by default.
- Keep secrets and encryption key material in Android Keystore-backed designs.
- Evaluate AES-256-GCM for encrypted backups and sensitive exported data.
- Store PIN verifiers using a purpose-built password hashing/KDF approach; never store plaintext PINs.
- Use Android BiometricPrompt with PIN fallback.
- Apply screen privacy controls where appropriate and explain OS/device limitations.
- Backups are manual and user-selected. Restore validates archive version, integrity, and overwrite impact.
- Provide deletion controls for profiles, samples, projects, models, and generated media.
- No network permission or network-based inference should be added without a documented user-facing requirement. Model downloads/imports require explicit user action.

Security controls require implementation and testing; this document does not claim they are already present.

## 10. Performance and compatibility

ARM64 is the primary evaluation target. CPU inference is the baseline; acceleration is optional and only enabled after runtime/device validation. Model selection considers available RAM, storage, ABI, runtime support, battery, and thermal state.

4GB/6GB/8GB/12GB device tiers are planning targets, not guarantees. Low-memory handling must fail gracefully, preserve task state, and avoid app crashes. Large custom training may be unsupported on-device; an offline desktop training/import workflow may be offered if validated.

## 11. Testing strategy

- Unit tests: domain rules, state transitions, queue ordering, validation, serializers.
- Repository tests: Room migrations, DataStore, file integrity, backup/restore.
- Instrumentation tests: permissions, lifecycle, foreground work, storage access.
- AI adapter tests: model loading, capability negotiation, deterministic smoke tests.
- Audio tests: recording formats, chunk boundaries, mixing, export decode/playback.
- Device matrix: representative ARM64 devices and RAM tiers.
- Privacy tests: no unintended network transfer; deletion and lock behavior.
- Release gate: no unsupported language/model claims; no known critical crash or data-loss defect.

## 12. Delivery sequence

A. Foundation and persistence  
B. Recording and voice-profile management  
C. Model catalog and runtime capability layer  
D. TTS and validated cloning adapter  
E. Script and emotion timeline  
F. Audio editing and export  
G. Background queue and recovery  
H. Security, backup, accessibility, and performance  
I. Full QA and signed APK release

## 13. Open decisions / gates

- Failed-task retry policy: Manual, Auto Retry 3 Times, or Adaptive.
- Source-code license confirmation for this repository.
- Exact model choices after license and device validation.
- Kannada TTS and Kannada cloning support after reproducible tests.
- Release signing keystore ownership and secure handling.

## 14. Current implementation boundary

The repository currently has an Android Compose shell, initial navigation, task-domain primitives, a task state machine, and unit tests. The database, model runtime, recording pipeline, full editor, encryption, and production AI features remain to be implemented. This TDD is a target design, not a claim of completed functionality.
