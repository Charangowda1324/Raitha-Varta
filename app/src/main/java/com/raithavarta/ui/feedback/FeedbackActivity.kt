package com.raithavarta.ui.feedback

import android.os.Bundle
import android.widget.Toast
import com.raithavarta.databinding.ActivityFeedbackBinding
import com.raithavarta.ui.BaseActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FeedbackActivity : BaseActivity() {
    private lateinit var binding: ActivityFeedbackBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFeedbackBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.submitButton.setOnClickListener {
            val feedback = binding.feedbackInput.text.toString()
            if (feedback.isNotEmpty()) {
                Toast.makeText(this, "Feedback submitted. Thank you!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter your feedback", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
