# Android Process Death – Notes

## What is Process Death?
Android terminates an app process, commonly to reclaim system memory.

## Difference

- Activity recreation: Activity is recreated, but the process remains alive.
- Process death: The app process is terminated and may later be recreated.

## State management

- Activity variables: Do not survive recreation.
- ViewModel: Survives configuration changes, not process death.
- SavedStateHandle: Restores small UI state after system-initiated process death when saved state is available.
- onSaveInstanceState(): Saves small temporary UI state.
- Room / DataStore: Stores persistent application data.

## Important API
`SavedStateHandle`

## Best practices
- Store small UI values in saved state.
- Use ViewModel for screen state.
- Use Room or DataStore for important persistent data.
- Reload large data from the repository.
- Never depend only on Activity variables.

## Real-world example
A shopping app saves the selected product ID and reloads product details when Android recreates the app after process death.

## Remember
ViewModel alone does not survive process death.