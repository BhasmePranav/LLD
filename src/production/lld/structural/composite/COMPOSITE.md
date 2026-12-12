# Composite Design Pattern

## What Is the Composite Pattern?

The **Composite** pattern lets you treat individual objects and groups of objects through the same interface.

It is useful when objects form a **tree structure**:

- Individual objects are **leaves**.
- Containers that hold other objects are **composites**.
- Clients use the same component interface for leaves and composites.

In this package:

- `FileSystem` is the component interface.
- `File` is the leaf.
- `Folder` is the composite.
- `Computer` is the client.

## When to Use It

Use Composite when:

- Objects naturally form a tree hierarchy.
- A client should process leaves and groups consistently.
- Operations on a group must include operations on all its children.
- You need nested combinations such as folders inside folders.
- You want to avoid `if/else` or `instanceof` checks throughout client code.

Examples include file systems, organization charts, UI components, menus, and mathematical expressions.

## Core Structure

```text
<<interface>> FileSystem
        |
        +--------------------------+
        |                          |
        v                          v
       File                    Folder
    (Leaf)                  (Composite)
                                  |
                                  +--> File
                                  +--> Folder
                                  +--> FileSystem
```

## Package Components

### Component Interface — `FileSystem`

```java
public interface FileSystem {
    String fileName();
    int fileSize();
}
```

The interface is the common contract used by clients and both concrete classes.

### Leaf — `File`

```java
public class File implements FileSystem {
    private final String name;
    private final int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String fileName() {
        return name;
    }

    @Override
    public int fileSize() {
        return size;
    }
}
```

A leaf:

- Implements the component interface.
- Does not contain child components.
- Returns its own name and size directly.

### Composite — `Folder`

```java
public class Folder implements FileSystem {
    private final String name;
    private final List<FileSystem> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addItem(FileSystem item) {
        children.add(item);
    }

    @Override
    public String fileName() {
        return name;
    }

    @Override
    public int fileSize() {
        int total = 0;

        for (FileSystem child : children) {
            total += child.fileSize();
        }

        return total;
    }
}
```

A composite:

- Implements `FileSystem` like a leaf.
- Stores child components as `List<FileSystem>`.
- Can contain files or folders.
- Delegates operations to children.
- Returns an aggregate result.

## Step-by-Step Implementation

### 1. Create the Component Interface

```java
public interface FileSystem {
    String fileName();
    int fileSize();
}
```

This makes leaves and composites interchangeable.

### 2. Create the Leaf Class

The leaf performs the operation directly:

```java
@Override
public int fileSize() {
    return size;
}
```

### 3. Create the Composite Class

The composite stores children through the component type:

```java
private final List<FileSystem> children = new ArrayList<>();
```

Not this:

```java
List<File> children;
```

Using `List<FileSystem>` allows both `File` and `Folder` children.

### 4. Add Children

```java
public void addItem(FileSystem item) {
    children.add(item);
}
```

This supports:

```java
folder.addItem(new File("Virat", 18));
folder.addItem(new Folder("Subfolder"));
```

### 5. Implement Recursive Behavior

```java
@Override
public int fileSize() {
    int total = 0;

    for (FileSystem child : children) {
        total += child.fileSize();
    }

    return total;
}
```

For a file, `fileSize()` returns its size.

For a folder, `fileSize()` calls `fileSize()` on every child. A child folder repeats the process recursively.

### 6. Let the Client Use Only the Component Interface

```java
FileSystem item = new Folder("Games");
int size = item.fileSize();
```

The client does not need to distinguish between files and folders for size calculation.

## Building the Tree

```java
Folder cricket = new Folder("Cricket");
cricket.addItem(new File("Virat", 18));
cricket.addItem(new File("Ponting", 10));
cricket.addItem(new File("Kane", 11));

Folder games = new Folder("Games");
games.addItem(new File("Hockey", 55));
games.addItem(new File("Football", 111));
games.addItem(cricket);
```

Resulting structure:

```text
Games
  ├── Hockey (55)
  ├── Football (111)
  └── Cricket
       ├── Virat (18)
       ├── Ponting (10)
       └── Kane (11)
```

## Flow Diagram

```mermaid
flowchart TD
    C[Computer / Client]
    I[<<interface>> FileSystem]
    F[File / Leaf]
    D[Folder / Composite]

    C -->|fileSize| I
    I -.-> F
    I -.-> D
    D -->|for each child| CH[FileSystem child]
    CH -.-> F
    CH -.-> D

    F -->|return own size| C
    D -->|sum child fileSize results| C

    style C fill:#e3f2fd,stroke:#1565c0
    style I fill:#ede7f6,stroke:#5e35b1
    style F fill:#e8f5e9,stroke:#2e7d32
    style D fill:#fff3e0,stroke:#ef6c00
```

## Recursive `fileSize()` Flow

For:

```java
root.fileSize();
```

Where `root` contains Hockey, Football, and Cricket:

```text
Games.fileSize()
    |
    +--> Hockey.fileSize()   = 55
    +--> Football.fileSize() = 111
    +--> Cricket.fileSize()
            |
            +--> Virat.fileSize()  = 18
            +--> Ponting.fileSize() = 10
            +--> Kane.fileSize()    = 11
            |
            +--> 18 + 10 + 11 = 39
    |
    +--> 55 + 111 + 39 = 205
```

