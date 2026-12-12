# Factory Pattern — Mandatory Rules

## Mandatory

- Create an interface or abstract base class.
- Define concrete classes implementing the base type.
- Centralize object creation in a factory.
- Return a common abstraction, not the concrete class.
- Keep `new` calls inside the factory.

```java
public interface Vehicle {
    void start();
    void stop();
}
```

```java
public class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("CAR has Started");
    }

    @Override
    public void stop() {
        System.out.println("CAR has Stopped");
    }
}
```

## Factory

- Accept a type used to select the object.
- Return the common interface or base class.
- Validate `null` input.
- Add an enum or exception for unsupported types.

```java
public class VehicleFactory {
    public Vehicle getVehicle(VehicleType type) {
        if (type == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }

        return switch (type) {
            case CAR -> new Car();
            case BIKE -> new Bike();
            case TRUCK -> new Truck();
        };
    }
}
```

## Create an Enum

```java
public enum VehicleType {
    CAR,
    BIKE,
    TRUCK
}
```

- Enum constants replace raw strings.
- Enum values are validated by the compiler.
- Use enum values as factory inputs.

## How to Use It

```java
public class VehicleManager {
    public static void main(String[] args) {
        VehicleFactory factory = new VehicleFactory();

        Vehicle car = factory.getVehicle(VehicleType.CAR);
        Vehicle bike = factory.getVehicle(VehicleType.BIKE);
        Vehicle truck = factory.getVehicle(VehicleType.TRUCK);

        car.start();
        car.stop();
    }
}
```

## Flow

```text
Client → VehicleType.CAR
       → VehicleFactory
       → new Car()
       → return Vehicle reference
       → call start() / stop()
```

## Optional

- Make the factory `static` for stateless factories.
- Use `switch` or `if/else` to select types.
- Add a factory interface for multiple factory families.

## Avoid

- Returning concrete types from `getVehicle()`.
- Exposing creation logic to clients.
- Using uncontrolled strings.
- Adding the unused public fields.

## Checklist

- [ ] Common interface or abstract class exists.
- [ ] Concrete implementations exist.
- [ ] Factory creates and returns objects.
- [ ] Factory uses enum or valid type keys.
- [ ] Client depends on `Vehicle`, not `Car`, `Bike`, or `Truck`.
