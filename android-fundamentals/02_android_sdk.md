# Android SDK – Learning Notes

## 1. What is Android SDK?

SDK stands for Software Development Kit.

Android SDK is a collection of tools, libraries, APIs and platform components used to develop, build, test and debug Android applications.

### Why do we need it?

It allows Android applications to interact with platform features such as:

- Camera
- Bluetooth
- Location
- Notifications
- Storage
- Sensors
- Network connectivity

Kotlin is the programming language, while Android SDK provides the Android-specific APIs and tools.

## 2. Important Android SDK Components

| Component | Purpose |
|---|---|
| Android SDK Platform | Provides Android APIs for a particular API level |
| SDK Build Tools | Tools required to build and package applications |
| SDK Platform Tools | Includes ADB and other platform utilities |
| Android Emulator | Runs virtual Android devices |
| Command-line Tools | Manages SDK packages and command-line operations |
| System Images | Provides Android OS images for emulators |

## 3. What is an API Level?

API Level is an integer identifier assigned to an Android platform version.

Developers use API Levels to identify platform capabilities and compatibility.

Examples:

| Android Version | API Level |
|---|---:|
| Android 10 | 29 |
| Android 11 | 30 |
| Android 12 | 31 |
| Android 13 | 33 |
| Android 14 | 34 |
| Android 15 | 35 |
| Android 16 | 36 |

## 4. compileSdk

`compileSdk` specifies the Android API level used when compiling the application.

It determines which Android platform APIs are available during compilation.

Example:

```kotlin
android {
    compileSdk = 36
}
```

Remember: compileSdk does not determine the oldest Android version supported by the application.

## 5. minSdk

`minSdk` specifies the minimum Android API level required to install and run the application.

Example:

```kotlin
android {
    defaultConfig {
        minSdk = 26
    }
}
```

This means the application supports Android devices running API 26 or higher, subject to other compatibility requirements.

## 6. targetSdk

`targetSdk` specifies the Android API level the application is designed and tested for.

It influences platform compatibility behaviour and the Android requirements applicable to the application.

Example:

```kotlin
android {
    defaultConfig {
        targetSdk = 36
    }
}
```

## 7. Difference Between compileSdk, minSdk and targetSdk

| Setting | Main Purpose |
|---|---|
| compileSdk | Which Android APIs can be used during compilation? |
| minSdk | What is the oldest supported Android API level? |
| targetSdk | Which Android platform behaviour is the app targeting? |

Example:

```kotlin
android {
    namespace = "com.example.mastery"

    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.mastery"
        minSdk = 26
        targetSdk = 36
    }
}
```

This is an illustrative configuration.

## 8. How Android SDK Works During Build

Simplified application build process:

1. Developer writes Kotlin code.
2. Gradle starts the build.
3. Kotlin compiler and Android build tools process code and resources.
4. D8 converts compiled code into DEX bytecode.
5. Packaging tools generate an APK or Android App Bundle.
6. The Android platform installs and executes the application.

## 9. What is ADB?

ADB stands for Android Debug Bridge.

It is a command-line tool that allows developers to communicate with Android devices and emulators.

Common uses:

- Install applications.
- Launch shell commands.
- View device logs.
- Debug applications.
- Inspect connected devices.

Example:

```bash
adb devices
```

This lists connected Android devices and emulators.

## 10. Real-World Scenario

Suppose we are developing a BLE-based Android application.

We need:

- Android SDK APIs for Bluetooth.
- Platform compatibility checks.
- Appropriate Bluetooth permissions.
- An emulator or physical device for testing.

The SDK gives us the platform APIs and tools needed to implement and test these features.

## 11. Interview Questions

1. What is Android SDK?
2. What is an API Level?
3. What is the difference between compileSdk and targetSdk?
4. What is the difference between minSdk and compileSdk?
5. Can compileSdk be higher than minSdk?
6. What happens if a device API level is lower than minSdk?
7. What is ADB?
8. What are Android SDK Build Tools?

## 12. Official References

- Android SDK: https://developer.android.com/tools
- SDK Platforms: https://developer.android.com/tools/releases/platforms
- Android Build: https://developer.android.com/build
- ADB: https://developer.android.com/tools/adb

## Completion Checklist

- [ ] Understand Android SDK.
- [ ] Identify SDK components.
- [ ] Understand API Levels.
- [ ] Understand compileSdk.
- [ ] Understand minSdk.
- [ ] Understand targetSdk.
- [ ] Explore SDK Manager in Android Studio.
- [ ] Identify SDK values in build.gradle.kts.
- [ ] Answer interview questions.
- [ ] Commit notes to GitHub.