The final answer is `205`.

## Why `private` Is Used

```java
private final String name;
private final int size;
```

`private` means direct field access is restricted outside the class.

Use public behavior instead:

```java
public String fileName()
public int fileSize()
```

Benefits:

- External classes cannot accidentally modify the fields.
- Object state is changed only through defined constructors or methods.
- Encapsulation makes future changes safer.

`private` is a design default, not a requirement for every field. A subclass may need `protected` access, but this package does not have inheritance among file components.

## Why `final` Is Used

```java
private final String name;
private final int size;
```

`final` means the variable cannot be reassigned after construction.

```java
name = "new name";
```

is not allowed for a `final` field after initialization.

Use `final` when the value should remain fixed:

- File names can be treated as immutable.
- File sizes can be treated as fixed values.
- Folder names can be treated as immutable.

Do not use `final` on a field that must change.

For a mutable balance:

```java
private int balance;

public void pay(int amount) {
    balance -= amount;
}
```

This field must remain mutable because `balance` changes.

## What `final` Means for a Collection

```java
private final List<FileSystem> children = new ArrayList<>();
```

`final` prevents reassignment:

```java
children = new LinkedList<>(); // invalid
```

It does not prevent modifying the existing list:

```java
children.add(item);    // allowed
children.remove(item); // allowed
```

The list reference stays fixed, but its contents may change.

## Why `List<FileSystem>` Is Used

```java
private final List<FileSystem> children;
```

This is mandatory for uniform composite behavior.

If the field used `List<File>`:

```java
List<File> children;
```

the folder could not store another folder.

Using `List<FileSystem>` allows:

- `File` leaves.
- `Folder` composites.
- Future `FileSystem` implementations.

## Printing the Tree

The current `printFolder()` method only prints direct children:

```java
for (FileSystem child : children) {
    System.out.println(child.fileName());
}
```

It does not recurse into nested folders.

## Recommended Uniform Print Operation

Add `print()` to the component interface:

```java
public interface FileSystem {
    String fileName();
    int fileSize();
    void print();
}
```

Implement it in `File`:

```java
@Override
public void print() {
    System.out.println(fileName());
}
```

Implement it in `Folder`:

```java
@Override
public void print() {
    System.out.println(fileName());

    for (FileSystem child : children) {
        child.print();
    }
}
```

Call it from the client:

```java
root.print();
```

This avoids checking for `Folder` using `instanceof`:

```java
// Less ideal for uniform polymorphism
if (item instanceof Folder) {
    // cast and recurse
}
```

Each object executes the appropriate `print()` implementation.

## Adding Removal Support

```java
public void removeItem(FileSystem item) {
    children.remove(item);
}
```

This makes the composite easier to modify:

```java
games.removeItem(cricket);
```

## Client Usage

```java
Folder cricket = new Folder("Cricket");
cricket.addItem(new File("Virat", 18));
cricket.addItem(new File("Ponting", 10));

Folder games = new Folder("Games");
games.addItem(cricket);
games.addItem(new File("Hockey", 55));

System.out.println(games.fileSize());
```

The client can use `Folder` without knowing whether a nested child is a leaf or another folder.

## Benefits

- Represents hierarchical structures naturally.
- Treats leaves and composites through one interface.
- Avoids many type checks in client code.
- Supports unlimited nesting.
- Aggregates operations recursively.
- Makes adding new child component types easier.
- Keeps tree operations centralized in the classes that represent the tree.

## Mandatory Implementation Points

- The leaf and composite must implement the same component interface.
- The composite must store children through the component interface type.
- The composite must delegate and aggregate operations.
- Leaf operations must return direct values.
- Nested composites must work without special client logic.
- The interface should expose operations that both leaves and composites can meaningfully implement.

## Common Mistakes

- Using separate types for leaves and composite children.
- Making the client cast and check `instanceof` for every operation.
- Storing only `File` objects in a folder, preventing nested folders.
- Forgetting to recurse in aggregate composite operations.
- Exposing internal child lists as mutable public fields.
- Adding child-management operations to every interface method if leaves cannot meaningfully support them.
- Making the client responsible for summing or traversing the whole tree.

## Composite vs. Decorator

- **Composite** represents a tree of leaves and containers.
- **Decorator** wraps one object and adds behavior dynamically.

Composite children are a collection. A decorator normally wraps a single component.

## Composite vs. Facade

- **Composite** builds and operates through object hierarchies.
- **Facade** simplifies access to several existing subsystems.

## Package Improvement Summary

Recommended changes:

```java
public class File implements FileSystem {
    private final String name;
    private final int size;
}

public class Folder implements FileSystem {
    private final String name;
    private final List<FileSystem> children = new ArrayList<>();

    public void removeItem(FileSystem item) {
        children.remove(item);
    }
}
```

Add `print()` to `FileSystem` for uniform recursive printing:

```java
void print();
```

These changes make the current implementation cleaner and more complete while preserving its valid core Composite structure.
