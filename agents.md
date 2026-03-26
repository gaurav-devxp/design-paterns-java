# Agent Instructions

Follow these instructions for every task in this project, without exception.

## Java Coding Best Practices

- **Java version**: Target Java 21. Use modern Java features where appropriate (records, sealed classes, pattern matching, text blocks, switch expressions).
- **Naming**: Use standard Java conventions — `PascalCase` for classes/interfaces, `camelCase` for methods/fields, `UPPER_SNAKE_CASE` for constants.
- **Immutability**: Prefer immutable objects. Use `final` fields and return copies of mutable collections.
- **Encapsulation**: Keep fields private. Expose only what is necessary via well-defined public APIs.
- **Interfaces over implementations**: Program to interfaces, not concrete types (e.g., `List` not `ArrayList` in signatures).
- **Null safety**: Avoid returning `null`. Use `Optional<T>` for values that may be absent.
- **Exception handling**: Use checked exceptions for recoverable conditions, unchecked for programming errors. Never silently swallow exceptions.
- **Resource management**: Always use try-with-resources for `AutoCloseable` resources.
- **Collections**: Prefer `List.of()`, `Map.of()`, `Set.of()` for unmodifiable collections. Use streams for collection transformations.
- **Generics**: Use bounded wildcards (`? extends T`, `? super T`) where appropriate. Avoid raw types.
- **Single Responsibility**: Each class and method should do one thing. Extract helpers when a method exceeds ~20-30 lines.
- **Dependency Injection**: Prefer constructor injection over field injection or setter injection.
- **Package structure**: Group by feature/pattern, not by layer.
- **No magic values**: Extract literals into named constants.

## Testing Requirements

- **Framework**: JUnit 5 (Jupiter) — already on the classpath via `pom.xml`.
- **Write tests for all new code**: Every new class or method must have corresponding unit tests.
- **Update existing tests**: When modifying existing code, update tests to reflect the changes. Never leave broken or stale tests.
- **Fix failing tests**: If a task causes any existing test to fail, fix the tests before considering the task done.
- **Test location**: Place tests under `src/test/java` mirroring the package structure of `src/main/java`.
- **Test class naming**: Name test classes `<ClassName>Test` (e.g., `SingletonTest` for `Singleton`).
- **Test method naming**: Use descriptive names that state the scenario and expected result, e.g., `getInstance_returnsSameInstance()`.
- **Unit tests**: Test each class in isolation. Mock or stub collaborators when needed.
- **Integration tests**: When a feature involves multiple collaborating classes, write at least one integration-level test that exercises the full interaction.
- **Assertions**: Use JUnit 5 `Assertions.*` methods (`assertEquals`, `assertNotNull`, `assertThrows`, etc.). Prefer `assertAll` for grouping related assertions.
- **Edge cases**: Always test boundary conditions, null inputs (where applicable), and failure paths.
- **Test coverage**: Every public method must have at least one test. Aim for full branch coverage on logic-heavy methods.
- **No skipped tests**: Do not use `@Disabled` unless there is an explicit TODO comment explaining why and what would re-enable it.

## Workflow

1. Read and understand the existing code before making changes.
2. Write or update production code following the practices above.
3. Write or update tests immediately — do not defer testing.
4. Run `mvn test` to verify all tests pass before considering any task complete.
5. Keep changes focused and minimal — do not refactor unrelated code.
