# Hellonote — Implementation & Market Plan

## Product
Floating AI cheat sheet for Android calls. Copy text → 1-sec Gemini Nano summary → semi-transparent overlay widget over Zoom/Meet.

**Tagline:** *"Cheat sheet that floats over your calls."*

---

## Tech Stack

| Component | Solution |
|-----------|----------|
| Overlay UI | `SYSTEM_ALERT_WINDOW` + Compose |
| Clipboard trigger | `ClipboardManager` + foreground service |
| AI | Gemini Nano (AICore API), cloud fallback |
| Quick access | `TileService` Quick Settings tile |
| Storage | Room DB |
| Billing | Google Play Billing Library 6.x |
| Language | Kotlin + Jetpack Compose |

iOS: NOT v1 — overlay blocked by App Store §2.5.1. Plan v2 via Live Activities.

---

## Economics

- Dev cost: ~$200
- Price: $2.99 one-time (unlimited custom templates)
- Real breakeven: **143 sales** (after Play Store 30%)
- Upside: $1.99/mo cloud AI tier

---

## 5-Day Build

| Day | Work |
|-----|------|
| 1 | FloatingWindowService, Compose overlay, permissions flow |
| 2 | Gemini Nano pipeline, clipboard trigger, foreground service |
| 3 | Quick Settings tile, 3 templates, custom editor, Room DB |
| 4 | Play Billing IAP, onboarding (3 screens), alpha slider |
| 5 | ProGuard, privacy policy, Play Store listing, submit |

---

## Marketing

**Positioning:** NOT "AI notes app" — crowded. Position as **Meeting Overlay Tool**, first in class on Android.

### Launch channels (priority order)
1. Product Hunt — day 1, prepare hunter + supporters in advance
2. Reddit r/androidapps — GIF demo post
3. Reddit r/productivity — "I made a floating cheat sheet for calls"
4. Indie Hackers — $200 → $2.99 experiment post
5. Hacker News Show HN
6. Twitter/X — 30s video demo
7. Telegram RU productivity channels

### ASO Keywords
`overlay notes` / `floating notes calls` / `meeting cheat sheet` / `overlay app android`

### Target segments
| Segment | Channel |
|---------|---------|
| Remote workers / managers | LinkedIn, r/productivity |
| Devs (standups, code review) | r/androiddev, HN |
| Freelancers / consultants | Twitter/X, Indie Hackers |
| Sales (demo calls) | LinkedIn Sales |

---

## Funnel KPIs

- Onboarding completion: >70%
- Day 1 retention: >40%
- Install → Purchase: >5%
- Week 1 target: 500 installs, 25 reviews (4.5+), 143 purchases

---

## Risks

| Risk | Mitigation |
|------|-----------|
| Gemini Nano Pixel 8+ only | Cloud API fallback |
| Play Store overlay rejection | Clear onboarding + privacy policy |
| Android kills foreground service | WorkManager + restart receiver |
| iOS impossible | v2 with different mechanics |

---

## Roadmap

```
v1.0  Launch       →  Overlay + Gemini Nano + $2.99
v1.1  +2 weeks     →  Home screen widget, more templates
v1.2  +1 month     →  Cloud sync $1.99/mo
v2.0  +3 months    →  Auto-trigger on Zoom/Meet open
v2.1  +4 months    →  iOS: Live Activity + Shortcuts
v3.0  +6 months    →  Team plan, shared templates
```
