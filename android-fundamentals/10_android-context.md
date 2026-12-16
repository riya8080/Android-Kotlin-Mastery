# Android Context

## 1. What is Context?

Context is an abstract Android class that provides access to application resources, system services, and application-level operations.

It acts as a connection between application code and the Android system.

## 2. Why do we need Context?

Context is used for:

- Accessing strings, colors and other resources.
- Starting Activities and Services.
- Accessing Android system services.
- Working with SharedPreferences.
- Creating databases.
- Displaying Toast messages.
- Accessing application information.

## 3. Main Context types

### Activity Context

- Associated with an Activity instance.
- Has access to Activity-specific UI theme and configuration.
- Appropriate for dialogs, UI-related operations and screen navigation.
- Should not be retained by long-lived objects.

Example:

```kotlin
val activityContext: Context = this
```

### Application Context

- Associated with the Application object of the current process.
- Has a lifetime tied to the application process.
- Suitable for application-scoped objects that genuinely require Context.
- Does not provide an individual Activity's UI theme.

Example:

```kotlin
val appContext: Context = applicationContext
```

## 4. Internal class structure

Simplified relationship:

```text
Context (abstract class)
       |
       v
ContextWrapper
       |
       |-------------------|
       v                   v
Application       ContextThemeWrapper
                            |
                            v
                         Activity
```

ContextWrapper delegates its operations to another Context.

Application and Activity are concrete Context implementations through this wrapper hierarchy.

## 5. Practical Kotlin examples

### Example 1: Toast using Activity Context

```kotlin
Toast.makeText(
    this,
    "Welcome!",
    Toast.LENGTH_SHORT
).show()
```

### Example 2: Toast using Application Context

```kotlin
Toast.makeText(
    applicationContext,
    "Welcome!",
    Toast.LENGTH_SHORT
).show()
```

### Example 3: Access resources

```kotlin
val appName = getString(R.string.app_name)
```

Using Application Context:

```kotlin
val appName = applicationContext.getString(R.string.app_name)
```

### Example 4: Access a system service

```kotlin
val notificationManager =
    getSystemService(NotificationManager::class.java)
```

Imports:

```kotlin
import android.app.NotificationManager
import android.content.Context
import android.widget.Toast
```

## 6. Context and memory leaks

A memory leak can occur when a long-lived object retains an Activity Context.

Bad example:

```kotlin
object AppManager {
    var context: Context? = null
}
```

Safer application-scoped example:

```kotlin
class AppManager(context: Context) {

    private val appContext = context.applicationContext
}
```

Use Application Context only when the object genuinely needs application-level Context.

Application Context does not automatically prevent every memory leak. Resources such as registered receivers and bound services must still be cleaned up correctly.

## 7. Starting an Activity from Application Context

When starting an Activity outside an existing Activity Context, use `FLAG_ACTIVITY_NEW_TASK`.

```kotlin
val intent = Intent(
    appContext,
    MainActivity::class.java
).apply {
    flags = Intent.FLAG_ACTIVITY_NEW_TASK
}

appContext.startActivity(intent)
```

Import:

```kotlin
import android.content.Intent
```

## 8. Best practices

- Use Activity Context for screen-specific UI operations.
- Use Application Context for suitable application-scoped operations.
- Never retain an Activity Context in a singleton.
- Avoid storing Activity Context inside ViewModels.
- Clean up registered receivers and bound services.
- Use the correct themed Context when creating UI elements.
- Do not assume Application Context is always a replacement for Activity Context.

## 9. Real-world scenarios

| Scenario | Suitable Context |
|---|---|
| Showing an Activity-themed dialog | Activity Context |
| Reading application resources | Either, depending on requirements |
| Application-scoped manager | Application Context |
| Starting an Activity from an Activity | Activity Context |
| Starting an Activity from Application Context | Application Context + NEW_TASK flag |
| Screen-specific UI operation | Activity Context |

## 10. Interview questions

1. What is Context in Android?
2. Why do we need Context?
3. What is the difference between Activity Context and Application Context?
4. What is ContextWrapper?
5. Why can storing Activity Context in a singleton cause a memory leak?
6. Can Application Context be used to show a Toast?
7. Can Application Context be used to display a themed Dialog?
8. Why is FLAG_ACTIVITY_NEW_TASK required when starting an Activity from Application Context?
9. Should a ViewModel retain an Activity Context?
10. What is the relationship between Activity and Context?

## 11. Official documentation

- https://developer.android.com/reference/android/content/Context
- https://developer.android.com/reference/android/content/ContextWrapper
- https://developer.android.com/reference/android/view/ContextThemeWrapper
- https://developer.android.com/topic/performance/memory