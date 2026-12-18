plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
    `maven-publish`
}

group = "com.bylazar"
version = "1.0.0"

repositories {
    google()
    mavenCentral()
}

dependencies {
    //noinspection AndroidGradlePluginVersion
    compileOnly("com.android.tools.build:gradle:8.7.0")
}

gradlePlugin {
    plugins {
        create("svelteAssetsPlugin") {
            id = "com.bylazar.svelte-assets"
            implementationClass = "com.bylazar.SvelteAssetsPlugin"
        }
    }
}

kotlin {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}
