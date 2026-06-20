package com.example.serieshub.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.serieshub.R
import com.example.serieshub.databinding.ItemShowBinding
import com.example.serieshub.ui.model.ShowUiModel

/**
 * RecyclerView Adapter for a standard list of TV shows (used in Search and Favorites).
 *
 * Supports displaying show metadata, toggling favorite status, and handling clicks.
 *
 * @property onShowClicked Callback invoked when a show item is selected.
 * @property onFavoriteClicked Callback invoked when the favorite (star) button is toggled.
 */
class SeriesAdapter(
    private val onShowClicked: (ShowUiModel) -> Unit,
    private val onFavoriteClicked: (ShowUiModel) -> Unit
) : ListAdapter<ShowUiModel, SeriesAdapter.ShowViewHolder>(ShowDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShowViewHolder {
        val binding = ItemShowBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ShowViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ShowViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder for a standard show item.
     * Displays title, sanitized summary, favorite state, and poster image.
     */
    inner class ShowViewHolder(private val binding: ItemShowBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onShowClicked(getItem(position))
                }
            }

            binding.btnFavorite.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onFavoriteClicked(getItem(position))
                }
            }
        }

        fun bind(show: ShowUiModel) {
            val context = binding.root.context
            binding.tvShowName.text = show.name

            // Basic HTML stripping for the summary (TVMaze API returns HTML tags in summary)
            binding.tvShowSummary.text = show.summary?.replace(Regex("<.*?>"), "") 
                ?: context.getString(R.string.no_summary)

            // Set favorite icon state
            val favoriteIcon = if (show.isFavorite) {
                android.R.drawable.btn_star_big_on
            } else {
                android.R.drawable.btn_star_big_off
            }
            binding.btnFavorite.setImageResource(favoriteIcon)

            // Load image with Glide
            Glide.with(binding.root.context)
                .load(show.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(binding.ivShowPoster)
        }
    }

    class ShowDiffCallback : DiffUtil.ItemCallback<ShowUiModel>() {
        override fun areItemsTheSame(oldItem: ShowUiModel, newItem: ShowUiModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ShowUiModel, newItem: ShowUiModel): Boolean {
            return oldItem == newItem
        }
    }
}