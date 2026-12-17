# Technical Architecture

## Current implementation boundary

The repository currently contains an Android Compose application shell and the first pure Kotlin task-domain primitives. AI inference, audio capture, database persistence, background execution, encryption, and model management are not yet implemented.

## Planned layers

- **Presentation:** Jetpack Compose screens, ViewModels, navigation, and UI state.
- **Domain:** use cases, voice/project/task entities, validation, and scheduling policies.
- **Data:** Room repositories, DataStore preferences, local files, and model catalog metadata.
- **AI runtime:** model adapters behind capability interfaces; CPU inference baseline with optional device-supported acceleration.
- **Native audio:** Android audio APIs and narrowly scoped native DSP only when profiling demonstrates a need.
- **Background execution:** WorkManager for deferrable work and an eligible foreground service for user-initiated long-running work, subject to Android OS restrictions.

## Task queue decisions already captured

- Adaptive resource-aware scheduling; parallel execution only when device resources permit.
- User-selectable High / Normal / Low priority; FIFO tie-breaker within a priority.
- Queue state must survive process restarts.
- Completed, failed, and cancelled history is retained for 7 days; active and queued tasks are excluded from cleanup.
- Task actions include pause, resume, cancel, retry, and diagnostics where the underlying model/runtime supports them.

## Pending product decision

Failed-task retry policy remains unselected:
- Manual retry
- Automatic retry up to 3 times
- Adaptive retry based on error classification

No default is encoded in the app until the user chooses.

## Privacy and safety

Voice recordings and voice profiles are private user data. Processing must be local by default, and only user-owned or explicitly consented voice samples may be used. Model code licenses and pretrained-weight licenses must be reviewed separately before shipping.
