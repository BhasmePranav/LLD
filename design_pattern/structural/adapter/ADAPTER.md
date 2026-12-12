# Adapter Design Pattern

## When to Use It

Use the **Adapter** pattern when:

- Existing code provides a required feature but exposes an incompatible interface.
- You want to integrate a third-party or legacy class without modifying it.
- A client should depend on one stable interface even when providers differ internally.
- You need to reuse existing functionality while translating method names or data formats.

Adapter solves **interface incompatibility**; it does not change the adaptee's internal behavior.

## Core Components

1. **Target / Client interface** — `Payment`
   - Defines the interface the application wants to use: `pay()`.
2. **Adaptee** — `PayPalPayment`
   - Existing implementation with an incompatible interface: `payViaPaypal()`.
3. **Adapter** — `PayPalAdapter`
   - Implements `Payment` and translates `pay()` into `payViaPaypal()`.
4. **Client** — `PaymentHandler`
   - Uses `Payment` and does not need to know PayPal's API.

## Flow Diagram

```mermaid
flowchart LR
    C[PaymentHandler / Client]
    T[<<interface>> Payment]
    A[PayPalAdapter]
    P[PayPalPayment / Adaptee]

    C -->|holds and calls| T
    A -.->|implements| T
    A -->|contains via constructor injection| P
    C -->|creates| A
    A -->|pay translates to| P

    style T fill:#e3f2fd,stroke:#1565c0
    style A fill:#fff3e0,stroke:#ef6c00
    style P fill:#e8f5e9,stroke:#2e7d32
```

## Execution Flow

```text
PaymentHandler
    |
    | payment.pay()
    v
Payment interface
    |
    | dispatches to implementation
    v
PayPalAdapter.pay()
    |
    | delegates / translates
    v
PayPalPayment.payViaPaypal()
```

## Implementation in This Package

```java
public interface Payment {
    void pay();
}

public class PayPalPayment {
    public void payViaPaypal() {
        System.out.println("Making Payment Via paypal");
    }
}

public class PayPalAdapter implements Payment {
    private final PayPalPayment pp;

    public PayPalAdapter(PayPalPayment pp) {
        this.pp = pp;
    }

    @Override
    public void pay() {
        pp.payViaPaypal();
    }
}
```

## Why an Interface Is Used

`Payment` is an interface because it describes the capability required by the client:

- The client depends on `pay()` without caring which payment provider is used.
- The adapter implementation can be replaced without changing client code.
- New providers only require new adapters.
- The design follows abstraction and dependency-inversion principles.

The interface is the target contract. The adapter is responsible for making an external API satisfy that contract.

## Why Dependency Injection Is Better Here

### Recommended

```java
public PayPalAdapter(PayPalPayment pp) {
    this.pp = pp;
}

Payment payment = new PayPalAdapter(new PayPalPayment());
payment.pay();
```

Reasons:

- The adapter does not construct or control the adaptee by itself.
- The adaptee can be mocked or replaced in tests.
- You can pass a configured PayPal object later.
- The adapter becomes easier to reuse and maintain.

### Instead of an Internally Created Adaptee

```java
private final PayPalPayment pp = new PayPalPayment();
```

This works for a simple example, but it tightly couples the adapter to a concrete construction mechanism. Any change to PayPal object setup can require changing the adapter itself.

## Why Use the Interface in the Client

### Recommended

```java
Payment payment = new PayPalAdapter(new PayPalPayment());
payment.pay();
```

The client now depends on `Payment`, not `PayPalAdapter`.

### Concrete Reference

```java
PayPalAdapter payment = new PayPalAdapter(new PayPalPayment());
payment.pay();
```

This is still valid behavior, but it exposes a provider-specific adapter to the client. Replacing PayPal with another provider requires changing the client's variable type and construction code.

## Mandatory Design Points

- The adapter must implement or extend the target interface.
- The adapter must hold or extend the adaptee.
- The adapter method must delegate and translate when necessary.
- The client should use the target interface, not the adaptee directly.
- Do not duplicate all adaptee behavior inside the adapter.
- Keep the adapter focused on translation and delegation.
- Make adaptee injection explicit where practical.

## Benefits

- Reuses existing or third-party code.
- Keeps incompatible APIs isolated.
- Reduces changes in client code.
- Improves testability through interfaces and injection.
- Makes adding providers easier.
- Separates application code from vendor-specific details.

## Common Mistakes

- Skipping the interface and calling the PayPal API directly.
- Putting business logic inside the adapter.
- Modifying third-party classes instead of adapting them.
- Hardcoding the adaptee when constructor injection is practical.
- Making the client depend on `PayPalAdapter` instead of `Payment`.
- Using Adapter for classes that are already compatible; inheritance or direct use may be enough.

## Adding Another Payment Provider

Example structure:

```text
StripePayment
    -> StripeAdapter implements Payment

RazorpayPayment
    -> RazorpayAdapter implements Payment
```

The client can remain unchanged:

```java
Payment payment = provider;
payment.pay();
```

This demonstrates why the Adapter pattern is effective: provider APIs change, but the application-facing payment contract remains stable.
