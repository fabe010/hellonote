# HelloNote — Image Generation Prompts

All prompts tested for: Midjourney, DALL-E 3, Stable Diffusion XL, Imagen, Adobe Firefly.
Negative prompts included for SD/Comfy. Aspect ratios noted per asset.

---

## ASSET 1: App Icon (512×512, 1:1)

### Primary Prompt
```
A minimalist Android app icon for a productivity app called HelloNote. 
Dark navy background (#1A1A2E), perfectly square with subtle rounded corners. 
A white floating card in the center, slightly elevated with soft drop shadow, 
containing three short horizontal lines representing bullet points (like a checklist). 
A small electric spark or lightning bolt symbol in the top-right corner of the card, 
glowing in soft violet-purple (#6C63FF). The card appears to float slightly above 
the background. Ultra clean, flat design with one subtle depth shadow. 
No text. No gradients. Minimalist tech aesthetic. 2D flat icon style.
```

### Negative Prompt (SD/ComfyUI)
```
text, letters, words, logo text, 3D render, photorealistic, glossy, 
skeuomorphic, cluttered, noisy, low quality, blurry, jpeg artifacts, 
rainbow colors, green, red, yellow, orange, brown, complex background
```

### Style Modifiers (add to end of prompt for different generators)
- **Midjourney:** `--style raw --ar 1:1 --v 6 --q 2`
- **DALL-E 3:** `Flat design, vector art style, no gradients, crisp edges`
- **SD XL:** `flat icon design, vector style, sharp, 512px, android app icon`

### Color-Accurate Variation
```
Minimalist app icon: solid dark navy square (#1A1A2E background), 
centered white rounded rectangle card (like a floating sticky note), 
three evenly-spaced short white horizontal bars inside the card, 
tiny purple lightning bolt (color: #6C63FF) at top-right edge of card, 
card has subtle 8px white drop shadow suggesting it floats. 
Pure flat design. No background decoration. 
App icon for Google Play Store. Professional, clean, modern.
```

---

## ASSET 2: Feature Graphic (1024×500, ~2:1)

### Primary Prompt
```
A feature graphic banner for an Android app. Dark space-like background 
(very dark navy #0D0D1A) with subtle starfield texture. 

LEFT SIDE (40%): Large bold white sans-serif text "HelloNote" with 
purple glow effect. Below it, smaller muted text "Floats over your calls." 
A thin horizontal purple line accent (#6C63FF) under the tagline. 
Small white bullet point list icon.

RIGHT SIDE (60%): A modern Android smartphone (Pixel-style, dark frame) 
showing a video call screen (Zoom-like interface with a face in a video tile). 
On top of the call screen, a semi-transparent floating card overlay widget 
(70% opacity, dark with slight blur) containing 3-4 bullet point lines 
of white text. The overlay card appears to float above the call screen. 
Soft purple glow around the phone screen edge.

Overall mood: professional, dark tech, premium productivity. 
Wide rectangular format. No clutter. Cinematic depth.
```

### Negative Prompt
```
bright colors, white background, text errors, distorted phone, 
unrealistic proportions, cartoon, anime, people photos, faces, 
watermark, stock photo look, busy background
```

### Alternative (simpler, higher success rate)
```
Dark navy horizontal banner (1024x500). Left: glowing white text 
"HelloNote" in clean sans-serif, purple subtitle line, minimalist bullet 
point icon. Right: sleek dark Android phone mockup showing a floating 
semi-transparent overlay card with bullet points hovering above a video 
call interface. Purple accent glow (#6C63FF). Dark tech aesthetic. 
Product marketing banner style.
```

---

## ASSET 3: Screenshots (1080×2340, 9:19.5)

### Screenshot 1 — Hero

