# Strategy Design Pattern

## Mandatory Implementation Steps

1. **Create a strategy interface**

   Declare the operation that all interchangeable algorithms must provide.

   ```java
   public interface PaymentStrategy {
       void pay(double amount);
   }
   ```

2. **Create concrete strategies**

   Implement the interface with each algorithm or behavior.

   ```java
   public class UPI implements PaymentStrategy {
       @Override
       public void pay(double amount) {
           System.out.println("Payment by UPI: " + amount);
       }
   }

   public class CreditCard implements PaymentStrategy {
       @Override
       public void pay(double amount) {
           System.out.println("Payment by Credit Card: " + amount);
       }
   }

   public class Cash implements PaymentStrategy {
       @Override
       public void pay(double amount) {
           System.out.println("Payment by Cash: " + amount);
       }
   }
   ```

3. **Create a context class**

   Store the strategy and delegate work to it.

   ```java
   public class PaymentService {
       private PaymentStrategy paymentStrategy;

       public PaymentService(PaymentStrategy paymentStrategy) {
           this.paymentStrategy = paymentStrategy;
       }

       public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
           this.paymentStrategy = paymentStrategy;
       }

       public void makePayment(double amount) {
           paymentStrategy.pay(amount);
       }
   }
   ```

4. **Provide the strategy through constructor injection**

   ```java
   PaymentService payment = new PaymentService(new UPI());
   ```

5. **Allow runtime strategy replacement**

   ```java
   payment.setPaymentStrategy(new CreditCard());
   payment.makePayment(4000.0);
   ```

## Class Diagram

```mermaid
classDiagram
    direction LR

    class PaymentStrategy {
        <<interface>>
        +pay(double amount)
    }

    class UPI {
        +pay(double amount)
    }

    class CreditCard {
        +pay(double amount)
    }

    class Cash {
        +pay(double amount)
    }

    class PaymentService {
        -PaymentStrategy paymentStrategy
        +PaymentService(PaymentStrategy)
        +setPaymentStrategy(PaymentStrategy)
        +makePayment(double)
    }

    class Shop {
        +main(String[] args)
    }

    PaymentStrategy <|.. UPI
    PaymentStrategy <|.. CreditCard
    PaymentStrategy <|.. Cash
    PaymentService o--> PaymentStrategy : delegates to
    Shop --> PaymentService : uses
```

## Runtime Flow

```text
Shop
  |
  | creates PaymentService with UPI
  v
PaymentService
  |
  | makePayment(5000)
  v
UPI.pay(5000)

Shop / PaymentService
  |
  | setPaymentStrategy(CreditCard)
  v
PaymentService
  |
  | makePayment(4000)
  v
CreditCard.pay(4000)
```

## Key Implementation Points

- Concrete strategies implement the same interface.
- The context depends on the interface, not concrete strategies.
- The context receives a strategy through constructor or setter injection.
- `makePayment()` delegates instead of choosing payment branches.
- Strategy selection happens outside or above the algorithm execution.
- You can switch strategies at runtime when the setter is implemented.

## Why Strategy Is Used

Use Strategy when:

- Multiple implementations exist for the same operation.
- The selected algorithm must change at runtime.
- `if`/`switch` logic is repeated across payment, sorting, discount, or transport cases.
- The caller should not know implementation details.
- You want to add algorithms without changing the context.

## Benefits

- Removes conditional algorithm selection.
- Makes algorithms interchangeable.
- Follows Open/Closed Principle.
- Simplifies testing individual strategies.
- Allows runtime behavior changes.

## Common Mistakes

- Putting strategy-selection `if`/`switch` logic inside the context.
- Making the context depend on `UPI`, `Cash`, or `CreditCard` directly.
- Using Strategy for behavior that never varies.
- Forgetting to use the interface in the context field.
- Naming methods with uppercase, for example `Pay()`; use `pay()` instead.

## Current Package Check

Your implementation is correct:

- `PaymentStrategy` is the strategy interface.
- `UPI`, `CreditCard`, and `Cash` are concrete strategies.
- `PaymentService` is the context.
- Constructor injection selects the initial strategy.
- `setPaymentStrategy()` enables runtime switching.
- `makePayment()` delegates to the selected strategy.

Recommended naming change:

```java
void pay(double amount);
```
