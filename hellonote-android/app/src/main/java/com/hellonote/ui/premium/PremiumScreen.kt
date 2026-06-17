package com.hellonote.ui.premium

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hellonote.ui.theme.*

@Composable
fun PremiumScreen(
    isPremium: Boolean,
    onPurchase: () -> Unit,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0D0D1A), Color(0xFF1A0D2E))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Crown hero
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Primary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text("👑", fontSize = 48.sp)
            }
            Spacer(Modifier.height(24.dp))

            Text(
                "HelloNote Premium",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "$2.99 once. Yours forever.",
                fontSize = 16.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))

            // Feature list
            val features = listOf(
                "Unlimited summaries",
                "Custom templates",
                "Full history"
            )
            features.forEach { feature ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = Secondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(feature, fontSize = 16.sp, color = TextPrimary, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(Modifier.height(24.dp))

            // Free vs Premium comparison
            ComparisonTable()

            Spacer(Modifier.weight(1f))

            // CTA Button
            if (!isPremium) {
                Button(
                    onClick = onPurchase,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(
                        "Unlock for \$2.99",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "One-time purchase. No subscription.",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            } else {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Secondary.copy(alpha = 0.15f))
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = Secondary, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Premium Active", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Secondary)
                }
            }

            Spacer(Modifier.height(12.dp))
            TextButton(onClick = onDismiss) {
                Text("Maybe later", color = TextSecondary, fontSize = 14.sp)
            }
        }
    }
}

@Composable
private fun ComparisonTable() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(12.dp))
    ) {
        // Free column
        Column(
            modifier = Modifier.weight(1f).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Free", fontSize = 13.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Icon(Icons.Default.Description, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(22.dp))
            Spacer(Modifier.height(8.dp))
            Icon(Icons.Default.Block, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(22.dp))
            Spacer(Modifier.height(8.dp))
            Icon(Icons.Default.Block, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(22.dp))
        }

        // Divider
        Box(modifier = Modifier.width(1.dp).height(120.dp).background(Border).align(Alignment.CenterVertically))

        // Premium column
        Column(
            modifier = Modifier.weight(1f).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Premium", fontSize = 13.sp, color = Primary, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("👑", fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            Icon(Icons.Default.Edit, contentDescription = null, tint = Primary, modifier = Modifier.size(22.dp))
            Spacer(Modifier.height(8.dp))
            Icon(Icons.Default.History, contentDescription = null, tint = Primary, modifier = Modifier.size(22.dp))
        }
    }
}
