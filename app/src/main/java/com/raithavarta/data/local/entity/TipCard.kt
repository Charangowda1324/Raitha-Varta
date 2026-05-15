package com.raithavarta.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tip_cards")
data class TipCard(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cropType: String,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val actionType: ActionType,
    val imageUrl: String,
    val district: String,
    val sourceKVK: String,
    val dateCreated: Long,
    val isFavorite: Boolean = false
)
