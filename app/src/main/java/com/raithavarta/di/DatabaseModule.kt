package com.raithavarta.di

import android.content.Context
import androidx.room.Room
import com.raithavarta.data.local.AppDatabase
import com.raithavarta.data.local.dao.ExpertQueryDao
import com.raithavarta.data.local.dao.SuccessStoryDao
import com.raithavarta.data.local.dao.TipCardDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "raitha_varta.db").fallbackToDestructiveMigration().build()
    @Provides fun provideTipCardDao(database: AppDatabase): TipCardDao = database.tipCardDao()
    @Provides fun provideSuccessStoryDao(database: AppDatabase): SuccessStoryDao = database.successStoryDao()
    @Provides fun provideExpertQueryDao(database: AppDatabase): ExpertQueryDao = database.expertQueryDao()
}
