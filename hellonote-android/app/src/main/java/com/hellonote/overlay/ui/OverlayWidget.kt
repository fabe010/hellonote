package com.hellonote.overlay.ui

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hellonote.overlay.OverlayStateHolder
import com.hellonote.overlay.OverlayUiState

@Composable
fun OverlayWidget(
    state: OverlayUiState,
    onDrag: (Float, Float) -> Unit,
    onClose: () -> Unit
) {
    val bgColor = if (state.themeDark)
        Color(0xCC1A1A2E) // dark navy 80% opacity
    else
        Color(0xCCF5F5FF)

    val textColor = if (state.themeDark) Color(0xFFF0F0F5) else Color(0xFF0D0D1A)
    val mutedColor = if (state.themeDark) Color(0xFF8888AA) else Color(0xFF666688)
    val accentColor = Color(0xFF6C63FF)

    Box(
        modifier = Modifier
            .widthIn(min = 200.dp, max = 300.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    onDrag(dragAmount.x, dragAmount.y)
                }
            }
    ) {
        Column(modifier = Modifier.padding(0.dp)) {

            // Drag handle + controls row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Drag handle pill
                Box(
                    modifier = Modifier
                        .width(32.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(mutedColor.copy(alpha = 0.5f))
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (state.usedCloud) {
                        Text(
                            "☁",
                            fontSize = 10.sp,
                            color = mutedColor,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                    }
                    IconButton(
                        onClick = { OverlayStateHolder.toggleCollapse() },
                        modifier = Modifier.size(20.dp)
                    ) {
                        Icon(
                            imageVector = if (state.collapsed) Icons.Default.KeyboardArrowDown
                                         else Icons.Default.KeyboardArrowUp,
                            contentDescription = if (state.collapsed) "Expand" else "Collapse",
                            tint = mutedColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(20.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = mutedColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            // Content (collapsed hides this)
            AnimatedVisibility(
                visible = !state.collapsed,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                    when {
                        state.isLoading -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 8.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = accentColor,
                                    strokeWidth = 2.dp
                                )
                                Spacer(Modifier.width(8.dp))
                                Text("Generating...", fontSize = 13.sp, color = mutedColor)
                            }
                        }
                        state.errorMsg != null -> {
                            Text(
                                state.errorMsg,
                                fontSize = 12.sp,
                                color = Color(0xFFFF6B6B),
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                        else -> {
                            state.bullets.forEach { bullet ->
                                Row(
                                    modifier = Modifier.padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 6.dp, end = 8.dp)
                                            .size(5.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(accentColor)
                                    )
                                    Text(
                                        text = bullet,
                                        fontSize = state.textSize.sp,
                                        color = textColor,
                                        fontWeight = FontWeight.Normal,
                                        lineHeight = (state.textSize * 1.4f).sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
