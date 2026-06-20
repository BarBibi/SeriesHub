package com.example.serieshub.ui.mood

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.serieshub.databinding.FragmentMoodBinding
import com.example.serieshub.ui.adapter.MoodCategoryAdapter
import com.example.serieshub.ui.viewmodel.MoodViewModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Success
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment that allows users to discover shows based on their "mood" or genre.
 *
 * Displays a vertical list of categories (e.g., "Need a Laugh?"), where each
 * category contains a horizontal list of relevant TV shows.
 */
@AndroidEntryPoint
class MoodFragment : Fragment() {

    private var _binding: FragmentMoodBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MoodViewModel by viewModels()
    private lateinit var categoryAdapter: MoodCategoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoodBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        categoryAdapter = MoodCategoryAdapter { show ->
            val action = MoodFragmentDirections.actionMoodFragmentToDetailsFragment(show.id)
            findNavController().navigate(action)
        }
        binding.rvMoodCategories.adapter = categoryAdapter
    }

    private fun observeViewModel() {
        viewModel.moodCategories.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> binding.progressBar.visibility = View.VISIBLE
                is Success -> {
                    binding.progressBar.visibility = View.GONE
                    categoryAdapter.submitList(resource.status.data)
                }
                is Error -> {
                    binding.progressBar.visibility = View.GONE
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