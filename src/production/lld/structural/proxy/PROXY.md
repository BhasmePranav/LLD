# Proxy Design Pattern

## What Is the Proxy Pattern?

The **Proxy** pattern provides a substitute or wrapper object that controls access to another object.

The proxy usually implements the same interface as the real object. It may add behavior before or after delegating to the real object.

In this package:

- `Account` is the shared subject interface.
- `BankAccount` is the real subject.
- `CreditCard` is the protection/limiting proxy.
- `Shop` is the client.

## When to Use It

Use the Proxy pattern when you need to:

- Control access or permission before a method executes.
- Add validation, logging, caching, or auditing.
- Delay creation of an expensive object.
- Represent a remote object locally.
- Protect a real object from invalid operations.
- Preserve the client's existing interface while changing behavior around it.

In this example, `CreditCard` validates the payment amount and the account balance before allowing `BankAccount.pay()` to execute.

## Core Structure

```text
Shop / Client
      |
      | calls Account.pay()
      v
<<interface>> Account
      |
      +--------------------------+
      |                          |
      v                          v
BankAccount / RealSubject    CreditCard / Proxy
                                     |
                                     | validates and delegates
                                     v
                                BankAccount
```

## Core Components

### 1. Subject Interface — `Account`

```java
public interface Account {
    void pay(int amount);
    int getBalance();
}
```

The interface allows the client to treat `BankAccount` and `CreditCard` the same way.

### 2. Real Subject — `BankAccount`

```java
public class BankAccount implements Account {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    @Override
    public int getBalance() {
        return balance;
    }

    @Override
    public void pay(int amount) {
        balance -= amount;
    }
}
```

The real subject performs the actual balance update.

### 3. Proxy — `CreditCard`

```java
public class CreditCard implements Account {
    private final Account account;
    private final int limit;

    public CreditCard(Account account, int limit) {
        this.account = account;
        this.limit = limit;
    }

    @Override
    public int getBalance() {
        return account.getBalance();
    }

    @Override
    public void pay(int amount) {
        if (amount <= limit) {
            if (account.getBalance() >= amount) {
                account.pay(amount);
            }
        }
    }
}
```

The proxy:

- Implements `Account` like the real subject.
- Holds a reference to a real or subject object.
- Checks the credit limit.
- Checks the available balance.
- Delegates the valid payment to `BankAccount`.
- Blocks invalid payment operations.

## How to Implement It

### Step 1: Create a Shared Interface

Define every operation the client expects:

```java
public interface Account {
    void pay(int amount);
    int getBalance();
}
```

Without this interface, the client may depend on concrete classes and lose substitutability.

### Step 2: Implement the Real Subject

Create the class that owns the real behavior:

```java
BankAccount account = new BankAccount(10000);
```

In this package, `BankAccount.pay()` changes the actual balance.

### Step 3: Implement the Proxy

The proxy must:

1. Implement `Account`.
2. Accept an `Account` through its constructor.
3. Store the real subject.
4. Store proxy-specific state, such as `limit`.
5. Implement validation or extra behavior.
6. Delegate valid operations to the stored object.

```java
public CreditCard(Account account, int limit) {
    this.account = account;
    this.limit = limit;
}
```

### Step 4: Use the Proxy through the Interface

```java
Account account = new CreditCard(
    new BankAccount(10000),
    8000
);

account.pay(7500);
```

The client uses `Account`, not `CreditCard` or `BankAccount`.

## How the Code Executes

```java
Account account = new CreditCard(new BankAccount(10000), 8000);
account.pay(7500);
```

This triggers the following flow:

```text
Shop
  |
  | account.pay(7500)
  v
CreditCard / Proxy
  |
  | amount <= limit ?
  | 7500 <= 8000 -> true
  v
CreditCard checks account.getBalance()
  |
  | 10000 >= 7500 -> true
  v
CreditCard delegates account.pay(7500)
  |
  v
BankAccount / Real Subject
  |
  | balance = 10000 - 7500
  v
Balance becomes 2500
```

## Flow Diagram

```mermaid
flowchart TD
    C[Shop / Client]
    I[<<interface>> Account]
    P[CreditCard / Proxy]
    R[BankAccount / Real Subject]

    C -->|pay 7500| I
    I -.->|same account contract| P
    P -->|check 7500 <= 8000| P
    P -->|check getBalance >= 7500| R
    P -->|valid: account.pay 7500| R
    R -->|subtract 7500 and update balance| R

    style C fill:#e3f2fd,stroke:#1565c0
    style I fill:#ede7f6,stroke:#5e35b1
    style P fill:#fff3e0,stroke:#ef6c00
    style R fill:#e8f5e9,stroke:#2e7d32
```

