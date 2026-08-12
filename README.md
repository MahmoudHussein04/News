**News**

**Project Overview**
The News App fetches real-time sports articles and updates from external news APIs, providing a seamless browsing experience with detailed article views through an integrated WebView and robust state management.

**Key Features & Requirements Implemented**
Home Screen: Displays a dynamic list of sports news items inside a LazyColumn built with Jetpack Compose, including article images, titles, sources, and publication dates.

WebView Integration: Allows users to tap on any news article and view the original full web page seamlessly inside the application using a custom WebView.

Robust Networking: Powered by Retrofit and Kotlin Coroutines for efficient, asynchronous data retrieval.

Error & State Handling: Fully managed states for loading indicators, empty responses, API failures, and offline connectivity.

**Tech Stack & Concepts Practiced**
Language: Kotlin

Architecture: MVVM (Model-View-ViewModel) Architecture.

Networking & Parsing: Retrofit, Kotlin Coroutines, and Gson.

UI Components: Jetpack Compose, Jetpack Navigation, and WebView.

Image Loading: Coil

Security: API key management and integration for secure data access.
