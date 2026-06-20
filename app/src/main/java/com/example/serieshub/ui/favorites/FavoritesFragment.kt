package com.example.serieshub.ui.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.serieshub.databinding.FragmentFavoritesBinding
import com.example.serieshub.ui.adapter.SeriesAdapter
import com.example.serieshub.ui.viewmodel.FavoritesViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment that displays the user's list of favorite TV shows.
 *
 * Shows are retrieved from the local Room database. Users can navigate to details
 * or remove a show from their favorites directly from this screen.
 */
@AndroidEntryPoint
class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModels()
    private lateinit var seriesAdapter: SeriesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        seriesAdapter = SeriesAdapter(
            onShowClicked = { show ->
                val action = FavoritesFragmentDirections.actionFavoritesFragmentToDetailsFragment(show.id)
                findNavController().navigate(action)
            },
            onFavoriteClicked = { show ->
                viewModel.removeFromFavorites(show)
            }
        )
        binding.rvFavorites.adapter = seriesAdapter
    }

    private fun observeViewModel() {
        viewModel.favoriteShows.observe(viewLifecycleOwner) { shows ->
            seriesAdapter.submitList(shows)

            if (shows.isEmpty()) {
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.rvFavorites.visibility = View.GONE
            } else {
                binding.tvEmptyState.visibility = View.GONE
                binding.rvFavorites.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}