## Key Implementation Points

### The Proxy and Real Subject Must Implement the Same Interface

```java
public class CreditCard implements Account
public class BankAccount implements Account
```

The client can then replace the real object with a proxy transparently:

```java
Account account;
account = new BankAccount(10000);
account = new CreditCard(account, 8000);
```

### The Proxy Holds the Subject

```java
private final Account account;
```

The proxy can hold the real subject or another proxy. This also permits proxy chaining.

### The Proxy Controls Whether Delegation Happens

```java
if (amount <= limit) {
    if (account.getBalance() >= amount) {
        account.pay(amount);
    }
}
```

The real subject should not receive invalid transactions.

### `getBalance()` Is Also Delegated

```java
public int getBalance() {
    return account.getBalance();
}
```

The proxy does not usually maintain a duplicate bank balance. It reads it from the real subject, preventing two sources of truth.

### Constructor Injection Keeps the Proxy Flexible

```java
public CreditCard(Account account, int limit)
```

The proxy can wrap:

- `BankAccount`
- Another proxy
- A test fake
- A future `Account` implementation

It does not construct `BankAccount` itself.

## Why Use a Proxy Instead of Direct Validation?

You could put validation in `BankAccount`:

```java
if (amount <= 8000) {
    balance -= amount;
}
```

That would mix two responsibilities:

- `BankAccount` represents actual account state.
- `CreditCard` represents payment protection and transaction limits.

The proxy separates them:

- The real account remains responsible for the balance.
- The proxy decides whether an operation is allowed.

This is useful when you need to use both:

```java
Account bankAccount = new BankAccount(10000);
Account protectedAccount = new CreditCard(bankAccount, 8000);
```

The real account can still handle real balance operations, while the proxy adds payment restrictions.

## Invalid Transactions

If the requested amount exceeds the proxy limit:

```java
account.pay(9000);
```

Flow:

```text
9000 <= 8000 -> false
No call to BankAccount.pay()
Bank balance remains unchanged
```

If the amount is within the limit but exceeds the balance:

```java
account.pay(9500); // limit 8000, but balance 10000 - this is within limit
```

For a balance shortage example:

```text
amount <= limit -> true
account.getBalance() >= amount -> false
No call to BankAccount.pay()
Transaction denied
```

The proxy prevents delegation when the preconditions fail.

## Benefits

- Adds access control without changing the real subject.
- Keeps validation separate from core account behavior.
- Maintains interface compatibility.
- Makes it easy to swap or test implementations.
- Allows extra behavior such as logging, caching, limits, or permissions.
- Defers or controls access to expensive/remote resources.
- Lets clients depend on an abstraction instead of concrete implementation.

## Common Mistakes

- The proxy and real subject do not implement the same interface.
- The proxy forgets to delegate required operations.
- The proxy duplicates the real subject's state instead of reading it.
- The proxy changes business behavior instead of controlling access.
- The client directly instantiates or uses `BankAccount`, even when the proxy should be used.
- The proxy is used when direct composition or simple validation is sufficient.
- Validation and core domain behavior become tightly mixed together.

## Proxy vs. Other Patterns

### Proxy vs. Decorator

Both wrap another object, but their purposes differ:

- **Proxy** controls access to or availability of the real subject.
- **Decorator** adds or modifies responsibilities for the wrapped object.

### Proxy vs. Adapter

- **Proxy** preserves the subject interface and controls access.
- **Adapter** changes an incompatible interface into another interface.

### Proxy vs. Facade

- **Proxy** wraps one subject and controls access to it.
- **Facade** coordinates several subsystems behind a simple API.

## Important Improvement Ideas

The current `pay()` method has no visible message when the credit limit is exceeded. A clearer implementation would explicitly reject both conditions:

```java
@Override
public void pay(int amount) {
    if (amount > limit) {
        System.out.println("Transaction denied: exceeds limit");
        return;
    }

    if (account.getBalance() < amount) {
        System.out.println("Transaction denied: insufficient balance");
        return;
    }

    account.pay(amount);
    System.out.println("Paid amount: " + amount);
}
```

The `Account` interface should prefer `int` only if `null` is never a valid response. It currently only exposes primitive operations and is suitable for this example.
