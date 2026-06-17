package com.hellonote.ui.templates

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.hellonote.data.TemplateEntity
import com.hellonote.ui.theme.*

@Composable
fun TemplatesScreen(
    templates: List<TemplateEntity>,
    activeTemplateId: String,
    isPremium: Boolean,
    onSelectTemplate: (String) -> Unit,
    onCreateCustom: () -> Unit,
    onDeleteCustom: (String) -> Unit,
    onShowPremium: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // Top bar
        Text(
            "Templates",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 8.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(templates, key = { it.id }) { template ->
                TemplateCard(
                    template = template,
                    isActive = template.id == activeTemplateId,
                    onClick = { onSelectTemplate(template.id) },
                    onDelete = if (!template.isBuiltIn) {{ onDeleteCustom(template.id) }} else null
                )
            }

            item {
                CreateCustomCard(
                    isPremium = isPremium,
                    onClick = if (isPremium) onCreateCustom else onShowPremium
                )
            }
        }
    }
}

@Composable
private fun TemplateCard(
    template: TemplateEntity,
    isActive: Boolean,
    onClick: () -> Unit,
    onDelete: (() -> Unit)?
) {
    val accentColor = Color(template.accentColor)
    val icon = iconForName(template.iconName)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .border(
                width = if (isActive) 1.dp else 0.dp,
                color = if (isActive) Primary else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Left color accent border
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(72.dp)
                    .background(accentColor)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        template.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        template.focusHint
                            .split(",")
                            .take(4)
                            .joinToString(" · ") { it.trim().replaceFirstChar { c -> c.uppercase() } },
                        fontSize = 13.sp,
                        color = TextSecondary,
                        maxLines = 1
                    )
                }
                if (isActive) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Active",
                        tint = Primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                if (onDelete != null) {
                    Spacer(Modifier.width(8.dp))
                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = TextSecondary, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun CreateCustomCard(isPremium: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Transparent)
            .border(1.5.dp, Border, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("+ ", fontSize = 18.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
            if (!isPremium) {
                Text("👑 ", fontSize = 16.sp)
            }
            Text("Create custom template", fontSize = 15.sp, color = TextSecondary)
        }
    }
}

private fun iconForName(name: String): ImageVector = when (name) {
    "Groups" -> Icons.Default.Groups
    "Code" -> Icons.Default.Code
    "Email" -> Icons.Default.Email
    else -> Icons.Default.Description
}
