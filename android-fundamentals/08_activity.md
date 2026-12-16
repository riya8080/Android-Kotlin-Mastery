# Android Activity

## 1. What is an Activity?

An Activity is an Android application component that provides an entry point for user interaction and hosts an app screen.

Examples:
- Login screen
- Home screen
- Profile screen
- Product details screen

## 2. Why do we use Activities?

- Display application UI.
- Receive user interactions.
- Coordinate screen-level behavior.
- Participate in Android lifecycle management.
- Work with system components such as Intents.

## 3. Where is an Activity created?

Typical location:

`app/src/main/java/<your-package>/MainActivity.kt`

## 4. Basic Activity implementation

```kotlin
package com.example.androidkotlinmastery

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = TextView(this).apply {
            text = "Welcome to Android Development!"
            textSize = 22f
        }

        setContentView(message)
    }
}
```

Use the actual package name from your project.

## 5. Important concepts

| Concept | Meaning |
|---|---|
| ComponentActivity | AndroidX Activity base class |
| onCreate() | Activity creation callback |
| Bundle | Container for saved state |
| Context | Provides access to Android resources and services |
| setContentView() | Sets the Activity's View-based UI |
| setContent {} | Sets a Jetpack Compose UI |

## 6. Activity registration

An Activity must be declared in `AndroidManifest.xml`.

```xml
<activity
    android:name=".MainActivity"
    android:exported="true">

    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>

</activity>
```

The MAIN action and LAUNCHER category identify the launcher entry point.

## 7. Activity startup – simplified flow

1. Android receives a request to launch an Activity.
2. The system resolves the Activity component.
3. Android creates the Activity instance.
4. Android invokes `onCreate()`.
5. The Activity prepares its UI.
6. The Activity moves through its lifecycle states.

## 8. Activity vs Application

| Application | Activity |
|---|---|
| App process-level object | Screen-level component |
| App-wide initialization | Screen initialization |
| Usually one per process | Multiple instances possible |
| Application.onCreate() | Activity.onCreate() |

## 9. Modern Android practices

- Prefer `ComponentActivity` for modern AndroidX-based apps.
- Use Jetpack Compose or View-based UI according to the project architecture.
- Avoid putting all business logic inside Activities.
- Use ViewModels for screen-related state.
- Use Navigation for multi-screen navigation where appropriate.
- Keep Activity lifecycle callbacks lightweight.

## 10. Real-world example

A retail application can have a login screen, home screen and product screen. Each can be represented by an Activity, although modern applications often use one Activity hosting multiple navigation destinations.

## 11. Key takeaway

An Activity is a core Android component that hosts user interaction and participates in the Android lifecycle.

## 12. Official documentation

- https://developer.android.com/guide/components/activities/intro-activities
- https://developer.android.com/reference/androidx/activity/ComponentActivity
- https://developer.android.com/guide/components/activities/activity-lifecycle