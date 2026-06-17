package com.hellonote.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "summaries")
data class SummaryEntity(
    @PrimaryKey val id: String,
    val originalText: String,
    val bulletsJson: String, // JSON array: ["bullet1","bullet2",...]
    val templateId: String,
    val usedCloudAi: Boolean,
    val createdAt: Long
)
