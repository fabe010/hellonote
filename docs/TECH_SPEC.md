# HelloNote — Technical Specification

**Version:** 1.0  
**Date:** 2026-06-17

---

## 1. Architecture Overview

```
┌─────────────────────────────────────────────────────┐
│                   Android System                     │
│                                                      │
│  ┌──────────────┐    ┌──────────────────────────┐   │
│  │  Quick Tile  │    │   ClipboardMonitor        │   │
│  │  (TileService│    │   (ForegroundService)     │   │
│  └──────┬───────┘    └────────────┬─────────────┘   │
│         │                         │                  │
│         ▼                         ▼                  │
│  ┌──────────────────────────────────────────────┐   │
│  │           HelloNoteService (Binder)           │   │
│  └────────────────────┬─────────────────────────┘   │
│                        │                             │
│           ┌────────────┼────────────┐                │
│           ▼            ▼            ▼                │
│  ┌──────────────┐ ┌─────────┐ ┌──────────────┐     │
│  │ SummaryEngine│ │TemplateDB│ │OverlayManager│     │
│  │              │ │(Room)    │ │(ComposeView) │     │
│  └──────┬───────┘ └─────────┘ └──────────────┘     │
│         │                                            │
│    ┌────┴─────┐                                     │
│    ▼          ▼                                     │
│ AICore      Gemini                                  │
│ (local)     API                                     │
│             (cloud)                                 │
└─────────────────────────────────────────────────────┘
```

---

## 2. Module Structure

```
app/
├── src/main/
│   ├── java/com/hellonote/
│   │   ├── service/
│   │   │   ├── HelloNoteService.kt       # Main bound service
│   │   │   ├── ClipboardMonitor.kt       # Clipboard watcher
│   │   │   └── OverlayTileService.kt     # Quick Settings tile
│   │   ├── overlay/
│   │   │   ├── OverlayManager.kt         # Window manager controller
│   │   │   ├── OverlayViewModel.kt       # State for overlay UI
│   │   │   └── ui/
│   │   │       ├── OverlayWidget.kt      # Root Compose overlay
│   │   │       ├── BulletList.kt         # Summary bullets
│   │   │       └── CollapseHandle.kt     # Drag + collapse handle
│   │   ├── ai/
│   │   │   ├── SummaryEngine.kt          # Orchestrates AI calls
│   │   │   ├── GeminiNanoProvider.kt     # AICore integration
│   │   │   ├── GeminiApiProvider.kt      # Cloud fallback
│   │   │   └── PromptBuilder.kt          # Template → prompt
│   │   ├── data/
│   │   │   ├── AppDatabase.kt            # Room DB
│   │   │   ├── TemplateDao.kt
│   │   │   ├── SummaryDao.kt
│   │   │   ├── TemplateEntity.kt
│   │   │   └── SummaryEntity.kt
│   │   ├── billing/
│   │   │   ├── BillingManager.kt         # Play Billing wrapper
│   │   │   └── PremiumState.kt           # StateFlow premium status
│   │   ├── ui/
│   │   │   ├── MainActivity.kt
│   │   │   ├── onboarding/
│   │   │   │   ├── OnboardingScreen.kt
│   │   │   │   └── PermissionScreen.kt
│   │   │   ├── templates/
│   │   │   │   ├── TemplateListScreen.kt
│   │   │   │   └── TemplateEditScreen.kt
│   │   │   ├── history/
│   │   │   │   └── HistoryScreen.kt
│   │   │   └── settings/
│   │   │       └── SettingsScreen.kt
│   │   └── util/
│   │       ├── PermissionHelper.kt
│   │       └── Extensions.kt
│   └── res/
│       ├── drawable/                     # Icons, tile icons
│       └── values/                       # Strings, themes
```

---

## 3. Key Components

### 3.1 HelloNoteService

```kotlin
// Bound + Started foreground service
// Started: survives app background
// Bound: MainActivity binds for settings

class HelloNoteService : Service() {
    private val clipboardMonitor = ClipboardMonitor()
    private val overlayManager = OverlayManager()
    private val summaryEngine = SummaryEngine()

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIF_ID, buildNotification())
        clipboardMonitor.start { text -> onClipboardChange(text) }
        return START_STICKY
    }

    private fun onClipboardChange(text: String) {
        if (text.length < 50) return
        summaryEngine.summarize(text, activeTemplate) { bullets ->
            overlayManager.show(bullets)
        }
    }
}
```

