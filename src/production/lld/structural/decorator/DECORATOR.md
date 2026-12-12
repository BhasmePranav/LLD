# Decorator Design Pattern

## When to Use It

Use the **Decorator** pattern when you need to add responsibilities or behavior to an object dynamically without changing its class or creating a separate class for every possible combination.

In this package:

- `Coffee` is the common interface.
- `SimpleCoffee` is the base component.
- `CoffeeDecorator` is the reusable decorator base class.
- `ExtraMilkDecorator` and `ExtraSugarDecorator` add behavior around a wrapped `Coffee`.

## Core Structure

```text
Coffee
  ├── SimpleCoffee
  └── CoffeeDecorator
          ├── ExtraMilkDecorator
          └── ExtraSugarDecorator
```

## Step-by-Step Implementation

1. **Create the component interface** — declare operations shared by both the base object and decorators.

   ```java
   public interface Coffee {
       String getCoffeeDescription();
       Integer getCoffeePrice();
   }
   ```

   This contract lets decorators and base components be substituted anywhere a `Coffee` is expected.

2. **Create the concrete component** — implement the interface for the object that decorators will wrap.

   ```java
   public class SimpleCoffee implements Coffee {
       @Override
       public String getCoffeeDescription() {
           return "Simple coffee";
       }

       @Override
       public Integer getCoffeePrice() {
           return 25;
       }
   }
   ```

3. **Create the decorator abstraction** — implement `Coffee` and store the wrapped `Coffee` so all concrete decorators follow the same composition rule.

   ```java
   public abstract class CoffeeDecorator implements Coffee {
       protected final Coffee coffee;

       protected CoffeeDecorator(Coffee coffee) {
           this.coffee = coffee;
       }
   }
   ```

   The abstract class is optional for a very small example, but useful when decorators share wrapping logic.

4. **Create concrete decorators** — extend `CoffeeDecorator`, call `super(coffee)`, and override only the behavior being added.

   ```java
   public class ExtraMilkDecorator extends CoffeeDecorator {
       public ExtraMilkDecorator(Coffee coffee) {
           super(coffee);
       }

       @Override
       public String getCoffeeDescription() {
           return coffee.getCoffeeDescription() + " with extra milk";
       }

       @Override
       public Integer getCoffeePrice() {
           return coffee.getCoffeePrice() + 25;
       }
   }
   ```

5. **Wrap objects in the client** — pass the existing `Coffee` object into the decorator constructor.

   ```java
   Coffee coffee = new ExtraMilkDecorator(
       new ExtraSugarDecorator(
           new SimpleCoffee()
       )
   );
   ```

6. **Call only the common interface** — the client does not need to know the nesting or concrete decorators.

   ```java
   System.out.println(coffee.getCoffeeDescription());
   System.out.println(coffee.getCoffeePrice());
   ```

## Recommended Code Structure

```java
public interface Coffee {
    String getCoffeeDescription();
    Integer getCoffeePrice();
}

public class SimpleCoffee implements Coffee {
    @Override
    public String getCoffeeDescription() {
        return "Simple coffee";
    }

    @Override
    public Integer getCoffeePrice() {
        return 25;
    }
}

public abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

public class ExtraSugarDecorator extends CoffeeDecorator {
    public ExtraSugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getCoffeeDescription() {
        return coffee.getCoffeeDescription() + " with extra sugar";
    }

    @Override
    public Integer getCoffeePrice() {
        return coffee.getCoffeePrice() + 10;
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    public ExtraMilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getCoffeeDescription() {
        return coffee.getCoffeeDescription() + " with extra milk";
    }

    @Override
    public Integer getCoffeePrice() {
        return coffee.getCoffeePrice() + 25;
    }
}
```

## What `super(coffee)` Does

```java
public ExtraSugarDecorator(Coffee coffee) {
    super(coffee);
}
```

`super(coffee)` calls the parent constructor:

```java
protected CoffeeDecorator(Coffee coffee) {
    this.coffee = coffee;
}
```

Therefore:

- The constructor parameter named `coffee` belongs to `ExtraSugarDecorator` while entering that constructor.
- `super(coffee)` passes that object to `CoffeeDecorator`.
- `CoffeeDecorator` stores it in the inherited `protected final Coffee coffee` field.
- The decorator now holds the inner/base `Coffee` object.

`super(coffee)` does not directly call `getCoffeePrice()` or `getCoffeeDescription()`. It only initializes the wrapper hierarchy. Those methods are called later by the decorator overrides.

