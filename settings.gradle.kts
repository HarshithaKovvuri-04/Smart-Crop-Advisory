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
        mavenCentral() // Important for finding Realm library dependencies
    }
}

rootProject.name = "KrishiSetu"
include(":app")
include(":data")
include(":domain")
include(":presentation")