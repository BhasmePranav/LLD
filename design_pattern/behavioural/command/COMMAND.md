# Command Design Pattern

## Mandatory Implementation Steps

### 1. Create the Command Interface

The command interface defines one operation that an invoker can call:

```java
public interface Command {
    void execute();
}
```

The invoker should depend on `Command`, not on TV methods or concrete command classes.

### 2. Create the Receiver

The receiver is the real object that performs the work:

```java
public class TV {
    public void turnOnTV() {
        System.out.println("TV turned ON");
    }

    public void turnOffTV() {
        System.out.println("TV turned OFF");
    }

    public void setVolume(int level) {
        System.out.println("Volume set to " + level);
    }

    public void changeChannelTo(int channel) {
        System.out.println("Playing channel " + channel);
    }
}
```

The receiver should contain real behavior. It should not know about `RemoteController` or `Command`.

### 3. Create Concrete Command Classes

Each command stores:

- The receiver it acts on.
- Any parameters required by the receiver operation.

Example:

```java
public class TurnOnTV implements Command {
    private final TV tv;

    public TurnOnTV(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOnTV();
    }
}
```

Other examples:

```java
public class SetVolume implements Command {
    private final TV tv;
    private final int level;

    public SetVolume(TV tv, int level) {
        this.tv = tv;
        this.level = level;
    }

    @Override
    public void execute() {
        tv.setVolume(level);
    }
}
```

```java
public class SetChannel implements Command {
    private final TV tv;
    private final int channel;

    public SetChannel(TV tv, int channel) {
        this.tv = tv;
        this.channel = channel;
    }

    @Override
    public void execute() {
        tv.changeChannelTo(channel);
    }
}
```

### 4. Create the Invoker

The invoker stores commands and exposes buttons or methods that execute them:

```java
public class RemoteController {
    private Command on;
    private Command off;
    private Command volume;
    private Command channel;

    public void setOn(Command on) {
        this.on = on;
    }

    public void setOff(Command off) {
        this.off = off;
    }

    public void setVolume(Command volume) {
        this.volume = volume;
    }

    public void setChannel(Command channel) {
        this.channel = channel;
    }

    public void pressOn() {
        if (on != null) {
            on.execute();
        }
    }

    public void pressOff() {
        if (off != null) {
            off.execute();
        }
    }

    public void pressVolume() {
        if (volume != null) {
            volume.execute();
        }
    }

    public void pressChannel() {
        if (channel != null) {
            channel.execute();
        }
    }
}
```

The invoker does not execute TV operations directly. It calls `execute()` on a command.

### 5. Create Command Objects in the Client

```java
TV tv = new TV();

Command on = new TurnOnTV(tv);
Command off = new TurnOffTV(tv);
Command volume = new SetVolume(tv, 7);
Command channel = new SetChannel(tv, 1212);
```

### 6. Assign Commands to Remote Buttons

```java
RemoteController remote = new RemoteController();

remote.setOn(on);
remote.setOff(off);
remote.setVolume(volume);
remote.setChannel(channel);
```

### 7. Execute Commands through the Remote

```java
remote.pressOn();
remote.pressOff();
remote.pressVolume();
remote.pressChannel();
```

## Main Class Diagram

