# Employee Tracker - Android Kotlin/Jetpack Compose

A comprehensive employee tracking and monitoring application built with Android Kotlin and Jetpack Compose, following clean architecture principles.

## Project Structure

This project follows a multi-module architecture with the following structure:

```
project-root/
├── build.gradle.kts                  # Top-level build file
├── settings.gradle.kts              # Module inclusion and plugin management
├── gradle.properties                 # Gradle configuration
├── app/                             # Main app module
│   ├── build.gradle.kts
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── kotlin/com/employeetracking/android/
│   │   │   ├── EmployeeTrackingApplication.kt
│   │   │   └── MainActivity.kt
│   │   └── res/
├── core/                            # Core module: Shared utilities and base classes
│   ├── build.gradle.kts
│   └── src/main/kotlin/com/employeetracking/core/
│       ├── base/                    # Base classes for MVVM
│       ├── di/                      # Core DI modules
│       ├── extensions/              # Kotlin extensions
│       ├── network/                 # Network utilities
│       ├── ui/                      # Common Compose components
│       └── utils/                   # Utilities and constants
├── domain/                          # Domain module: Business logic
│   ├── build.gradle.kts
│   └── src/main/kotlin/com/employeetracking/domain/
│       ├── entities/                # Domain models
│       ├── repositories/            # Repository interfaces
│       └── usecases/               # Use cases
├── data/                           # Data module: Data sources and repositories
│   ├── build.gradle.kts
│   └── src/main/kotlin/com/employeetracking/data/
│       ├── di/                     # Data DI modules
│       ├── local/                  # Local data sources (Room, Preferences)
│       ├── remote/                 # Remote data sources (API, WebSocket)
│       ├── mappers/                # DTO to entity mappers
│       └── repositories/           # Repository implementations
└── feature-*/                      # Feature modules
    ├── build.gradle.kts
    └── src/main/kotlin/com/employeetracking/feature/
        ├── di/                     # Feature-specific DI
        ├── presentation/           # MVVM: ViewModels and Composables
        └── navigation/            # Navigation routes
```

## Features

### Core Features
- **Authentication**: Secure login with JWT tokens
- **Location Tracking**: Real-time GPS tracking with geofencing
- **Activity Monitoring**: App usage and browsing monitoring
- **Device Locking**: Work hours enforcement and kiosk mode
- **Safety Features**: Panic button and emergency alerts
- **Messaging**: In-app communication via Supabase
- **Analytics**: Comprehensive reporting and analytics
- **Settings**: Privacy controls and configuration

### Technical Features
- **Clean Architecture**: Separation of concerns with domain, data, and presentation layers
- **MVVM Pattern**: ViewModels with Compose UI
- **Dependency Injection**: Hilt for dependency management
- **Reactive Programming**: Kotlin Coroutines and Flow
- **Offline Support**: Local data storage with Room database
- **Security**: Encrypted shared preferences and secure data handling
- **Modular Design**: Feature-based modules for scalability

## Architecture

### Clean Architecture Layers

1. **Domain Layer** (`domain` module)
   - Contains business logic and entities
   - Defines repository interfaces
   - Implements use cases
   - No Android dependencies

2. **Data Layer** (`data` module)
   - Implements repository interfaces
   - Handles local and remote data sources
   - Manages data mapping and caching
   - Contains Room database and Retrofit API clients

3. **Presentation Layer** (feature modules)
   - ViewModels for state management
   - Compose UI for user interface
   - Navigation between screens
   - Feature-specific business logic

4. **Core Module** (`core` module)
   - Shared utilities and base classes
   - Common UI components and themes
   - Network configuration
   - Logging and error handling

## Key Technologies

- **Kotlin**: Primary programming language
- **Jetpack Compose**: Modern UI toolkit
- **Hilt**: Dependency injection
- **Room**: Local database
- **Retrofit**: Network communication
- **Coroutines & Flow**: Asynchronous programming
- **Navigation Compose**: Navigation between screens
- **Material 3**: Design system
- **Google Play Services**: Location and maps
- **Supabase**: Backend services

## Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 8 or later
- Android SDK 24 or later

### Setup
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Configure your API endpoints in `Constants.kt`
5. Set up Supabase project and configure credentials
6. Build and run the application

### Configuration
- Update API base URLs in `core/utils/Constants.kt`
- Configure Supabase credentials
- Set up Google Maps API key for location features
- Configure notification channels

## Module Dependencies

```
app
├── core
├── domain
├── data
├── feature-auth
├── feature-tracking
├── feature-monitoring
├── feature-locking
├── feature-safety
├── feature-messaging
├── feature-analytics
└── feature-settings

data
├── core
└── domain

feature-*
├── core
├── domain
└── data
```

## Security Considerations

- Encrypted shared preferences for sensitive data
- JWT token management with automatic refresh
- Secure API communication with certificate pinning
- Local data encryption
- Privacy controls for user data

## Performance Optimizations

- Offline-first architecture with local caching
- Background location tracking with battery optimization
- Efficient data synchronization
- Memory management for large datasets
- Optimized database queries

## Testing Strategy

- Unit tests for use cases and repositories
- Integration tests for data layer
- UI tests for critical user flows
- Mock implementations for testing

## Future Enhancements

- Real-time collaboration features
- Advanced analytics and reporting
- Machine learning for behavior analysis
- Enhanced security features
- Multi-language support
- Accessibility improvements

## Contributing

1. Follow clean architecture principles
2. Write comprehensive tests
3. Use meaningful commit messages
4. Follow Kotlin coding conventions
5. Update documentation for new features

## License

This project is licensed under the MIT License - see the LICENSE file for details.
