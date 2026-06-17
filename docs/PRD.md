# HelloNote — Product Requirements Document

**Version:** 1.0  
**Date:** 2026-06-17  
**Status:** Approved

---

## 1. Overview

### 1.1 Problem Statement

During video calls, knowledge workers switch between the call app and reference materials (briefs, emails, specs) causing:
- 5–10 minutes of pre-call scrambling
- Context-switching mid-call (alt-tab, minimize, back)
- Lost focus, missed points, poor performance

### 1.2 Solution

HelloNote provides a floating semi-transparent overlay widget that displays an AI-generated bullet summary of any copied text, visible over any running app including Zoom, Google Meet, and Teams.

### 1.3 Target Platforms

- **v1.0:** Android (min SDK 28 / Android 9+)
- **v2.0:** iOS (Live Activities + Shortcuts — different UX paradigm)

---

## 2. User Personas

### Primary: "The Remote Manager" (Alex, 34)
- 5+ calls/day, mixes Zoom + Google Meet
- Receives briefs, specs, emails before calls
- Pain: always has wrong tab open during calls
- Goal: stay focused, look prepared

### Secondary: "The Freelance Consultant" (Maria, 28)
- Client calls with varying context
- Prepares on mobile before calls
- Pain: can't read brief and talk simultaneously
- Goal: appear expert without reading notes

### Tertiary: "The Developer" (Dmitry, 26)
- Standups, code review calls, sprint planning
- Needs ticket/PR context during calls
- Pain: IDE covers everything
- Goal: key points visible without window switching

---

## 3. User Stories

### Core Flow (Must Have — v1.0)

| ID | Story | Priority |
|----|-------|----------|
| US-01 | As a user, I can copy any text and get a bullet summary within 2 seconds | P0 |
| US-02 | As a user, I can see the summary as a floating widget over Zoom | P0 |
| US-03 | As a user, I can collapse/expand the overlay with one tap | P0 |
| US-04 | As a user, I can drag the overlay to any position on screen | P0 |
| US-05 | As a user, I can activate HelloNote from Quick Settings tile | P0 |
| US-06 | As a user, I can dismiss the overlay when done | P0 |

### Templates (Must Have — v1.0)

| ID | Story | Priority |
|----|-------|----------|
| US-07 | As a user, I can choose a summary template (Meeting / Code Review / Email) | P1 |
| US-08 | As a premium user, I can create custom templates | P1 |
| US-09 | As a user, free tier limits me to 5 summaries/day | P1 |

### History & Settings (Should Have — v1.0)

| ID | Story | Priority |
|----|-------|----------|
| US-10 | As a premium user, I can view history of past summaries | P2 |
| US-11 | As a user, I can adjust overlay opacity (20–90%) | P2 |
| US-12 | As a user, I can adjust overlay text size | P2 |
| US-13 | As a user, I can pin specific bullets to always show | P2 |

### Future (v1.1+)

| ID | Story | Priority |
|----|-------|----------|
| US-14 | Auto-detect when Zoom/Meet opens and prompt to activate | P3 |
| US-15 | Home screen widget with last summary | P3 |
| US-16 | Cloud sync of templates across devices | P3 |

---

## 4. Functional Requirements

### 4.1 Clipboard Monitoring
- FR-01: App monitors clipboard via `ClipboardManager` when foreground service active
- FR-02: On clipboard change with >50 chars, trigger summarization pipeline
- FR-03: Foreground service persists across app switches (notification in status bar)
- FR-04: User can pause monitoring via notification action

### 4.2 AI Summarization
- FR-05: Primary path: Gemini Nano via Android AICore API
- FR-06: Fallback path: Gemini API (cloud) when AICore unavailable
- FR-07: Max input: 10,000 characters (trim with warning above)
- FR-08: Output: 3–7 bullets, max 12 words per bullet
- FR-09: Template context injected into prompt
- FR-10: Processing time target: <2 seconds on-device, <4 seconds cloud

### 4.3 Overlay Widget
- FR-11: Rendered via `SYSTEM_ALERT_WINDOW` type `TYPE_APPLICATION_OVERLAY`
- FR-12: Default position: top-right, offset from status bar
- FR-13: Draggable via touch
- FR-14: Collapsible to 48dp icon tap target
- FR-15: Opacity: configurable 20–90%, default 75%
- FR-16: Dismiss button (X) always visible in expanded state
- FR-17: Overlay survives device rotation
- FR-18: Does not capture touch events behind it when collapsed

### 4.4 Quick Settings Tile
- FR-19: `TileService` registers tile in Quick Settings
- FR-20: Tap toggles overlay visibility
- FR-21: Tile icon indicates active/inactive state
- FR-22: Long press opens main app settings

### 4.5 Monetization
- FR-23: Free tier: 5 summaries/day counter resets at midnight local time
- FR-24: Premium unlock via Google Play one-time purchase SKU: `premium_unlock`
- FR-25: Purchase state verified on app start via `BillingClient`
- FR-26: Premium: unlimited summaries, custom templates, full history

### 4.6 Onboarding
- FR-27: 3-screen onboarding on first launch
- FR-28: Screen 1: What HelloNote does (animation)
- FR-29: Screen 2: Request `SYSTEM_ALERT_WINDOW` permission (required)
- FR-30: Screen 3: Request notification permission + Quick Tile setup guide
- FR-31: Cannot proceed without overlay permission (block with explanation)

---

## 5. Non-Functional Requirements

| Category | Requirement |
|----------|-------------|
| Performance | Summary generation <2s on-device, <4s cloud |
| Battery | Foreground service CPU <2% when idle |
| Memory | App memory footprint <80MB |
| Offline | Core summarization works offline (Gemini Nano path) |
| Privacy | No text sent to cloud without explicit user action |
| Accessibility | Overlay min touch target 48dp, supports TalkBack |
| Min Android | API 28 (Android 9 Pie) |
| Target Android | API 35 (Android 15) |

---

## 6. Out of Scope (v1.0)

- iOS app
- Web app / desktop
- Real-time transcription
- Meeting recording
- Calendar integration
- Team/shared templates
- Multi-language UI (English only v1.0)

---

## 7. Success Metrics

| Metric | Target (30 days) |
|--------|-----------------|
| Installs | 2,000+ |
| Day-1 retention | >40% |
| Day-7 retention | >20% |
| Free → Premium conversion | >5% |
| Play Store rating | ≥4.4 stars |
| Premium purchases | 143+ (breakeven) |
| Crash-free rate | >99% |

---

## 8. Constraints

- **Google Play Billing:** must use Play Billing for in-app purchases on Android
- **AICore:** Gemini Nano requires Android 10+ with `com.google.android.aicore` installed (Pixel 8+, some Samsung)
- **Overlay permission:** `SYSTEM_ALERT_WINDOW` requires user to manually grant in Settings — clear onboarding required
- **Background limits:** Android 9+ restricts background clipboard access — foreground service mandatory
