package com.raithavarta.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "success_stories")
data class SuccessStory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val farmerName: String,
    val village: String,
    val cropType: String,
    val story: String,
    val photoUrl: String,
    val yieldIncrease: Int
)
