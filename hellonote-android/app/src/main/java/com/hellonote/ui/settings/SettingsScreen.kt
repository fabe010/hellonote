package com.hellonote.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hellonote.ui.theme.*

@Composable
fun SettingsScreen(
    isPremium: Boolean,
    serviceEnabled: Boolean,
    onToggleService: (Boolean) -> Unit,
    onOpenOverlayCustomization: () -> Unit,
    onShowPremium: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Text("Settings", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(20.dp))

        // Service toggle
        SectionHeader("Service")
        SettingsToggleRow(
            icon = Icons.Default.Notifications,
            title = "Background Monitoring",
            subtitle = "Monitor clipboard for new text",
            checked = serviceEnabled,
            onCheckedChange = onToggleService
        )
        Spacer(Modifier.height(16.dp))

        // Overlay
        SectionHeader("Overlay")
        SettingsActionRow(
            icon = Icons.Default.Layers,
            title = "Customize Overlay",
            subtitle = "Opacity, text size, position, theme",
            onClick = onOpenOverlayCustomization
        )
        Spacer(Modifier.height(16.dp))

        // Premium
        SectionHeader("Premium")
        PremiumStatusRow(isPremium = isPremium, onClick = if (!isPremium) onShowPremium else {{}})
        Spacer(Modifier.height(16.dp))

        // About
        SectionHeader("About")
        SettingsActionRow(
            icon = Icons.Default.PrivacyTip,
            title = "Privacy Policy",
            subtitle = "How HelloNote handles your data",
            onClick = onOpenPrivacyPolicy
        )
        SettingsInfoRow(icon = Icons.Default.Info, title = "Version", value = "1.0.0")
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text.uppercase(),
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = Primary,
        letterSpacing = 2.sp,
        modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
    )
}

@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = TextSecondary)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Primary)
        )
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = TextSecondary)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun SettingsInfoRow(icon: ImageVector, title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(14.dp))
        Text(title, fontSize = 15.sp, color = TextPrimary, modifier = Modifier.weight(1f))
        Text(value, fontSize = 13.sp, color = TextSecondary)
    }
}

@Composable
private fun PremiumStatusRow(isPremium: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isPremium) Primary.copy(alpha = 0.15f) else Surface)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("👑", fontSize = 20.sp)
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                if (isPremium) "Premium Active" else "Upgrade to Premium",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = if (isPremium) Primary else TextPrimary
            )
            Text(
                if (isPremium) "Unlimited summaries · Custom templates" else "Unlock for \$2.99 — one time",
                fontSize = 12.sp,
                color = TextSecondary
            )
        }
        if (!isPremium) {
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Primary, modifier = Modifier.size(18.dp))
        }
    }
}
