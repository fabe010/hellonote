package com.hellonote.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "templates")
data class TemplateEntity(
    @PrimaryKey val id: String,
    val name: String,
    val bulletCount: Int,
    val focusHint: String,
    val accentColor: Long, // ARGB color int stored as Long
    val iconName: String,  // Material icon name string
    val isBuiltIn: Boolean,
    val createdAt: Long
)
