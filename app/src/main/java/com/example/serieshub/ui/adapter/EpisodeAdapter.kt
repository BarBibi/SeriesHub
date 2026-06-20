package com.example.serieshub.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.serieshub.data.remote.model.Episode
import com.example.serieshub.databinding.ItemEpisodeBinding

/**
 * RecyclerView Adapter for displaying a list of episodes for a TV show.
 *
 * @property onEpisodeClicked Callback invoked when an episode is selected.
 */
class EpisodeAdapter(private val onEpisodeClicked: (Episode) -> Unit) :
    ListAdapter<Episode, EpisodeAdapter.EpisodeViewHolder>(EpisodeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val binding = ItemEpisodeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EpisodeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder for episode items.
     * Displays season/episode number, title, and a sanitized summary.
     */
    inner class EpisodeViewHolder(private val binding: ItemEpisodeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onEpisodeClicked(getItem(position))
                }
            }
        }

        fun bind(episode: Episode) {
            val context = binding.root.context
            binding.tvEpisodeTitle.text = context.getString(
                com.example.serieshub.R.string.season_episode_format,
                episode.season,
                episode.number,
                episode.name
            )
            binding.tvEpisodeSummary.text = episode.summary?.replace(Regex("<.*?>"), "")
                ?: context.getString(com.example.serieshub.R.string.no_summary)
        }
    }

    class EpisodeDiffCallback : DiffUtil.ItemCallback<Episode>() {
        override fun areItemsTheSame(oldItem: Episode, newItem: Episode) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Episode, newItem: Episode) = oldItem == newItem
    }
}