pluginManagement {
    includeBuild("build-logic")

    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        mavenCentral()
    }
}

rootProject.name = "kronos-ms"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(
    "apps:document-service",
    "apps:edge-service",
    "apps:iam-service",
    "apps:people-service",
    "apps:tenant-service",
    "apps:time-service"
)