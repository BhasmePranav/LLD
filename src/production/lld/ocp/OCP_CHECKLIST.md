# Open/Closed Principle (OCP)

## Mandatory Points

- Software entities should be open for extension.
- Software entities should be closed for modification.
- Add new behavior without changing existing working code.
- Use abstraction, such as an interface or abstract class.
- Depend on abstractions instead of concrete payment classes.
- Avoid large `if-else` or `switch` blocks for behavior types.
- Avoid adding a new type check to existing classes.
- Keep common behavior in an interface or base abstraction.
- Implement type-specific behavior in separate classes.
- The client should work with the abstraction, not implementation details.

## How to Apply It

- Define a common interface: `PaymentMode`.
- Declare the common operation: `pay()`.
- Implement `pay()` independently for each payment mode.
- Credit Card and UPI should implement `PaymentMode`.
- `PaymentHandler` should call `pay()` through `PaymentMode`.
- No modification should be required in `PaymentHandler` for a new payment mode.

## Example

Initially, the system supported two payment modes:

- Credit Card
- UPI

Later, PayPal support was added.

- Add `PayPalPayment`.
- Implement `PaymentMode` in `PayPalPayment`.
- Define PayPal-specific behavior inside `pay()`.
- Pass `PayPalPayment` wherever `PaymentMode` is accepted.

The existing `PaymentMode`, `CreditCardPayment`, `UPIPayment`, and `PaymentHandler` code does not need modification for this extension.

## Example Structure

```java
public interface PaymentMode {
    void pay();
}

public class CreditCardPayment implements PaymentMode {
    public void pay() {
        // Credit card payment logic
    }
}

public class UPIPayment implements PaymentMode {
    public void pay() {
        // UPI payment logic
    }
}

public class PayPalPayment implements PaymentMode {
    public void pay() {
        // PayPal payment logic
    }
}

public class PaymentHandler {
    public void process(PaymentMode paymentMode) {
        paymentMode.pay();
    }
}
```
