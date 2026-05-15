package com.raithavarta.domain.model

import com.raithavarta.data.local.entity.SuccessStory
import com.raithavarta.data.local.entity.TipCard

sealed class FlashFeedItem {
    data class Tip(val card: TipCard) : FlashFeedItem()
    data class Story(val story: SuccessStory) : FlashFeedItem()
}
