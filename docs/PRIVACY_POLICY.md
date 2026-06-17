# Privacy Policy — HelloNote

**Last updated:** June 17, 2026  
**App:** HelloNote – Meeting Cheat Sheet  
**Developer:** [Your Name / Company]  
**Contact:** bloginovdv@gmail.com

---

## Overview

HelloNote is designed with privacy as a core principle. The primary AI feature (text summarization) runs entirely on your device using Gemini Nano and never sends your text to any server.

---

## What Data We Collect

### Data We Do NOT Collect
- We do not collect, store, or transmit clipboard content
- We do not access your microphone, camera, contacts, or location
- We do not track your calls or call content
- We do not create user accounts or profiles
- We do not use advertising SDKs or analytics trackers

### Data Stored Locally on Your Device Only
- **Summaries:** Text summaries you generate, stored locally in app storage
- **Custom templates:** Templates you create, stored locally
- **Settings:** Overlay preferences (opacity, position), stored locally
- **Purchase state:** Premium unlock status, cached locally from Google Play

All local data is stored in Android app-private storage. It is deleted when you uninstall the app.

### Data Sent to Third Parties

| Scenario | Data Sent | To Whom | When |
|----------|-----------|---------|------|
| Cloud AI fallback | Text you copied (truncated to 8,000 chars) | Google (Gemini API) | Only when on-device AI unavailable AND you copy text |
| Purchase | Transaction data | Google Play | When you purchase Premium |

**The app shows a visible "Using cloud AI" indicator** when your text is being processed by Gemini API (cloud), so you always know.

---

## Clipboard Access

HelloNote monitors your clipboard to detect when you've copied text to summarize. This requires a persistent foreground service (visible as a notification).

- We read clipboard content **only when the service is active**
- Clipboard content is **processed immediately** and not stored in raw form
- You can **pause the service** at any time via the notification
- Clipboard text is **never sent anywhere** when on-device AI is used

---

## Permissions Explained

| Permission | Purpose |
|------------|---------|
| Display over other apps | Required for the floating overlay — the core feature |
| Post Notifications | Required by Android for foreground service indicator |
| Internet | Required only for cloud AI fallback (Gemini API) |
| Receive Boot Completed | Re-start service after device reboot (if user enabled auto-start) |

---

## Children's Privacy

HelloNote is not directed at children under 13. We do not knowingly collect personal information from children.

---

## Data Security

- All local data is stored in Android app-private storage (inaccessible to other apps)
- No user accounts, no servers, no databases outside your device
- When cloud AI is used, data is transmitted over HTTPS to Google's Gemini API under Google's privacy policy

---

## Third-Party Services

| Service | Purpose | Privacy Policy |
|---------|---------|---------------|
| Google Play Billing | In-app purchase processing | https://policies.google.com/privacy |
| Google Gemini API | Cloud AI fallback (optional) | https://ai.google.dev/terms |
| Android AICore (Gemini Nano) | On-device AI | On-device, no data leaves phone |

---

## Your Rights

You can delete all app data at any time:
- Android Settings → Apps → HelloNote → Storage → Clear Data

This removes all locally stored summaries, templates, and preferences.

---

## Changes to This Policy

We will update this policy as the app evolves. Material changes will be communicated via the Play Store "What's New" section.

---

## Contact

Questions about privacy: **bloginovdv@gmail.com**
