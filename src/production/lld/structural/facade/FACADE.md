# Facade Design Pattern

## What Is the Facade Pattern?

The **Facade** pattern provides a simple, high-level interface to a set of complex subsystem classes.

It does not replace the subsystem classes. It organizes and coordinates them behind one easier-to-use API.

In this package:

- `HomeTheaterFacade` is the facade.
- `Projector`, `SoundSystem`, and `Lights` are subsystems.
- `TheaterManger` is the client.

## When to Use It

Use the Facade pattern when:

- A client must coordinate several classes to perform one operation.
- Subsystem setup or operation order is complex.
- The client should not know subsystem implementation details.
- You want one stable entry point while subsystems may change internally.
- An existing library exposes many low-level APIs.

A facade is useful for simplifying interaction, not for hiding every subsystem capability forever. Subsystems can still be accessed directly when advanced behavior is required.

## Core Structure

```text
TheaterManger / Client
        |
        | calls startMovie() / endMovie()
        v
HomeTheaterFacade
        |
        +--> Projector
        +--> SoundSystem
        +--> Lights
```

## How to Implement It

### 1. Identify the Subsystems

Create or identify classes that perform lower-level operations.

```java
public class Projector {
    public void on() {}
    public void wideScreen() {}
    public void off() {}
}

public class SoundSystem {
    public void soundOn() {}
    public void setSound(int level) {}
    public void soundOff() {}
}

public class Lights {
    public void lightsOn() {}
    public void lightsOff() {}
}
```

Each subsystem should remain focused on one responsibility.

### 2. Create the Facade

The facade contains references to the subsystems and exposes higher-level operations.

```java
public class HomeTheaterFacade {
    private final Projector projector;
    private final SoundSystem soundSystem;
    private final Lights lights;

    public HomeTheaterFacade(
            Projector projector,
            SoundSystem soundSystem,
            Lights lights) {
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.lights = lights;
    }

    public void startMovie() {
        projector.on();
        projector.wideScreen();
        soundSystem.soundOn();
        soundSystem.setSound(11);
        lights.lightsOff();
    }

    public void endMovie() {
        projector.off();
        soundSystem.soundOff();
        lights.lightsOn();
    }
}
```

`startMovie()` is a meaningful workflow, not merely another name for one method. It correctly coordinates all subsystems.

### 3. Use Constructor Injection

The current package passes real subsystem objects into the facade:

```java
HomeTheaterFacade facade = new HomeTheaterFacade(
    new Projector(),
    new SoundSystem(),
    new Lights()
);
```

Constructor injection makes subsystem dependencies explicit:

- Each dependency is visible in the constructor.
- A test can provide mock or fake subsystem objects.
- The facade is not responsible for deciding how to construct dependencies.
- Subsystem configuration can happen before facade construction.

This works especially well if the subsystem classes are interfaces or abstract types.

### 4. Keep the Client Simple

```java
public class TheaterManger {
    public static void main(String[] args) {
        HomeTheaterFacade facade = new HomeTheaterFacade(
            new Projector(),
            new SoundSystem(),
            new Lights()
        );

        facade.startMovie();
        facade.endMovie();
    }
}
```

The client calls only two high-level operations and does not manage five or more low-level calls.

## Execution Flow: Starting a Movie

```text
TheaterManger
      |
      | facade.startMovie()
      v
HomeTheaterFacade.startMovie()
      |
      +--> projector.on()
      +--> projector.wideScreen()
      +--> soundSystem.soundOn()
      +--> soundSystem.setSound(11)
      +--> lights.lightsOff()
```

The facade controls the operation order. The client does not need to remember that the projector, sound system, and lights must be configured in this sequence.

## Execution Flow: Ending a Movie

```text
TheaterManger
      |
      | facade.endMovie()
      v
HomeTheaterFacade.endMovie()
      |
      +--> projector.off()
      +--> soundSystem.soundOff()
      +--> lights.lightsOn()
```

## Flow Diagram

