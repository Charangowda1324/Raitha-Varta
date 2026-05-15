package com.raithavarta.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expert_queries")
data class ExpertQuery(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val imagePath: String,
    val aiResponse: String,
    val timestamp: Long
)
