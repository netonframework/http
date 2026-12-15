pluginManagement {
    // The local Neton composite consumes IO KLIBs built with Kotlin 2.5.
    (gradle.parent?.extra?.properties?.get("netonstream.local.kotlin") as? String)?.let { version ->
        resolutionStrategy.eachPlugin {
            if (requested.id.id == "org.jetbrains.kotlin.multiplatform") useVersion(version)
        }
    }
    repositories { gradlePluginPortal(); mavenCentral() }
}
dependencyResolutionManagement {
    repositories {
        providers.gradleProperty("releaseRepositories").orNull?.split(",")?.forEach { path ->
            maven { url = uri(path) }
        }
        mavenCentral()
    }
}
rootProject.name = "http-build"
// com.netonstream:http (neton.http, neton.http.header, neton.http.uri, neton.http.h1, neton.http.h2). SPEC §1.
include(":http")

// Benchmark executables (SPEC §8).
include(":http-bench")
