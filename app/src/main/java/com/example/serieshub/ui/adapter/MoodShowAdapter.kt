package com.example.serieshub.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.serieshub.databinding.ItemShowHorizontalBinding
import com.example.serieshub.ui.model.ShowUiModel

/**
 * RecyclerView Adapter for a horizontal list of shows within a mood category.
 *
 * @property onShowClicked Callback invoked when a show is selected.
 */
class MoodShowAdapter(private val onShowClicked: (ShowUiModel) -> Unit) :
    ListAdapter<ShowUiModel, MoodShowAdapter.ShowViewHolder>(ShowDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShowViewHolder {
        val binding = ItemShowHorizontalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ShowViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ShowViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder for a show item in horizontal layout.
     * Displays the show's name and poster using Glide.
     */
    inner class ShowViewHolder(private val binding: ItemShowHorizontalBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onShowClicked(getItem(position))
            }
        }

        fun bind(show: ShowUiModel) {
            binding.tvShowName.text = show.name
            Glide.with(binding.root.context)
                .load(show.imageUrl)
                .into(binding.ivShowPoster)
        }
    }

    class ShowDiffCallback : DiffUtil.ItemCallback<ShowUiModel>() {
        override fun areItemsTheSame(oldItem: ShowUiModel, newItem: ShowUiModel) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ShowUiModel, newItem: ShowUiModel) = oldItem == newItem
    }
}