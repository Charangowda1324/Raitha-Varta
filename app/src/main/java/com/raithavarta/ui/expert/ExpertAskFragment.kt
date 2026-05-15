package com.raithavarta.ui.expert

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.databinding.FragmentExpertAskBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File

@AndroidEntryPoint
class ExpertAskFragment : Fragment() {
    private var _binding: FragmentExpertAskBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpertAskViewModel by viewModels()
    
    private var latestTmpUri: Uri? = null

    private val galleryPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            Glide.with(this).load(uri).centerCrop().into(binding.leafPreview)
            viewModel.analyzeImage(UriPathResolver.resolve(requireContext(), uri))
        }
    }

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            latestTmpUri?.let { uri ->
                Glide.with(this).load(uri).centerCrop().into(binding.leafPreview)
                viewModel.analyzeImage(UriPathResolver.resolve(requireContext(), uri))
            }
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) takePhoto() else Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentExpertAskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.galleryButton.setOnClickListener { galleryPicker.launch("image/*") }
        binding.cameraButton.setOnClickListener {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                takePhoto()
            } else {
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
        binding.toolbar.setNavigationOnClickListener { requireActivity().finish() }
        viewLifecycleOwner.lifecycleScope.launch { viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) { viewModel.uiState.collect(::render) } }
    }

    private fun takePhoto() {
        val tmpFile = File.createTempFile("leaf_", ".jpg", requireContext().cacheDir).apply {
            createNewFile()
            deleteOnExit()
        }
        latestTmpUri = FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.fileprovider", tmpFile)
        cameraLauncher.launch(latestTmpUri!!)
    }

    private fun render(state: ExpertAskUiState) = with(binding) {
        when (state) {
            ExpertAskUiState.Idle -> { progress.visibility = View.GONE; resultText.text = getString(R.string.expert_placeholder) }
            ExpertAskUiState.Loading -> { progress.visibility = View.VISIBLE; resultText.text = getString(R.string.analyzing_leaf) }
            is ExpertAskUiState.Success -> { progress.visibility = View.GONE; resultText.text = state.message }
            is ExpertAskUiState.Error -> { progress.visibility = View.GONE; resultText.text = getString(R.string.error_with_message, state.message) }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
