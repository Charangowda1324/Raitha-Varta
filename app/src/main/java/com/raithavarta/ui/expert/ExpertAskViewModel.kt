package com.raithavarta.ui.expert

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raithavarta.data.repository.GeminiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpertAskViewModel @Inject constructor(private val geminiRepository: GeminiRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<ExpertAskUiState>(ExpertAskUiState.Idle)
    val uiState: StateFlow<ExpertAskUiState> = _uiState.asStateFlow()
    fun analyzeImage(imagePath: String) {
        viewModelScope.launch {
            _uiState.value = ExpertAskUiState.Loading
            _uiState.value = geminiRepository.analyzeLeafDisease(imagePath).fold(ExpertAskUiState::Success) { ExpertAskUiState.Error(it.message ?: "Unable to analyze image.") }
        }
    }
}

sealed class ExpertAskUiState {
    data object Idle : ExpertAskUiState()
    data object Loading : ExpertAskUiState()
    data class Success(val message: String) : ExpertAskUiState()
    data class Error(val message: String) : ExpertAskUiState()
}
