package com.raithavarta.ui.profile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.databinding.ActivityProfileBinding
import com.raithavarta.ui.BaseActivity
import com.raithavarta.ui.auth.LoginActivity
import com.raithavarta.ui.expert.UriPathResolver
import com.raithavarta.ui.saved.SavedTipsActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileActivity : BaseActivity() {
    private lateinit var binding: ActivityProfileBinding

    private val photoPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            val path = UriPathResolver.resolve(this, uri)
            preferenceManager.userPhoto = path
            loadProfileImage(path)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadUserData()
        setEditMode(false)

        binding.districtEdit.setOnClickListener { showDistrictPicker() }
        binding.editPhotoButton.setOnClickListener { photoPicker.launch("image/*") }
        binding.editProfileButton.setOnClickListener { setEditMode(true) }
        binding.saveProfileButton.setOnClickListener { saveUserData() }
        binding.savedTipsButton.setOnClickListener { startActivity(Intent(this, SavedTipsActivity::class.java)) }
        binding.logoutButton.setOnClickListener { logout() }
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setEditMode(isEditing: Boolean) {
        binding.nameEdit.isEnabled = isEditing
        binding.phoneEdit.isEnabled = isEditing
        binding.districtEdit.isEnabled = isEditing
        binding.villageEdit.isEnabled = isEditing
        binding.landSizeEdit.isEnabled = isEditing
        binding.primaryCropEdit.isEnabled = isEditing
        binding.experienceEdit.isEnabled = isEditing
        binding.editPhotoButton.visibility = if (isEditing) View.VISIBLE else View.GONE
        
        binding.editProfileButton.visibility = if (isEditing) View.GONE else View.VISIBLE
        binding.saveProfileButton.visibility = if (isEditing) View.VISIBLE else View.GONE
    }

    private fun loadUserData() {
        binding.nameEdit.setText(preferenceManager.userName)
        binding.phoneEdit.setText(preferenceManager.userPhone)
        binding.districtEdit.text = preferenceManager.district
        binding.villageEdit.setText(preferenceManager.village)
        binding.landSizeEdit.setText(preferenceManager.landSize)
        binding.primaryCropEdit.setText(preferenceManager.primaryCrop)
        binding.experienceEdit.setText(preferenceManager.experience)
        preferenceManager.userPhoto?.let { loadProfileImage(it) }
    }

    private fun saveUserData() {
        preferenceManager.userName = binding.nameEdit.text.toString()
        preferenceManager.userPhone = binding.phoneEdit.text.toString()
        preferenceManager.district = binding.districtEdit.text.toString()
        preferenceManager.village = binding.villageEdit.text.toString()
        preferenceManager.landSize = binding.landSizeEdit.text.toString()
        preferenceManager.primaryCrop = binding.primaryCropEdit.text.toString()
        preferenceManager.experience = binding.experienceEdit.text.toString()
        
        setEditMode(false)
        Toast.makeText(this, getString(R.string.saved), Toast.LENGTH_SHORT).show()
    }

    private fun logout() {
        preferenceManager.clearUserData()
        startActivity(Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        })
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
                binding.districtEdit.text = districts[which]
            }
            .show()
    }

    private fun loadProfileImage(path: String) {
        Glide.with(this)
            .load(path)
            .centerCrop()
            .into(binding.profileImage)
    }
}
