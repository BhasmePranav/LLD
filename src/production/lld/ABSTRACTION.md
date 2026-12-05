# Abstraction — Mandatory Rules

## Mandatory

1. Create an interface or abstract class that declares what to do.
2. Implement it in separate classes that define how.
3. Use `@Override` in each implementation.
4. In main/client code, declare variables using the interface type.

```java
Notifications notification = new SMSNotification();
```

5. Call methods only through the interface, never the concrete class.

6. Do not create objects through concrete-class reference types in client code.

```java
// Do not do this:
SMSNotification sms = new SMSNotification();

// Do this:
Notifications sms = new SMSNotification();
```

Using concrete-class types in client code violates abstraction.

## Optional (good practice)

- Fix typos: use `notifyUser()` instead of `nootifyUser()`.
- Add method parameters: `notifyUser(String message)`.
- Use a factory or dependency injection.

## Detailed Mandatory Rules

## 1. Hide Implementation Details

- Define behavior using an interface or abstract class.
- Show the user only what they need to call.

```java
Notifications notification = new SMSNotification();
notification.notifyUser();
```

## 2. Depend on Abstraction

- Use `Notifications` instead of concrete types.
- Do not depend directly on `SMSNotification`, `EmailNotification`, or `PushNotification`.

## 3. Use Interface for Common Behavior

- Declare common methods in `Notifications`.
- Implement those methods in concrete classes.

```java
public interface Notifications {
    void notifyUser();
}
```

## 4. Use Polymorphism

- Store different implementations in the interface type.
- Call the same method for each implementation.

```java
Notifications[] notifications = {
    new SMSNotification(),
    new EmailNotification(),
    new PushNotification()
};
```

## 5. Keep Responsibilities Separate

- Interface: defines behavior.
- Concrete classes: implement behavior.
- Provider/client: uses the interface.
