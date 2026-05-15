package com.raithavarta.ui.saved

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.data.local.entity.TipCard
import com.raithavarta.databinding.ItemSavedTipBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SavedTipsAdapter(
    private val languageCode: String,
    private val onRemove: (TipCard) -> Unit,
    private val onClick: (TipCard) -> Unit
) : ListAdapter<TipCard, SavedTipsAdapter.SavedViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SavedViewHolder {
        return SavedViewHolder(
            ItemSavedTipBinding.inflate(LayoutInflater.from(parent.context), parent, false),
            languageCode,
            onRemove,
            onClick
        )
    }

    override fun onBindViewHolder(holder: SavedViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SavedViewHolder(
        private val binding: ItemSavedTipBinding,
        private val languageCode: String,
        private val onRemove: (TipCard) -> Unit,
        private val onClick: (TipCard) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        fun bind(card: TipCard) = with(binding) {
            val isKn = languageCode == "kn"
            tipTitle.text = if (isKn) card.titleKn else card.titleEn
            tipCrop.text = card.cropType
            tipDate.text = dateFormat.format(Date(card.dateCreated))
            
            Glide.with(tipImage).load(card.imageUrl).centerCrop().into(tipImage)
            
            removeButton.setOnClickListener { onRemove(card) }
            root.setOnClickListener { onClick(card) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<TipCard>() {
        override fun areItemsTheSame(oldItem: TipCard, newItem: TipCard): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TipCard, newItem: TipCard): Boolean = oldItem == newItem
    }
}
