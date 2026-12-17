# AI Voice Studio — Screen-by-Screen UI Specification v1.0

**Status:** Draft derived from approved PRD and Technical Design v1.0  
**Navigation pattern:** Modal drawer on compact screens; adaptive navigation on larger screens.  
**Design system:** Premium Light Glass default, with Dark Glass, Neon Glass, Adaptive Glass, and user-customized accent colors.

## 1. Global application shell

### Top app bar
- Current destination title.
- Model/runtime status indicator.
- Task activity indicator.
- Profile/avatar entry to app lock and account-free local profile settings.
- Contextual actions only where relevant.

### Navigation drawer
1. Dashboard
2. My Voices
3. Instant Clone
4. Custom Training
5. AI Script Studio
6. Emotion Studio
7. Audio Studio
8. Projects
9. Model Library
10. Task Queue
11. Settings

Each destination must preserve scroll/editor state when practical. Back navigation must not silently discard edits; show a save/discard confirmation for dirty documents.

### Global states
- First launch / onboarding.
- No voice profiles.
- No models installed.
- Offline / model unavailable.
- Permission denied.
- Low storage / low memory.
- Task running / queued / failed.
- Error with retry or recovery guidance.
- Empty, loading, content, and error states for every data-driven screen.

## 2. Dashboard

### Sections
- Greeting and app status.
- Quick actions: Clone Voice, Record Voice, Create Script, Open Audio Studio.
- Active voice profile card.
- Recent projects list.
- Task queue summary.
- Installed model summary and missing-model guidance.
- Storage usage summary.

### Actions
- Quick action opens the relevant workflow.
- Voice card opens profile details.
- Project card opens editor.
- Task summary opens Task Queue.
- Model summary opens Model Library.

### Empty state
Explain that a model must be installed before AI generation. Recording and project setup may still be available where useful.

## 3. My Voices

### List screen
- Search and sort.
- Voice profile cards with name, supported language tags, model association, validation status, and last used.
- Add Voice action.
- Empty state with Record / Import options.

### Voice profile detail
- Voice preview, metadata, sample list, model/capability status.
- Rename, edit metadata, add samples, run validation, export backup, delete.
- Delete requires confirmation and explains dependent project references.

### Sample detail
- Playback, waveform, duration, format, checksum, transcript, quality-check report.
- Re-record, replace, remove, edit transcript.

## 4. Instant Clone workflow

Step 1: Consent and ownership declaration.  
Step 2: Record or import sample.  
Step 3: Inspect duration, clipping, noise, silence, sample rate, and channels.  
Step 4: Enter or review transcript when required by the model.  
Step 5: Select a compatible installed model and view its supported languages/limitations.  
Step 6: Run clone/voice-profile preparation.  
Step 7: Generate a short test phrase.  
Step 8: Compare source and generated sample; show quality caveats.  
Step 9: Save profile or revise sample.

No voice-cloning operation starts before the user confirms they own or have permission to use the sample.

## 5. Custom Training

### Training overview
- Dataset readiness.
- Required/available samples.
- Transcript alignment status.
- Selected training method/model.
- Estimated storage and resource warnings when reliable estimates exist.

### Dataset manager
- Import/record samples.
- Transcript editor.
- Per-sample validation.
- Remove/replace samples.
- Dataset summary.

### Training configuration
- Only expose parameters supported by the chosen training implementation.
- Explain device feasibility and whether the workflow is truly on-device.
- Show model/weight license and source.
- Require confirmation before resource-intensive execution.

### Training monitor
- Progress, current stage, logs/diagnostics, checkpoint status.
- Pause/resume/cancel only when supported by the backend.
- Preserve checkpoint and explain recovery behavior.

### Result
- Evaluation report.
- Test generation.
- Accept as profile, continue training, or discard.
- Do not claim a trained model is ready until validation succeeds.

## 6. AI Script Studio

### Start screen
Cards for Text-to-Speech, Text-to-Script, Story-to-Audio, Article-to-Audio, YouTube Script, Shorts/Reels Script, Dialogue, Audiobook, Podcast, News Reader, and Custom Script.

### Script editor
- Document title.
- Language selector limited to active model capability.
- Editable text.
- Segment list and speaker assignment.
- Save / duplicate / export.
- Generate preview and full audio actions.

