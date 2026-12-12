# State Design Pattern

## Mandatory Implementation Steps

1. **Create a state interface**

   ```java
   public interface TrafficLightState {
       void setNextState(TrafficLight context);
       void displayCurrentState();
   }
   ```

   Every state must implement both behavior and transition operations.

2. **Create the context class**

   ```java
   public class TrafficLight {
       private TrafficLightState state;

       public TrafficLight() {
           this.state = new RedState();
       }

       public void setState(TrafficLightState state) {
           if (state != null) {
               this.state = state;
           }
       }

       public void show() {
           state.displayCurrentState();
       }

       public void changeSignal() {
           state.setNextState(this);
       }
   }
   ```

   The context:

   - Stores the current state.
   - Delegates behavior to that state.
   - Gives concrete states a reference to itself for transitions.

3. **Create concrete state classes**

   ```java
   public class RedState implements TrafficLightState {
       @Override
       public void setNextState(TrafficLight context) {
           context.setState(new GreenState());
       }

       @Override
       public void displayCurrentState() {
           System.out.println("RED: STOP");
       }
   }
   ```

   ```java
   public class GreenState implements TrafficLightState {
       @Override
       public void setNextState(TrafficLight context) {
           context.setState(new YellowState());
       }

       @Override
       public void displayCurrentState() {
           System.out.println("GREEN: GO");
       }
   }
   ```

   ```java
   public class YellowState implements TrafficLightState {
       @Override
       public void setNextState(TrafficLight context) {
           context.setState(new RedState());
       }

       @Override
       public void displayCurrentState() {
           System.out.println("YELLOW: WAIT");
       }
   }
   ```

4. **Initialize the context with a starting state**

   ```java
   public TrafficLight() {
       this.state = new RedState();
   }
   ```

5. **Call context methods from the client**

   ```java
   TrafficLight signal = new TrafficLight();

   signal.show();
   signal.changeSignal();
   signal.show();
   ```

## Class Diagram

```mermaid
classDiagram
    direction LR

    class TrafficLightState {
        <<interface>>
        +setNextState(TrafficLight context)
        +displayCurrentState()
    }

    class TrafficLight {
        -TrafficLightState state
        +TrafficLight()
        +setState(TrafficLightState)
        +show()
        +changeSignal()
    }

    class RedState {
        +setNextState(TrafficLight context)
        +displayCurrentState()
    }

    class GreenState {
        +setNextState(TrafficLight context)
        +displayCurrentState()
    }

    class YellowState {
        +setNextState(TrafficLight context)
        +displayCurrentState()
    }

    TrafficLightState <|.. RedState
    TrafficLightState <|.. GreenState
    TrafficLightState <|.. YellowState
    TrafficLight o--> TrafficLightState : current state
    RedState ..> TrafficLight : transitions
    GreenState ..> TrafficLight : transitions
    YellowState ..> TrafficLight : transitions
```

## State Transition Diagram

```mermaid
stateDiagram-v2
    [*] --> Red
    Red --> Green
    Green --> Yellow
    Yellow --> Red

    Red: STOP
    Green: GO
    Yellow: WAIT
```

## Complete Request Flow

```text
TrafficLight signal = new TrafficLight()
        |
        v
initial state = RedState

signal.show()
        |
        v
RedState.displayCurrentState()
        |
        v
RED: STOP

signal.changeSignal()
        |
        v
RedState.setNextState(signal)
        |
        v
signal.setState(new GreenState())

signal.show()
        |
        v
GREEN: GO

signal.changeSignal()
        |
        v
GreenState.setNextState(signal)
        |
        v
signal.setState(new YellowState())

signal.changeSignal()
        |
        v
YellowState.setNextState(signal)
        |
        v
signal.setState(new RedState())
```

## How the Variables Work

### `state` in `TrafficLight`

```java
private TrafficLightState state;
```

- Stores the object representing the current behavior.
- Must change as the traffic light changes state.
- Therefore it is not `final`.
- It is private so external code cannot change it directly.

### `setState()`

