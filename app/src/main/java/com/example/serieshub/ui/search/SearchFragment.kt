package com.example.serieshub.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.serieshub.databinding.FragmentSearchBinding
import com.example.serieshub.ui.adapter.SeriesAdapter
import com.example.serieshub.ui.viewmodel.SearchViewModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Success
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()
    private lateinit var seriesAdapter: SeriesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        seriesAdapter = SeriesAdapter(
            onShowClicked = { show ->
                val action = SearchFragmentDirections.actionSearchFragmentToDetailsFragment(show.id)
                findNavController().navigate(action)
            },
            onFavoriteClicked = { show ->
                viewModel.toggleFavorite(show)
            }
        )
        binding.rvSearchResults.adapter = seriesAdapter
    }

    private fun setupListeners() {
        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString()
            viewModel.searchShows(query)
        }
    }

    private fun observeViewModel() {
        viewModel.searchResults.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Success -> {
                    binding.progressBar.visibility = View.GONE
                    seriesAdapter.submitList(resource.status.data ?: emptyList())
                }
                is Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(
                        requireContext(),
                        resource.status.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}