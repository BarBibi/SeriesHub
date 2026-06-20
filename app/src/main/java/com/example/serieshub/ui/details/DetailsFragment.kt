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
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController

/**
 * Fragment that displays detailed information about a TV show.
 *
 * It includes show metadata (name, summary, poster), a list of episodes, and
 * a recommendation feature that allows sharing the show with system contacts.
 *
 * Handles runtime permissions for [Manifest.permission.READ_CONTACTS].
 */
@AndroidEntryPoint
class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailsViewModel by viewModels()
    private lateinit var episodeAdapter: EpisodeAdapter

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            viewModel.loadContacts()
            showContactsBottomSheet()
        } else {
            // Check if Android permanently blocked the permission dialog
            if (!shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS)) {
                showSettingsDialog()
            } else {
                Toast.makeText(requireContext(), getString(com.example.serieshub.R.string.error_permission_required), Toast.LENGTH_SHORT).show()
            }
        }
    }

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
        setupListeners() // NEW
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnRecommend.setOnClickListener {
            checkContactsPermission()
        }
    }

    private fun checkContactsPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.READ_CONTACTS
            ) == PackageManager.PERMISSION_GRANTED -> {
                viewModel.loadContacts()
                showContactsBottomSheet()
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
        }
    }

    private fun showSettingsDialog() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle(getString(com.example.serieshub.R.string.permission_required_title))
            .setMessage(getString(com.example.serieshub.R.string.permission_required_message))
            .setPositiveButton(getString(com.example.serieshub.R.string.go_to_settings)) { _, _ ->
                val intent = Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                val uri = Uri.fromParts("package", requireActivity().packageName, null)
                intent.data = uri
                startActivity(intent)
            }
            .setNegativeButton(getString(com.example.serieshub.R.string.cancel), null)
            .show()
    }

    private fun showContactsBottomSheet() {
        val bottomSheet = ContactsBottomSheetFragment { selectedContact ->
            sendRecommendationMessage(selectedContact)
        }
        bottomSheet.show(childFragmentManager, "ContactsBottomSheet")
    }

    private fun sendRecommendationMessage(contact: com.example.serieshub.ui.model.Contact) {
        val currentShowName = binding.tvDetailName.text.toString()
        val message = getString(com.example.serieshub.R.string.recommendation_message_format, contact.name, currentShowName)

        // Creating an implicit intent to send an SMS
        val uri = Uri.parse("smsto:${contact.phoneNumber}")
        val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
            putExtra("sms_body", message)
        }

        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), getString(com.example.serieshub.R.string.no_messaging_app), Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupRecyclerView() {
        episodeAdapter = EpisodeAdapter { episode ->
            val action = DetailsFragmentDirections.actionDetailsFragmentToEpisodeDetailsFragment(episode.id)
            findNavController().navigate(action)
        }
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