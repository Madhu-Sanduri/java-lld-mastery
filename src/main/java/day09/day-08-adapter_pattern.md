# Day 08 — Adapter Design Pattern

## 1. Definition
**Adapter is a structural design pattern that allows two incompatible interfaces to work together.** It converts the interface expected by the client into the interface provided by an existing class or external system.

Think of a travel plug adapter: the plug and socket have different shapes, and the adapter bridges the mismatch.

## 2. Java example: payment gateway integration

Our application expects a standard payment interface:

```java
interface PaymentGateway {
    void pay(double amount);
}
```

Client service:

```java
class CheckoutService {
    private final PaymentGateway gateway;

    CheckoutService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void checkout(double amount) {
        gateway.pay(amount);
    }
}
```

But a legacy provider exposes a different API:

```java
class LegacyBankApi {
    public void makePaymentInPaise(int amountInPaise) {
        System.out.println(
            "Legacy bank processed: " + amountInPaise + " paise"
        );
    }
}
```

Mismatch:
- Application expects `pay(double amount)` in rupees.
- Legacy API exposes `makePaymentInPaise(int amountInPaise)`.
- Method name, parameter type and unit differ.

Create an adapter:

```java
class LegacyBankAdapter implements PaymentGateway {

    private final LegacyBankApi legacyBankApi;

    LegacyBankAdapter(LegacyBankApi legacyBankApi) {
        this.legacyBankApi = legacyBankApi;
    }

    @Override
    public void pay(double amount) {
        int amountInPaise = Math.toIntExact(
            Math.round(amount * 100)
        );
        legacyBankApi.makePaymentInPaise(amountInPaise);
    }
}
```

Usage:

```java
public class Main {
    public static void main(String[] args) {
        LegacyBankApi legacyApi = new LegacyBankApi();

        PaymentGateway adapter =
                new LegacyBankAdapter(legacyApi);

        CheckoutService checkout = new CheckoutService(adapter);
        checkout.checkout(1500.00);
    }
}
```

The client uses the expected `PaymentGateway` interface. The adapter translates the call into the legacy API's format.

For real financial systems, use `BigDecimal` and explicit currency/scale rules instead of `double`; this example keeps the adapter concept simple.

## 3. Adapter roles

| Role | In our example |
|---|---|
| Client | `CheckoutService` |
| Target interface | `PaymentGateway` |
| Adaptee | `LegacyBankApi` |
| Adapter | `LegacyBankAdapter` |

```text
CheckoutService
      |
      v
PaymentGateway (Target)
      |
      v
LegacyBankAdapter
      |
      v
LegacyBankApi (Adaptee)
```

## 4. Object Adapter vs Class Adapter

**Object Adapter**
- Uses composition: adapter holds an instance of the adaptee.
- Works naturally in Java.
- Shown in our example.

**Class Adapter**
- Uses inheritance to adapt the adaptee.
- Classic form often requires multiple inheritance.
- Java classes have single inheritance, so the classic form is restricted. You can extend an adaptee and implement the target interface, but this is not always possible or desirable.

## 5. When to use Adapter
- Integrating a third-party payment gateway with a different API.
- Connecting a legacy system to a new service.
- Wrapping an external library behind an application-owned interface.
- Integrating different logging, storage or messaging APIs.

## 6. Adapter vs Facade vs Decorator

| Pattern | Main intent |
|---|---|
| Adapter | Converts one interface into another expected interface |
| Facade | Provides a simpler interface to a complex subsystem |
| Decorator | Adds behaviour while keeping the same interface |

Memory shortcut:
- Adapter = compatibility.
- Facade = simplification.
- Decorator = additional responsibility.

## 7. SOLID connection
- **DIP:** Client depends on the target abstraction, not the third-party API.
- **OCP:** Another provider can be integrated through another adapter without changing the client workflow.
- Adapter is a structural pattern, not a SOLID principle.

## 8. Interview traps
1. Adapter primarily translates an interface or data/protocol shape; it does not primarily add business behaviour.
2. Adapter vs Facade: compatibility vs simplification.
3. Adapter vs Decorator: interface conversion vs behaviour enhancement.
4. Object composition is commonly used for flexible Java adapters.
5. Handle provider-specific errors, timeouts, currency conversions and response mapping carefully.

## 9. One-minute interview answer

"Adapter is a structural design pattern used when two components have incompatible interfaces. It wraps an existing class and exposes the interface expected by the client. For example, if our checkout service expects a PaymentGateway interface but a legacy bank API exposes a different method and accepts amounts in paise, I create a LegacyBankAdapter implementing PaymentGateway. It converts the amount and delegates to the legacy API. This lets the client use the standard interface without changing the legacy provider."

## 10. Practice questions
1. What problem does Adapter solve?
2. Identify Client, Target, Adapter and Adaptee in the payment example.
3. Why is composition commonly used for an object adapter in Java?
4. What is the difference between Adapter and Facade?
5. What is the difference between Adapter and Decorator?
6. Where would you place provider-specific error and response translation?

Suggested branch: `day-08/adapter-pattern`

Suggested package structure:
```text
day08/
  adapter/
    PaymentGateway.java
    CheckoutService.java
    LegacyBankApi.java
    LegacyBankAdapter.java
```
