package com.raithavarta.data.repository

import com.raithavarta.data.local.dao.SuccessStoryDao
import com.raithavarta.data.local.dao.TipCardDao
import com.raithavarta.data.local.entity.SuccessStory
import com.raithavarta.data.local.entity.TipCard
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TipRepository @Inject constructor(private val tipCardDao: TipCardDao, private val successStoryDao: SuccessStoryDao) {
    fun observeTips(cropType: String): Flow<List<TipCard>> = if (cropType == CROP_ALL) tipCardDao.observeAll() else tipCardDao.observeByCrop(cropType)
    fun observeFavorites(): Flow<List<TipCard>> = tipCardDao.observeFavorites()
    fun observeSuccessStories(): Flow<List<SuccessStory>> = successStoryDao.observeAll()
    suspend fun setFavorite(cardId: Long, isFavorite: Boolean) = tipCardDao.updateFavorite(cardId, isFavorite)
    companion object { const val CROP_ALL = "All" }
}
