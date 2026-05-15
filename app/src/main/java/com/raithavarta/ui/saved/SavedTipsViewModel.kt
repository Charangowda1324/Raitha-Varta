package com.raithavarta.ui.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raithavarta.data.repository.TipRepository
import com.raithavarta.domain.model.FlashFeedItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedTipsViewModel @Inject constructor(private val tipRepository: TipRepository) : ViewModel() {
    val savedItems = tipRepository.observeFavorites()
        .map { tips -> tips.map { FlashFeedItem.Tip(it) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun toggleFavorite(cardId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            tipRepository.setFavorite(cardId, isFavorite)
        }
    }
}
