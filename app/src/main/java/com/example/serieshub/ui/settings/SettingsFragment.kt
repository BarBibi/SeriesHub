package com.example.serieshub.ui.settings

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.serieshub.R
import com.example.serieshub.databinding.FragmentSettingsBinding

/**
 * A [Fragment] that allows the user to configure application settings.
 *
 * Currently handles theme selection (Light, Dark, or System Default).
 * Preferences are persisted in [android.content.SharedPreferences] and applied
 * globally using [AppCompatDelegate].
 */
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    /**
     * View binding instance for the fragment's layout.
     * Only valid between [onCreateView] and [onDestroyView].
     */
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Sets up the theme selection UI.
     *
     * Initializes the [RadioGroup] based on the current saved preference and
     * listens for changes to update both the persistent storage and the active theme.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPreferences = requireActivity().getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)
        val currentTheme = sharedPreferences.getInt("theme_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)

        // Set the initial state of the RadioGroup based on the saved preference
        when (currentTheme) {
            AppCompatDelegate.MODE_NIGHT_NO -> binding.rbLight.isChecked = true
            AppCompatDelegate.MODE_NIGHT_YES -> binding.rbDark.isChecked = true
            else -> binding.rbSystem.isChecked = true
        }

        // Handle theme selection changes
        binding.rgTheme.setOnCheckedChangeListener { _, checkedId ->
            val mode = when (checkedId) {
                R.id.rbLight -> AppCompatDelegate.MODE_NIGHT_NO
                R.id.rbDark -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }

            // Persist the selection
            sharedPreferences.edit().putInt("theme_mode", mode).apply()
            
            // Apply the theme immediately
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}