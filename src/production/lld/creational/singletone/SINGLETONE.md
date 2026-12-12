# Singleton — Implementation Checklist

## Mandatory Rules

- Make the constructor `private`.
- Keep the only instance in a `private static` field.
- Add a `public static getInstance()` method.
- Return the existing instance; create it only on the first call.
- Use `final` for the instance reference in eager or holder implementations.

```java
public class DBConnection {
    private static DBConnection instance;

    private DBConnection() {}

    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }
}
```

## Flow

```text
Client calls getInstance()
        │
        ▼
  instance exists?
   ├── Yes → return instance
   └── No  → create instance → return it
```

## Thread Safety

- The basic lazy code above is not safe for concurrent calls.
- Synchronize creation or use an initialized static holder:

```java
public class DBConnection {
    private DBConnection() {}

    private static class Holder {
        private static final DBConnection INSTANCE = new DBConnection();
    }

    public static DBConnection getInstance() {
        return Holder.INSTANCE;
    }
}
```

- Use holder initialization for a thread-safe, lazy singleton.

## Avoid

- Public constructor.
- Public static instance field.
- Creating a new object for every call.
- Uncontrolled mutable global state.

## Checklist

- [ ] Constructor is private.
- [ ] Instance field is private and static.
- [ ] `getInstance()` is public and static.
- [ ] Only one instance can be created.
- [ ] Concurrent access is thread-safe.
