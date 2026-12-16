# Android Permissions – Notes

## What are permissions?
Permissions control access to protected Android features and user data.

## Permission types
- Normal: Usually granted automatically.
- Dangerous: Requires runtime user approval.
- Special: Requires a separate system settings flow.

## Two important steps
1. Declare the permission in `AndroidManifest.xml`.
2. Request runtime approval when required.

## BLE permissions (Android 12+)
- `BLUETOOTH_SCAN` – Discover nearby devices.
- `BLUETOOTH_CONNECT` – Communicate with Bluetooth devices.
- `BLUETOOTH_ADVERTISE` – Make the device discoverable.

## Runtime permission APIs
- `ContextCompat.checkSelfPermission()`
- `ActivityResultContracts.RequestPermission()`
- `ActivityResultContracts.RequestMultiplePermissions()`

## Notification permission
- `POST_NOTIFICATIONS`
- Runtime permission introduced in Android 13 (API 33).

## Best practices
- Request only permissions required by a feature.
- Explain why the permission is needed.
- Handle denial gracefully.
- Check permission before accessing protected features.
- Never assume permission remains granted.

## Real-world example
A BLE app requests scan permission before discovering nearby devices and connect permission before communicating with a device.