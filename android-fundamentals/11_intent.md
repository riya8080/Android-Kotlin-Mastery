# Android Intent – Simple Notes

## 1. What is an Intent?
An Intent is a messaging object used to communicate between Android components.

## 2. Types of Intent

- **Explicit Intent:** Opens a specific component in our app.
- **Implicit Intent:** Requests an action from another app or Android system.

## 3. Passing Data
Use `putExtra()` to send data and `getIntExtra()` or `getStringExtra()` to receive it.

## 4. Activity Result API
Use `registerForActivityResult()` to receive a result from another Activity.

## 5. Intent Filter
Intent filters declare which implicit actions a component can handle.

## 6. Real-World Examples
- Open Product screen.
- Share text with another app.
- Open a website.
- Open the dialer.
- Pass data between Activities.

## 7. Best Practices
- Prefer explicit Intents for internal navigation.
- Validate incoming Intent data.
- Avoid passing large objects; pass IDs instead.
- Set `android:exported="false"` for internal-only Activities.

**Remember:** Explicit Intent = specific component. Implicit Intent = requested action.