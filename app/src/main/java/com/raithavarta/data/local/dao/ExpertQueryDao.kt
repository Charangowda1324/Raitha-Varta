package com.raithavarta.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.raithavarta.data.local.entity.ExpertQuery
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpertQueryDao {
    @Query("SELECT * FROM expert_queries ORDER BY timestamp DESC") fun observeHistory(): Flow<List<ExpertQuery>>
    @Insert suspend fun insert(query: ExpertQuery): Long
}
