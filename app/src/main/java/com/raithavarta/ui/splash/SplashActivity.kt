package com.raithavarta.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.raithavarta.databinding.ActivitySplashBinding
import com.raithavarta.ui.BaseActivity
import com.raithavarta.ui.auth.LoginActivity
import com.raithavarta.ui.flashcard.FlashCardActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : BaseActivity() {
    private lateinit var binding: ActivitySplashBinding
    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        lifecycleScope.launch {
            // Prepare Room content while keeping the splash below one second for returning users.
            viewModel.prepareOfflineContent()
            delay(1000)
            if (preferenceManager.isLoggedIn) {
                startActivity(Intent(this@SplashActivity, FlashCardActivity::class.java))
            } else {
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
            }
            finish()
        }
    }
}
