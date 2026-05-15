package com.raithavarta.ui.saved

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.raithavarta.databinding.ActivitySavedTipsBinding
import com.raithavarta.domain.model.FlashFeedItem
import com.raithavarta.ui.BaseActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SavedTipsActivity : BaseActivity() {
    private lateinit var binding: ActivitySavedTipsBinding
    private val viewModel: SavedTipsViewModel by viewModels()
    private val adapter by lazy {
        SavedTipsAdapter(
            languageCode = preferenceManager.language,
            onRemove = { card -> viewModel.toggleFavorite(card.id, false) },
            onClick = { /* Could open a detail view or scroll main viewPager to this item */ }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedTipsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeData()
    }

    private fun setupUI() {
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.savedRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.savedRecyclerView.adapter = adapter
    }

    private fun observeData() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.savedItems.collect { items ->
                    val cards = items.mapNotNull { (it as? FlashFeedItem.Tip)?.card }
                    adapter.submitList(cards)
                    binding.emptyState.visibility = if (cards.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        }
    }
}