```mermaid
classDiagram
    direction LR

    class Command {
        <<interface>>
        +execute() void
    }

    class TurnOnTV {
        -TV tv
        +execute() void
    }

    class TurnOffTV {
        -TV tv
        +execute() void
    }

    class SetVolume {
        -TV tv
        -int level
        +execute() void
    }

    class SetChannel {
        -TV tv
        -int channel
        +execute() void
    }

    class TV {
        +turnOnTV() void
        +turnOffTV() void
        +setVolume(int) void
        +changeChannelTo(int) void
    }

    class RemoteController {
        -Command on
        -Command off
        -Command volume
        -Command channel
        +setOn(Command) void
        +setOff(Command) void
        +setVolume(Command) void
        +setChannel(Command) void
        +pressOn() void
        +pressOff() void
        +pressVolume() void
        +pressChannel() void
    }

    class Viewer {
        +main(String[] args)
    }

    Command <|.. TurnOnTV
    Command <|.. TurnOffTV
    Command <|.. SetVolume
    Command <|.. SetChannel

    TurnOnTV --> TV : calls
    TurnOffTV --> TV : calls
    SetVolume --> TV : calls
    SetChannel --> TV : calls

    RemoteController o--> Command : stores
    Viewer --> TV : creates receiver
    Viewer --> RemoteController : configures and presses
```

## Remote Assignment Diagram

```mermaid
flowchart LR
    V[Viewer / Client]

    subgraph RC[RemoteController / Invoker]
        ON[on slot]
        OFF[off slot]
        VOL[volume slot]
        CH[channel slot]
    end

    subgraph CMD[Concrete Commands]
        CON[TurnOnTV]
        COFF[TurnOffTV]
        CVOL[SetVolume]
        CCH[SetChannel]
    end

    subgraph TVR[TV / Receiver]
        TON[turnOnTV]
        TOFF[turnOffTV]
        SVOL[setVolume]
        CHTO[changeChannelTo]
    end

    V -->|setOn| ON
    V -->|setOff| OFF
    V -->|setVolume| VOL
    V -->|setChannel| CH

    ON --> CON
    OFF --> COFF
    VOL --> CVOL
    CH --> CCH

    CON --> TON
    COFF --> TOFF
    CVOL --> SVOL
    CCH --> CHTO

    V -->|pressOn| ON
    V -->|pressOff| OFF
    V -->|pressVolume| VOL
    V -->|pressChannel| CH
```

## How One Remote Button Works

```java
remote.setVolume(volume);
remote.pressVolume();
```

Execution flow:

```text
Viewer
  |
  | setVolume(volume)
  v
RemoteController.volume = volume

Viewer
  |
  | pressVolume()
  v
RemoteController.pressVolume()
  |
  | volume.execute()
  v
SetVolume.execute()
  |
  | tv.setVolume(level)
  v
TV.setVolume(7)
```

The `setVolume(volume)` and `pressVolume()` methods have completely different responsibilities:

- `setVolume(Command)` **stores** the command.
- `pressVolume()` **executes** the stored command.

## Complete Example

```java
TV tv = new TV();

RemoteController remote = new RemoteController();

remote.setOn(new TurnOnTV(tv));
remote.setOff(new TurnOffTV(tv));
remote.setVolume(new SetVolume(tv, 7));
remote.setChannel(new SetChannel(tv, 1212));

remote.pressOn();
remote.pressOff();
remote.pressVolume();
remote.pressChannel();
```

## Field Visibility and `final`

### Receiver fields in concrete commands

Use `private final` when the receiver and parameters should not change:

```java
private final TV tv;
private final int level;

public SetVolume(TV tv, int level) {
    this.tv = tv;
    this.level = level;
}
```

Why:

- The receiver is assigned once by the constructor.
- The command retains the same receiver and argument.
- It prevents accidental reassignment.
- `final` improves object immutability and readability.

### Remote button slots

These fields should usually not be `final` if the remote is configured later:

```java
private Command on;
private Command off;
private Command volume;
private Command channel;
```

They are assigned by setter methods:

```java
public void setOn(Command on) {
    this.on = on;
}
```

If constructor injection is used, they can be `final`:

```java
private final Command on;
private final Command off;

public RemoteController(Command on, Command off) {
    this.on = on;
    this.off = off;
}
```

### `private`

Use `private` when a field is implementation detail:

- Concrete command receiver references.
- Remote button command slots.
- Command parameters.

Use `protected` only when subclasses need direct field access.

### `protected`

