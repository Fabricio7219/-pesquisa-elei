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

        // 🔥 JITPACK ADICIONADO CORRETAMENTE
        maven {
            url = uri("https://jitpack.io")
        }
    }
}

rootProject.name = "PesquisaElei"
include(":app")