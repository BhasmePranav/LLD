# Chain of Responsibility Design Pattern

## Mandatory Implementation Steps

1. **Create a handler abstraction**

   ```java
   public abstract class Approver {
       protected Approver next;

       public Approver setNextApprover(Approver approver) {
           this.next = approver;
           return this;
       }

       public abstract void approveLeave(int days);
   }
   ```

2. **Give every concrete handler a responsibility**

   ```java
   public class Supervisor extends Approver {
       @Override
       public void approveLeave(int days) {
           if (days <= 3) {
               System.out.println("Leave processed by Supervisor");
           } else {
               forward(days);
           }
       }
   }
   ```

3. **Add forwarding behavior**

   ```java
   protected void forward(int days) {
       if (next != null) {
           next.approveLeave(days);
       } else {
           System.out.println("Too long leave cannot be approved");
       }
   }
   ```

4. **Build the chain in the client**

   ```java
   Approver supervisor = new Supervisor();
   Approver manager = new Manager();
   Approver director = new Director();

   supervisor.setNextApprover(manager);
   manager.setNextApprover(director);
   ```

5. **Start the request from the first handler**

   ```java
   supervisor.approveLeave(6);
   ```

## Core Structure

```text
Client / HRManager
        |
        | supervisor.approveLeave(days)
        v
Supervisor
        | cannot handle
        v
Manager
        | cannot handle
        v
Director
        | cannot handle
        v
Rejected / End of chain
```

## Class Diagram

```mermaid
classDiagram
    direction LR

    class Approver {
        <<abstract>>
        #Approver next
        +setNextApprover(Approver) Approver
        +approveLeave(int) void
        #forward(int) void
    }

    class Supervisor {
        +approveLeave(int) void
    }

    class Manager {
        +approveLeave(int) void
    }

    class Director {
        +approveLeave(int) void
    }

    class HRManager {
        +main(String[] args)
    }

    Approver <|-- Supervisor
    Approver <|-- Manager
    Approver <|-- Director
    Approver --> Approver : next successor
    HRManager --> Approver : starts request
```

## How the Chain Objects Are Connected

```java
Approver supervisor = new Supervisor();
Approver manager = new Manager();
Approver director = new Director();

supervisor.setNextApprover(manager);
manager.setNextApprover(director);
```

Object relationships:

```text
supervisor.next = manager
manager.next = director
director.next = null
```

Result:

```text
Supervisor --> Manager --> Director --> null
```

`next` is the successor reference. It tells the current handler which object should receive the request if the current handler cannot process it.

## What `setNextApprover()` Does

```java
public Approver setNextApprover(Approver approver) {
    this.next = approver;
    return this;
}
```

Suppose:

```java
supervisor.setNextApprover(manager);
```

Execution:

1. `approver` receives the `manager` object.
2. `this` is the `supervisor` object.
3. `this.next = approver` assigns manager to supervisor's successor.
4. `return this` returns supervisor.

## Why `return this` Is Better Than `return approver`

### Returning `this`

```java
return this;
```

The caller keeps the current handler:

```java
Approver start = supervisor.setNextApprover(manager);
// start is supervisor
```

It supports meaningful chaining:

```java
supervisor
    .setNextApprover(manager)
    .setNextApprover(director);
```

But careful: this calls `setNextApprover(director)` on the object returned by the first call. If `setNextApprover()` returns `supervisor`, it sets `supervisor.next = director`, replacing manager.

### Returning the passed approver

```java
return approver;
```

```java
supervisor
    .setNextApprover(manager)
    .setNextApprover(director);
```

The first call returns manager, so the second call configures manager.next to director. This is convenient fluent chaining, but `this` is the more conventional setter-style return value.

For explicit and easy-to-read setup:

```java
supervisor.setNextApprover(manager);
manager.setNextApprover(director);
```

## What the `next` Variable Does

```java
protected Approver next;
```

- It stores the next handler in the chain.
- It is `protected` so concrete handlers can access it.
- It has default value `null` unless set.
- A null successor means the current handler is the end of the configured chain.

The field is usually inherited rather than declared again in every handler:

```java
private Approver nextApprover;
```

Declaring `nextApprover` in each subclass duplicates the inherited relationship and can become disconnected from the base `next` field.

## Forwarding a Request

```java
protected void forward(int days) {
    if (next != null) {
        next.approveLeave(days);
    } else {
        System.out.println("Too long leave cannot be approved");
    }
}
```

Example: 6 days starts at supervisor.

```text
Supervisor.approveLeave(6)
  6 <= 3 ? false
  forward(6)
        |
        v
Manager.approveLeave(6)
  6 <= 7 ? true
  Manager approves
```

