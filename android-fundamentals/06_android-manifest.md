# Android Manifest – Notes

## 1. What is AndroidManifest.xml?

`AndroidManifest.xml` is an essential Android application configuration file. It provides information about the app to Android build tools, the Android operating system and Google Play.

**Location:** `app/src/main/AndroidManifest.xml`

## 2. Why is it needed?

- Declares app components.
- Declares permissions required by the app.
- Defines intent filters.
- Provides app-level configuration.
- Declares hardware or software features when required.

## 3. Important Manifest elements

| Element | Responsibility |
|---|---|
| `<manifest>` | Root XML element |
| `<uses-permission>` | Declares required permissions |
| `<application>` | App-wide configuration |
| `<activity>` | Registers an Activity |
| `<service>` | Registers a Service |
| `<receiver>` | Registers a BroadcastReceiver |
| `<provider>` | Registers a ContentProvider |
| `<intent-filter>` | Declares intent-handling capabilities |
| `<uses-feature>` | Declares hardware/software feature requirements |

## 4. Launcher Activity

A launcher Activity commonly contains:

- `android:name` – Activity class.
- `android:exported="true"` – allows external launch in this launcher scenario.
- `ACTION_MAIN` – main entry action.
- `CATEGORY_LAUNCHER` – launcher category.

The `MAIN` action and `LAUNCHER` category together identify the app's launcher entry point.

## 5. Permissions

A permission is declared using `<uses-permission>`.

Example:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Some permissions also require a runtime request. A Manifest declaration alone does not grant those permissions.

## 6. Manifest merging

Android build tools merge Manifest declarations from:
- The app's main source set.
- Build variants and other source sets.
- Included libraries and dependencies.

Use Android Studio's **Merged Manifest** tab to inspect the final result and identify where declarations came from.

## 7. Internal working

1. The developer declares app configuration in XML.
2. Android build tools process and merge Manifest files.
3. The packaged Manifest is made available to the Android platform.
4. Android uses the declarations to understand app components, permissions and intent-filter capabilities.

## 8. Real-world use

In a BLE application, the Manifest registers the app's Activity and declares the permissions required for the Bluetooth operations supported by the app. The exact permissions depend on the Android versions and features being used.

## 9. Official documentation

- https://developer.android.com/guide/topics/manifest/manifest-intro
- https://developer.android.com/build/manage-manifests
- https://developer.android.com/guide/components/activities/intro-activities

## 10. Key takeaway

The Manifest is the app's declaration to the Android system. It does not implement the app's behavior; it tells Android about the app's components, permissions and capabilities.