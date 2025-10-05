pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "EmployeeTracker"

include(":app")
include(":core")
include(":domain")
include(":data")
include(":feature-auth")
include(":feature-tracking")
include(":feature-monitoring")
include(":feature-locking")
include(":feature-safety")
include(":feature-messaging")
include(":feature-analytics")
include(":feature-settings")
