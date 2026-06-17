package com.hellonote.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hellonote.ui.theme.*

@Composable
fun OverlayCustomizationScreen(
    alpha: Float,
    textSize: Float,
    position: String,
    themeDark: Boolean,
    onApply: (alpha: Float, textSize: Float, position: String, dark: Boolean) -> Unit
) {
    var localAlpha by remember { mutableFloatStateOf(alpha) }
    var localTextSize by remember { mutableFloatStateOf(textSize) }
    var localPosition by remember { mutableStateOf(position) }
    var localDark by remember { mutableStateOf(themeDark) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Text("Overlay Customization", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(20.dp))

        // Preview box
        SectionLabel("Preview")
        Spacer(Modifier.height(8.dp))
        PreviewBox(alpha = localAlpha, textSize = localTextSize, dark = localDark)
        Spacer(Modifier.height(24.dp))

        // Opacity slider
        SectionLabel("Opacity")
        Slider(
            value = localAlpha,
            onValueChange = { localAlpha = it },
            valueRange = 0.2f..0.9f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(thumbColor = Primary, activeTrackColor = Primary)
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("20%", fontSize = 12.sp, color = TextSecondary)
            Text("${(localAlpha * 100).toInt()}%", fontSize = 12.sp, color = Primary)
            Text("90%", fontSize = 12.sp, color = TextSecondary)
        }
        Spacer(Modifier.height(20.dp))

        // Text size slider
        SectionLabel("Text size")
        Slider(
            value = localTextSize,
            onValueChange = { localTextSize = it },
            valueRange = 11f..18f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(thumbColor = Primary, activeTrackColor = Primary)
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("A", fontSize = 11.sp, color = TextSecondary)
            Text("${localTextSize.toInt()}sp", fontSize = 12.sp, color = Primary)
            Text("A", fontSize = 18.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(20.dp))

        // Position
        SectionLabel("Position")
        Spacer(Modifier.height(8.dp))
        SegmentedControl(
            options = listOf("Top-Left", "Top-Right", "Bottom"),
            selected = localPosition,
            onSelect = { localPosition = it }
        )
        Spacer(Modifier.height(20.dp))

        // Theme
        SectionLabel("Theme")
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = localDark,
                onCheckedChange = { localDark = it },
                colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Primary)
            )
            Spacer(Modifier.width(12.dp))
            Text(if (localDark) "Dark" else "Light", color = TextPrimary, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(32.dp))

        // Apply
        Button(
            onClick = { onApply(localAlpha, localTextSize, localPosition, localDark) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary),
            shape = RoundedCornerShape(28.dp)
        ) {
            Text("Apply", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun PreviewBox(alpha: Float, textSize: Float, dark: Boolean) {
    val bgColor = if (dark) Color(0xFF1A1A2E).copy(alpha = alpha) else Color(0xFFF0F0FF).copy(alpha = alpha)
    val textColor = if (dark) Color.White else Color(0xFF0D0D1A)
    val demoLines = listOf("Action item from brief", "Decision needed by Friday", "Key stakeholder concerns")

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .clip(RoundedCornerShape(12.dp))
                .background(bgColor)
                .border(1.dp, Primary.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Column {
                demoLines.forEach { line ->
                    Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                        Box(Modifier.padding(top = 5.dp, end = 6.dp).size(4.dp).clip(RoundedCornerShape(50)).background(Primary))
                        Text(line, fontSize = textSize.sp, color = textColor, lineHeight = (textSize * 1.4f).sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun SegmentedControl(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(28.dp))
            .padding(4.dp)
    ) {
        options.forEach { option ->
            val isSelected = option == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(if (isSelected) Primary else Color.Transparent)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    option,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) Color.White else TextSecondary
                )
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
}
