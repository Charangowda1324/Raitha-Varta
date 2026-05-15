package com.raithavarta.ui.flashcard

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.google.android.material.chip.Chip
import com.raithavarta.R
import com.raithavarta.data.repository.TipRepository
import com.raithavarta.databinding.ActivityFlashCardBinding
import com.raithavarta.ui.BaseActivity
import com.raithavarta.ui.expert.ExpertAskActivity
import com.raithavarta.ui.profile.ProfileActivity
import com.raithavarta.ui.saved.SavedTipsActivity
import com.raithavarta.ui.settings.SettingsActivity
import com.raithavarta.utils.PreferenceManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FlashCardActivity : BaseActivity() {
    private lateinit var binding: ActivityFlashCardBinding
    private val viewModel: FlashCardViewModel by viewModels()
    private val adapter by lazy {
        FlashCardAdapter(
            languageCode = preferenceManager.language,
            onFavorite = { card -> viewModel.toggleFavorite(card.id, !card.isFavorite) },
            onShare = { card ->
                val isKn = preferenceManager.language == "kn"
                val title = if (isKn) card.titleKn else card.titleEn
                val desc = if (isKn) card.descriptionKn else card.descriptionEn
                val shareText = "$title\n$desc\n- ${card.sourceKVK}"
                startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }, getString(R.string.share_tip)))
            }
        )
    }

    private val smsPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) sendSmsAlert() else Toast.makeText(this, "SMS permission denied", Toast.LENGTH_SHORT).show()
    }

    private var currentLanguage: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentLanguage = preferenceManager.language
        binding = ActivityFlashCardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.flashPager.adapter = adapter
        binding.flashPager.orientation = ViewPager2.ORIENTATION_VERTICAL
        setupCropChips()
        binding.askExpertButton.setOnClickListener { startActivity(Intent(this, ExpertAskActivity::class.java)) }
        binding.settingsButton.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
        binding.profileButton.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        binding.notificationButton.setOnClickListener { checkSmsPermission() }
        
        loadProfilePhoto()

        lifecycleScope.launch { 
            repeatOnLifecycle(Lifecycle.State.STARTED) { 
                viewModel.feedItems.collect { list ->
                    adapter.submitList(list) {
                        // Scroll to top when list changes (e.g. filter applied)
                        binding.flashPager.setCurrentItem(0, false)
                    }
                } 
            } 
        }
    }

    private fun loadProfilePhoto() {
        preferenceManager.userPhoto?.let { path ->
            Glide.with(this)
                .load(path)
                .circleCrop()
                .into(binding.profileButton)
        }
    }

    private fun checkSmsPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED) {
            sendSmsAlert()
        } else {
            smsPermissionLauncher.launch(Manifest.permission.SEND_SMS)
        }
    }

    private fun sendSmsAlert() {
        val phone = preferenceManager.userPhone
        if (phone.isEmpty()) {
            Toast.makeText(this, "No registered phone number", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            val smsManager = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                this.getSystemService(SmsManager::class.java)
            } else {
                @Suppress("DEPRECATION")
                SmsManager.getDefault()
            }
            val message = getString(R.string.sms_body, preferenceManager.district)
            smsManager.sendTextMessage(phone, null, message, null, null)
            Toast.makeText(this, getString(R.string.sms_sent), Toast.LENGTH_SHORT).show()
        } catch (_: Exception) {
            Toast.makeText(this, getString(R.string.sms_failed), Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (currentLanguage != preferenceManager.language) {
            recreate()
        } else {
            loadProfilePhoto()
        }
    }

    private fun setupCropChips() {
        val crops = listOf(
            getString(R.string.crop_all) to TipRepository.CROP_ALL,
            getString(R.string.crop_paddy) to "Paddy",
            getString(R.string.crop_sugarcane) to "Sugarcane",
            getString(R.string.crop_maize) to "Maize",
            getString(R.string.crop_ragi) to "Ragi",
            getString(R.string.crop_coffee) to "Coffee",
            getString(R.string.crop_areca) to "Areca Nut",
            getString(R.string.crop_coconut) to "Coconut",
            getString(R.string.crop_tomato) to "Tomato",
            getString(R.string.crop_cotton) to "Cotton"
        )

        binding.cropChipGroup.removeAllViews()
        crops.forEachIndexed { index, (label, value) ->
            val chip = Chip(this).apply {
                id = View.generateViewId()
                text = label
                isCheckable = true
                isChecked = index == 0
                tag = value
                // Increase touch target size
                minHeight = resources.getDimensionPixelSize(R.dimen.touch_target)
            }
            binding.cropChipGroup.addView(chip)
        }

        binding.cropChipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            val checkedId = checkedIds.firstOrNull()
            if (checkedId != null) {
                val value = group.findViewById<Chip>(checkedId).tag as String
                viewModel.chooseCrop(value)
            } else {
                // If nothing checked, default back to ALL to avoid empty screen
                viewModel.chooseCrop(TipRepository.CROP_ALL)
                group.check(group.getChildAt(0).id)
            }
        }
    }
}