```
A smartphone screen UI screenshot for a productivity Android app. 
Dark background (#0D0D1A). 

Center of screen: A semi-transparent floating card widget (dark navy, 
80% opacity, rounded corners 16px, soft shadow) positioned in the upper 
right of the screen. Inside the card: 5 bullet point lines with white 
dot indicators, short text lines (blurred for privacy). A small drag 
handle bar at the top of the card. An X close button top-right.

Behind the card (background layer): A blurred representation of a 
video conferencing app (generic, not branded) with a person in a 
video tile — heavily blurred/frosted, just suggested.

Bottom of screen: Large white headline text "Your cheat sheet, 
always on top." Subtitle in muted color: "Floats over Zoom. 
Collapses in one tap."

Purple accent elements. Premium dark UI. Phone app screenshot style.
```

### Screenshot 2 — How It Works (3-step flow)

```
Android app screenshot, dark theme (#0D0D1A background), 
portrait orientation (1080x2340 proportions in illustration). 

Three step cards arranged vertically or as a flow diagram:

Step 1 card: Copy icon (clipboard), label "Copy your brief or email", 
icon in purple circle.

Arrow pointing down.

Step 2 card: Lightning bolt / brain icon, label "AI generates 5 bullets 
in 1 second", icon in teal circle (#00D4AA). Small "on-device, private" 
badge.

Arrow pointing down.

Step 3 card: Floating card icon over phone icon, label "Widget floats 
over your Zoom call", icon in purple circle.

Top of screen: "HelloNote" branding. 
Clean card-based layout, generous white space, dark mode.
```

### Screenshot 3 — Quick Settings Tile

```
Android smartphone screen showing the notification shade / quick settings 
panel pulled down. Dark Android UI style.

In the quick settings tiles grid: a visible highlighted tile for HelloNote 
— showing a small floating card icon, labeled "HelloNote" below it, 
tile is in active/highlighted state (purple tint: #6C63FF).

Other generic tiles around it (WiFi, Bluetooth, Flashlight) are visible 
but dimmed/inactive.

Below the quick settings: partial view of the phone's lock screen or 
home screen, blurred.

Bottom overlay text (outside phone): "One tap. Ready before you answer."
in white sans-serif. Purple underline accent.

Realistic Android notification shade style. Dark theme. Clean.
```

### Screenshot 4 — Templates Screen

```
Android app UI screenshot, dark theme. Shows a "Templates" screen 
inside the HelloNote app.

Three template cards in a vertical list:

Card 1 "Meeting" — icon: calendar/people, bullets preview: 
"Action items · Decisions · Key facts", purple left border accent.

Card 2 "Code Review" — icon: code brackets, bullets preview: 
"Changes · Issues · APIs · Concerns", teal left border accent.

Card 3 "Email" — icon: envelope, bullets preview: 
"Request · Deadline · Sender intent", purple left border accent.

Below the 3 cards: A "+" button card with dashed border labeled 
"Create custom template" with crown icon (Premium).

Top bar: "Templates" title. Bottom navigation bar. 
Clean Material You style, dark mode, generous padding.
```

### Screenshot 5 — Overlay Customization

```
Android app UI screenshot, dark theme. Shows a settings/customization 
panel for the floating overlay widget.

Preview section at top: a mini mockup of the floating overlay card 
with bullet points, shown at current opacity setting.

Settings below:
- "Opacity" slider with values 20%–90%, thumb at 75%
- "Text size" slider with A-small to A-large labels
- "Position" segmented control: Top-Left, Top-Right (selected), Bottom
- "Theme" toggle: Dark (selected) / Light

All controls in clean Material You style, dark background, 
purple accent color for active elements. 

Bottom: Large purple "Apply" button. Phone status bar at top. 
Modern Android settings UI.
```

### Screenshot 6 — Premium Unlock Screen

