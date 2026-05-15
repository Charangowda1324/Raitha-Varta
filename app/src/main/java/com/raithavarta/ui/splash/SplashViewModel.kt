package com.raithavarta.ui.splash

import androidx.lifecycle.ViewModel
import com.raithavarta.data.local.DatabaseSeeder
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val databaseSeeder: DatabaseSeeder) : ViewModel() {
    suspend fun prepareOfflineContent() = databaseSeeder.seedIfEmpty()
}
