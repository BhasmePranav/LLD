# Interface Segregation Principle (ISP)

## Mandatory Points

- Create small, client-specific interfaces.
- A class should not implement methods it does not use.
- Split a large interface into role-based interfaces.
- Each interface should represent one capability.
- Clients should depend only on the methods they need.
- Keep unrelated operations in separate interfaces.
- Implement only the interfaces relevant to the class.
- Add capabilities by adding interfaces, not by expanding a common interface.

## Example

- `Worker` → `work()`
- `EatableWorker` → `eat()`
- `SleepyWorker` → `sleep()`

- `RobotWorker` implements `Worker` only.
- `HumanWorker` implements `Worker`, `EatableWorker`, and `SleepyWorker`.

## Why Three Interfaces Instead of One

- A combined interface with `work()`, `eat()`, and `sleep()` would force `RobotWorker` to implement `eat()` and `sleep()`.
- Robots need work capability, but not eating or sleeping capability.
- Humans need all three capabilities, so `HumanWorker` implements all three interfaces.
- Separate interfaces keep classes focused and prevent unused methods.

## Result

- No class is forced to implement unused methods.
- Human and robot behavior is kept separate.
- Interface changes affect only relevant clients.
