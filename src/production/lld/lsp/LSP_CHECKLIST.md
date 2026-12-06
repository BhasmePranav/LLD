# Liskov Substitution Principle (LSP)

## Mandatory Points

- A subclass must be substitutable for its parent class.
- Client code using a base type must not break with a subclass.
- Subclasses must preserve the parent contract.
- Do not weaken or contradict expected parent behavior.
- A subclass should not throw unexpected exceptions for parent operations.
- Do not force subclasses to implement methods they cannot support.
- Use a separate interface for capabilities not shared by every subtype.
- Use composition or a capability interface when inheritance does not fit.

## Project Example

```text
Bird
 └── walk()

Flyable
 └── fly()

Sparrow ──extends── Bird
        └──implements── Flyable

Penguin ──extends── Bird
```

## Correct Usage

- `Bird` contains behavior common to all birds: `walk()`.
- `Sparrow` is a `Bird` and a `Flyable`.
- `Penguin` is a `Bird` but is not `Flyable`.
- Calling `walk()` through a `Bird` reference works for both birds.
- Calling `fly()` only through `Flyable` supports flying birds.

## Mandatory Rule

- Do not place `fly()` in `Bird` if some birds cannot fly.
- Do not make `Penguin` implement `Flyable` if it cannot fly.
- In `BirdHandler`, avoid calling `fly()` on a `Bird` reference.
- Use `Flyable s = new Sparrow()` for flying behavior.
