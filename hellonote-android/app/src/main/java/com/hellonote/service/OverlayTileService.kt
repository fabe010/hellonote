package com.hellonote.service

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.hellonote.overlay.OverlayManager
import com.hellonote.overlay.OverlayStateHolder

class OverlayTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onClick() {
        super.onClick()
        val serviceIntent = Intent(this, HelloNoteService::class.java)
        startForegroundService(serviceIntent)

        val overlayManager = OverlayManager(this)
        overlayManager.toggle()
        updateTile()
    }

    private fun updateTile() {
        val active = OverlayStateHolder.state.value.visible
        qsTile?.apply {
            state = if (active) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            updateTile()
        }
    }
}
