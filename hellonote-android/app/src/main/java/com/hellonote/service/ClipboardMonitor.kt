package com.hellonote.service

import android.content.ClipboardManager
import android.content.Context

class ClipboardMonitor(private val context: Context) {

    private val clipboardManager =
        context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    private var listener: ClipboardManager.OnPrimaryClipChangedListener? = null

    fun start(onNewText: (String) -> Unit) {
        listener = ClipboardManager.OnPrimaryClipChangedListener {
            val clip = clipboardManager.primaryClip ?: return@OnPrimaryClipChangedListener
            if (clip.itemCount == 0) return@OnPrimaryClipChangedListener
            val text = clip.getItemAt(0).coerceToText(context).toString()
            if (text.length >= 50) {
                onNewText(text)
            }
        }
        clipboardManager.addPrimaryClipChangedListener(listener!!)
    }

    fun stop() {
        listener?.let { clipboardManager.removePrimaryClipChangedListener(it) }
        listener = null
    }
}
