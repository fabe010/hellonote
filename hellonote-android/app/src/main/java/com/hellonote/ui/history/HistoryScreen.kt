package com.hellonote.ui.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hellonote.data.SummaryEntity
import com.hellonote.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(
    summaries: List<SummaryEntity>,
    isPremium: Boolean,
    onDelete: (String) -> Unit,
    onShowPremium: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Text(
            "History",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 8.dp)
        )

        if (!isPremium) {
            PremiumHistoryGate(onShowPremium = onShowPremium)
        } else if (summaries.isEmpty()) {
            EmptyHistory()
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(summaries, key = { it.id }) { summary ->
                    SummaryCard(summary = summary, onDelete = { onDelete(summary.id) })
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(summary: SummaryEntity, onDelete: () -> Unit) {
    val bullets = summary.bulletsJson.split("|").filter { it.isNotBlank() }
    val dateStr = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault())
        .format(Date(summary.createdAt))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(dateStr, fontSize = 12.sp, color = TextSecondary)
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (summary.usedCloudAi) {
                    Text("☁ cloud", fontSize = 11.sp, color = TextSecondary, modifier = Modifier.padding(end = 8.dp))
                }
                IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = TextSecondary, modifier = Modifier.size(16.dp))
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        bullets.forEach { bullet ->
            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                Box(
                    modifier = Modifier
                        .padding(top = 6.dp, end = 8.dp)
                        .size(5.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Primary)
                )
                Text(bullet, fontSize = 14.sp, color = TextPrimary, lineHeight = 20.sp)
            }
        }
    }
}

@Composable
private fun PremiumHistoryGate(onShowPremium: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Lock, contentDescription = null, tint = Primary, modifier = Modifier.size(48.dp))
        Spacer(Modifier.height(16.dp))
        Text("History is Premium", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        Text("Save and review all past summaries with Premium.", fontSize = 15.sp, color = TextSecondary)
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onShowPremium,
            colors = ButtonDefaults.buttonColors(containerColor = Primary),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth(0.7f).height(48.dp)
        ) {
            Text("Unlock Premium", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun EmptyHistory() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("📋", fontSize = 40.sp)
            Spacer(Modifier.height(12.dp))
            Text("No summaries yet", fontSize = 18.sp, color = TextSecondary)
            Spacer(Modifier.height(4.dp))
            Text("Copy text before a call to get started", fontSize = 14.sp, color = TextSecondary)
        }
    }
}
