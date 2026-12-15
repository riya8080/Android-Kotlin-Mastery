# Android Kotlin Mastery – Coding Standards

## 1. General Principles

- Use Kotlin as the primary programming language.
- Prefer readable, maintainable and testable code.
- Follow official Android and Kotlin recommendations.
- Avoid unnecessary complexity and duplicated code.
- Use stable Android and Kotlin APIs.
- Write code with production-level quality in mind.

## 2. Kotlin Standards

- Use `val` by default.
- Use `var` only when mutation is required.
- Prefer meaningful variable and function names.
- Use null safety instead of unnecessary `!!`.
- Use data classes for suitable data models.
- Use sealed classes or interfaces for well-defined state hierarchies.
- Prefer immutable collections where possible.
- Use extension functions when they improve readability.
- Avoid deeply nested conditions and functions.

## 3. Android Architecture

- Follow MVVM as the primary architecture initially.
- Separate UI, business logic and data responsibilities.
- Use ViewModel for screen-related state and logic.
- Use Repository to coordinate data sources.
- Keep Activities and Composables focused on UI responsibilities.
- Introduce Clean Architecture and modularization as the project advances.

## 4. UI Development

- Use Jetpack Compose as the primary UI toolkit.
- Learn XML layouts and ViewBinding for existing projects.
- Follow Material Design guidelines.
- Keep UI state separate from business logic.
- Avoid putting networking or database operations directly inside UI components.
- Use lifecycle-aware state collection.

## 5. Asynchronous Programming

- Use Kotlin Coroutines for asynchronous operations.
- Use Flow for streams of data.
- Use StateFlow for observable UI state where appropriate.
- Respect structured concurrency.
- Avoid blocking the main thread.
- Handle cancellation and exceptions correctly.

## 6. Networking

- Use Retrofit and OkHttp for networking examples.
- Use Kotlin Serialization for JSON parsing.
- Keep API interfaces separate from repositories.
- Handle loading, success and error states.
- Never hardcode secrets, access tokens or private credentials.
- Do not log sensitive user information.

## 7. Database and Local Storage

- Use Room for structured local database storage.
- Use DataStore for suitable preferences and small key-value settings.
- Keep data access behind repository abstractions.
- Use background execution for database operations.
- Consider offline-first behaviour where appropriate.

## 8. Dependency Injection

- Learn dependency injection fundamentals first.
- Use Hilt for dependency injection in the main learning projects.
- Avoid manually creating complex dependency graphs.
- Keep dependencies explicit and testable.

## 9. Security

- Follow least-privilege principles.
- Request only necessary Android permissions.
- Use Android Keystore for appropriate cryptographic key storage.
- Avoid storing credentials in plain text.
- Validate data received from external sources.
- Follow secure networking practices.

## 10. Testing

- Write unit tests for business logic.
- Test ViewModels and repositories.
- Test coroutine and Flow behaviour.
- Add UI tests for important user journeys.
- Keep code testable through clear responsibilities and dependency injection.

## 11. Naming Conventions

| Element | Convention | Example |
|---|---|---|
| Class | PascalCase | `LoginViewModel` |
| Function | camelCase | `loadUserProfile()` |
| Variable | camelCase | `userName` |
| Constant | UPPER_SNAKE_CASE | `BASE_URL` |
| Package | lowercase | `com.example.mastery` |
| Composable | PascalCase | `LoginScreen` |

## 12. Git Workflow

Use meaningful commit messages.

Examples:

- `docs: add Android architecture notes`
- `feat: add activity lifecycle example`
- `fix: handle null API response`
- `test: add ViewModel unit tests`
- `refactor: extract repository layer`

Before pushing:

1. Build the project.
2. Run relevant tests.
3. Review changed files.
4. Check that secrets and local configuration files are not committed.
5. Commit and push changes.

## 13. Documentation Standards

For every learning module, maintain:

- Concept notes
- Practical examples
- Exercises
- Interview questions
- Official documentation references

Documentation should explain not only what the code does, but also why the implementation is used and 
where it is useful in real Android applications.

---

**Goal:** Write Android Kotlin code that is readable, scalable, secure, testable and suitable for real-world production applications.