package com.raithavarta.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import com.raithavarta.databinding.ActivityLoginBinding
import com.raithavarta.ui.BaseActivity
import com.raithavarta.ui.flashcard.FlashCardActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : BaseActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginButton.setOnClickListener {
            val phone = binding.phoneInput.text.toString()
            if (phone.length >= 10) {
                preferenceManager.isLoggedIn = true
                preferenceManager.userPhone = phone
                startActivity(Intent(this, FlashCardActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Please enter valid phone number", Toast.LENGTH_SHORT).show()
            }
        }

        binding.signupLink.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}
