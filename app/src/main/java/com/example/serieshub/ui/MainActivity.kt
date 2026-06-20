package com.example.serieshub.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.serieshub.R
import com.example.serieshub.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * The main entry point of the application after the launch screen.
 *
 * This Activity serves as the host for the Navigation Component and manages the
 * [com.google.android.material.bottomnavigation.BottomNavigationView] for top-level navigation.
 * Annotated with [AndroidEntryPoint] to enable Hilt dependency injection.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    /**
     * Sets up the Navigation Component with the Bottom Navigation view.
     * Links the [androidx.navigation.NavController] to the [binding.bottomNavigation].
     */
    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        binding.bottomNavigation.setupWithNavController(navController)
    }
}