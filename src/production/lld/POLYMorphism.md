# Polymorphism — Mandatory Rules

## 1. Common Parent

- Create a shared interface or parent class.
- All related implementations must implement or extend it.

```java
public interface PaymentProcessor {
    void pay();
}
```

## 2. Interface-Typed Objects

- Declare variables using the interface type.
- Assign concrete objects to those variables.

```java
PaymentProcessor cc = new CreditCardPayments();
PaymentProcessor upi = new UPIPayment();
```

## 3. Same Method Call

- Call the common method through the parent/interface type.
- Each implementation runs its own method body.

```java
cc.pay();
upi.pay();
```

## 4. Override Implementations

- Use `@Override` for every implementation.
- Keep the same method signature.

```java
@Override
public void pay() {
    // implementation
}
```

## 5. No Concrete-Type Variables

- Do not use concrete types for polymorphic variables.

```java
// Do not do this:
UPIPayment upi = new UPIPayment();
```

## Optional

- Add parameters such as `pay(double amount)`.
- Move output to the client/application layer.
- Use arrays or lists of `PaymentProcessor`.
- Add a factory or dependency injection.
