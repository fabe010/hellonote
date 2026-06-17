package com.hellonote.overlay

import android.content.Context
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.*
import com.hellonote.overlay.ui.OverlayWidget
import com.hellonote.ui.theme.HelloNoteTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class OverlayManager(private val context: Context) {

    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var composeView: ComposeView? = null
    private var isAttached = false

    private val layoutParams = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH,
        PixelFormat.TRANSLUCENT
    ).apply {
        gravity = Gravity.TOP or Gravity.END
        x = 16
        y = 80
    }

    fun show() {
        if (!OverlayStateHolder.state.value.visible) return
        if (isAttached) return

        composeView = ComposeView(context).apply {
            setContent {
                HelloNoteTheme {
                    val state by OverlayStateHolder.state.collectAsState()
                    if (state.visible) {
                        OverlayWidget(
                            state = state,
                            onDrag = { dx, dy -> updatePosition(dx, dy) },
                            onClose = { hide() }
                        )
                    }
                }
            }
        }

        // Attach lifecycle so Compose works properly inside a service
        val lifecycleOwner = ServiceLifecycleOwner()
        lifecycleOwner.start()
        composeView!!.setViewTreeLifecycleOwner(lifecycleOwner)
        composeView!!.setViewTreeSavedStateRegistryOwner(lifecycleOwner)

        try {
            windowManager.addView(composeView, layoutParams)
            isAttached = true
        } catch (e: Exception) {
            isAttached = false
        }
    }

    fun hide() {
        OverlayStateHolder.hide()
        if (isAttached && composeView != null) {
            try { windowManager.removeView(composeView) } catch (_: Exception) {}
            composeView = null
            isAttached = false
        }
    }

    fun showWithBullets(bullets: List<String>, cloud: Boolean) {
        OverlayStateHolder.showBullets(bullets, cloud)
        if (!isAttached) show()
    }

    fun showLoading() {
        OverlayStateHolder.showLoading()
        if (!isAttached) show()
    }

    fun showError(msg: String) {
        OverlayStateHolder.showError(msg)
        if (!isAttached) show()
    }

    private fun updatePosition(dx: Float, dy: Float) {
        layoutParams.x -= dx.toInt()
        layoutParams.y += dy.toInt()
        if (isAttached && composeView != null) {
            try { windowManager.updateViewLayout(composeView, layoutParams) } catch (_: Exception) {}
        }
    }

    fun isVisible() = isAttached && OverlayStateHolder.state.value.visible

    fun toggle() {
        if (isVisible()) hide() else {
            OverlayStateHolder.update { it.copy(visible = true) }
            show()
        }
    }

    fun destroy() {
        hide()
    }
}

// Minimal LifecycleOwner for use inside a Service (needed by ComposeView)
class ServiceLifecycleOwner : LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner {
    private val registry = LifecycleRegistry(this)
    private val store = ViewModelStore()
    private val savedStateController = SavedStateRegistryController.create(this)

    override val lifecycle: Lifecycle get() = registry
    override val viewModelStore: ViewModelStore get() = store
    override val savedStateRegistry: SavedStateRegistry get() = savedStateController.savedStateRegistry

    fun start() {
        savedStateController.performAttach()
        savedStateController.performRestore(null)
        registry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)
        registry.handleLifecycleEvent(Lifecycle.Event.ON_START)
        registry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME)
    }

    fun stop() {
        registry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        registry.handleLifecycleEvent(Lifecycle.Event.ON_STOP)
        registry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        store.clear()
    }
}
