package com.raithavarta.ui.auth

import android.os.Bundle
import android.widget.Toast
import com.raithavarta.R
import com.raithavarta.databinding.ActivitySignupBinding
import com.raithavarta.ui.BaseActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignUpActivity : BaseActivity() {
    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.signupButton.setOnClickListener {
            val name = binding.nameInput.text.toString()
            val phone = binding.phoneInput.text.toString()
            val password = binding.passwordInput.text.toString()

            if (name.isNotEmpty() && phone.length >= 10 && password.isNotEmpty()) {
                preferenceManager.clearUserData() // Clear all previous user data
                preferenceManager.userName = name
                preferenceManager.userPhone = phone
                Toast.makeText(this, getString(R.string.account_created), Toast.LENGTH_SHORT).show()
                finish() // Goes back to LoginActivity
            } else {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
            }
        }

        binding.loginLink.setOnClickListener {
            finish()
        }
    }
}
