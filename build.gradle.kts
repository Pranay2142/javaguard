plugins {
    id("java")
    alias(libs.plugins.kotlin)
    alias(libs.plugins.intellijPlatform)
}

group = "com.javaguard"
version = "1.0.0-SNAPSHOT"

kotlin {
    jvmToolchain(21)
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        intellijIdea(providers.gradleProperty("platformVersion"))
        testFramework(org.jetbrains.intellij.platform.gradle.TestFrameworkType.Platform)
        bundledPlugin("com.intellij.java")
    }
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = providers.gradleProperty("pluginSinceBuild")
        }
        changeNotes = """
            Initial version of JavaGuard plugin.
            Features: Reserved word detection, null safety, naming conventions,
            empty catch detection, magic number detection, unused variables.
        """.trimIndent()
    }
}

tasks {

    runIde {
        jvmArgs(
            "-Didea.disabled.plugins=com.intellij.kubernetes,org.jetbrains.plugins.docker.gateway"
        )
    }
    wrapper {
        gradleVersion = providers.gradleProperty("gradleVersion").get()
    }
}
