package com.example.serieshub.ui.episode

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.serieshub.databinding.FragmentEpisodeDetailsBinding
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Success
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment that displays detailed information about a specific TV show episode.
 *
 * Shows the episode name, season/number info, summary, and an original image if available.
 */
@AndroidEntryPoint
class EpisodeDetailsFragment : Fragment() {

    private var _binding: FragmentEpisodeDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: EpisodeDetailsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEpisodeDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.episodeDetails.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Success -> {
                    resource.status.data?.let { episode ->
                        binding.tvEpisodeName.text = episode.name
                        binding.tvSeasonInfo.text = getString(
                            com.example.serieshub.R.string.season_episode_info,
                            episode.season,
                            episode.number
                        )
                        binding.tvEpisodeSummary.text = episode.summary?.replace(Regex("<.*?>"), "")

                        Glide.with(this)
                            .load(episode.image?.original ?: episode.image?.medium)
                            .into(binding.ivEpisodeImage)
                    }
                }
                is Error -> {
                    Toast.makeText(requireContext(), resource.status.message, Toast.LENGTH_SHORT).show()
                }
                else -> {}
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}