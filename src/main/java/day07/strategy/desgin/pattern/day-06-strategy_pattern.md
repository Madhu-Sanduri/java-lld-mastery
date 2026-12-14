# Day 06 — Strategy Design Pattern

## Definition
Strategy Pattern defines a family of algorithms, encapsulates each one separately, and makes them interchangeable at runtime. In simple terms, put each variation of behaviour in its own class instead of growing `if/else` logic in one service.

## 1. Example: FilmTicketz pricing
- Regular customer: no discount.
- Festival offer: 20% discount.
- Premium member: 15% discount.

### Without Strategy
```java
class PricingService {
    public double calculatePrice(String type, double price) {
        if (type.equals("REGULAR")) return price;
        else if (type.equals("FESTIVAL")) return price * 0.80;
        else if (type.equals("PREMIUM")) return price * 0.85;
        return price;
    }
}
```
Problem: each new pricing rule requires modifying the service, and conditional logic keeps growing.

## 2. Strategy implementation

### Strategy interface
```java
interface PricingStrategy {
    double calculatePrice(double price);
}
```

### Concrete strategies
```java
class RegularPricing implements PricingStrategy {
    public double calculatePrice(double price) {
        return price;
    }
}

class FestivalPricing implements PricingStrategy {
    public double calculatePrice(double price) {
        return price * 0.80;
    }
}

class PremiumPricing implements PricingStrategy {
    public double calculatePrice(double price) {
        return price * 0.85;
    }
}
```

### Context
```java
class PricingService {
    private PricingStrategy strategy;

    public PricingService(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public double getFinalPrice(double price) {
        return strategy.calculatePrice(price);
    }

    public void setStrategy(PricingStrategy strategy) {
        this.strategy = strategy;
    }
}
```

### Usage
```java
PricingService service =
        new PricingService(new FestivalPricing());

System.out.println(service.getFinalPrice(1000)); // 800

service.setStrategy(new PremiumPricing());
System.out.println(service.getFinalPrice(1000)); // 850
```
The pricing algorithm can be changed at runtime without changing `PricingService`.

## 3. Same idea for payment
```java
interface PaymentStrategy {
    void pay(double amount);
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}

class CardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }
}

class CheckoutService {
    private final PaymentStrategy strategy;

    CheckoutService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        strategy.pay(amount);
    }
}
```
Usage:
```java
CheckoutService checkout =
        new CheckoutService(new UpiPayment());
checkout.checkout(1500);
```
In a real application, select the strategy from validated user input or an allowed payment-method configuration.

## 4. Main components

| Component | Responsibility |
|---|---|
| Strategy | Common interface/contract |
| Concrete Strategy | Implements one algorithm |
| Context | Uses a strategy without knowing its internal implementation |
| Client | Selects and supplies the strategy |

## 5. Strategy vs Factory
- **Strategy:** Encapsulates interchangeable behaviour—how an operation is performed.
- **Factory:** Encapsulates object creation—which object should be created.
- They can work together: a factory can create/select a strategy, then a context executes it.

## 6. SOLID connection
- **OCP:** Add a new strategy without changing the context.
- **DIP:** Context depends on the strategy interface, not concrete implementations.
- **SRP:** Each strategy owns one algorithm.

## 7. Interview traps
1. Strategy is not merely replacing `if/else`; the key is encapsulating interchangeable algorithms behind a common contract.
2. Strategy and Factory are different: behaviour vs object creation.
3. Use Strategy when behaviour varies independently and can be selected at runtime.
4. Avoid creating strategies for trivial logic that is unlikely to vary.
5. Be careful sharing stateful strategy instances across concurrent requests.

## 8. One-minute interview answer
"Strategy is a behavioural design pattern. It defines a family of algorithms behind a common interface, with each algorithm implemented in a separate class. A context delegates the operation to the selected strategy. This avoids large conditional blocks, supports adding new algorithms, and allows behaviour to be changed without modifying the context."

## 9. Practice questions
1. What problem does Strategy solve?
2. What are Strategy, Concrete Strategy and Context in the pricing example?
3. How is Strategy different from Factory?
4. How does Strategy support OCP and DIP?
5. When would you avoid using Strategy?

### Suggested Git branch
`day-06/strategy-pattern`

### Suggested package structure
```text
day06/
  pricing/
    PricingStrategy.java
    RegularPricing.java
    FestivalPricing.java
    PremiumPricing.java
    PricingService.java
  payment/
    PaymentStrategy.java
    UpiPayment.java
    CardPayment.java
    CheckoutService.java
```
