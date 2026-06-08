package com.example.serieshub

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Base Application class.
 * The @HiltAndroidApp annotation triggers Hilt's code generation,
 * including a base class for the application that serves as the application-level dependency container.
 */
@HiltAndroidApp
class SeriesHubApp : Application()