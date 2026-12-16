# Configuration Changes – Android

## What are configuration changes?
Changes in the device environment that may cause an Activity to be recreated.

Examples:
- Screen rotation
- Dark/light theme change
- Language change
- Font size change

## What happens?
1. Configuration changes.
2. Android destroys the old Activity.
3. Android creates a new Activity instance.
4. The app restores required UI state.

## Ways to handle configuration changes

### 1. onSaveInstanceState()
Saves small temporary UI state in a Bundle.

### 2. ViewModel
Retains screen-related state across Activity recreation.

### 3. Persistent storage
Stores data that must remain available after app restarts.

## Important methods
- `onSaveInstanceState()`
- `onCreate(savedInstanceState)`
- `ViewModel`

## Best practices
- Keep UI state outside the Activity when appropriate.
- Use ViewModel for screen-related state.
- Use Bundle for small temporary state.
- Avoid storing large objects in saved instance state.
- Do not disable Activity recreation just to avoid handling configuration changes.

## Real-world example
A shopping app should preserve the search query and displayed results when the user rotates the device.