**Notification:** persistent, actions = "Pause" / "Open App"  
**Restart:** `START_STICKY` + `BOOT_COMPLETED` broadcast receiver

### 3.2 OverlayManager

```kotlin
class OverlayManager(private val context: Context) {
    private val windowManager = context.getSystemService(WindowManager::class.java)
    private val composeView: ComposeView by lazy { buildComposeView() }

    private val params = WindowManager.LayoutParams(
        WRAP_CONTENT, WRAP_CONTENT,
        TYPE_APPLICATION_OVERLAY,
        FLAG_NOT_FOCUSABLE or FLAG_LAYOUT_IN_SCREEN,
        PixelFormat.TRANSLUCENT
    ).apply {
        gravity = Gravity.TOP or Gravity.END
        x = 16; y = 80
    }

    fun show(bullets: List<String>) {
        overlayState.update { it.copy(bullets = bullets, visible = true) }
        if (!isAttached) windowManager.addView(composeView, params)
    }

    fun hide() {
        if (isAttached) windowManager.removeView(composeView)
    }
}
```

**Drag:** `OnTouchListener` updates `params.x / params.y`, calls `windowManager.updateViewLayout()`  
**Compose in overlay:** `AbstractComposeView` subclass with lifecycle attached to service

### 3.3 SummaryEngine

```kotlin
class SummaryEngine(context: Context) {
    private val nano = GeminiNanoProvider(context)
    private val api = GeminiApiProvider()

    suspend fun summarize(text: String, template: Template): List<String> {
        val prompt = PromptBuilder.build(text, template)
        return try {
            if (nano.isAvailable()) nano.generate(prompt)
            else api.generate(prompt)
        } catch (e: Exception) {
            api.generate(prompt) // final fallback
        }
    }
}
```

### 3.4 GeminiNanoProvider

```kotlin
class GeminiNanoProvider(context: Context) {
    // Android AICore — requires com.google.android.aicore
    // Available: Pixel 8+, some Samsung Galaxy S24+

    private val generativeModel by lazy {
        GenerativeModel(modelName = "gemini-nano")
    }

    fun isAvailable(): Boolean =
        GenerativeModel.isAvailable(context) // AICore presence check

    suspend fun generate(prompt: String): List<String> {
        val response = generativeModel.generateContent(prompt)
        return parseBullets(response.text ?: "")
    }
}
```

### 3.5 PromptBuilder

```kotlin
object PromptBuilder {
    fun build(text: String, template: Template): String = """
        You are a meeting assistant. Extract the most important points from this text.
        Output format: exactly ${template.bulletCount} bullet points, max 12 words each.
        Focus on: ${template.focusHint}
        
        Text to summarize:
        ${text.take(8000)}
        
        Bullets:
    """.trimIndent()
}
```

**Built-in templates:**

| Template | bulletCount | focusHint |
|----------|-------------|-----------|
| Meeting | 5 | action items, decisions, key facts |
| Code Review | 5 | changes, issues, concerns, APIs |
| Email | 4 | request, deadline, key info, sender intent |

---

## 4. Data Models

### Room Entities

```kotlin
@Entity(tableName = "templates")
data class TemplateEntity(
    @PrimaryKey val id: String,         // UUID
    val name: String,
    val bulletCount: Int,
    val focusHint: String,
    val isBuiltIn: Boolean,
    val createdAt: Long
)

@Entity(tableName = "summaries")
data class SummaryEntity(
    @PrimaryKey val id: String,         // UUID
    val originalText: String,
    val bullets: String,                // JSON array
    val templateId: String,
    val createdAt: Long
)
```

### Preferences (DataStore)

```kotlin
data class UserPrefs(
    val overlayAlpha: Float = 0.75f,
    val overlayTextSize: Float = 14f,
    val activeTemplateId: String = "meeting",
    val dailySummaryCount: Int = 0,
    val dailyResetTimestamp: Long = 0L,
    val isPremium: Boolean = false,     // local cache, verified via BillingClient
    val onboardingComplete: Boolean = false
)
```

