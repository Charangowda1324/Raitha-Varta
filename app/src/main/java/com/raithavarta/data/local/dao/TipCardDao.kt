package com.raithavarta.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.raithavarta.data.local.entity.TipCard
import kotlinx.coroutines.flow.Flow

@Dao
interface TipCardDao {
    @Query("SELECT * FROM tip_cards ORDER BY dateCreated DESC") fun observeAll(): Flow<List<TipCard>>
    @Query("SELECT * FROM tip_cards WHERE cropType = :cropType ORDER BY dateCreated DESC") fun observeByCrop(cropType: String): Flow<List<TipCard>>
    @Query("SELECT * FROM tip_cards WHERE isFavorite = 1 ORDER BY dateCreated DESC") fun observeFavorites(): Flow<List<TipCard>>
    @Query("SELECT * FROM tip_cards ORDER BY dateCreated DESC LIMIT 1") suspend fun getLatest(): TipCard?
    @Query("UPDATE tip_cards SET isFavorite = :isFavorite WHERE id = :id") suspend fun updateFavorite(id: Long, isFavorite: Boolean)
    @Query("SELECT COUNT(*) FROM tip_cards") suspend fun count(): Int
    @Query("DELETE FROM tip_cards") suspend fun clearAll()
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(cards: List<TipCard>)
}