### Dialogue editor
- Ordered dialogue segments.
- Speaker/voice assignment.
- Per-segment emotion/style settings.
- Preview one segment or full dialogue.
- Warn when a speaker voice does not support the selected language or control.

## 7. Emotion Studio

### Timeline
- One row per script segment.
- Emotion label and intensity.
- Speaking style.
- Speed, pitch, emphasis, pause.
- Preview and regenerate segment.
- Undo/redo for editing operations.

### Automatic analysis
- Run only when an installed model or analysis component supports it.
- Show detected emotion as a suggestion, not an unquestionable fact.
- User can accept, edit, or reject suggestions.

## 8. Audio Studio

### Project workspace
- Project title and save state.
- Timeline with Voice, Music, SFX, and Subtitle tracks.
- Track mute/solo/volume controls.
- Playhead, zoom, selection, playback controls.
- Undo/redo.

### Editing tools
- Trim, split, merge, move, fade in/out.
- Gain and normalization.
- Noise reduction only when supported by an installed processor.
- Non-destructive edits where practical.

### Export screen
- WAV / MP3 / SRT selection.
- Sample rate, bitrate, mono/stereo, quality.
- Full mix or selected clips.
- Subtitle and chapter options.
- Filename and user-selected destination.
- Show estimated output size only when it can be calculated reliably.
- Confirm export and show completion result.

## 9. Projects

- Search, sort, filter by updated date/type.
- Project cards with title, duration if available, modified time.
- Create, duplicate, rename, archive, delete.
- Project detail shows scripts, voice references, timeline assets, and render history.
- Missing model/media warning with recovery path.

## 10. Model Library

Tabs: Installed, Discover, Import, Updates.

### Model details
- Name, version, publisher/source, code license, weight license.
- Download size and storage requirements when verified.
- Supported languages, tasks, controls, runtime and ABI.
- SHA-256 status.
- Known limitations and attribution.

### Install/import flow
1. Review provenance and licenses.
2. Check available storage and runtime compatibility.
3. Download/import with progress and resumable transfer where supported.
4. Verify SHA-256.
5. Load model and run smoke test.
6. Activate only after validation.

Unverified models must not be shown as production-ready.

## 11. Task Queue

Tabs/filters: Running, Queued, Completed, Failed.

Task detail:
- Task type, status, priority, progress, timestamps.
- Safe diagnostics and error classification.
- Pause, resume, cancel, retry where supported.
- Queue reorder and priority adjustment.
- Bulk actions with confirmation.
- Seven-day history retention for completed/failed/cancelled tasks only.

Sensitive project names, scripts, and voice profile details are hidden in notifications by default.

## 12. Settings

Categories:
1. Appearance & Themes
2. Voice & Audio
3. AI Engine
4. Emotion Intelligence
5. Language & Pronunciation
6. Recording
7. Audio Studio
8. Model & Storage
9. Privacy & Security
10. Device & Performance
11. Accessibility
12. About & Developer

Every setting must show its current value, effect, and whether restart or model support is required. Unsupported settings must be disabled with an explanation rather than silently ignored.

## 13. Privacy and lock screens

- App lock screen with biometric and PIN fallback.
- One-minute background auto-lock target.
- Backup selection and destination.
- Restore preview including version, integrity, and overwrite warning.
- Data deletion center for voice profiles, samples, projects, models, and exports.
- Screen privacy toggle with OS/device limitations explained.

## 14. Visual and interaction standards

- Glass surfaces must retain text contrast and accessible focus states.
- Avoid excessive blur that harms low-end device performance.
- Use motion sparingly and provide reduced-motion behavior.
- Audio controls require large touch targets and clear playback state.
- Long-running operations always expose status and safe exit behavior.
- Confirm destructive actions; autosave drafts where feasible.
- Every screen must support loading, empty, error, and success states.

## 15. Acceptance criteria

A screen is not complete merely because it renders. Each screen requires:
- Working navigation and back behavior.
- Real data binding to repository/domain operations.
- Input validation and error handling.
- Loading, empty, and failure states.
- Accessibility labels and touch targets.
- Unit/UI tests for critical actions.
- No placeholder action presented as functional.
