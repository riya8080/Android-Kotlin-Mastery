# Android Project Structure – Learning Notes

## 1. What is Android Project Structure?

An Android project contains modules, source code, resources, configuration files, build scripts and tests.

## 2. Root Project Structure

```text
Android-Kotlin-Mastery/
├── app/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── .gitignore
```

| File / Folder | Purpose |
|---|---|
| app/ | Android application module |
| gradle/ | Gradle wrapper configuration |
| build.gradle.kts | Root build configuration |
| settings.gradle.kts | Project and module configuration |
| gradle.properties | Gradle properties |
| gradlew | Gradle wrapper for macOS/Linux |
| gradlew.bat | Gradle wrapper for Windows |
| .gitignore | Excludes selected files from Git |

## 3. App Module Structure

```text
app/
├── build.gradle.kts
├── src/
│   ├── main/
│   │   ├── java/
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   ├── test/
│   └── androidTest/
```

## 4. Source Code Folder

Location:

`app/src/main/java/`

Contains Kotlin and Java source files.

Example:

```text
com/example/mastery/
├── MainActivity.kt
├── ui/
├── data/
└── domain/
```

Kotlin files can be stored in the directory named `java`. The directory name does not restrict the programming language.

## 5. Resources Folder

Location:

`app/src/main/res/`

| Directory | Purpose |
|---|---|
| drawable/ | Drawable resources |
| mipmap/ | Launcher icons |
| values/ | Strings, colours, dimensions and themes |
| layout/ | XML layouts |
| menu/ | Menu resources |
| xml/ | XML configuration resources |

Compose-first projects may not initially contain a layout folder.

## 6. AndroidManifest.xml

Location:

`app/src/main/AndroidManifest.xml`

Declares application components, permissions, intent filters and application metadata.

## 7. Test Folders

| Folder | Purpose |
|---|---|
| test/ | Local unit tests |
| androidTest/ | Instrumented Android tests |

Examples:

- ViewModel business logic test → test/
- Android UI interaction test → androidTest/

## 8. Root Gradle vs App Gradle

### Root build.gradle.kts

Contains project-level build configuration and plugin declarations.

### app/build.gradle.kts

Contains application-module configuration, such as:
- namespace
- compileSdk
- minSdk
- targetSdk
- Dependencies
- Build types

## 9. Real-World Application Structure

An application may organise responsibilities into:

- ui/ – UI and screen-related code.
- data/ – Data sources and repositories.
- domain/ – Business rules and use cases.

This structure is an architectural choice, not a mandatory Android folder layout.

## 10. Interview Questions

1. What is an Android module?
2. What is the purpose of settings.gradle.kts?
3. What is the difference between root and app build.gradle.kts?
4. Why are Kotlin files placed inside java/?
5. What is the purpose of res/?
6. What is AndroidManifest.xml?
7. What is the difference between test/ and androidTest/?

## 11. Official References

- https://developer.android.com/studio/projects
- https://developer.android.com/guide/topics/manifest/manifest-intro
- https://developer.android.com/studio/test

## Completion Checklist

- [ ] Identify root project files.
- [ ] Identify app module files.
- [ ] Locate Kotlin source files.
- [ ] Explore resources.
- [ ] Inspect AndroidManifest.xml.
- [ ] Locate test and androidTest folders.
- [ ] Understand root vs app Gradle files.
- [ ] Save and commit notes.