## How the Wrapping Is Created

```java
Coffee coffee =
    new ExtraMilkDecorator(
        new ExtraSugarDecorator(
            new SimpleCoffee()
        )
    );
```

Object creation happens from the innermost constructor outward:

```text
new SimpleCoffee()
        |
        | passed as constructor argument
        v
new ExtraSugarDecorator(simpleCoffee)
        |
        | passes object to CoffeeDecorator via super(simpleCoffee)
        v
ExtraSugarDecorator stores SimpleCoffee in its inherited coffee field
        |
        | sugarDecorator passed as constructor argument
        v
new ExtraMilkDecorator(sugarDecorator)
        |
        | passes object to CoffeeDecorator via super(sugarDecorator)
        v
ExtraMilkDecorator stores ExtraSugarDecorator in its inherited coffee field
```

The resulting runtime object structure is:

```text
ExtraMilkDecorator
        |
        | coffee =
        v
ExtraSugarDecorator
        |
        | coffee =
        v
SimpleCoffee
```

Each decorator holds one inner `Coffee` object and implements `Coffee` itself. This means decorators can be wrapped repeatedly and still satisfy the same interface.

## Flow Diagram

```mermaid
flowchart TD
    C[CoffeeCafe: creates nested decorators]

    C --> MILK[ExtraMilkDecorator]
    MILK -->|coffee field| SUGAR[ExtraSugarDecorator]
    SUGAR -->|coffee field| SIMPLE[SimpleCoffee]

    C -->|coffee.getCoffeeDescription| MILK
    MILK -->|coffee.getCoffeeDescription| SUGAR
    SUGAR -->|coffee.getCoffeeDescription| SIMPLE

    SIMPLE -->|"Simple coffee"| SUGAR
    SUGAR -->|"Simple coffee + extra sugar"| MILK
    MILK -->|"Simple coffee + extra sugar + extra milk"| C

    C -->|coffee.getCoffeePrice| MILK
    MILK -->|coffee.getCoffeePrice| SUGAR
    SUGAR -->|coffee.getCoffeePrice| SIMPLE

    SIMPLE -->|25| SUGAR
    SUGAR -->|35| MILK
    MILK -->|60| C

    style C fill:#e3f2fd,stroke:#1565c0
    style MILK fill:#fff3e0,stroke:#ef6c00
    style SUGAR fill:#ffe0b2,stroke:#ef6c00
    style SIMPLE fill:#e8f5e9,stroke:#2e7d32
```

## Method Call Flow

### Line in `CoffeeCafe`

```java
Coffee coffee = new ExtraMilkDecorator(
    new ExtraSugarDecorator(new SimpleCoffee())
);
```

This line causes Java to execute constructors in this order:

```text
1. SimpleCoffee constructor/ object creation
2. ExtraSugarDecorator(Coffee coffee)
3. super(coffee)
4. CoffeeDecorator(Coffee coffee)
5. ExtraMilkDecorator(Coffee coffee)
6. super(coffee)
7. CoffeeDecorator(Coffee coffee)
```

### Price Call

```java
System.out.println(coffee.getCoffeePrice());
```

Because `coffee` is a reference to `ExtraMilkDecorator`, execution starts in:

```java
public Integer getCoffeePrice() {
    return coffee.getCoffeePrice() + 25;
}
```

Inside that method:

```text
milk.getCoffeePrice()
    |
    v
calls sugar.getCoffeePrice()
    |
    v
calls simpleCoffee.getCoffeePrice()
    |
    v
returns 25
    |
    v
sugar adds 10 -> 35
    |
    v
milk adds 25 -> 60
```

### Description Call

```java
System.out.println(coffee.getCoffeeDescription());
```

Execution starts in `ExtraMilkDecorator`, then delegates inward, and finally prepends or appends behavior while returning outward:

```text
Milk decorator asks Sugar decorator for description
Sugar decorator asks SimpleCoffee for description
SimpleCoffee returns "Simple coffee"
Sugar adds "with extra sugar"
Milk adds "with extra milk"
```

## Why the Interface Is Mandatory

Every concrete component and decorator implements `Coffee`, so nested objects can be used anywhere a `Coffee` is accepted:

```java
Coffee coffee = new SimpleCoffee();
coffee = new ExtraSugarDecorator(coffee);
coffee = new ExtraMilkDecorator(coffee);
```

