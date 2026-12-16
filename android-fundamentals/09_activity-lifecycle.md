# Android Activity Lifecycle

## 1. What is Activity Lifecycle?

Activity Lifecycle is the sequence of states an Android Activity goes through from creation to destruction.

Android provides lifecycle callback methods so an Activity can respond to changes such as becoming visible, entering the foreground, losing focus, becoming hidden, or being destroyed.

## 2. Lifecycle callbacks

| Callback | Purpose |
|---|---|
| `onCreate()` | Initialize the Activity and its essential components. |
| `onStart()` | Activity becomes visible. |
| `onResume()` | Activity enters the foreground and can receive user interaction. |
| `onPause()` | Activity loses foreground focus. |
| `onStop()` | Activity is no longer visible. |
| `onRestart()` | A stopped Activity is about to start again. |
| `onDestroy()` | Activity instance is being destroyed. |

## 3. Lifecycle sequences

### First launch

```text
onCreate()
onStart()
onResume()
```

### User presses Home

```text
onPause()
onStop()
```

### User returns

```text
onRestart()
onStart()
onResume()
```

### Activity finishes

```text
onPause()
onStop()
onDestroy()
```

Exact transitions depend on what the user does and what the system needs to do.

## 4. Kotlin implementation

File: `app/src/main/java/<your-package>/MainActivity.kt`

```kotlin
package com.example.androidkotlinmastery

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "ActivityLifecycle"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")
    }
}
```

Use the actual package name and preserve your existing UI setup when adding these methods.

## 5. Internal working

1. Android manages Activity lifecycle transitions.
2. The system dispatches lifecycle callbacks.
3. AndroidX Lifecycle provides lifecycle states and events.
4. Lifecycle-aware components can react to these state changes.
5. The Activity coordinates the screen and should avoid owning long-running business logic.

## 6. Configuration changes

A configuration change such as screen rotation can recreate an Activity.

```text
Old Activity:
onPause()
onStop()
onDestroy()

New Activity:
onCreate()
onStart()
onResume()
```

A ViewModel retains suitable UI state across configuration changes.

Use saved instance state or SavedStateHandle for small transient state that needs restoration. Use persistent storage for durable data.

## 7. Process death

Android may terminate an app process to reclaim memory. Do not depend on `onDestroy()` being called.

Important data should be restorable without relying on an Activity instance remaining alive.

## 8. Best practices

- Keep lifecycle callbacks short.
- Avoid network and database operations inside `onPause()`.
- Do not depend on `onDestroy()` for critical saving.
- Use ViewModel for screen-related state.
- Use persistent storage for durable application data.
- Prefer lifecycle-aware components.
- In Compose, use lifecycle-aware APIs such as `collectAsStateWithLifecycle()`.

## 9. Real-world example

In a shopping app:

- `onCreate()`: initialize the screen.
- `onStart()`: prepare visible screen resources.
- `onResume()`: resume foreground interactions.
- `onPause()`: pause interactions that require foreground focus.
- `onStop()`: stop visibility-dependent work.
- `onRestart()`: prepare to show the screen again.
- `onDestroy()`: release remaining Activity-owned resources.

## 10. Interview questions

1. What is Activity Lifecycle?
2. What is the difference between onStart() and onResume()?
3. What is the difference between onPause() and onStop()?
4. Does onDestroy() always get called?
5. What happens during screen rotation?
6. How does ViewModel help during configuration changes?
7. What is the difference between Activity destruction and process death?
8. Why should network calls not be made inside onPause()?
9. How does lifecycle-aware Flow collection work?
10. How do you debug Activity lifecycle callbacks?

## 11. Official documentation

- https://developer.android.com/guide/components/activities/activity-lifecycle
- https://developer.android.com/guide/components/activities/state-changes
- https://developer.android.com/topic/libraries/architecture/views/activity-lifecycle-views