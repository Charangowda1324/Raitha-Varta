package com.raithavarta.ui.flashcard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raithavarta.data.repository.TipRepository
import com.raithavarta.domain.model.FlashFeedItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class FlashCardViewModel @Inject constructor(private val tipRepository: TipRepository) : ViewModel() {
    val selectedCrop = MutableStateFlow(TipRepository.CROP_ALL)
    val feedItems = selectedCrop.flatMapLatest { crop ->
        combine(tipRepository.observeTips(crop), tipRepository.observeSuccessStories()) { tips, stories ->
            val tipItems = tips.map { FlashFeedItem.Tip(it) }
            val filteredStories = if (crop == TipRepository.CROP_ALL) stories else stories.filter { it.cropType == crop }
            
            if (filteredStories.isNotEmpty()) {
                tipItems.take(3) + FlashFeedItem.Story(filteredStories.first()) + tipItems.drop(3)
            } else {
                tipItems
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun chooseCrop(cropType: String) { selectedCrop.value = cropType }
    fun toggleFavorite(cardId: Long, isFavorite: Boolean) { viewModelScope.launch { tipRepository.setFavorite(cardId, isFavorite) } }
}
