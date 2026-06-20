package com.example.serieshub.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.serieshub.data.remote.model.ScheduleResponse
import com.example.serieshub.databinding.ItemScheduleBinding

/**
 * RecyclerView Adapter for the daily TV schedule.
 *
 * @property onEpisodeClicked Callback invoked when a schedule item (episode) is selected.
 */
class ScheduleAdapter(private val onEpisodeClicked: (ScheduleResponse) -> Unit) :
    ListAdapter<ScheduleResponse, ScheduleAdapter.ScheduleViewHolder>(ScheduleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleViewHolder {
        val binding = ItemScheduleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ScheduleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScheduleViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder for a schedule item.
     * Displays air time, show name, and episode identifiers (S#E#).
     */
    inner class ScheduleViewHolder(private val binding: ItemScheduleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onEpisodeClicked(getItem(position))
            }
        }

        fun bind(item: ScheduleResponse) {
            val context = binding.root.context
            binding.tvAirtime.text = item.airtime
            binding.tvShowName.text = item.show?.name ?: context.getString(com.example.serieshub.R.string.unknown_show)
            binding.tvEpisodeTitle.text = context.getString(
                com.example.serieshub.R.string.season_episode_format,
                item.season,
                item.number,
                item.name
            )
        }
    }

    class ScheduleDiffCallback : DiffUtil.ItemCallback<ScheduleResponse>() {
        override fun areItemsTheSame(oldItem: ScheduleResponse, newItem: ScheduleResponse) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ScheduleResponse, newItem: ScheduleResponse) = oldItem == newItem
    }
}