# Observer Design Pattern

## Mandatory Implementation Steps

1. **Create an Observer interface**

   Define the notification method all subscribers must implement.

   ```java
   public interface Observer {
       void notify(double amount);
   }
   ```

2. **Create concrete observers**

   Each observer implements the notification behavior.

   ```java
   public class EmailNotification implements Observer {
       @Override
       public void notify(double amount) {
           System.out.println("Notifying via email: " + amount);
       }
   }
   ```

   ```java
   public class SMSNotification implements Observer {
       @Override
       public void notify(double amount) {
           System.out.println("Notifying via SMS: " + amount);
       }
   }
   ```

3. **Create a Subject interface**

   The subject must support registration, removal, and notification.

   ```java
   public interface StockMarket {
       void subscribe(Observer observer);
       void unsubscribe(Observer observer);
       void alert(double amount);
   }
   ```

4. **Store observers in the subject implementation**

   ```java
   public class StockMarketImpl implements StockMarket {
       private final List<Observer> subscribers = new ArrayList<>();
   }
   ```

   `final` prevents replacing the list variable. `add()` and `remove()` can still change its contents.

5. **Implement subscribe and unsubscribe**

   ```java
   @Override
   public void subscribe(Observer observer) {
       if (observer != null && !subscribers.contains(observer)) {
           subscribers.add(observer);
       }
   }

   @Override
   public void unsubscribe(Observer observer) {
       subscribers.remove(observer);
   }
   ```

6. **Notify all active subscribers**

   ```java
   @Override
   public void alert(double amount) {
       for (Observer observer : new ArrayList<>(subscribers)) {
           observer.notify(amount);
       }
   }
   ```

7. **Register observers in the client**

   ```java
   StockMarket market = new StockMarketImpl();

   Observer john = new EmailNotification();
   Observer bob = new SMSNotification();

   market.subscribe(john);
   market.subscribe(bob);

   market.alert(500.00);
   ```

## Flow Diagram

```mermaid
sequenceDiagram
    participant Broker as Broker / Client
    participant Subject as StockMarketImpl
    participant Email as EmailNotification
    participant SMS as SMSNotification

    Broker->>Subject: subscribe(emailObserver)
    Broker->>Subject: subscribe(smsObserver)

    Broker->>Subject: alert(500.00)

    Subject->>Email: notify(500.00)
    Email-->>Subject: email notification printed

    Subject->>SMS: notify(500.00)
    SMS-->>Subject: SMS notification printed

    Broker->>Subject: unsubscribe(emailObserver)
    Broker->>Subject: alert(600.00)
    Subject->>SMS: notify(600.00)
```

## Class Structure

```text
StockMarket / Subject interface
        |
        | implemented by
        v
StockMarketImpl
  - stores Observer list
  - subscribe()
  - unsubscribe()
  - alert()
        |
        | broadcasts to
        v
<<interface>> Observer
        |
        +--> EmailNotification
        +--> SMSNotification
```

## Runtime Flow

```text
Broker
  |
  | market.subscribe(john)
  | market.subscribe(bob)
  v
StockMarketImpl subscriber list
  [john, bob]
  |
  | market.alert(500)
  v
john.notify(500)
bob.notify(500)
```

The subject does not call `EmailNotification` or `SMSNotification` directly. It only invokes the common `Observer.notify()` contract.

## Push vs. Pull Notification

### Push Model — Current Example

The subject sends the amount to observers:

```java
observer.notify(amount);
```

Advantages:

- The observer receives the new data immediately.
- The notification call is simple.

Disadvantages:

- The subject decides which event data is included.
- Method parameters may become large as more state is required.

### Pull Model

The subject sends itself or an event object:

```java
observer.update(this);
```

The observer asks for the required subject state.

The pull model is useful for complex subject state, but the push model is valid for this small stock notification example.

## Why the Subject Uses an Interface

```java
StockMarket market = new StockMarketImpl();
```

The client depends on `StockMarket`, not the concrete implementation. This allows the subject implementation to be replaced without changing subscription or notification code.

## Why Observers Use an Interface

The subject stores:

```java
List<Observer> subscribers
```

instead of separate lists for email and SMS observers.

This allows:

- Any notification implementation to subscribe.
- New observer types to be added without changing the subject.
- Uniform notification through `notify()`.

## Benefits

- Loose coupling between subject and subscribers.
- Subscribers can be added or removed at runtime.
- Adding a new observer does not require changing subject code.
- One state change can notify multiple systems.
- Email, SMS, push, and logging implementations remain independent.

## Common Mistakes to Remember

### 1. Misspell or Rename Notification Consistently

Avoid:

```java
notifiy(double amount);
```

Use:

```java
notify(double amount);
```

The method name must match exactly in:

- `Observer`
- Every concrete observer
- `StockMarketImpl`

### 2. Keep the Subject Independent of Concrete Observers

Wrong:

```java
EmailNotification email;
SMSNotification sms;
```

Correct:

```java
List<Observer> subscribers;
```

The subject should know the `Observer` contract, not notification implementations.

### 3. Do Not Forget to Store Subscribers

Without `subscribers.add(observer)`, notifications have no recipients.

### 4. Do Not Forget to Notify Subscribers

Calling `subscribe()` alone is insufficient. `alert()` must iterate through the list and call `notify()`.

### 5. Use `private final` for the Subscriber List

```java
private final List<Observer> subscribers = new ArrayList<>();
```

Remember:

- `final` prevents replacing the list reference.
- `add()`, `remove()`, and `clear()` are still allowed.
- `private` prevents direct uncontrolled access outside the subject.

### 6. Prevent Duplicate Subscriptions

The list may contain the same observer twice unless guarded:

```java
if (observer != null && !subscribers.contains(observer)) {
    subscribers.add(observer);
}
```

The implementation can also use `Set<Observer>` if duplicates should always be impossible:

```java
Set<Observer> subscribers = new HashSet<>();
```

### 7. Handle Unsubscribe Correctly

```java
subscribers.remove(observer);
```

After removal, the observer must not receive future alerts.

### 8. Protect Notification Iteration

An observer can unsubscribe another observer during notification. Iterating over a snapshot prevents the live list modification from disrupting iteration:

```java
for (Observer observer : new ArrayList<>(subscribers)) {
    observer.notify(amount);
}
```

### 9. Do Not Put Email or SMS Logic in the Subject

Wrong:

```java
emailNotification.notify(amount);
smsNotification.notify(amount);
```

Correct:

```java
for (Observer observer : subscribers) {
    observer.notify(amount);
}
```

The subject controls when and what to send, not how each observer processes it.

## Current Implementation Review

Your implementation already contains the required structure:

- `Observer` is the subscriber interface.
- `StockMarket` is the subject interface.
- `StockMarketImpl` stores and notifies subscribers.
- `EmailNotification` and `SMSNotification` are concrete observers.
- `Broker` registers observers and triggers alerts.

Main fixes to apply:

1. Rename `notifiy()` to `notify()` everywhere.
2. Make the subscriber list private and final:

   ```java
   private final List<Observer> subscribers = new ArrayList<>();
   ```

3. Add null and duplicate guards when subscribing.
4. Optionally iterate over a copy during notification.

The corrected core behavior remains valid Observer pattern implementation.