This enables transparent wrapping and stacking. The caller never needs to know how many decorators are present.

## Good vs. Incorrect Use of the Abstract Decorator

### Good

```java
public abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    public ExtraMilkDecorator(Coffee coffee) {
        super(coffee);
    }
}
```

This gives concrete decorators one shared field and avoids duplicate constructor assignment.

### Redundant and Less Clear

```java
public abstract class CoffeeDecorator implements Coffee {
    private final Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    private final Coffee coffee;

    public ExtraMilkDecorator(Coffee coffee) {
        super(coffee);
        this.coffee = coffee;
    }
}
```

This creates two fields:

- the private parent field, initialized by `super(coffee)`
- the private subclass field, initialized by `this.coffee = coffee`

The subclass is only using its own field, so the parent field is redundant. The parent should use `protected` if concrete decorators need to access the shared field.

## Direct Interface Implementation vs. Abstract Decorator

### Option 1: Every Decorator Directly Implements `Coffee`

```java
public class ExtraMilkDecorator implements Coffee {
    private final Coffee coffee;

    public ExtraMilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String getCoffeeDescription() {
        return coffee.getCoffeeDescription() + " with extra milk";
    }

    @Override
    public Integer getCoffeePrice() {
        return coffee.getCoffeePrice() + 25;
    }
}
```

What happens:

- `this.coffee = coffee` directly stores the wrapped object inside this decorator.
- The decorator implements `Coffee`, so it can wrap or be wrapped by another decorator.
- The method call delegates to `coffee` and then adds the milk behavior.
- The implementation is valid and simple for one or two decorators.
- Every future decorator repeats the field declaration and constructor assignment.
- The code has no shared `CoffeeDecorator` type, although that type is not strictly required.

`super(coffee)` is not needed because there is no parent decorator constructor to call.

### Option 2: Decorators Extend an Abstract Base

```java
public abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    public ExtraMilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getCoffeeDescription() {
        return coffee.getCoffeeDescription() + " with extra milk";
    }

    @Override
    public Integer getCoffeePrice() {
        return coffee.getCoffeePrice() + 25;
    }
}
```

What happens:

- `ExtraMilkDecorator` receives `coffee` in its constructor.
- `super(coffee)` calls `CoffeeDecorator(Coffee)`.
- The parent constructor assigns the object to `protected final Coffee coffee`.
- The concrete decorator inherits that field and only implements its added behavior.
- Constructor wrapping logic is written once instead of every concrete decorator.
- A shared base type can make generic decorator utilities and future maintenance easier.

### What If You Assign `this.coffee` in an Extending Class?

```java
public abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    public ExtraMilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
```

This is invalid because `coffee` is `final` and would be assigned twice:

1. The compiler requires construction of `CoffeeDecorator` before subclass fields.
2. Java invokes `CoffeeDecorator()` because no `super(...)` is specified.
3. `CoffeeDecorator(Coffee)` is not a no-argument constructor.
4. The parent constructor is not usable with `this.coffee = coffee` alone.

Java would not choose `CoffeeDecorator(Coffee)` automatically based on matching parameter names.

To assign the field directly in the subclass, the parent must not require its own initialization through `super(...)`, or it must declare a no-argument constructor:

```java
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    protected CoffeeDecorator() {
    }
}

public class ExtraMilkDecorator extends CoffeeDecorator {
    public ExtraMilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
```

However, this approach is less type-safe and is not as clear as constructor delegation. It also loses `final`, allowing the wrapped object to be accidentally replaced later.

### Which Approach Should You Use?

- Use direct interface implementation when there are very few decorators and simplicity matters.
- Use an abstract decorator when several decorators share wrapping code or a common decorator type.
- Use `super(coffee)` with an abstract base constructor to centralize field initialization and enforce final immutability.
- Do not create an abstract decorator with a private field and then repeat `this.coffee = coffee` in subclasses.

In this package, the abstract-decorator approach is more consistent and maintainable once there are multiple concrete decorators.

## Benefits

- Behavior can be added at runtime.
- Decorators can be combined in any order.
- You avoid creating every possible combination as a subclass.
- Existing component classes remain unchanged.
- Each decorator follows the Single Responsibility Principle.
- The interface makes component and decorator objects substitutable.

## One More Recommended Improvement

Use `int` instead of `Integer` if prices cannot be `null`:

```java
int getCoffeePrice();
```

Primitive `int` reduces unnecessary boxing and is a better fit for a required calculated price.
