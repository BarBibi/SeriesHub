package com.example.serieshub.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.serieshub.databinding.ItemMoodCategoryBinding
import com.example.serieshub.ui.model.MoodCategory
import com.example.serieshub.ui.model.ShowUiModel

/**
 * RecyclerView Adapter for a list of mood categories.
 *
 * Each category (item) contains a horizontal RecyclerView of shows, managed
 * by a nested [MoodShowAdapter].
 *
 * @property onShowClicked Callback passed down to [MoodShowAdapter] to handle show selection.
 */
class MoodCategoryAdapter(private val onShowClicked: (ShowUiModel) -> Unit) :
    ListAdapter<MoodCategory, MoodCategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemMoodCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder for a mood category.
     * Manages a title and a horizontal RecyclerView of shows.
     */
    inner class CategoryViewHolder(private val binding: ItemMoodCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val showAdapter = MoodShowAdapter(onShowClicked)

        init {
            binding.rvCategoryShows.adapter = showAdapter
        }

        fun bind(category: MoodCategory) {
            binding.tvCategoryTitle.text = binding.root.context.getString(category.titleResId)
            showAdapter.submitList(category.shows)
        }
    }

    class CategoryDiffCallback : DiffUtil.ItemCallback<MoodCategory>() {
        override fun areItemsTheSame(oldItem: MoodCategory, newItem: MoodCategory) = oldItem.titleResId == newItem.titleResId
        override fun areContentsTheSame(oldItem: MoodCategory, newItem: MoodCategory) = oldItem == newItem
    }
}