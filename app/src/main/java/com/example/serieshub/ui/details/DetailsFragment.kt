package com.example.serieshub.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.example.serieshub.databinding.FragmentDetailsBinding
import com.example.serieshub.ui.adapter.EpisodeAdapter
import com.example.serieshub.ui.viewmodel.DetailsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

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
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.showDetails.collect { show ->
                        show?.let {
                            binding.tvDetailName.text = it.name
                            binding.tvDetailSummary.text = it.summary?.replace(Regex("<.*?>"), "")

                            Glide.with(this@DetailsFragment)
                                .load(it.image?.original ?: it.image?.medium)
                                .into(binding.ivDetailPoster)
                        }
                    }
                }

                launch {
                    viewModel.episodes.collect { epList ->
                        episodeAdapter.submitList(epList)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}