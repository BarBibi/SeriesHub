package com.example.serieshub.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.serieshub.databinding.FragmentScheduleBinding
import com.example.serieshub.ui.adapter.ScheduleAdapter
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Success
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment that displays the TV broadcast schedule for the current day.
 *
 * It provides a list of shows airing today, including their network and air time.
 */
@AndroidEntryPoint
class ScheduleFragment : Fragment() {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ScheduleViewModel by viewModels()
    private lateinit var scheduleAdapter: ScheduleAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        scheduleAdapter = ScheduleAdapter { scheduleItem ->
            val action = ScheduleFragmentDirections.actionScheduleFragmentToEpisodeDetailsFragment(scheduleItem.id)
            findNavController().navigate(action)
        }
        binding.rvSchedule.adapter = scheduleAdapter

        viewModel.schedule.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> binding.progressBar.visibility = View.VISIBLE
                is Success -> {
                    binding.progressBar.visibility = View.GONE
                    scheduleAdapter.submitList(resource.status.data)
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