```
Android app paywall/upgrade screen. Dark premium aesthetic.

Top section (60% of screen):
Large centered icon: crown or diamond in purple glow.
Title: "HelloNote Premium" in large white bold text.
Subtitle: "$2.99 once. Yours forever." in muted color.

Feature list (3 items with checkmarks):
✓ Unlimited summaries (green teal #00D4AA checkmark)
✓ Custom templates
✓ Full history

Comparison: 
Small "Free" column vs "Premium" column showing what's included — 
simple 2-column table, clean icons.

Bottom (40% of screen):
Large prominent button: "Unlock for $2.99" — solid purple gradient, 
white text, rounded corners.
Small text below: "One-time purchase. No subscription."

Dark background, premium feel, no clutter. Trust-building design.
```

---

## ASSET 4: Notification Icon (24×24dp → generate at 96×96 for clarity)

```
Extremely simple minimal app notification icon. Pure white on transparent 
background. Silhouette only — no colors.

Design: A small floating card/square shape with three short horizontal 
lines inside it (representing bullet points), with a tiny upward arrow or 
sparkle at the top-right corner suggesting "floating" or "AI". 

Ultra simplified — must be readable at 24×24 pixels. 
Single color: pure white. Transparent background. No shadows. No gradients.
Vector-style silhouette icon. Android status bar notification icon style.
```

---

## ASSET 5: Onboarding Illustrations (3 screens, 1080×800 each — top portion of screen)

### Onboarding Screen 1 — What HelloNote Does

```
Flat illustration for an Android app onboarding screen. Dark background.

A stylized Android phone shown at slight angle (isometric-ish). 
The phone screen shows: a video call interface (generic, not branded). 
Floating above/over the phone screen: a glowing semi-transparent 
card with bullet points, appearing to levitate with purple glow aura. 

Radiating lines from the floating card suggest "floating/hovering" effect. 
Teal and purple color palette (#6C63FF, #00D4AA). Clean flat vector style.
No text in illustration. Friendly, professional mood.
```

### Onboarding Screen 2 — Permission Request

```
Flat vector illustration for Android app permissions screen, dark theme.

Center: A stylized shield/lock icon with a transparent/overlay layer icon 
inside it — suggesting "display over other apps" permission. Purple glow.

Below shield: Two stacked app windows, one hovering slightly above the 
other (suggesting overlay capability). Soft depth illusion.

Friendly, reassuring visual tone — not alarming. 
Small padlock with checkmark nearby. 
Purple (#6C63FF) and white on dark navy background.
Minimal, clean, modern illustration style.
```

### Onboarding Screen 3 — Quick Tile Setup

```
Flat illustration showing Android quick settings tile panel. 
Dark background.

A large stylized notification shade pulled down showing 4 quick setting 
tiles. One tile (center-front, slightly larger) is the HelloNote tile — 
glowing purple, with floating card icon. A hand/finger graphic tapping 
that tile with a ripple effect.

Shows the intuitive one-tap action. 
Purple and teal accents. Clean flat design. Friendly. No text in image.
```

---

## Generation Tips

### Best Results Per Tool

| Tool | Best For | Tip |
|------|----------|-----|
| DALL-E 3 | Screenshots UI, onboarding | Add "UI screenshot, flat design" |
| Midjourney v6 | Feature graphic, icon | Use `--style raw`, avoid v5 |
| SD XL + ControlNet | Precise layouts | Use wireframe ControlNet |
| Adobe Firefly | Clean icons, safe to use commercially | "Vector style" works well |
| Canva AI | Feature graphic | Use "banner" template base |

### If Generator Adds Unwanted Text
Add to prompt: `no text, no labels, no words, no letters, no captions`

### If Output Looks Too Realistic/Photographic
Add: `flat design, 2D illustration, vector art, graphic design, not photographic`

### If Colors Are Wrong
Add: `exact colors: dark navy background, purple accent #6C63FF, white foreground, teal highlights`

### Upscaling to Required Dimensions
After generation:
- Icon: upscale to 512×512 with Topaz Gigapixel or waifu2x
- Feature graphic: upscale to 1024×500 (crop to exact ratio first)
- Screenshots: resize canvas to 1080×2340, center illustration
