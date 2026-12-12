# Builder Pattern — Mandatory Rules

## Mandatory

- Use Builder when a class has many optional fields.
- Make the final object's constructor private or package-private.
- Create a nested `static Builder` class.
- Put fields for required values in the `Builder` constructor.
- Make optional setter methods return `this`.
- Add `build()` to create the final object.
- Copy builder fields into the final object.

```java
public class Employee {
    private final String name;
    private final String email;

    private Employee(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
    }

    public static class Builder {
        private final String name;
        private final String email;

        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Employee build() {
            return new Employee(this);
        }
    }
}
```

## Current Example

- `Employee` is the final object.
- `Employee.Builder` is the nested builder.
- `name` and `email` are required.
- Optional fields include phone, age, employee ID, address, and experience.

```java
private Employee(Builder builder) {
    this.name = builder.name;
    this.email = builder.email;
    this.phoneNumber = builder.phoneNumber;
    this.age = builder.age;
    this.empId = builder.empId;
    this.address = builder.address;
    this.experience = builder.experience;
}
```

## Builder Methods

- Each optional method updates one field.
- Returning `Builder` allows method chaining.

```java
public Builder phoneNumber(String phone) {
    this.phoneNumber = phone;
    return this;
}

public Builder address(String address) {
    this.address = address;
    return this;
}

public Employee build() {
    return new Employee(this);
}
```

## How to Use It

```java
Employee employee = new Employee.Builder(
        "Pranav",
        "rash@gmail.com"
)
        .empId("PRAN282")
        .phoneNumber("9067683203")
        .address("Kolhapur")
        .build();
```

## Flow Diagram

```text
Client
  │
  │ new Employee.Builder(name, email)
  ▼
Builder created
  │
  ├── .empId(...) ──────┐
  ├── .phoneNumber(...) ─┤ store values
  └── .address(...) ─────┘
  │
  │ .build()
  ▼
Employee constructor receives Builder
  │
  ▼
Copy Builder fields into Employee
  │
  ▼
Return final Employee object
```

## Class Diagram

```mermaid
classDiagram
    class Employee {
        -String name
        -String email
        -String phoneNumber
        -Integer age
        -String empId
        -String address
        -Integer experience
        -Employee(EmployeeBuilder builder)
    }

    class EmployeeBuilder {
        <<static nested class: Employee.Builder>>
        -String name
        -String email
        -String phoneNumber
        -Integer age
        -String empId
        -String address
        -Integer experience
        +EmployeeBuilder(String name, String email)
        +phoneNumber(String) EmployeeBuilder
        +age(Integer) EmployeeBuilder
        +empId(String) EmployeeBuilder
        +address(String) EmployeeBuilder
        +experience(Integer) EmployeeBuilder
        +build() Employee
    }

    class Manager {
        +main(String[])$
    }

    Employee *-- EmployeeBuilder : contains
    Manager ..> EmployeeBuilder : creates
    EmployeeBuilder ..> Employee : builds
```

## Tips

- Make the product fields `private` and preferably `final`.
- Put required fields in the builder constructor.
- Validate required or optional values inside `build()`.
- Use method chaining for readable object creation.
- Do not create a public constructor for the final object.
- Do not expose the builder directly as the product.

## Optional Validation

```java
public Employee build() {
    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Name is required");
    }

    if (email == null || email.isBlank()) {
        throw new IllegalArgumentException("Email is required");
    }

    return new Employee(this);
}
```

## Avoid

- Passing all fields through a long constructor.
- Many setters on the final immutable object.
- Public employee constructor.
- A builder method that forgets `return this`.
- Creating the final object before `build()`.

## Checklist

- [ ] Final object has a private constructor.
- [ ] Builder is nested and static.
- [ ] Required fields are in the builder constructor.
- [ ] Optional methods return `this`.
- [ ] `build()` creates the final object.
- [ ] Builder fields are copied into the final object.