---

## 5. Permissions

| Permission | Type | When requested | Why |
|------------|------|----------------|-----|
| `SYSTEM_ALERT_WINDOW` | Special | Onboarding screen 2 | Overlay over other apps |
| `FOREGROUND_SERVICE` | Normal | Auto | Clipboard monitoring service |
| `FOREGROUND_SERVICE_SPECIAL_USE` | Normal | Auto | Service type declaration |
| `POST_NOTIFICATIONS` | Runtime (API 33+) | Onboarding screen 3 | Service notification |
| `RECEIVE_BOOT_COMPLETED` | Normal | Auto | Auto-restart service |
| `INTERNET` | Normal | Auto | Gemini API cloud fallback |

`READ_CLIPBOARD` — **not required.** `ClipboardManager.OnPrimaryClipChangedListener` works without this permission (API 28 restriction applies to background; foreground service bypasses it).

---

## 6. Billing Integration

```kotlin
class BillingManager(context: Context) {
    private val billingClient = BillingClient.newBuilder(context)
        .setListener(purchaseUpdateListener)
        .enablePendingPurchases()
        .build()

    val premiumState = MutableStateFlow(false)

    fun queryPurchases() {
        billingClient.queryPurchasesAsync(
            QueryPurchasesParams.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .build()
        ) { result, purchases ->
            premiumState.value = purchases.any {
                it.products.contains("premium_unlock") &&
                it.purchaseState == Purchase.PurchaseState.PURCHASED
            }
        }
    }
}
```

**SKU:** `premium_unlock` — one-time `INAPP` product, $2.99

---

## 7. Quick Settings Tile

```kotlin
class OverlayTileService : TileService() {
    override fun onTileAdded() { updateTile() }
    override fun onStartListening() { updateTile() }

    override fun onClick() {
        val active = overlayIsVisible()
        qsTile.state = if (active) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
        qsTile.updateTile()
        if (active) stopOverlay() else startOverlay()
    }
}
```

---

## 8. Build Configuration

```kotlin
// build.gradle.kts (app)
android {
    compileSdk = 35
    defaultConfig {
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }
}

dependencies {
    // Compose
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")

    // AI
    implementation("com.google.ai.client.generativeai:generativeai:0.9.0")
    // AICore (Gemini Nano) — added when stable API ships
    // implementation("com.google.android.aicore:aicore:1.0.0-alpha")

    // Room
    implementation("androidx.room:room-runtime:2.7.0")
    implementation("androidx.room:room-ktx:2.7.0")
    ksp("androidx.room:room-compiler:2.7.0")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.1.2")

    // Billing
    implementation("com.android.billingclient:billing-ktx:7.1.1")

    // Lifecycle / Coroutines
    implementation("androidx.lifecycle:lifecycle-service:2.8.7")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
}
```

---

## 9. Security

- **No hardcoded API keys** — Gemini API key via `BuildConfig` from `local.properties` (gitignored), or fetched from backend in production
- **No user text leaves device** on Gemini Nano path
- **Cloud path disclosure** — UI shows "Using cloud AI" badge when Gemini API used
- **Billing verification** — server-side receipt validation recommended for v1.1; v1.0 client-side only (acceptable for $2.99 one-time)
- **Overlay touch security** — `FLAG_NOT_FOCUSABLE` prevents overlay from intercepting IME or sensitive input fields

---

## 10. Testing Strategy

| Layer | Tool | Coverage |
|-------|------|----------|
| Unit: PromptBuilder, parseBullets | JUnit 5 + Kotest | 100% |
| Unit: BillingManager state | JUnit 5 + MockK | Core paths |
| Integration: Room DAO | Room in-memory DB | CRUD |
| Integration: SummaryEngine | Fake AI providers | Fallback logic |
| UI: Overlay widget | Compose UI test | Show/hide/drag |
| E2E: Onboarding flow | Espresso | Happy path |
| Manual: Overlay over Zoom | Device | Pre-release |
