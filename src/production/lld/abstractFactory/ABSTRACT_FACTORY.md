# Abstract Factory — Mandatory Rules

## Mandatory

- Create interfaces for each product type.
- Create an abstract factory interface.
- Factory interface methods return product interfaces.
- Create one concrete factory per product family.
- Concrete factories must create matching family products.
- Client code uses only interfaces, not concrete classes.

```java
public interface Car {
    void start();
    void stop();
}

public interface Bike {
    void start();
    void stop();
}
```

```java
public interface VehicleAbstractFactory {
    Car getCar();
    Bike getBike();
}
```

## Concrete Factories

- One family = one concrete factory.
- `PetrolVehicleFactory` creates petrol products.
- `ElectricVehicleFactory` creates electric products.

```java
public class PetrolVehicleFactory
        implements VehicleAbstractFactory {

    @Override
    public Car getCar() {
        return new PetrolCar();
    }

    @Override
    public Bike getBike() {
        return new PetrolBike();
    }
}
```

```java
public class ElectricVehicleFactory
        implements VehicleAbstractFactory {

    @Override
    public Car getCar() {
        return new ElectricCar();
    }

    @Override
    public Bike getBike() {
        return new ElectricBike();
    }
}
```

## Concrete Products

- Implement a product interface.
- Keep each family consistent.

```java
public class PetrolCar implements Car {
    @Override
    public void start() {
        System.out.println("PETROL car has STARTED");
    }

    @Override
    public void stop() {
        System.out.println("PETROL car has STOPPED");
    }
}
```

## How to Use It

```java
public class VehicleShowroom {
    // Client depends only on interfaces
    public static void showroom(VehicleAbstractFactory factory) {
        Car car = factory.getCar();
        Bike bike = factory.getBike();

        car.start();
        car.stop();
        bike.start();
        bike.stop();
    }

    public static void main(String[] args) {
        showroom(new PetrolVehicleFactory());
        showroom(new ElectricVehicleFactory());
    }
}
```

- `showroom()` never names a concrete vehicle class.
- Passing a different factory changes the complete vehicle family.
- The client stays unchanged when new factories are added.

## Why Pass the Factory?

- It keeps the client dependent on abstractions.
- The same `showroom()` code works for every factory.
- Adding a new family requires a new factory, not client changes.

### Less Flexible: Creating Concrete Products in the Client

```java
PetrolCar car = new PetrolCar();
PetrolBike bike = new PetrolBike();

car.start();
bike.start();
```

- The client knows concrete petrol classes.
- Switching to electric vehicles requires code changes.
- Testing and adding families becomes harder.

### Correct: Passing the Abstract Factory

```java
public static void showroom(VehicleAbstractFactory factory) {
    Car car = factory.getCar();
    Bike bike = factory.getBike();

    car.start();
    bike.start();
}

showroom(new PetrolVehicleFactory());
showroom(new ElectricVehicleFactory());
```

- The client receives the selected family through `factory`.
- No concrete `PetrolCar`, `ElectricCar`, or other product class is written in `showroom()`.
- Your original implementation was correct for creating the family, but this method makes the client reusable and more decoupled.

## Class Diagram

```mermaid
classDiagram
    class VehicleAbstractFactory {
        <<interface>>
        +getCar() Car
        +getBike() Bike
    }

    class Car {
        <<interface>>
        +start()
        +stop()
    }

    class Bike {
        <<interface>>
        +start()
        +stop()
    }

    class PetrolVehicleFactory {
        +getCar() Car
        +getBike() Bike
    }

    class ElectricVehicleFactory {
        +getCar() Car
        +getBike() Bike
    }

    class PetrolCar {
        +start()
        +stop()
    }

    class PetrolBike {
        +start()
        +stop()
    }

    class ElectricCar {
        +start()
        +stop()
    }

    class ElectricBike {
        +start()
        +stop()
    }

    class VehicleShowroom {
        +showroom(factory) $
        +main(args) $
    }

    VehicleAbstractFactory <|.. PetrolVehicleFactory
    VehicleAbstractFactory <|.. ElectricVehicleFactory

    Car <|.. PetrolCar
    Bike <|.. PetrolBike
    Car <|.. ElectricCar
    Bike <|.. ElectricBike

    PetrolVehicleFactory --> PetrolCar : creates
    PetrolVehicleFactory --> PetrolBike : creates
    ElectricVehicleFactory --> ElectricCar : creates
    ElectricVehicleFactory --> ElectricBike : creates

    VehicleShowroom --> VehicleAbstractFactory : uses
    VehicleShowroom --> Car : uses
    VehicleShowroom --> Bike : uses
```

- `VehicleAbstractFactory` defines the family creation API.
- Petrol and electric factories implement that API.
- Each factory creates matching `Car` and `Bike` products.
- `VehicleShowroom` depends on interfaces, not concrete products.

## Flow Diagram

```text
VehicleShowroom
      │
      ├── creates PetrolVehicleFactory
      │         │
      │         ├── getCar()  ──→ PetrolCar
      │         └── getBike() ──→ PetrolBike
      │
      └── creates ElectricVehicleFactory
                │
                ├── getCar()  ──→ ElectricCar
                └── getBike() ──→ ElectricBike
```

## Step-by-Step Flow

1. Client creates a concrete factory.
2. Factory selection decides the product family.
3. Client calls `getCar()` or `getBike()`.
4. Factory creates the matching concrete product.
5. Method returns a `Car` or `Bike` interface.
6. Client calls `start()` or `stop()`.
7. Runtime executes the selected concrete implementation.

```text
Client
  │
  ▼
VehicleAbstractFactory reference
  │
  ├── PetrolVehicleFactory ──→ PetrolCar / PetrolBike
  │
  └── ElectricVehicleFactory ──→ ElectricCar / ElectricBike
  │
  ▼
Car or Bike behavior
```

## Product Families

```text
Petrol family              Electric family
├── PetrolCar              ├── ElectricCar
└── PetrolBike             └── ElectricBike
```

- Each family is created by a separate factory.
- Products from one factory belong to the same family.
- Avoid mixing petrol and electric products in a single family.

## Avoid

- Creating concrete objects directly inside client code.
- Passing ordinary strings to factory methods.
- Returning concrete classes from abstract factory methods.
- Mixing unrelated product families.
- Using only one factory with a large `if/else` or `switch`.

## Checklist

- [ ] Product interfaces exist.
- [ ] Abstract factory interface exists.
- [ ] Each product family has a concrete factory.
- [ ] Concrete factories create matching products.
- [ ] Client depends on interfaces.
- [ ] Petrol and electric families are separate.
