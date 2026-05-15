package com.raithavarta.ui.settings

import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.raithavarta.R
import com.raithavarta.databinding.ActivitySettingsBinding
import com.raithavarta.ui.BaseActivity
import com.raithavarta.ui.feedback.FeedbackActivity
import com.raithavarta.utils.PreferenceManager
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsActivity : BaseActivity() {
    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupUI()
    }

    private fun setupUI() {
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Language
        if (preferenceManager.language == PreferenceManager.LANG_KN) {
            binding.languageToggle.check(R.id.kannadaButton)
        } else {
            binding.languageToggle.check(R.id.englishButton)
        }

        binding.languageToggle.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                val newLang = if (checkedId == R.id.kannadaButton) PreferenceManager.LANG_KN else PreferenceManager.LANG_EN
                if (preferenceManager.language != newLang) {
                    preferenceManager.language = newLang
                    recreate()
                }
            }
        }

        // District
        binding.districtValue.text = preferenceManager.district
        binding.districtValue.setOnClickListener { showDistrictPicker() }

        // Notification Time
        binding.notificationTime.text = preferenceManager.notificationTime
        binding.notificationTime.setOnClickListener { showTimePicker() }

        // App Info
        binding.aboutButton.setOnClickListener { showAboutDialog() }
        binding.feedbackButton.setOnClickListener { startActivity(Intent(this, FeedbackActivity::class.java)) }
        binding.contactSupportButton.setOnClickListener { contactSupport() }
        binding.privacyPolicyButton.setOnClickListener {
            Toast.makeText(this, getString(R.string.privacy_policy), Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAboutDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.about_us)
            .setMessage(R.string.about_desc)
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    private fun contactSupport() {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.support_email)))
            putExtra(Intent.EXTRA_SUBJECT, "Support Request: Raitha-Varta")
        }
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDistrictPicker() {
        val districts = arrayOf(
            "Bagalkot", "Ballari", "Belagavi", "Bengaluru Rural", "Bengaluru Urban", 
            "Bidar", "Chamarajanagar", "Chikkaballapur", "Chikkamagaluru", "Chitradurga", 
            "Dakshina Kannada", "Davanagere", "Dharwad", "Gadag", "Hassan", 
            "Haveri", "Kalaburagi", "Kodagu", "Kolar", "Koppal", 
            "Mandya", "Mysuru", "Raichur", "Ramanagara", "Shivamogga", 
            "Tumakuru", "Udupi", "Uttara Kannada", "Vijayanagara", "Vijayapura", "Yadgir"
        )
        AlertDialog.Builder(this)
            .setTitle(R.string.district)
            .setItems(districts) { _, which ->
                preferenceManager.district = districts[which]
                binding.districtValue.text = districts[which]
            }
            .show()
    }

    private fun showTimePicker() {
        val current = preferenceManager.notificationTime.split(":", " ")
        val hour = current[0].toInt()
        val minute = current[1].toInt()
        
        TimePickerDialog(this, { _, h, m ->
            val amPm = if (h < 12) "AM" else "PM"
            val displayHour = if (h == 0) 12 else if (h > 12) h - 12 else h
            val time = String.format("%02d:%02d %s", displayHour, m, amPm)
            preferenceManager.notificationTime = time
            binding.notificationTime.text = time
        }, hour, minute, false).show()
    }
}
