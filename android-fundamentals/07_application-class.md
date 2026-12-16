# Android Application Class

## 1. What is the Application class?

The Android `Application` class represents the overall application process state.

Every Android app has an Application instance. Android provides the default `android.app.Application` class. Developers can create a custom subclass when app-wide initialization is required.

## 2. Why do we use it?

Common use cases:

- Initialize dependency injection.
- Configure app-wide logging.
- Initialize analytics SDKs when required.
- Register application-level callbacks.
- Set up shared infrastructure.

Avoid putting Activity-specific UI logic or business logic in this class.

## 3. Internal working

The simplified startup sequence is:

1. Android starts the application process.
2. Android creates the Application instance.
3. Android invokes `Application.onCreate()`.
4. Android creates the requested Activity.
5. The Activity continues through its lifecycle.

`Application.onCreate()` runs on the main thread. Keep it lightweight.

Note: Content providers have special startup ordering and can be initialized before `Application.onCreate()`.

## 4. Create a custom Application class

File: `app/src/main/java/<your-package>/MyApplication.kt`

```kotlin
package com.example.androidkotlinmastery

import android.app.Application
import android.util.Log

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        Log.d("MyApplication", "Application started")
    }
}
```

## 5. Register in AndroidManifest.xml

Add `android:name` to the existing application element:

```xml
<application
    android:name=".MyApplication"
    android:label="@string/app_name">

    <!-- Existing app components -->

</application>
```

The leading dot resolves the class using the app namespace.

## 6. Important callbacks

| Callback | Purpose |
|---|---|
| `onCreate()` | Application process initialization |
| `onLowMemory()` | Notification that the system is critically low on memory |
| `onTrimMemory()` | Notification that the process should consider releasing memory |
| `onTerminate()` | Used in emulated process environments; not a reliable production shutdown callback |

## 7. Application vs Activity

| Application | Activity |
|---|---|
| Represents app process-level state | Represents an individual screen |
| Created before normal app components | Created when a screen is launched |
| `Application.onCreate()` | `Activity.onCreate()` |
| Suitable for app-wide initialization | Suitable for screen setup and UI |
| Usually one instance per app process | Multiple Activity instances can exist |

## 8. Best practices

- Keep Application initialization lightweight.
- Call `super.onCreate()`.
- Avoid storing Activity references globally.
- Avoid putting business logic in Application.
- Prefer dependency injection for managing dependencies.
- Do not assume `onTerminate()` will run when a production app process exits.
- Remember that a separate app process can have its own Application instance.

## 9. Real-world example

In a BLE application, Application-level initialization could configure logging or initialize dependency injection.

Bluetooth scanning, connection management and screen-specific operations should live in appropriately scoped components, not directly inside the Application class.

## 10. Official documentation

- https://developer.android.com/reference/android/app/Application
- https://developer.android.com/guide/topics/manifest/application-element
- https://developer.android.com/build/manage-manifests

## Key takeaway

The Application class provides a process-level initialization point. It is optional to subclass and should not become a global container for the entire application.