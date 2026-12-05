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

rootProject.name = "native"
include(":core")
include(":ui:kana")
include(":ui:phrasebook")
include(":android:phrasebook")
include(":desktop:phrasebook")
