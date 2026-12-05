# Encapsulation — Mandatory Rules

## Mandatory

1. Make all fields private.
2. Provide public getters to read them.
3. Change data only through public methods (no direct field access).
4. Don’t add a setter if the value shouldn’t be changed freely (for example, no `setBalance`).

## Optional (good practice, not mandatory)

- Validation inside methods.
- `final` fields.
- Exceptions.

## Detailed Mandatory Rules

## 1. Private Fields

- Declare class data as `private`.
- Do not expose fields directly.

```java
private double balance;
```

## 2. Avoid Public Setters

- Do not create setters for every field.
- Do not allow direct changes such as `setBalance()`.
- Use business methods to modify state.

```java
public void deposit(double amount) { }
public void withdrawal(double amount) { }
```

## 3. Validate State

- Constructor must validate initial values.
- Business methods must reject invalid values.
- Prevent negative or insufficient balance operations.

## 4. Protect Object Invariants

- Keep balance accurate and controlled.
- Account number should not change after creation.
- Only the class should decide how its data changes.

## 5. Minimal Public API

- Expose only required methods.
- Prefer read-only getters for sensitive values.
- Keep helper methods `private`.

## 6. Use Meaningful Methods

- Add behavior instead of exposing implementation.
- Use `deposit()` and `withdrawal()` instead of public balance mutation.

## 7. Encapsulation Checklist

- Fields are `private`.
- No unnecessary setters.
- Constructor validates input.
- Operations validate amounts.
- State changes occur only through class methods.