```mermaid
sequenceDiagram
    participant Client as TheaterManger / Client
    participant Facade as HomeTheaterFacade
    participant Projector as Projector
    participant Sound as SoundSystem
    participant Lights as Lights

    Client->>Facade: startMovie()
    Facade->>Projector: on()
    Facade->>Projector: wideScreen()
    Facade->>Sound: soundOn()
    Facade->>Sound: setSound(11)
    Facade->>Lights: lightsOff()

    Client->>Facade: endMovie()
    Facade->>Projector: off()
    Facade->>Sound: soundOff()
    Facade->>Lights: lightsOn()
```

## Without the Facade

A client would need to know and coordinate all subsystem operations:

```java
Projector projector = new Projector();
SoundSystem soundSystem = new SoundSystem();
Lights lights = new Lights();

projector.on();
projector.wideScreen();
soundSystem.soundOn();
soundSystem.setSound(11);
lights.lightsOff();
```

At the end:

```java
projector.off();
soundSystem.soundOff();
lights.lightsOn();
```

Problems with this approach:

- The client knows every subsystem detail.
- A required operation sequence is repeated wherever used.
- Changing subsystem APIs can require changes in every client.
- It is easier for a client to forget or incorrectly order a step.

## Constructor Choices

### Constructor Injection

```java
public HomeTheaterFacade(Projector projector,
                         SoundSystem soundSystem,
                         Lights lights) {
    this.projector = projector;
    this.soundSystem = soundSystem;
    this.lights = lights;
}
```

Use this when:

- Subsystem objects need custom configuration.
- Subsystem implementations may change.
- Unit testing with mocks or fake objects is important.
- Construction should be controlled outside the facade.

### No-Argument Constructor

```java
public HomeTheaterFacade() {
    this(new Projector(), new SoundSystem(), new Lights());
}

public HomeTheaterFacade(Projector projector,
                         SoundSystem soundSystem,
                         Lights lights) {
    this.projector = projector;
    this.soundSystem = soundSystem;
    this.lights = lights;
}
```

This version provides a convenient default while preserving constructor injection.

Use it when:

- Default subsystem objects are sufficient for normal use.
- You want simpler client code.
- Custom subsystem objects are still needed for testing or configuration.

The no-argument constructor creates concrete objects, so the injected-constructor version provides more flexibility.

## Benefits

- Reduces the number of calls visible to clients.
- Hides subsystem complexity and operation order.
- Centralizes workflows such as `startMovie()` and `endMovie()`.
- Reduces coupling between clients and subsystem APIs.
- Makes subsystem internals easier to modify without changing every client.
- Provides a clear, domain-focused API.
- Improves readability of client code.
- Allows constructor-injected dependencies for testing.

## What the Facade Should and Should Not Contain

### Should Contain

- References to subsystems.
- High-level workflow methods.
- Required operation ordering.
- Translation from a simple workflow to subsystem calls.

### Should Avoid

- Complex business rules unrelated to coordinating subsystems.
- Duplicating every low-level method with no simplification.
- Hiding advanced subsystem behavior that users genuinely need.
- Giving its own `main()` method too many responsibilities.

The facade reduces complexity; it is not a business-logic container or a replacement for every subsystem.

## Common Mistakes

- Making a facade that only wraps one class; then it adds little value.
- Exposing many low-level subsystem methods in the facade as well.
- Forcing every client through a facade even when direct subsystem access is correct.
- Creating subsystem objects internally when test injection is required.
- Putting all system rules into the facade instead of their appropriate domain classes.
- Treating the facade as the same as a Singleton or Adapter.

## Facade vs. Adapter

- **Facade** simplifies a large or complex subsystem behind a simple API.
- **Adapter** converts one interface into another compatible interface.

For example, `HomeTheaterFacade.startMovie()` coordinates three subsystems. An adapter might convert `pay()` into `payViaPaypal()`.

## Facade vs. Decorator

- **Facade** provides a simpler outward interface.
- **Decorator** adds behavior around an existing object dynamically.

A facade reduces the number of objects and calls the client understands. A decorator keeps the same interface while extending behavior through nested wrappers.

## Package Improvement

A clearer package name for the client could be `TheaterManager`, since `TheaterManger` appears to contain a spelling mistake.

Another improvement is to add a no-argument convenience constructor while retaining constructor injection:

```java
public HomeTheaterFacade() {
    this(new Projector(), new SoundSystem(), new Lights());
}
```

This keeps the current design testable while making normal construction shorter.
