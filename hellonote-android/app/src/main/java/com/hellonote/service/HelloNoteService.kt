package com.hellonote.service

import android.app.*
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.hellonote.MainActivity
import com.hellonote.R
import com.hellonote.ai.SummaryEngine
import com.hellonote.ai.SummaryResult
import com.hellonote.data.AppDatabase
import com.hellonote.data.SummaryEntity
import com.hellonote.data.UserPrefsDataStore
import com.hellonote.overlay.OverlayManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.UUID

class HelloNoteService : LifecycleService() {

    private lateinit var clipboardMonitor: ClipboardMonitor
    private lateinit var overlayManager: OverlayManager
    private val summaryEngine = SummaryEngine()

    private lateinit var db: AppDatabase
    private lateinit var prefs: UserPrefsDataStore

    override fun onCreate() {
        super.onCreate()
        db = AppDatabase.get(this)
        prefs = UserPrefsDataStore(this)
        overlayManager = OverlayManager(this)
        clipboardMonitor = ClipboardMonitor(this)

        createNotificationChannel()
        startForeground(NOTIF_ID, buildNotification(active = true))

        clipboardMonitor.start { text ->
            lifecycleScope.launch { onClipboardChange(text) }
        }
    }

    private suspend fun onClipboardChange(text: String) {
        val isPremium = prefs.isPremium.first()
        val dailyCount = prefs.dailyCount.first()
        val dailyResetMs = prefs.dailyResetMs.first()
        val nowMs = System.currentTimeMillis()

        // Reset counter if new day
        val midnightMs = todayMidnight(nowMs)
        val effectiveCount = if (dailyResetMs < midnightMs) 0 else dailyCount

        if (!isPremium && effectiveCount >= FREE_DAILY_LIMIT) {
            overlayManager.showError("Daily limit reached. Upgrade to Premium.")
            return
        }

        val templateId = prefs.activeTemplateId.first()
        val template = db.templateDao().getById(templateId)
            ?: db.templateDao().getById("meeting")
            ?: return

        overlayManager.showLoading()

        when (val result = summaryEngine.summarize(text, template)) {
            is SummaryResult.Success -> {
                overlayManager.showWithBullets(result.bullets, result.usedCloud)
                prefs.incrementDailyCount(nowMs)

                // Persist to history (premium only)
                if (isPremium) {
                    db.summaryDao().insert(
                        SummaryEntity(
                            id = UUID.randomUUID().toString(),
                            originalText = text.take(500),
                            bulletsJson = result.bullets.joinToString("|"),
                            templateId = templateId,
                            usedCloudAi = result.usedCloud,
                            createdAt = nowMs
                        )
                    )
                }
            }
            is SummaryResult.Error -> overlayManager.showError(result.message)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        when (intent?.action) {
            ACTION_PAUSE -> {
                clipboardMonitor.stop()
                updateNotification(active = false)
            }
            ACTION_RESUME -> {
                clipboardMonitor.start { text ->
                    lifecycleScope.launch { onClipboardChange(text) }
                }
                updateNotification(active = true)
            }
            ACTION_HIDE_OVERLAY -> overlayManager.hide()
        }
        return START_STICKY
    }

    override fun onDestroy() {
        clipboardMonitor.stop()
        overlayManager.destroy()
        super.onDestroy()
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return null
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID, "HelloNote Service",
            NotificationManager.IMPORTANCE_LOW
        ).apply { description = "Monitors clipboard for meeting cheat sheets" }
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private fun buildNotification(active: Boolean): Notification {
        val openIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )
        val toggleIntent = PendingIntent.getService(
            this, 1,
            Intent(this, HelloNoteService::class.java).setAction(
                if (active) ACTION_PAUSE else ACTION_RESUME
            ),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("HelloNote")
            .setContentText(if (active) "Ready — copy text to generate cheat sheet" else "Paused")
            .setContentIntent(openIntent)
            .setOngoing(true)
            .setSilent(true)
            .addAction(0, if (active) "Pause" else "Resume", toggleIntent)
            .build()
    }

    private fun updateNotification(active: Boolean) {
        getSystemService(NotificationManager::class.java)
            .notify(NOTIF_ID, buildNotification(active))
    }

    private fun todayMidnight(nowMs: Long): Long {
        val cal = java.util.Calendar.getInstance()
        cal.timeInMillis = nowMs
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0)
        cal.set(java.util.Calendar.MINUTE, 0)
        cal.set(java.util.Calendar.SECOND, 0)
        cal.set(java.util.Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    companion object {
        const val CHANNEL_ID = "hellonote_service"
        const val NOTIF_ID = 1001
        const val ACTION_PAUSE = "com.hellonote.PAUSE"
        const val ACTION_RESUME = "com.hellonote.RESUME"
        const val ACTION_HIDE_OVERLAY = "com.hellonote.HIDE_OVERLAY"
        const val FREE_DAILY_LIMIT = 5
    }
}