```java
public void setState(TrafficLightState state) {
    if (state != null) {
        this.state = state;
    }
}
```

- Replaces the context's current state.
- The null check prevents an invalid state from stopping behavior.

### `context` in `setNextState()`

```java
public void setNextState(TrafficLight context)
```

The concrete state receives the context so it can update:

```java
context.setState(new GreenState());
```

The state does not change a field on itself. It tells the `TrafficLight` context to replace the current state.

## Why State is Used

Use State when:

- An object's behavior changes based on internal state.
- The same method has different behavior in different states.
- State-specific logic should not be placed in a large `if` or `switch` chain.
- Transitions are a controlled part of the object lifecycle.
- New states may be added later.

## Benefits

- Separates behavior for each state.
- Removes state-dependent conditional logic from the context.
- Makes transitions explicit.
- Makes adding a new state easier.
- Keeps state behavior and data independent.
- Makes state behavior easier to test.

## Important Mistakes to Remember

### 1. Keep the State Interface Shared

All concrete states must implement the same interface:

```java
RedState implements TrafficLightState
GreenState implements TrafficLightState
YellowState implements TrafficLightState
```

Otherwise the context cannot exchange them through one variable.

### 2. Do Not Store Multiple Independent Flags

Wrong:

```java
boolean isRed;
boolean isGreen;
boolean isYellow;
```

Correct:

```java
private TrafficLightState state;
```

The state object represents behavior and transition rules in one place.

### 3. Do Not Implement Every State in `TrafficLight`

Wrong:

```java
if (state.equals("RED")) {
    // red behavior
} else if (state.equals("GREEN")) {
    // green behavior
}
```

Correct: delegate to `TrafficLightState` implementations.

### 4. Do Not Make the Current State `final`

Wrong for a changing context:

```java
private final TrafficLightState state;
```

There must be reassignment:

```java
state = new GreenState();
```

Use `final` only if the context will never change state.

### 5. Keep State Transition Ownership Clear

In this implementation, the concrete state decides the next state:

```java
RedState -> GreenState
GreenState -> YellowState
YellowState -> RedState
```

The context is responsible for storing and exposing the current state.

You may instead move transitions into the context, but keep one consistent ownership model.

### 6. Do Not Return a New State as an Unused Value

The transition must pass it into the context:

```java
context.setState(new GreenState());
```

This does not work if the state object is created but never assigned:

```java
new GreenState(); // created, but current state is unchanged
```

### 7. Name State Classes Consistently

Use:

```java
RedState
GreenState
YellowState
```

Avoid inconsistent names such as:

```java
RedStat
```

Class names and file names should match, for example `RedState.java` contains `public class RedState`.

### 8. Prevent Invalid Null States

```java
public void setState(TrafficLightState state) {
    if (state != null) {
        this.state = state;
    }
}
```

Otherwise, `show()` or `changeSignal()` would call methods on `null`.

## Field and Visibility Guidance

### Context State Field

```java
private TrafficLightState state;
```

- `private`: external classes should not directly replace it.
- Not `final`: state changes at runtime.

### Concrete State Fields

In this example, concrete states have no fields.

If they need immutable configuration:

```java
private final int duration;
```

would be appropriate.

### Class Visibility

Use `public` for classes accessed by the client or created from other packages.

Use `private` for internal fields.

Use `protected` only when a subclass needs direct access.

## State vs. Strategy

Both patterns store an interface implementation in a context.

### State

- The object changes behavior because it is in a state.
- States commonly decide which state comes next.
- The transition is part of object behavior.

### Strategy

- The context explicitly selects an algorithm.
- Switching strategies is usually initiated by the client or configuration.
- Concrete strategies do not normally represent lifecycle states.

## Package Corrections Applied

Current naming and consistency improvements:

- Renamed `RedStat` to `RedState`.
- Renamed the source file to `RedState.java`.
- Updated `TrafficLight` and `YellowState` to use `RedState`.
- Added a null guard to `TrafficLight.setState()`.

The state transition cycle remains:

```text
Red -> Green -> Yellow -> Red
```
