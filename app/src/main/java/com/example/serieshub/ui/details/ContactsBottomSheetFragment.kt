package com.example.serieshub.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import com.example.serieshub.databinding.FragmentContactsBottomSheetBinding
import com.example.serieshub.ui.adapter.ContactAdapter
import com.example.serieshub.ui.model.Contact
import com.example.serieshub.ui.viewmodel.DetailsViewModel
import com.example.serieshub.utils.Error
import com.example.serieshub.utils.Loading
import com.example.serieshub.utils.Success
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * A [BottomSheetDialogFragment] that displays a list of device contacts.
 *
 * This fragment allows the user to select a contact to whom they wish to recommend a show.
 * It shares the [DetailsViewModel] of its parent fragment to access the loaded contacts.
 *
 * @property onContactSelected Callback invoked when a contact is picked from the list.
 */
class ContactsBottomSheetFragment(
    private val onContactSelected: (Contact) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: FragmentContactsBottomSheetBinding? = null
    private val binding get() = _binding!!

    // Uses the parent fragment's ViewModel instance to share data correctly
    private val viewModel: DetailsViewModel by viewModels({ requireParentFragment() })
    private lateinit var contactAdapter: ContactAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactsBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        contactAdapter = ContactAdapter { selectedContact ->
            onContactSelected(selectedContact)
            dismiss()
        }
        binding.rvContacts.adapter = contactAdapter
    }

    private fun observeViewModel() {
        viewModel.contacts.observe(viewLifecycleOwner) { resource ->
            when (resource.status) {
                is Loading -> {
                    binding.pbContacts.visibility = View.VISIBLE
                    binding.rvContacts.visibility = View.GONE
                }
                is Success -> {
                    binding.pbContacts.visibility = View.GONE
                    binding.rvContacts.visibility = View.VISIBLE
                    contactAdapter.submitList(resource.status.data)
                }
                is Error -> {
                    binding.pbContacts.visibility = View.GONE
                    Toast.makeText(requireContext(), resource.status.message, Toast.LENGTH_SHORT).show()
                    dismiss()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}