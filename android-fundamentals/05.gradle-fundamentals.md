# Gradle Fundamentals

## 1. What is Gradle?

Gradle is the build automation system used by Android projects.

It automates tasks such as:
- Compiling source code.
- Resolving external dependencies.
- Processing Android resources.
- Running tests.
- Packaging applications into APK or Android App Bundle (AAB).

### Why Android uses Gradle

An Android application contains Kotlin code, resources, libraries, build configurations and tests. Gradle coordinates the steps required to build and test the application.

## 2. Important Gradle files

| File | Responsibility |
|---|---|
| `settings.gradle.kts` | Defines the project and included modules. |
| Root `build.gradle.kts` | Contains project-level plugin declarations and configuration. |
| `app/build.gradle.kts` | Configures the Android app module. |
| `gradle/wrapper/gradle-wrapper.properties` | Defines the Gradle Wrapper distribution version. |
| `gradle/libs.versions.toml` | Centralizes dependency and plugin versions when used. |
| `gradle.properties` | Contains Gradle project properties. |

## 3. Gradle Wrapper

The Gradle Wrapper allows developers to use the Gradle version specified by the project.

Important files:

- `gradlew` – Unix/macOS wrapper script.
- `gradlew.bat` – Windows wrapper script.
- `gradle/wrapper/gradle-wrapper.jar` – Wrapper implementation.
- `gradle/wrapper/gradle-wrapper.properties` – Wrapper configuration.

Example:

```bash
./gradlew --version
./gradlew tasks
./gradlew assembleDebug
```

The Wrapper helps developers and CI systems use a consistent Gradle version.

## 4. Kotlin DSL

Gradle supports different build script languages.

- `build.gradle` uses Groovy DSL.
- `build.gradle.kts` uses Kotlin DSL.

This repository uses Kotlin DSL.

## 5. Gradle Plugins

Plugins extend Gradle with additional capabilities.

For Android applications, the Android application plugin provides Android-specific build configuration and tasks.

Example:

```kotlin
plugins {
    id("com.android.application")
}
```

The plugin version is managed separately, commonly in the root build script or a version catalog.

## 6. Dependencies

Dependencies are external libraries or modules required by the application.

Example:

```kotlin
dependencies {
    implementation("group:artifact:version")
}
```

Common dependency configurations:

| Configuration | Purpose |
|---|---|
| `implementation` | Dependencies used by main application code. |
| `testImplementation` | Dependencies used by local unit tests. |
| `androidTestImplementation` | Dependencies used by instrumented Android tests. |
| `debugImplementation` | Dependencies used only in debug builds. |

The dependency coordinates above are illustrative placeholders.

## 7. Repositories

Repositories are locations from which Gradle resolves plugins and dependencies.

Common repositories include:

- `google()`
- `mavenCentral()`
- `gradlePluginPortal()` for Gradle plugins.

Plugin repositories and application dependency repositories can be configured separately.

## 8. Gradle Build Lifecycle

Gradle has three main phases.

### Initialization
- Reads project settings.
- Identifies the participating projects and modules.

### Configuration
- Evaluates build scripts.
- Configures projects and tasks.
- Creates the task execution graph.

### Execution
- Executes the selected tasks and their dependencies.

## 9. Useful Gradle Commands

Run these commands from the repository root on macOS:

```bash
./gradlew --version
./gradlew tasks
./gradlew :app:tasks
./gradlew assembleDebug
./gradlew test
```

`assembleDebug` builds the debug variant. `test` runs configured local unit tests.

## 10. Android Build Flow

A simplified view:

1. Developer writes Kotlin code and Android resources.
2. Gradle configures the project and selects build tasks.
3. Kotlin and Android build tools compile and process the inputs.
4. Code is converted to DEX and packaged with resources.
5. An APK or AAB is produced, depending on the requested task.

## 11. Real-world importance

Gradle is used in:
- Local Android development.
- Debug and release builds.
- Dependency management.
- Automated testing.
- CI/CD pipelines.
- Reproducible team builds.

## 12. Interview Questions

1. What is Gradle?
2. What is the Gradle Wrapper and why is it important?
3. What is the difference between `settings.gradle.kts` and `build.gradle.kts`?
4. What is the responsibility of `app/build.gradle.kts`?
5. What is a Gradle plugin?
6. What is the difference between `implementation` and `testImplementation`?
7. What is the purpose of `google()` and `mavenCentral()`?
8. Explain the three Gradle build lifecycle phases.
9. What happens when you run `./gradlew assembleDebug`?
10. Why should the Gradle Wrapper be committed to Git?

## 13. Practical Checklist

- [ ] Inspect `settings.gradle.kts`.
- [ ] Inspect root `build.gradle.kts`.
- [ ] Inspect `app/build.gradle.kts`.
- [ ] Inspect `gradle-wrapper.properties`.
- [ ] Inspect `libs.versions.toml`, if present.
- [ ] Run `./gradlew --version`.
- [ ] Run `./gradlew tasks`.
- [ ] Run `./gradlew assembleDebug`.
- [ ] Answer the Gradle exercises.
- [ ] Save reviewed notes and update the progress tracker.
- [ ] Commit and push the changes.

## Official Documentation

- https://docs.gradle.org/current/userguide/gradle_wrapper.html
- https://docs.gradle.org/current/userguide/build_lifecycle.html
- https://developer.android.com/build
- https://developer.android.com/build/dependencies
