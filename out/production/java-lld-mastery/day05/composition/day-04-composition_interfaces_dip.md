# Day 04 — Composition + Interfaces

## Learning objectives

- Understand why composition is often preferred over inheritance.
- Understand "program to an interface, not an implementation."
- Understand Dependency Inversion Principle (DIP).
- Apply all three ideas in a Java payment-system example.

---

## 1. Favor composition over inheritance

- **Inheritance** represents an **IS-A** relationship.
- **Composition** represents a **HAS-A** relationship.

Inheritance is useful when a genuine subtype relationship exists and the child can safely be used wherever the parent is expected. But using inheritance only to reuse code can create rigid class hierarchies.

### Example: notification behaviour in a payment system

A payment service may need email or SMS notifications. Creating subclasses for every combination of payment type and notification type can lead to many classes.

Instead, make notification a separate capability:

```java
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class PaymentService {
    private final Notification notification;

    PaymentService(Notification notification) {
        this.notification = notification;
    }

    void pay() {
        System.out.println("Payment processed");
        notification.send("Payment successful");
    }
}
```

Usage:

```java
PaymentService service =
        new PaymentService(new EmailNotification());

service.pay();
```

To use SMS, supply `new SmsNotification()` instead. `PaymentService` does not need to change.

**Why composition?**
- Behaviour can be swapped independently.
- Avoids subclass explosion.
- Makes unit testing easier because dependencies can be replaced with fakes or mocks.
- Keeps classes focused on their own responsibilities.

**Important:** Composition is not always better. Use inheritance for a genuine IS-A relationship with a valid substitutability contract. Prefer composition when you want to assemble or vary behaviour.

---

## 2. Program to an interface, not an implementation

This means the client class should depend on an abstraction (usually an interface), rather than a concrete implementation.

### Tightly coupled design

```java
class EmailNotification {
    void send(String message) {
        System.out.println("Email: " + message);
    }
}

class PaymentService {
    private final EmailNotification notification =
            new EmailNotification();

    void pay() {
        notification.send("Payment successful");
    }
}
```

Problem: `PaymentService` is directly tied to `EmailNotification`. Replacing it with SMS requires changing `PaymentService`.

### Loosely coupled design

```java
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class PaymentService {
    private final Notification notification;

    PaymentService(Notification notification) {
        this.notification = notification;
    }

    void pay() {
        notification.send("Payment successful");
    }
}
```

Now `PaymentService` knows only the `Notification` interface. It does not need to know which implementation is supplied.

**Interview explanation:** "I depend on the contract, not the concrete class. This reduces coupling and makes implementations replaceable and testable."

---

## 3. Dependency Inversion Principle (DIP)

DIP is the **D** in SOLID.

It has two main ideas:

1. High-level modules should not depend directly on low-level modules. Both should depend on abstractions.
2. Abstractions should not depend on details. Details should depend on abstractions.

### Example: order persistence

**Tightly coupled:**

```java
class MySqlOrderRepository {
    void save() {
        System.out.println("Saved to MySQL");
    }
}

class OrderService {
    private final MySqlOrderRepository repository =
            new MySqlOrderRepository();

    void placeOrder() {
        repository.save();
    }
}
```

`OrderService` is high-level business logic. `MySqlOrderRepository` is a lower-level infrastructure detail. The service directly creates and depends on MySQL.

**Apply DIP:**

```java
interface OrderRepository {
    void save();
}

class MySqlOrderRepository implements OrderRepository {
    public void save() {
        System.out.println("Saved to MySQL");
    }
}

class MongoOrderRepository implements OrderRepository {
    public void save() {
        System.out.println("Saved to MongoDB");
    }
}

class OrderService {
    private final OrderRepository repository;

    OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    void placeOrder() {
        repository.save();
    }
}
```

The service depends on `OrderRepository`, not MySQL or MongoDB. The concrete repository implementations depend on the interface by implementing it.

### Relationship between DIP, DI and IoC

These terms are related, but they are not the same:

| Term | Meaning |
|---|---|
| DIP | Design principle: depend on abstractions |
| DI (Dependency Injection) | Technique: provide dependencies from outside |
| IoC (Inversion of Control) | Broader principle: control of object creation/wiring is moved away from the class |

Spring example:

```java
@Service
class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }
}
```

Spring's IoC container creates and wires the objects. Constructor injection is the DI technique. Depending on `OrderRepository` is the DIP-aligned design.

---

## 4. How the three concepts work together

Consider a payment service:

- **Interface:** `PaymentProcessor` defines the payment contract.
- **Implementations:** `UpiPaymentProcessor`, `CardPaymentProcessor`.
- **Composition:** `CheckoutService` contains a `PaymentProcessor` dependency.
- **Dependency Injection:** The chosen implementation is supplied to `CheckoutService`.
- **DIP:** `CheckoutService` depends on the abstraction, not a concrete payment processor.

```java
interface PaymentProcessor {
    void pay(double amount);
}

class UpiPaymentProcessor implements PaymentProcessor {
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}

class CardPaymentProcessor implements PaymentProcessor {
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }
}

class CheckoutService {
    private final PaymentProcessor processor;

    CheckoutService(PaymentProcessor processor) {
        this.processor = processor;
    }

    void checkout(double amount) {
        processor.pay(amount);
    }
}
```

Usage:

```java
CheckoutService checkout =
        new CheckoutService(new UpiPaymentProcessor());

checkout.checkout(500);
```

The checkout workflow stays unchanged if the payment implementation changes.

---

## 5. Interview traps

1. **"Composition is always better than inheritance."** Incorrect. Choose based on the domain relationship and substitutability.
2. **"Using an interface automatically means DIP."** Not necessarily. The high-level module must actually depend on the abstraction rather than constructing and controlling concrete details itself.
3. **"DI and DIP are the same."** No. DIP is a principle; DI is a technique that can help implement it.
4. **"Spring is required for DI."** No. Constructor injection can be done with plain Java.
5. **"An interface removes all coupling."** No. It removes dependency on a specific implementation, but the client still depends on the interface contract.

---

## 6. Quick revision

| Concept | Remember |
|---|---|
| Inheritance | IS-A |
| Composition | HAS-A / assembled behaviour |
| Interface | Contract |
| Program to interface | Depend on the contract, not concrete implementation |
| DIP | High-level and low-level modules depend on abstractions |
| DI | Supply dependencies from outside |
| IoC | Control of creation/wiring is delegated |

### One-minute interview answer

"I prefer composition when behaviour needs to vary independently, because it avoids rigid inheritance hierarchies. I define interfaces as contracts and make high-level services depend on those abstractions. Then I inject concrete implementations through constructors. This follows Dependency Inversion and makes the code easier to extend, test and maintain."

---

## 7. Practice questions

1. Why might composition be preferable to inheritance when adding email and SMS notifications?
2. What is the difference between DIP and Dependency Injection?
3. If `OrderService` directly creates `new MySqlOrderRepository()`, what design problem do you see?
4. Does using an interface automatically guarantee loose coupling? Explain.
5. How does Spring constructor injection help implement DIP?

### Suggested Git branch

`day-04/composition-interfaces-dip`

### Suggested package

`day04/composition/`
`day04/interfaces/`
`day04/dip/`
`day04/payment-example/`
