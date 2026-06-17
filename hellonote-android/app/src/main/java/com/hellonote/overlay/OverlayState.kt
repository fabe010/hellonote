package com.hellonote.overlay

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class OverlayUiState(
    val visible: Boolean = false,
    val collapsed: Boolean = false,
    val bullets: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val usedCloud: Boolean = false,
    val alpha: Float = 0.75f,
    val textSize: Float = 14f,
    val themeDark: Boolean = true,
    val errorMsg: String? = null
)

object OverlayStateHolder {
    private val _state = MutableStateFlow(OverlayUiState())
    val state: StateFlow<OverlayUiState> = _state.asStateFlow()

    fun update(transform: (OverlayUiState) -> OverlayUiState) {
        _state.value = transform(_state.value)
    }

    fun showLoading() = update { it.copy(visible = true, isLoading = true, collapsed = false, errorMsg = null) }
    fun showBullets(bullets: List<String>, cloud: Boolean) =
        update { it.copy(isLoading = false, bullets = bullets, usedCloud = cloud, errorMsg = null) }
    fun showError(msg: String) = update { it.copy(isLoading = false, errorMsg = msg) }
    fun hide() = update { it.copy(visible = false) }
    fun toggleCollapse() = update { it.copy(collapsed = !it.collapsed) }
    fun applyPrefs(alpha: Float, textSize: Float, dark: Boolean) =
        update { it.copy(alpha = alpha, textSize = textSize, themeDark = dark) }
}
