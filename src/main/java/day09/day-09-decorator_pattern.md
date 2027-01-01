# Day 09 — Decorator Design Pattern

## 1. Definition

**Decorator is a structural design pattern that adds extra behaviour to an object dynamically without changing its original class.**

It wraps an object with another object that implements the same interface.

Think of a coffee order: start with plain coffee, then add milk, then add caramel. Each addition enhances the order without changing the original coffee class.

## 2. Java example: Coffee ordering

### Step 1: Component interface

```java
interface Coffee {
    double cost();
    String description();
}
```

### Step 2: Concrete component

```java
class BasicCoffee implements Coffee {
    public double cost() {
        return 100;
    }

    public String description() {
        return "Basic Coffee";
    }
}
```

### Step 3: Base decorator

The decorator implements the same interface and wraps another Coffee object.

```java
abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
```

### Step 4: Concrete decorators

```java
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public double cost() {
        return coffee.cost() + 20;
    }

    public String description() {
        return coffee.description() + " + Milk";
    }
}

class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

    public double cost() {
        return coffee.cost() + 30;
    }

    public String description() {
        return coffee.description() + " + Caramel";
    }
}
```

### Step 5: Use decorators

```java
Coffee coffee = new BasicCoffee();
coffee = new MilkDecorator(coffee);
coffee = new CaramelDecorator(coffee);

System.out.println(coffee.description());
System.out.println(coffee.cost()); // 150
```

Output:
```text
Basic Coffee + Milk + Caramel
150.0
```

We added milk and caramel dynamically without modifying `BasicCoffee`.

## 3. How it works

```text
CaramelDecorator
       wraps
   MilkDecorator
       wraps
    BasicCoffee
```

Every decorator implements the same `Coffee` interface and delegates to the wrapped object, adding its own behaviour.

## 4. When to use Decorator

- Add optional features to objects.
- Avoid creating many subclasses for every feature combination.
- Add responsibilities dynamically at runtime.
- Extend behaviour without modifying existing classes.

## 5. Decorator vs Adapter vs Strategy

| Pattern | Purpose |
|---|---|
| Decorator | Adds behaviour while keeping the same interface |
| Adapter | Converts one interface into another |
| Strategy | Swaps one algorithm/behaviour for another |

## 6. Real Java examples

- Java I/O: `BufferedInputStream` wraps an `InputStream` to add buffering.
- `DataInputStream` wraps an input stream to add methods for reading primitive data types.

## 7. Interview traps

1. Decorator and Adapter both wrap objects, but their intent differs: enhancement vs interface conversion.
2. Decorator implements the same interface as the wrapped component.
3. Multiple decorators can be stacked.
4. Decorator adds behaviour without modifying the original class.
5. Too many layers can make debugging and tracing harder.

## 8. One-minute interview answer

"Decorator is a structural design pattern that dynamically adds responsibilities to an object without modifying its original class. It implements the same interface as the wrapped object and delegates calls while adding extra behaviour. For example, in a coffee application, we can wrap basic coffee with milk and caramel decorators to add cost and description. Java I/O streams use this pattern, such as BufferedInputStream wrapping an InputStream."

## 9. Practice questions

1. What problem does Decorator solve?
2. Why must a decorator implement the same interface as the component?
3. How is Decorator different from Adapter?
4. How is Decorator different from Strategy?
5. Give a Java standard-library example of Decorator.

Suggested branch: `day-09/decorator-pattern`

Suggested package:
```text
day09/
  decorator/
    Coffee.java
    BasicCoffee.java
    CoffeeDecorator.java
    MilkDecorator.java
    CaramelDecorator.java
```
