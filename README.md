# User Application

A simple Android application built using MVVM + Clean Architecture with Jetpack Compose.

The app fetches user data from a remote API and displays:

- User List Screen
- User Detail Screen

## Architecture

The project follows Clean Architecture with proper layer separation:

### Presentation Layer
Handles:
- Compose UI
- ViewModels
- UI State
- Navigation

### Domain Layer
Handles:
- UseCases
- Repository Contracts
- Domain Models

### Data Layer
Handles:
- API Calls
- Repository Implementation
- DTO Mapping
- Remote Data Source

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Clean Architecture
- Kotlin Flow
- StateFlow & SharedFlow
- Dagger Hilt
- Retrofit
- Coil
- Navigation Compose
- JUnit & Mockito

## Features

- Reactive UI using Flow
- Dependency Injection with Hilt
- Modern Compose UI
- User Detail Navigation
- Unit Test Support

The project is designed to be clean, scalable, readable, and testable.