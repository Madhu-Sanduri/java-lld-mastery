# Day 10 — State Design Pattern

## 1. Definition
State is a behavioural design pattern. It lets an object change its behaviour when its internal state changes.

Instead of placing all state-specific behaviour in large `if-else` or `switch` blocks, each state is represented by a class.

## 2. Example: FilmTicketz booking lifecycle

A booking may move through states such as:

`PENDING -> CONFIRMED`

`PENDING -> CANCELLED`

`PENDING -> EXPIRED`

Typical behaviour:
- `PendingState`: allow payment, cancellation, or expiry.
- `ConfirmedState`: payment is already complete; ticket can be viewed and cancellation may be requested.
- `CancelledState`: reject payment and confirmation.

The exact transitions depend on business rules.

## 3. Java example

```java
interface BookingState {
    void pay(Booking booking);
    void cancel(Booking booking);
}

class PendingState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Payment successful");
        booking.setState(new ConfirmedState());
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Booking cancelled");
        booking.setState(new CancelledState());
    }
}

class ConfirmedState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Already paid");
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Cancellation requested");
    }
}

class CancelledState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Cannot pay for a cancelled booking");
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Booking is already cancelled");
    }
}

class Booking {
    private BookingState state = new PendingState();

    public void setState(BookingState state) {
        this.state = state;
    }

    public void pay() {
        state.pay(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
```

`Booking` is the context. It delegates operations to its current `BookingState`. A state can change the context's state after an operation.

## 4. State Pattern vs Enum + conditions

| Enum + if/switch | State Pattern |
|---|---|
| State is represented by an enum value. | State is represented by an object/class. |
| Behaviour is handled in conditional blocks. | Behaviour is encapsulated in state classes. |
| Good for simple status checks. | Useful when states have substantially different behaviour and transition rules. |
| Conditional logic can grow as the lifecycle becomes complex. | State-specific logic is separated and easier to maintain. |

**Do not overuse State Pattern.** An enum is perfectly suitable when you only need to store or display a status, or perform a few simple checks.

## 5. When to use
- Order or booking lifecycle.
- Document approval workflow.
- ATM states (Idle, CardInserted, PINVerified).
- Media player states (Playing, Paused, Stopped).

## 6. Interview-ready answer
“State Pattern is a behavioural design pattern that allows an object to change its behaviour when its internal state changes. For example, in a movie-booking application, Pending, Confirmed and Cancelled bookings support different operations. I can encapsulate each state's behaviour in a separate class instead of maintaining complex conditional logic in the Booking class.”

## 7. Interview checks
1. What is the difference between State and Strategy?
2. When would an enum be a better choice than State Pattern?
3. Who controls state transitions: the context, the state classes, or both?
4. How would you prevent a Confirmed booking from being paid for again?

## Suggested Git branch
`day-10/state-pattern`

## Suggested package
`day10.state`
