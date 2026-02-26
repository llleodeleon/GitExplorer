# GitExplorer
[![DeepWiki](https://img.shields.io/badge/docs-DeepWiki-blue)](https://deepwiki.com/llleodeleon/GitExplorer)

GitExplorer is a modern Android application designed to explore GitHub repositories. It provides a seamless search experience and detailed insights into repositories, leveraging the power of GitHub's GraphQL API.

## Project Overview

The app allows users to search for any public GitHub repository and view essential details such as its description, owner, and more. Built with a focus on clean architecture and modern Android development practices, GitExplorer offers a responsive and intuitive user interface.

## Showcase

<p align="center">
  <img src="assets/search.png" width="30%" alt="Search Screen" />
  <img src="assets/details.png" width="30%" alt="Repository Details" />
  <img src="assets/empty.png" width="30%" alt="Empty State" />
</p>

## Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) with **Material 3** for a modern, adaptive design.
- **Data Source:** [Apollo GraphQL](https://www.apollographql.com/docs/kotlin/) for type-safe and efficient communication with the GitHub GraphQL API.
- **Architecture:** **MVVM (Model-View-ViewModel)** for a clear separation of concerns and maintainable code.
- **Image Loading:** [Coil](https://coil-kt.github.io/coil/) for fast and lightweight image loading.
- **Functional Programming:** [Arrow](https://arrow-kt.io/) for robust error handling and functional patterns.
- **Concurrency:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) for asynchronous programming.
- **Dependency Management:** **Gradle Version Catalog** for centralized and consistent dependency versions.
- **Extras:**
    - [SplashScreen API](https://developer.android.com/develop/ui/views/launch/splash-screen) for a polished app startup experience.
    - [Kotlinx Immutable Collections](https://github.com/Kotlin/kotlinx.collections.immutable) for safer state management.

## Getting Started

### Prerequisites

- Android Studio Ladybug or newer.
- A GitHub Personal Access Token (classic) with `public_repo` scope.

### Configuration

To run the project, you need to provide your GitHub API key. 

1. Create a `local.properties` file in the root directory (if it doesn't exist).
2. Add your GitHub API key:
   ```properties
   GITHUB_API_KEY=your_github_personal_access_token_here
   ```

### Installation

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Run the `app` module on an emulator or a physical device.

## Testing

The project includes unit tests to ensure the reliability of the business logic and ViewModel states.

- **Unit Tests:** Run via `./gradlew test`
- **Instrumentation Tests:** Run via `./gradlew connectedAndroidTest`

---
Developed with ❤️ by [Leo Deleon](https://github.com/leodeleon)
