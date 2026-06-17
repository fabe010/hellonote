# HelloNote — Google Play Store Publication Guide

**Status:** Pre-submission checklist  
**URL after publish:** https://play.google.com/store/apps/details?id=com.hellonote

---

## Prerequisites

- [ ] Google Play Developer account ($25 one-time fee) — https://play.google.com/console
- [ ] Signed release AAB (`.aab` — NOT `.apk`)
- [ ] Keystore file backed up (CRITICAL — losing it = can never update the app)
- [ ] All graphic assets (see `STORE_ASSETS.md`)
- [ ] Privacy Policy hosted at a public URL

---

## Step 1: Create App in Play Console

1. Go to https://play.google.com/console
2. Click **Create app**
3. Fill:
   - App name: `HelloNote – Meeting Cheat Sheet`
   - Default language: `English (United States)`
   - App or game: `App`
   - Free or paid: `Free` (premium via in-app purchase)
4. Accept declarations → **Create app**

---

## Step 2: App Content (left sidebar → "App content")

### 2.1 Privacy Policy
- Enter URL of your hosted Privacy Policy
- Host on GitHub Pages or Notion (free)
- Direct link: `https://fabe010.github.io/hellonote/privacy` (if using GH Pages)
- Copy from: `docs/PRIVACY_POLICY.md`

### 2.2 Ads
- **Does your app contain ads?** → No

### 2.3 App Access
- **All or most functionality is available without special access**
  (No login required)

### 2.4 Content Ratings
- See `docs/CONTENT_RATING.md`
- Category: **Productivity**
- All questions: No violence, No sexual content, No user-generated content, No location
- Result: **Everyone (E)**

### 2.5 Target Audience
- **Age group:** 18 and over
- **Appeals to children:** No

### 2.6 Data Safety
- See `docs/DATA_SAFETY.md` for exact answers
- Summary: No data collected, no data shared, data not sold

### 2.7 Financial Features
- **Does your app include financial products?** → No

### 2.8 Health & Fitness
- No

### 2.9 Government Apps
- No

---

## Step 3: Store Listing (left sidebar → "Store listing")

### Main store listing

**App name:**
```
HelloNote – Meeting Cheat Sheet
```

**Short description (80 chars):**
```
AI bullet summary floating over your Zoom calls. One tap, no tab switching.
```

**Full description:**
Copy from `docs/PLAY_STORE_LISTING.md` → "Full Description" section

**App icon:** Upload 512×512 PNG (see `STORE_ASSETS.md`)

**Feature graphic:** Upload 1024×500 PNG

**Phone screenshots:** Upload 2–8 screenshots (minimum 2 required)
- Recommended: 6 screenshots at 1080×2340 px

**Category:** Productivity

**Tags:** overlay notes, meeting notes, floating widget, ai notes

**Contact details:**
- Email: `bloginovdv@gmail.com`
- Website: `https://github.com/fabe010/hellonote`
- Privacy Policy: [your hosted URL]

---

## Step 4: Pricing & Distribution

- **Paid / Free:** Free
- **Countries:** All countries (or select — start with US, UK, DE, RU, CA, AU)
- **Contains ads:** No
- **In-app purchases:** Yes (will configure in next step)

---

## Step 5: In-App Products (left sidebar → "Monetize" → "Products")

### Create In-App Product

- **Product ID:** `premium_unlock`
- **Product type:** One-time product (INAPP)
- **Name:** HelloNote Premium
- **Description:** Unlimited summaries, custom templates, and full history.
- **Default price:** $2.99 USD
- **Status:** Active

**Localized prices (recommended):**

| Country | Price |
|---------|-------|
| USD | $2.99 |
| EUR | €2.79 |
| GBP | £2.49 |
| RUB | ₽289 |
| BRL | R$14.99 |
| INR | ₹99 |

---

## Step 6: Build & Release (left sidebar → "Testing" → "Internal testing" first)

### Build the AAB

```bash
# In Android Studio: Build → Generate Signed Bundle
# OR via CLI:
./gradlew bundleRelease

# Sign with your keystore:
jarsigner -verbose -sigalg SHA256withRSA -digestalg SHA-256 \
  -keystore hellonote.keystore \
  app/build/outputs/bundle/release/app-release.aab \
  hellonote_key
```

### Internal Testing (first — recommended)

1. Left sidebar → **Testing → Internal testing**
2. Click **Create new release**
3. Upload your `.aab` file
4. Release name: `1.0.0 (1)`
5. Release notes:
```
First internal test release.
```
6. Save → Review → Start rollout

**Add testers:** Go to "Testers" tab → add your Gmail(s)

### After internal testing passes → Closed testing (optional) → Production

---

## Step 7: Production Release

1. Left sidebar → **Release → Production**
2. **Create new release**
3. Upload same `.aab`
4. Release name: `1.0.0 (1)`
5. Release notes (What's new):
```
First release!

• Floating AI summary over any call app
• Gemini Nano on-device AI — instant and private
• Quick Settings tile for one-tap access
• Templates: Meeting, Code Review, Email
• Premium: unlimited + custom templates ($2.99)
```
6. **Rollout percentage:** Start at 20% → increase after 48h if no crashes

---

## Step 8: Pre-Launch Checklist

### Technical
- [ ] App compiles with `minSdk 28`, `targetSdk 35`
- [ ] Release AAB signed with production keystore
- [ ] ProGuard/R8 enabled and tested
- [ ] No crashes in internal testing on 3+ devices
- [ ] Gemini Nano path tested on Pixel device
- [ ] Cloud fallback tested on non-Pixel device
- [ ] `SYSTEM_ALERT_WINDOW` permission flow works
- [ ] In-app purchase `premium_unlock` tested in test environment
- [ ] App handles "overlay permission denied" gracefully
- [ ] Foreground service notification works correctly

### Store
- [ ] Privacy Policy hosted and accessible
- [ ] All required screenshots uploaded
- [ ] Feature graphic uploaded
- [ ] App icon 512×512 uploaded
- [ ] Short + full description filled
- [ ] Content rating questionnaire completed
- [ ] Data safety form completed
- [ ] `premium_unlock` product created and Active
- [ ] Contact email verified

### Legal
- [ ] Privacy Policy reviewed (see `PRIVACY_POLICY.md`)
- [ ] No use of trademarked app names (Zoom, Meet, Teams) in app title
- [ ] Permissions justified in store listing description

---

## Timeline

| Step | Estimated time |
|------|---------------|
| Account setup + app creation | 30 min |
| Fill all content/safety forms | 1 hour |
| Build + sign AAB | 30 min |
| Upload + internal testing | 1–2 days |
| Production review by Google | 3–7 days (first submission) |
| **Total to live on Play Store** | **~1 week** |

---

## Post-Launch

- Monitor **Android Vitals** (crash rate, ANR rate) daily for first week
- Respond to every review in first 30 days
- Watch **Acquisition reports** — which keywords bring installs
- Increase rollout to 100% after 48h if crash-free rate >99%
