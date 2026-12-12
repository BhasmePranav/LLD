# Template Method Design Pattern

## Mandatory Implementation Steps

1. **Create an abstract base class**

   ```java
   public abstract class HotDrinks {
   }
   ```

   It represents the common workflow and shared behavior.

2. **Create the template method**

   The template method defines the fixed algorithm sequence.

   ```java
   public final void prepareDrink() {
       addMilk();
       addSugar();
       addBrew();
       addCondiments();
   }
   ```

   Mark it `final` when subclasses must not change the workflow.

3. **Implement common steps in the base class**

   ```java
   public void addMilk() {
       System.out.println("Added Milk");
   }

   public void addSugar() {
       System.out.println("Added Sugar");
   }
   ```

   Common behavior belongs in the parent class.

4. **Declare varying steps as abstract methods**

   ```java
   protected abstract void addBrew();
   protected abstract void addCondiments();
   ```

   Subclasses must provide drink-specific implementations.

5. **Create concrete subclasses**

   ```java
   public class Coffee extends HotDrinks {
       @Override
       protected void addBrew() {
           System.out.println("Added Coffee");
       }

       @Override
       protected void addCondiments() {
           System.out.println("Added Elaichi");
       }
   }
   ```

   ```java
   public class Tea extends HotDrinks {
       @Override
       protected void addBrew() {
           System.out.println("Added Tea");
       }

       @Override
       protected void addCondiments() {
           System.out.println("Added cardamom and Elaichi");
       }
   }
   ```

6. **Call only the template method in the client**

   ```java
   HotDrinks coffee = new Coffee();
   coffee.prepareDrink();

   HotDrinks tea = new Tea();
   tea.prepareDrink();
   ```

   The client must not manually call each step in the desired order.

## Class Structure

```text
HotDrinks / Abstract Class
  + prepareDrink()  <- fixed template method
  + addMilk()       <- shared concrete step
  + addSugar()      <- shared concrete step
  + addBrew()       <- abstract varying step
  + addCondiments() <- abstract varying step
         |
         +------------+
         |            |
      Coffee          Tea
```

## Flow Diagram

```mermaid
sequenceDiagram
    participant Client as Shop / Client
    participant Drink as HotDrinks
    participant Coffee as Coffee

    Client->>Drink: prepareDrink()
    Drink->>Drink: addMilk()
    Drink->>Drink: addSugar()
    Drink->>Coffee: addBrew()
    Coffee-->>Drink: "Added Coffee"
    Drink->>Coffee: addCondiments()
    Coffee-->>Drink: "Added Elaichi"
```

For Tea, the template calls `Tea.addBrew()` and `Tea.addCondiments()` instead.

```mermaid
flowchart TD
    C[Shop / Client]
    T[HotDrinks.prepareDrink]
    M[addMilk]
    S[addSugar]
    B[addBrew]
    CO[addCondiments]

    C -->|prepareDrink| T
    T --> M
    M --> S
    S --> B
    B -->|Coffee or Tea implementation| CO

    style C fill:#e3f2fd,stroke:#1565c0
    style T fill:#ede7f6,stroke:#5e35b1
    style B fill:#fff3e0,stroke:#ef6c00
    style CO fill:#fff3e0,stroke:#ef6c00
```

## Runtime Execution Flow

```java
HotDrinks coffee = new Coffee();
coffee.prepareDrink();
```

The call executes:

```text
HotDrinks.prepareDrink()
  1. addMilk()
  2. addSugar()
  3. Coffee.addBrew()
  4. Coffee.addCondiments()
```

For Tea:

```text
HotDrinks.prepareDrink()
  1. addMilk()
  2. addSugar()
  3. Tea.addBrew()
  4. Tea.addCondiments()
```

The algorithm is fixed. Only the varying primitive operations change.

## Important Template Method Rules

- The template method belongs in the abstract parent.
- The template method defines the order of operations.
- Shared operations can have implementations in the parent.
- Varying operations are abstract or overridable hooks.
- Concrete classes implement the varying steps.
- The client calls the template method, not all primitive methods.

## Recommended Implementation for This Package

```java
public abstract class HotDrinks {

    public final void prepareDrink() {
        addMilk();
        addSugar();
        addBrew();
        addCondiments();
    }

    public void addMilk() {
        System.out.println("Added Milk");
    }

    public void addSugar() {
        System.out.println("Added Sugar");
    }

    protected abstract void addBrew();
    protected abstract void addCondiments();
}
```

The `final` template method prevents subclasses from replacing the drink preparation sequence.

## Why a Template Method Is Used

Use it when:

- Several classes follow the same algorithm.
- The overall sequence is fixed.
- Individual steps differ by subclass.
- Repeating the algorithm sequence across subclasses would cause duplication.
- One class should control the workflow and subclasses should customize only parts.

## Benefits

- Eliminates duplicated workflow code.
- Keeps the algorithm sequence consistent.
- Moves variation into subclass methods.
- Makes shared and varying behavior explicit.
- Adds new drink types by subclassing and implementing only primitive steps.

## Mistakes to Remember

### 1. Do Not Let Subclasses Replace the Workflow

Avoid:

```java
public void prepareDrink() {
    // subclass can override this
}
```

Use:

```java
public final void prepareDrink() {
    // subclasses cannot replace the sequence
}
```

### 2. Do Not Duplicate the Complete Algorithm in Subclasses

Wrong:

```java
class Coffee {
    public void prepareDrink() {
        addMilk();
        addSugar();
        addCoffee();
        addElaichi();
    }
}
```

Correct: put the sequence once in `HotDrinks.prepareDrink()`.

### 3. Do Not Hardcode Every Drink in the Client

Wrong:

```java
coffee.addMilk();
coffee.addSugar();
coffee.addBrew();
coffee.addCondiments();
```

Correct:

```java
coffee.prepareDrink();
```

The client should not know the algorithm's internal order.

### 4. Do Not Put Varying Behavior in the Template Method

Wrong:

```java
if (drink instanceof Coffee) {
    addCoffee();
} else if (drink instanceof Tea) {
    addTea();
}
```

Correct: define `addBrew()` abstractly and let polymorphism dispatch it.

### 5. Do Not Make Shared Steps Abstract

`addMilk()` and `addSugar()` are common to coffee and tea. Keep their implementation in `HotDrinks` rather than forcing every subclass to repeat it.

### 6. Do Not Make the Primitive Methods Public Without Need

Template steps are usually implementation details:

```java
protected abstract void addBrew();
protected abstract void addCondiments();
```

This prevents the client from calling them outside the template workflow.

### 7. Do Not Use Template Method if the Workflow Changes Frequently

Template Method works best when the overall sequence is stable. If subclasses need many substantially different sequences, composition or Strategy may be more suitable.

### 8. Use the Abstract Class as a Contract and Workflow Controller

The parent has two responsibilities:

- Defining the fixed workflow.
- Defining extension points for subclasses.

It should not include unrelated logic.

## Current Package Review

Your package already has the correct core structure:

- `HotDrinks` contains the algorithm skeleton.
- `prepareDrink()` calls shared and varying operations.
- `Coffee` and `Tea` implement the varying operations.
- `Shop` calls `prepareDrink()` instead of reconstructing the workflow.

Recommended corrections:

1. Make `prepareDrink()` `final`.
2. Make `addBrew()` and `addCondiments()` protected abstract methods.
3. Use conventional lowercase abstract-method syntax.
4. Keep common milk/sugar behavior in the parent.

This is valid Template Method behavior, with `final prepareDrink()` as the main robustness improvement.
