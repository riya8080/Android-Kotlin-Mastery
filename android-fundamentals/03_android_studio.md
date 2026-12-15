# Android Studio – Learning Notes

## 1. What is Android Studio?

Android Studio is the official IDE (Integrated Development Environment) for Android development.

It provides:
- Code editor
- Debugger
- Build system integration
- SDK Manager
- Device Manager
- Emulator support
- Testing tools
- Performance Profiler

## 2. Development Tool Responsibilities

| Tool | Responsibility |
|---|---|
| Kotlin | Programming language |
| Android Studio | IDE |
| Android SDK | Android APIs and development tools |
| Gradle | Build automation |
| Emulator | Virtual Android device |
| Android OS | Runs the installed application |

## 3. Important Android Studio Windows

| Window | Purpose |
|---|---|
| Project | Browse project files |
| Editor | Write and edit code |
| Logcat | View application and system logs |
| Device Manager | Manage virtual devices |
| SDK Manager | Manage SDK packages |
| Build | Inspect build results |
| Gradle | View and execute Gradle tasks |
| Profiler | Analyse application performance |
| Layout Inspector | Inspect running UI hierarchy |

## 4. How the Build Process Works

Simplified workflow:

1. Write Kotlin code in Android Studio.
2. Gradle coordinates the build.
3. Kotlin compiler and Android build tools process code and resources.
4. D8 converts compiled code into DEX bytecode.
5. Packaging tools produce an APK or Android App Bundle.
6. Install and run the application on a device or emulator.

Android Studio coordinates these tools; it is not itself the Kotlin compiler.

## 5. Important Tools

- Logcat: Debugging and runtime logs.
- Debugger: Breakpoints and variable inspection.
- Device Manager: Manage Android Virtual Devices.
- SDK Manager: Install and update SDK packages.
- Profiler: Inspect CPU, memory and network performance.
- Layout Inspector: Inspect the running UI hierarchy.

## 6. Real-World Usage

During BLE application development, Android Studio helps us:
- Write Bluetooth implementation.
- Configure permissions.
- Build the application.
- Install on physical devices.
- Inspect Bluetooth-related logs.
- Debug runtime problems.

## 7. Interview Questions

1. What is Android Studio?
2. What is an IDE?
3. What is Logcat?
4. What is the Android Profiler?
5. What is the difference between SDK Manager and Device Manager?
6. Does Android Studio compile Kotlin directly?

## 8. Official References

- https://developer.android.com/studio
- https://developer.android.com/studio/debug
- https://developer.android.com/studio/profile

## Completion Checklist

- [ ] Explore Android Studio windows.
- [ ] Inspect Logcat.
- [ ] Inspect Device Manager.
- [ ] Inspect SDK Manager.
- [ ] Understand the build workflow.
- [ ] Answer interview questions.
- [ ] Save and commit notes.