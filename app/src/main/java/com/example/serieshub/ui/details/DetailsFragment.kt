package com.example.serieshub.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.serieshub.databinding.FragmentDetailsBinding
import com.example.serieshub.ui.adapter.EpisodeAdapter
import com.example.serieshub.ui.viewmodel.DetailsViewModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Success
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailsViewModel by viewModels()
    private lateinit var episodeAdapter: EpisodeAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        episodeAdapter = EpisodeAdapter()
        binding.rvEpisodes.adapter = episodeAdapter
    }

    private fun observeViewModel() {
        viewModel.showDetails.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> {
                    // Optional: Show a loading indicator for details
                }
                is Success -> {
                    resource.status.data?.let { show ->
                        binding.tvDetailName.text = show.name
                        binding.tvDetailSummary.text = show.summary?.replace(Regex("<.*?>"), "")

                        Glide.with(this@DetailsFragment)
                            .load(show.image?.original ?: show.image?.medium)
                            .into(binding.ivDetailPoster)
                    }
                }
                is Error -> {
                    Toast.makeText(requireContext(), resource.status.message, Toast.LENGTH_SHORT).show()
                }
            }
        }

        viewModel.episodes.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> {
                    // Optional: Show a loading indicator for episodes
                }
                is Success -> {
                    episodeAdapter.submitList(resource.status.data ?: emptyList())
                }
                is Error -> {
                    Toast.makeText(requireContext(), resource.status.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}