Example: 13 days.

```text
Supervisor.approveLeave(13)
  false -> forward
Manager.approveLeave(13)
  false -> forward
Director.approveLeave(13)
  true -> Director approves
```

Example: 33 days.

```text
Supervisor -> Manager -> Director
Director cannot approve
Director.next == null
Rejected at end of chain
```

## Flow Diagram

```mermaid
flowchart TD
    C[HRManager / Client]
    S[Supervisor]
    M[Manager]
    D[Director]
    R[Request Rejected]

    C -->|approveLeave days| S
    S -->|days <= 3| A[Supervisor Approves]
    S -->|days > 3| M
    M -->|days <= 7| B[Manager Approves]
    M -->|days > 7| D
    D -->|days <= 15| E[Director Approves]
    D -->|days > 15| R

    style C fill:#e3f2fd,stroke:#1565c0
    style S fill:#e8f5e9,stroke:#2e7d32
    style M fill:#fff3e0,stroke:#ef6c00
    style D fill:#fce4ec,stroke:#c2185b
    style R fill:#ffebee,stroke:#b71c1c
```

## How to Implement Concrete Handlers

```java
public class Manager extends Approver {
    @Override
    public void approveLeave(int days) {
        if (days <= 7) {
            System.out.println("Leave is approved by Manager");
        } else {
            forward(days);
        }
    }
}
```

Every handler has two decisions:

1. Can I handle this request?
2. If not, should I forward it or reject it as the end of the chain?

## Common Mistakes to Remember

### 1. Do Not Assign `next` to Itself

Wrong:

```java
public Approver setNextApprover(Approver approver) {
    this.next = next;
    return next;
}
```

`next` is the field, not the method parameter.

Correct:

```java
this.next = approver;
```

### 2. Do Not Maintain Two Different Successor Fields

Wrong:

```java
public abstract class Approver {
    Approver next;
}

public class Supervisor extends Approver {
    private Approver nextApprover;
}
```

Then `setNextApprover()` changes `next`, while `approveLeave()` might use `nextApprover`. The two fields can get out of sync.

Use one inherited successor field:

```java
protected Approver next;
```

### 3. Do Not Store the Successor as a Concrete Class

Wrong:

```java
private Manager nextApprover;
```

Then the handler cannot point to supervisor, director, or a future approver dynamically.

Correct:

```java
protected Approver next;
```

### 4. Do Not Return the Wrong Object When Chaining

If the purpose is to continue configuring the same object, use:

```java
return this;
```

If the purpose is to let fluent chaining configure the next object, use:

```java
return approver;
```

For clarity, explicit setup is often better:

```java
supervisor.setNextApprover(manager);
manager.setNextApprover(director);
```

### 5. Do Not Forget Null Handling

```java
if (next != null) {
    next.approveLeave(days);
}
```

Without this check, the final handler will throw a `NullPointerException` when forwarding.

### 6. Do Not Handle Each Request by Creating a New Chain

Build the chain once, then reuse it:

```java
supervisor.approveLeave(3);
supervisor.approveLeave(6);
supervisor.approveLeave(13);
supervisor.approveLeave(33);
```

### 7. Do Not Put All Approval Rules in the Client

Wrong:

```java
if (days <= 3) supervisor.approveLeave(days);
else if (days <= 7) manager.approveLeave(days);
else director.approveLeave(days);
```

Correct: send the request to the chain and let handlers decide.

### 8. Do Not Approve and Still Forward in the Same Request

A handler should normally either process and stop or forward and stop:

```java
if (days <= 7) {
    approve();
} else {
    forward(days);
}
```

Mixed behavior can cause a request to be approved by several handlers.

## Benefits

- Decouples request sender from handler selection.
- Allows handlers to decide whether they can process a request.
- Makes adding a new approver easier.
- Removes large `if`/`switch` chains from the client.
- Supports dynamic chain construction.
- Reuses the same chain for multiple requests.

## When to Use It

Use Chain of Responsibility when:

- More than one object may handle a request.
- The handler is determined at runtime.
- Requests should move through a sequence of candidates.
- Adding or removing handlers should not require changing the client.
- Approval, validation, logging, support escalation, or middleware processing follows a chain.

## Current Implementation Summary

Your corrected base class currently sets the successor correctly:

```java
this.next = approver;
```

The concrete handlers use inherited `next` and forward requests. Remove the unused `nextApprover` field from `Supervisor` and decide whether `setNextApprover()` should return `this` or `approver` based on the fluent API you want.

For this package, the explicit setup is clearest:

```java
supervisor.setNextApprover(manager);
manager.setNextApprover(director);
```
