package com.raithavarta.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.raithavarta.data.local.entity.SuccessStory
import kotlinx.coroutines.flow.Flow

@Dao
interface SuccessStoryDao {
    @Query("SELECT * FROM success_stories ORDER BY id DESC") fun observeAll(): Flow<List<SuccessStory>>
    @Query("SELECT COUNT(*) FROM success_stories") suspend fun count(): Int
    @Query("DELETE FROM success_stories") suspend fun clearAll()
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(stories: List<SuccessStory>)
}