This simple Command implementation does not need `protected` fields. `protected` is useful in inheritance hierarchies, for example:

```java
protected TV tv;
```

But this package has no need for subclasses of `SetVolume`, so `private final` is better.

### `public`

Keep fields private. Public methods expose behavior:

```java
public void execute();
public void pressVolume();
```

### Summary

| Field | Recommended visibility | `final`? | Reason |
|---|---|---|---|
| `TV tv` in command | `private` | Yes | Receiver does not change |
| `int level/channel` in command | `private` | Yes | Argument is fixed |
| Remote button command | `private` | No if setter changes it | Button can be reconfigured |
| Remote button command | `private final` | Yes if constructor injects it | Button never changes |

## Setter vs. Press Method

### Setter

Stores a command:

```java
remote.setVolume(volume);
```

Name is `set...` because it updates a remote slot.

### Press Method

Runs the stored command:

```java
remote.pressVolume();
```

Name is `press...` because it represents a remote button action.

## Important Mistakes to Remember

### 1. Do Not Put Receiver Logic in the Invoker

Wrong:

```java
public void pressOn() {
    tv.turnOnTV();
}
```

Correct:

```java
public void pressOn() {
    on.execute();
}
```

The remote should ask the command to execute.

### 2. Do Not Confuse Setter and Press Names

Wrong:

```java
remote.setVolume();
```

That parameterless method appears to set a slot but executes instead.

Correct:

```java
remote.setVolume(volume); // configure
remote.pressVolume();     // execute
```

### 3. Do Not Execute Commands Directly when the Invoker Should Own Execution

Wrong for this remote example:

```java
volume.execute();
channel.execute();
```

Correct:

```java
remote.pressVolume();
remote.pressChannel();
```

Direct execution is still possible, but bypasses the configured invoker.

### 4. Do Not Reuse the Same Set Method for Two Responsibilities

Your previous overloaded pattern had:

```java
setVolume(Command volume)
setVolume()
```

They had different behavior and roles. This is confusing. Separate setter and button action methods.

### 5. Do Not Use Concrete Classes in the Invoker

Wrong:

```java
private TurnOnTV on;
private SetVolume volume;
```

Correct:

```java
private Command on;
private Command volume;
```

The interface makes the remote extensible.

### 6. Do Not Allow a Missing Slot to Crash the Program

Use null checks:

```java
if (on != null) {
    on.execute();
}
```

A better design can initialize all slots with a `NoCommand` implementation.

### 7. Do Not Put User Interface Decisions into the Receiver

`TV` should implement device behavior:

```java
turnOnTV();
setVolume(level);
```

It should not know whether the request came from a remote, menu, API, or script.

### 8. Do Not Skip the Common Interface

Every concrete command must implement `Command`:

```java
public class TurnOffTV implements Command
```

This lets the invoker store all commands in `Command` variables.

### 9. Optional Undo

A complete command system may require:

```java
void execute();
void undo();
```

Undo is optional unless history and reversal are required. Your current package does not implement undo, and that is acceptable for a basic Command example.

## Benefits

- Decouples the invoker from the receiver.
- Turns operations into reusable objects.
- Makes button or menu configuration changeable at runtime.
- Supports queues and delayed execution.
- Supports undo/redo when commands store previous state.
- Allows logging and operation history.
- Makes receiver APIs easier to replace.

## When to Use It

Use Command when:

- UI actions must execute operations dynamically.
- The invoker should not depend on receiver classes.
- Requests need queuing or logging.
- Undo/redo is required.
- Commands must be passed, stored, scheduled, or composed.

## Package Summary

Your package now has the correct roles:

- `Command` = common action contract.
- `TV` = receiver.
- `TurnOnTV`, `TurnOffTV`, `SetVolume`, `SetChannel` = concrete commands.
- `RemoteController` = invoker.
- `Viewer` = client.

The `set...` methods should configure remote slots; `press...` methods should execute stored commands.
