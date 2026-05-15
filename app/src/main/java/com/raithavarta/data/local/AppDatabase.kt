package com.raithavarta.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.raithavarta.data.local.dao.ExpertQueryDao
import com.raithavarta.data.local.dao.SuccessStoryDao
import com.raithavarta.data.local.dao.TipCardDao
import com.raithavarta.data.local.entity.ExpertQuery
import com.raithavarta.data.local.entity.SuccessStory
import com.raithavarta.data.local.entity.TipCard

@Database(entities = [TipCard::class, SuccessStory::class, ExpertQuery::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tipCardDao(): TipCardDao
    abstract fun successStoryDao(): SuccessStoryDao
    abstract fun expertQueryDao(): ExpertQueryDao
}
