# HelloNote

> **Cheat sheet that floats over your calls.**

Android overlay app: copy any text before a meeting → Gemini Nano generates a bulleted summary → semi-transparent floating widget appears over Zoom, Meet, or any call app.

---

## Problem

Knowledge workers waste 5–10 minutes before calls hunting for context across tabs, and then keep switching between Zoom and browser *during* the call. Notion and Bear don't solve this — they can't float over Android call windows.

## Solution

HelloNote hangs in the Quick Settings shade. One tap before a call:
1. Copy any text (brief, email, code, TZ)
2. HelloNote generates a 5-bullet cheat sheet in ~1 second
3. Widget floats over everything — collapsible, semi-transparent, draggable

## Features

- Floating overlay over any app (Zoom, Meet, Teams, phone calls)
- One-tap access from Quick Settings tile
- Gemini Nano local AI — offline, instant, private
- Cloud AI fallback for non-Pixel devices
- Built-in templates: Meeting / Code Review / Email
- Custom templates (Premium)
- Full history

## Monetization

| Tier | Price | Features |
|------|-------|----------|
| Free | $0 | 5 summaries/day, 3 built-in templates |
| Premium | $2.99 one-time | Unlimited summaries, custom templates, history |

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Overlay:** `SYSTEM_ALERT_WINDOW`
- **AI:** Gemini Nano (AICore), Gemini API fallback
- **Storage:** Room DB
- **Billing:** Google Play Billing Library 6.x
- **Min SDK:** 28 (Android 9)

## Build

```bash
./gradlew assembleDebug
./gradlew bundleRelease
```

## Docs

- [Product Requirements](docs/PRD.md)
- [Technical Specification](docs/TECH_SPEC.md)
- [Implementation Plan](docs/hellonote_plan.md)
- [Play Store Listing](docs/PLAY_STORE_LISTING.md)
- [Privacy Policy](docs/PRIVACY_POLICY.md)
- [Marketing Materials](docs/MARKETING.md)

## License

Proprietary. All rights reserved.
