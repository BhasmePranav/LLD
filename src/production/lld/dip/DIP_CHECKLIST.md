# Dependency Inversion Principle (DIP)

## What is DIP?

- High-level modules should not depend on low-level modules.
- Both should depend on abstractions.
- Abstractions should not depend on implementation details.
- Concrete classes should implement abstractions.

## Violates DIP

A high-level manager directly creates or depends on concrete notification types:

```java
private EmailNotification emailNotification;

public void notifyUser() {
    emailNotification.send();
}
```

Problems:

- `NotificationManager` is tied to one notification implementation.
- Adding SMS or Push requires changing `NotificationManager`.
- The class is difficult to test or replace.

## Follows DIP

A notification abstraction is created:

```java
public interface NotificationService {
    void send();
}
```

Concrete implementations depend on the abstraction:

```java
public class EmailNotification implements NotificationService {
    public void send() {
        // Send email
    }
}

public class SMSNotification implements NotificationService {
    public void send() {
        // Send SMS
    }
}
```

The high-level manager depends on the interface:

```java
private final NotificationService notificationService;

public NotificationManager(NotificationService notificationService) {
    this.notificationService = notificationService;
}

public void notifyUser() {
    notificationService.send();
}
```

Concrete objects are supplied through constructor injection:

```java
NotificationManager email =
        new NotificationManager(new EmailNotification());

NotificationManager sms =
        new NotificationManager(new SMSNotification());
```

## How It Is Implemented Here

- `NotificationService` is the abstraction.
- `EmailNotification` and `SMSNotification` are low-level implementations.
- `NotificationManager` is the high-level module.
- `NotificationManager` receives an implementation through its constructor.
- `NotificationHandler` creates and injects the concrete dependency.

## Result

- Email and SMS can be changed without changing `NotificationManager`.
- New notification types can be added by implementing `NotificationService`.
- High-level logic remains independent of concrete delivery mechanisms.
