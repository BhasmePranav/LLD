# Inheritance — Mandatory Rules

## 1. Use `extends`

- A subclass must extend a parent class.
- It should represent a valid is-a relationship.

```java
class Manager extends Employee {
}
```

## 2. Reuse the Parent

- Subclasses inherit public or protected fields and methods.
- Avoid duplicating common behavior.

## 3. Call the Parent Constructor

- Use `super(...)` when initializing inherited fields.

```java
public Manager(String name, String empNo) {
    super(name, empNo);
}
```

## 4. Override Methods

- Override only when subclass behavior differs.
- Use `@Override`.

```java
@Override
public void calculateSalary() {
    // Manager salary logic
}
```

## 5. Use Polymorphic Types

- Declare subclass objects using the parent type.

```java
Employee manager = new Manager();
manager.calculateSalary();
```

## 6. Keep the Hierarchy Simple

- Java supports only single class inheritance.
- Do not use inheritance for unrelated classes.
- Use composition when there is no is-a relationship.
