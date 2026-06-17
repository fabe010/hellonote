# HelloNote — Marketing Materials

---

## 1. Core Messaging

**Tagline:** Cheat sheet that floats over your calls.

**Elevator pitch (1 sentence):**
> HelloNote generates a floating AI bullet summary over Zoom so you stop switching tabs during calls.

**Problem/Solution (2 sentences):**
> You spend 5 minutes before every call hunting for context, then keep alt-tabbing through it mid-call. HelloNote sits on top of Zoom as a semi-transparent cheat sheet — copy your brief, get bullets, stay focused.

---

## 2. Product Hunt Launch

### Title
```
HelloNote – AI cheat sheet that floats over your Zoom calls
```

### Tagline
```
Copy any text → get bullets → widget floats over Zoom. Stop tab-switching mid-call.
```

### Description
```
Hey Product Hunt! 👋

I built HelloNote because I was embarrassing myself on client calls — constantly minimizing Zoom to find the brief I was supposed to have memorized.

Here's how it works:
1. Before a call, copy anything — a brief, email, ticket, or spec
2. HelloNote generates 3–7 bullet points in ~1 second (on-device AI, private)
3. A semi-transparent floating widget appears on top of Zoom/Meet/whatever
4. Collapse it when you don't need it, drag it anywhere

It's the kind of tool that sounds simple but completely changes how prepared you feel.

Built with:
• Gemini Nano (on-device, no internet required for AI)
• Android SYSTEM_ALERT_WINDOW for the overlay
• Kotlin + Jetpack Compose
• ~$200 total cost, 5 days to ship

Monetization: $2.99 one-time for unlimited + custom templates. Breakeven = 143 sales.

Would love your feedback — especially if you work in sales or consulting where call prep is constant.
```

### First Comment (maker comment)
```
The hardest part wasn't the AI or the overlay — it was getting Android to not kill the foreground service. Turns out the answer is a very persuasive onboarding screen explaining why the notification needs to stay.

Ask me anything about the build, the Gemini Nano integration, or the economics of a $2.99 Android utility.
```

---

## 3. Reddit Posts

### r/androidapps

**Title:**
```
I built a floating AI cheat sheet that sits over Zoom [App] [Free]
```

**Post:**
```
Background: I kept switching between Zoom and my browser mid-call to check my notes. It was embarrassing. So I built HelloNote.

What it does:
- You copy any text before a call (brief, email, code, whatever)
- It generates 3–7 bullet points using Gemini Nano (~1 second, on-device)
- A semi-transparent floating widget appears over your Zoom window
- One tap to collapse, drag to move

Demo GIF: [link]

Free tier: 5 summaries/day, 3 templates
Premium: $2.99 one-time for unlimited

Works with any call app. Built in Kotlin, uses SYSTEM_ALERT_WINDOW for the overlay.

Play Store: [link]
GitHub: [link]

Happy to answer questions about the build — the Gemini Nano integration was interesting.
```

---

### r/productivity

**Title:**
```
I stopped switching tabs during Zoom calls with a floating cheat sheet app
```

**Post:**
```
I have 8–10 video calls per week. My old workflow: open brief in Chrome, join Zoom, constantly minimize Zoom to check notes, look distracted, miss things.

New workflow with HelloNote:
1. Copy the brief before the call
2. Tap Quick Settings tile
3. Floating summary widget appears over Zoom
4. I look and feel prepared

The widget is semi-transparent so I can see Zoom through it. I drag it to whatever corner isn't in the way.

It uses Gemini Nano (on-device AI) so it works without internet and my text stays on my phone.

App: [link] | Free with $2.99 premium
```

---

### r/androiddev (Show off / technical)

**Title:**
```
[Show] Built a Zoom overlay app with Gemini Nano – SYSTEM_ALERT_WINDOW + AICore in Kotlin
```

**Post:**
```
Shipped an Android app that:
- Monitors clipboard via foreground service
- Summarizes text using Gemini Nano (AICore API)
- Displays result as a floating Compose widget (SYSTEM_ALERT_WINDOW)
- Has a Quick Settings tile (TileService)

The Gemini Nano (AICore) integration was tricky — it's only on Pixel 8+ and some Samsung, so I added a Gemini API cloud fallback with a visible indicator.

For the overlay: TYPE_APPLICATION_OVERLAY + FLAG_NOT_FOCUSABLE, Compose view attached to a lifecycle owner that I wrote as a LifecycleService extension.

The foreground service getting killed on some OEM ROMs was the biggest headache — Xiaomi and OnePlus both need special battery exemption. Added a prompt in onboarding.

GitHub: [link]
Play Store: [link]

Happy to share code snippets for the AICore integration or the Compose-in-overlay pattern.
```

---

### Hacker News (Show HN)

