# 📺 SeriesHub

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg?style=flat&logo=kotlin)](https://kotlinlang.org)
[![Android SDK](https://img.shields.io/badge/API-24%2B-brightgreen.svg?style=flat&logo=android)](https://developer.android.com/about/dashboards)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange.svg?style=flat)](https://developer.android.com/jetpack/guide)

SeriesHub is a modern, high-performance Android application built with Kotlin, following the **MVVM (Model-View-ViewModel)** architectural pattern. It provides users with a comprehensive platform to discover TV series, track episodes, and manage favorites, all powered by the [TVMaze API](https://www.tvmaze.com/api).

---

## 🚀 Features

*   **🔍 Advanced Search:** Fast and responsive search for TV shows with support for **Native Voice Search** (`RecognizerIntent`).
*   **⭐ Favorites Management:** Persist your favorite shows locally using **Room Database** for offline access.
*   **🎭 Mood-Based Discovery:** A unique feature that categorizes shows by genres like "Need a Laugh? 😂" or "Adrenaline Rush 💥".
*   **📅 Daily Schedule:** Real-time access to the current day's broadcasting schedule across various networks.
*   **📖 Rich Metadata:** Detailed views for series and individual episodes, including high-res imagery, summaries, and air dates.
*   **📱 Contact Recommendations:** Seamlessly recommend shows to friends via SMS using `ContentResolver` to access device contacts.
*   **🌍 Localization:** Full support for **English** and **Hebrew**, including complete **RTL (Right-to-Left)** layout support.

---

## 🏗 Architecture & Project Structure

The project follows the **Clean Architecture** principles and **MVVM**, ensuring separation of concerns, testability, and maintainability.

*   `data/`:
    *   `local/`: Room database, DAOs, and local entity models.
    *   `remote/`: Retrofit interfaces and API response models.
    *   `repository/`: Single source of truth that coordinates data from local and remote sources.
*   `ui/`:
    *   Fragments and ViewModels organized by feature (Search, Favorites, Mood, Schedule, Details).
    *   Custom Adapters for complex RecyclerView layouts.
*   `di/`: Hilt modules for automated Dependency Injection.
*   `utils/`: Reusable utility classes, Kotlin extensions, and a `Resource` wrapper for state management (Loading, Success, Error).

---

## 🛠 Tech Stack

*   **Language:** [Kotlin](https://kotlinlang.org/) (Coroutines for async operations)
*   **Dependency Injection:** [Dagger-Hilt](https://dagger.dev/hilt/)
*   **Networking:** [Retrofit2](https://square.github.io/retrofit/) & [OkHttp3](https://square.github.io/okhttp/)
*   **Local Persistence:** [Room](https://developer.android.com/topic/libraries/architecture/room)
*   **Architecture Components:** [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel), [LiveData](https://developer.android.com/topic/libraries/architecture/livedata), [Navigation Component](https://developer.android.com/guide/navigation/)
*   **Image Loading:** [Glide](https://github.com/bumptech/glide)
*   **JSON Handling:** [Gson](https://github.com/google/gson)
*   **Background Tasks:** [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager)

---

## 📸 Screenshots

### Search
<img src="screenshots/search.png" width="300"/>

### Favorites
<img src="screenshots/favorites.png" width="300"/>

### Mood Discovery
<img src="screenshots/mood.png" width="300"/>

### Daily Schedule
<img src="screenshots/schedule.png" width="300"/>

### Settings
<img src="screenshots/settings.png" width="300"/>

### Series Details
<img src="screenshots/series_details.png" width="300"/>

### Episode Details
<img src="screenshots/episode_details.png" width="300"/>

---

## ⚙️ Setup & Installation

1.  **Clone the Repo:**
    ```bash
    git clone https://github.com/BarBibi/SeriesHub.git
    ```
2.  **Open in Android Studio:** Ensure you have the latest version (Ladybug or newer recommended).
3.  **Sync Gradle:** Let the dependencies download and build.
4.  **Run:** Use an emulator or physical device (Minimum API 24).

---

## 🔐 Permissions

*   `INTERNET`: To fetch data from TVMaze.
*   `READ_CONTACTS`: To allow show recommendations. Requested at runtime with a user-friendly explanation if denied.

---

## ✍️ Authors

*   [**Bar Bibi**](https://github.com/BarBibi)
*   [**Ido Levi**](https://github.com/Levi-Ido08)
