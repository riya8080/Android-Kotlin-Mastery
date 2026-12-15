# Android Architecture

**Phase:** Android Fundamentals  
**Lesson:** 01  
**Status:** IN PROGRESS

## 1. What is Android?

Android is an open-source, Linux-based operating system designed for mobile and other embedded devices.

It provides APIs and system services that allow applications to interact with device hardware and operating system functionality.

## 2. Android Architecture

Android consists of the following major components:

1. Applications
2. Application Framework
3. Android Runtime (ART) and Native Libraries
4. Hardware Abstraction Layer (HAL)
5. Linux Kernel

## 3. Applications Layer

Contains system and third-party applications.

Examples:
- Camera
- Phone
- Settings
- Custom Android applications

Our Kotlin application belongs to this layer.

## 4. Application Framework

Provides APIs and system services to applications.

Important components:

- Activity Manager
- Package Manager
- Notification Manager
- Location Manager
- Resource Manager
- Window Manager
- Sensor Manager

Example: NotificationManager is used to manage application notifications.

## 5. Android Runtime (ART)

ART stands for Android Runtime.

Responsibilities:
- Executes Android application code.
- Provides runtime memory management.
- Uses JIT and AOT compilation techniques.

### Android compilation overview

Kotlin source code → JVM bytecode → DEX bytecode → ART execution.

DEX means Dalvik Executable.

Modern Android uses ART instead of the older Dalvik runtime.

## 6. Native Libraries

Android includes native libraries implemented using languages such as C and C++.

Examples:

- SQLite
- OpenGL ES
- Media libraries
- SSL libraries

These provide underlying functionality to Android components.

## 7. Hardware Abstraction Layer (HAL)

HAL stands for Hardware Abstraction Layer.

It provides standardized interfaces between Android framework services and hardware-specific implementations.

Examples:
- Camera HAL
- Audio HAL
- Bluetooth-related hardware interfaces
- Sensor HAL

Purpose: Hide hardware implementation differences from higher Android layers.

## 8. Linux Kernel

The Linux kernel forms the foundation of Android.

Responsibilities:

- Memory management
- Process management
- Device drivers
- Networking
- Security
- Power management

## 9. Real-world example – BLE

When an Android application scans for Bluetooth devices:

1. The application calls Android Bluetooth APIs.
2. Android Bluetooth framework and system services handle the request.
3. Bluetooth stack and hardware interfaces coordinate the operation.
4. Device drivers and hardware perform lower-level operations.

The application does not directly control the Bluetooth hardware.

## 10. Important interview points

- Android uses Linux Kernel as its foundation.
- ART executes DEX bytecode.
- HAL abstracts hardware-specific implementations.
- Application Framework provides APIs and system services.
- Native libraries provide lower-level functionality.

## 11. Official References

- https://source.android.com/docs/core/architecture
- https://source.android.com/docs/core/architecture/hal
- https://source.android.com/docs/core/runtime
- https://developer.android.com/guide/platform

## 12. Revision Questions

1. Explain Android architecture.
2. What is ART?
3. What is HAL?
4. Differentiate Application Framework and ART.
5. What responsibilities belong to Linux Kernel?
6. Explain the flow of a Bluetooth scanning request.

## Completion Criteria

- Understand all major Android architecture components.
- Explain ART, DEX and HAL.
- Understand how applications interact with hardware.
- Complete the knowledge-check exercise.
- Explain the architecture independently.