**Title:**
```
Show HN: HelloNote – floating AI cheat sheet over Zoom calls (Android, Gemini Nano)
```

**Post:**
```
I shipped a small Android utility this week. Before a call, you copy any text (brief, email, spec). The app generates 3–7 bullets using Gemini Nano (on-device, private) and displays them as a semi-transparent floating widget over Zoom/Meet.

The interesting technical parts:
- Android SYSTEM_ALERT_WINDOW for overlay (requires special permission, hence careful onboarding)
- Gemini Nano via Android AICore API — runs fully on-device on Pixel 8+, falls back to Gemini API cloud otherwise
- Foreground service for clipboard monitoring — Android 9+ restricts background clipboard reads, so this is mandatory
- Compose view attached to a service lifecycle — not well-documented, but works cleanly

Economics: ~$200 cost (design + API credits), $2.99 one-time purchase, breakeven at 143 sales.

Play Store: [link]
```

---

## 4. Indie Hackers Post

**Title:**
```
$200 to build, $2.99 to unlock: shipping a Gemini Nano overlay app in 5 days
```

**Body:**
```
## The problem I was solving (for myself)

I have 8+ Zoom calls per week. I kept switching between Zoom and Chrome to check my notes — it made me look distracted and I'd miss things.

The obvious solution: a floating notes widget. But every app I found was either too heavy (Notion), didn't float (Bear), or was iOS-only.

So I built it.

## What I built

HelloNote: copy text → Gemini Nano generates bullets → floating widget sits over Zoom.

5 days of evenings. ~$200 in costs (Figma for design, some API credits for testing the cloud fallback).

## The bet

$2.99 one-time purchase. Breakeven = 143 sales (after Google Play 30% cut).

That's it. No subscriptions, no SaaS overhead, no support contracts.

## Why this might work

1. **No direct competition on Android** — the overlay approach is unique
2. **Instant WOW moment** — the first time you see bullets appear over Zoom, it's clear
3. **Real daily pain** — knowledge workers feel this every day
4. **Gemini Nano = offline** — works without internet, which is a trust unlock

## Launch plan

Product Hunt → Reddit r/androidapps + r/productivity → Indie Hackers → Twitter

Let's see if 143 people find it useful enough to pay.

Play Store: [link]
```

---

## 5. Twitter/X Thread

```
Tweet 1:
I built a floating AI cheat sheet that sits over Zoom.

Copy text → AI bullets → widget floats on top.
No more tab switching mid-call.

[GIF of overlay appearing over Zoom]

---

Tweet 2:
The workflow:

Before call → copy brief/email/spec
→ tap Quick Settings tile
→ semi-transparent bullets appear over Zoom
→ collapse with one tap when done

5–10 min of prep condensed to 2 seconds.

---

Tweet 3:
Tech stack (for the devs):
• Kotlin + Compose
• SYSTEM_ALERT_WINDOW for overlay
• Gemini Nano (on-device AI, no internet)
• TileService for Quick Settings
• ~5 days to ship, ~$200 cost

---

Tweet 4:
Monetization: $2.99 one-time unlock.
Breakeven: 143 sales.

No subscriptions. No "AI credits". No account required.
Just a small tool that does one thing well.

[Play Store link]
```

---

## 6. Launch Checklist

### Pre-Launch (1 week before)
- [ ] Set up Product Hunt profile, find a hunter
- [ ] Line up 10–15 supporters for PH upvotes on launch day
- [ ] Prepare GIF/video demos (Zoom + overlay in action)
- [ ] Create all social accounts with consistent branding
- [ ] Set up simple landing page (optional but adds credibility)
- [ ] Write all post copy from this doc, schedule in drafts

### Launch Day
- [ ] Post on Product Hunt at 12:01 AM PST
- [ ] Post on Reddit r/androidapps + r/productivity (stagger by 2 hours)
- [ ] Post Show HN
- [ ] Post Twitter thread
- [ ] Post Indie Hackers
- [ ] Post in Telegram RU productivity channels
- [ ] Respond to every comment within 1 hour

### Post-Launch (Week 1)
- [ ] Follow up Indie Hackers with actual numbers
- [ ] Reach out to "remote work" newsletters for coverage
- [ ] Submit to Android app review sites (AndroidPolice tips, 9to5Google)
- [ ] Monitor reviews, respond to every Play Store review
- [ ] Post "Day 7 update" thread on Twitter

---

## 7. ASO Keywords Master List

**Primary (exact match priority):**
- floating notes android
- overlay notes app
- meeting cheat sheet app
- floating widget android
- zoom overlay notes

**Secondary:**
- ai meeting notes
- call prep app
- overlay app android
- meeting summary app
- floating reminder android

**Long-tail:**
- notes that float over zoom
- cheat sheet for video calls
- android overlay productivity
- gemini nano notes app
