# HelloNote — Store Graphic Assets Specification

**All assets required before Play Store submission**

---

## Required Assets Checklist

| Asset | Size | Format | Status |
|-------|------|--------|--------|
| App icon | 512×512 px | PNG, no alpha | ☐ TODO |
| Feature graphic | 1024×500 px | PNG or JPG | ☐ TODO |
| Phone screenshots | 1080×2340 px (min 2, max 8) | PNG or JPG | ☐ TODO |
| Adaptive icon (round) | 108×108 dp (432×432 px) | PNG | ☐ TODO |
| Notification icon | 24×24 dp, white | PNG, transparent bg | ☐ TODO |

Optional (but strongly recommended):
| Asset | Size | Format |
|-------|------|--------|
| Tablet screenshots (7") | 1200×1920 px | PNG or JPG |
| Promo video | YouTube URL, 30–120 sec | YouTube |

---

## App Icon (512×512) — Design Brief

**Concept:** Dark background, white floating card with bullet lines, small AI spark

**Design spec:**
```
Background:  #1A1A2E (dark navy)
Shape:       Rounded square, radius 20% (Play Store clips it)
Foreground:  White rounded card (floating, slight shadow)
             3 horizontal lines = bullet points
             Small lightning/spark icon top-right of card = AI
Accent:      #6C63FF (purple) spark
```

**Tool to create free:**
- Figma (free): https://figma.com
- Android Asset Studio: https://romannurik.github.io/AndroidAssetStudio/icons-launcher.html
- Icon Kitchen: https://icon.kitchen

---

## Feature Graphic (1024×500) — Design Brief

**Concept:** App name left, mockup of overlay on Android phone right

**Layout:**
```
[Left 50%]                          [Right 50%]
Dark bg (#0D0D1A)                   Android phone mockup
Large text: "HelloNote"             showing Zoom + overlay widget
Subtitle: "Floats over your calls"  with bullet points visible
Purple accent line under text
```

**Key message:** Show the overlay IN USE over a call — this is the WOW.

**Free tools:**
- Figma
- Canva (has Android phone mockup frames)
- MockuPhone: https://mockuphone.com

---

## Screenshots (1080×2340) — 6 Recommended

### Screenshot 1 — Hero (most important, shown first)
```
Background: Dark gradient
Top: "HelloNote" branding
Center: Phone showing Zoom + floating overlay with bullets
Bottom text: "Cheat sheet that floats over your calls"
```

### Screenshot 2 — How it works
```
3-step visual:
[Copy text] → [AI generates bullets] → [Widget floats over Zoom]
Clean icons, numbered steps
```

### Screenshot 3 — Quick Settings Tile
```
Show Android notification shade
Quick Settings tile visible
Caption: "One tap. Before you even answer."
```

### Screenshot 4 — Templates
```
Show 3 template cards: Meeting / Code Review / Email
Caption: "Templates built for every call type"
```

### Screenshot 5 — Overlay controls
```
Show overlay widget: drag handle, collapse button, opacity slider
Caption: "Drag anywhere. Collapse in one tap."
```

### Screenshot 6 — Premium / Unlock
```
Show free vs premium comparison
Caption: "$2.99 once. Unlimited forever."
```

---

## Screenshot Creation Options

### Option A: Real device (best quality)
1. Build debug APK, install on Android phone
2. Set up overlay over any app (can use a solid-color background for testing)
3. Screenshot via power+volume or `adb shell screencap`
4. Add captions in Figma/Canva

### Option B: Android Studio Emulator
1. Run app in emulator (Pixel 7 Pro — 1080×2340 resolution)
2. Use emulator's built-in screenshot tool
3. Add device frame: https://screenshots.pro or Figma Android frame

### Option C: UI mockup tool (fastest, no code needed)
- AppMockUp: https://app-mockup.com
- MockupShots: https://mockupshots.com
- Previewed: https://previewed.app

---

## Adaptive Icon (for app)

In `res/mipmap-anydpi-v26/ic_launcher.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background"/>
    <foreground android:drawable="@drawable/ic_launcher_foreground"/>
</adaptive-icon>
```

- Background: solid `#1A1A2E`
- Foreground: white card + bullet lines SVG, centered in safe zone (66dp of 108dp)

---

## Notification Icon

Must be:
- White only (no color)
- Transparent background
- Simple silhouette — use the card+lines from app icon, simplified

File: `res/drawable/ic_notification.xml` (vector drawable preferred)

---

## Brand Colors Reference

| Name | Hex | Use |
|------|-----|-----|
| Background | `#0D0D1A` | App/icon dark bg |
| Card | `#1A1A2E` | Overlay widget bg |
| Accent Purple | `#6C63FF` | Primary CTA, AI spark |
| Accent Teal | `#00D4AA` | Success states, bullets |
| Text | `#F0F0F5` | Primary text |
| Muted | `#8888AA` | Secondary text |

---

## GitHub Pages — Privacy Policy Hosting

Host Privacy Policy for free via GitHub Pages:

```bash
# In repo root, create gh-pages branch
git checkout -b gh-pages

# Convert PRIVACY_POLICY.md to HTML (or use as-is with .md extension)
# GitHub Pages serves markdown as HTML automatically with Jekyll

# Create index redirect
echo "<meta http-equiv='refresh' content='0; url=privacy'>" > index.html

# Commit and push
git add . && git commit -m "Add GitHub Pages privacy policy"
git push origin gh-pages
```

**Result:** Privacy Policy live at `https://fabe010.github.io/hellonote/`

**Or simpler:** Paste `PRIVACY_POLICY.md` into a Notion page, set to public, use Notion URL.
