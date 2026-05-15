package com.raithavarta.ui.flashcard

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.GestureDetector
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.data.local.entity.ActionType
import com.raithavarta.data.local.entity.SuccessStory
import com.raithavarta.data.local.entity.TipCard
import com.raithavarta.databinding.ItemFlashcardBinding
import com.raithavarta.domain.model.FlashFeedItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FlashCardAdapter(
    private val languageCode: String,
    private val onFavorite: (TipCard) -> Unit,
    private val onShare: (TipCard) -> Unit
) : ListAdapter<FlashFeedItem, FlashCardAdapter.FlashCardViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlashCardViewHolder =
        FlashCardViewHolder(ItemFlashcardBinding.inflate(LayoutInflater.from(parent.context), parent, false), languageCode, onFavorite, onShare)

    override fun onBindViewHolder(holder: FlashCardViewHolder, position: Int) = holder.bind(getItem(position))

    class FlashCardViewHolder(
        private val binding: ItemFlashcardBinding,
        private val languageCode: String,
        private val onFavorite: (TipCard) -> Unit,
        private val onShare: (TipCard) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        fun bind(item: FlashFeedItem) { when (item) { is FlashFeedItem.Tip -> bindTip(item.card); is FlashFeedItem.Story -> bindStory(item.story) } }

        private fun bindTip(card: TipCard) = with(binding) {
            storyBadge.visibility = View.GONE
            actionBadge.visibility = View.VISIBLE
            shareButton.visibility = View.VISIBLE
            favoriteButton.visibility = View.VISIBLE
            cropIcon.visibility = View.VISIBLE
            
            val isKannada = languageCode == "kn"
            titleText.text = if (isKannada) card.titleKn else card.titleEn
            descriptionText.text = if (isKannada) card.descriptionKn else card.descriptionEn

            actionBadge.text = actionLabel(card.actionType)
            dateText.text = dateFormat.format(Date(card.dateCreated))
            sourceText.text = card.sourceKVK
            
            val favIcon = if (card.isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
            favoriteButton.setIconResource(favIcon)
            
            Glide.with(cropImage).load(card.imageUrl).centerCrop().placeholder(R.color.primary_dark).into(cropImage)
            Glide.with(cropIcon).load(card.imageUrl).circleCrop().into(cropIcon)

            shareButton.setOnClickListener { onShare(card) }
            favoriteButton.setOnClickListener { 
                onFavorite(card)
                if (!card.isFavorite) playFavoriteAnimation()
            }
            val detector = GestureDetector(root.context, object : GestureDetector.SimpleOnGestureListener() {
                override fun onDoubleTap(e: MotionEvent): Boolean { 
                    if (!card.isFavorite) {
                        onFavorite(card)
                        playFavoriteAnimation()
                    }
                    return true 
                }
            })
            root.setOnTouchListener { _, event -> detector.onTouchEvent(event); true }
        }

        private fun bindStory(story: SuccessStory) = with(binding) {
            storyBadge.visibility = View.VISIBLE
            actionBadge.visibility = View.GONE
            shareButton.visibility = View.GONE
            favoriteButton.visibility = View.GONE
            cropIcon.visibility = View.GONE
            titleText.text = root.context.getString(R.string.success_story_title, story.farmerName)
            descriptionText.text = root.context.getString(R.string.success_story_body, story.village, story.yieldIncrease, story.story)
            dateText.text = story.cropType
            sourceText.text = root.context.getString(R.string.verified_by_kvk)
            
            Glide.with(cropImage).load(story.photoUrl).centerCrop().placeholder(R.color.primary_dark).into(cropImage)
            root.setOnTouchListener(null)
        }

        private fun playFavoriteAnimation() = with(binding.favoritePulse) {
            visibility = View.VISIBLE
            alpha = 0.9f
            scaleX = 0.5f
            scaleY = 0.5f
            AnimatorSet().apply {
                duration = 500
                playTogether(
                    ObjectAnimator.ofFloat(this@with, View.SCALE_X, 0.5f, 1.5f),
                    ObjectAnimator.ofFloat(this@with, View.SCALE_Y, 0.5f, 1.5f),
                    ObjectAnimator.ofFloat(this@with, View.ALPHA, 0.9f, 0f)
                )
                start()
            }
        }

        private fun actionLabel(actionType: ActionType): String = when (actionType) {
            ActionType.SPRAY -> itemView.context.getString(R.string.action_spray_today)
            ActionType.WEED -> itemView.context.getString(R.string.action_weed_now)
            ActionType.IRRIGATE -> itemView.context.getString(R.string.action_irrigate)
            ActionType.HARVEST -> itemView.context.getString(R.string.action_harvest)
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<FlashFeedItem>() {
        override fun areItemsTheSame(oldItem: FlashFeedItem, newItem: FlashFeedItem): Boolean = when {
            oldItem is FlashFeedItem.Tip && newItem is FlashFeedItem.Tip -> oldItem.card.id == newItem.card.id
            oldItem is FlashFeedItem.Story && newItem is FlashFeedItem.Story -> oldItem.story.id == newItem.story.id
            else -> false
        }
        override fun areContentsTheSame(oldItem: FlashFeedItem, newItem: FlashFeedItem): Boolean = oldItem == newItem
    }
}
