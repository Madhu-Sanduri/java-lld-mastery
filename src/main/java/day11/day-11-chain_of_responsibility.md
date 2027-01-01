# Day 11 — Chain of Responsibility Pattern

## Definition
A behavioural design pattern where a request passes through a sequence of handlers. Each handler can process it, reject it, or forward it to the next handler.

## FilmTicketz booking pipeline
1. Authentication — Is the JWT valid?
2. Authorization — Can this user book?
3. Validation — Are the request details valid?
4. Availability — Are the requested seats available?
5. Booking service — Continue booking.

A failed handler stops the chain.

## Java example

```java
abstract class BookingHandler {
    protected BookingHandler nextHandler;

    public BookingHandler setNext(BookingHandler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public abstract boolean handle(BookingRequest request);
}

class AuthenticationHandler extends BookingHandler {
    public boolean handle(BookingRequest request) {
        if (!request.isAuthenticated()) {
            System.out.println("Authentication failed");
            return false;
        }
        return nextHandler == null || nextHandler.handle(request);
    }
}

class ValidationHandler extends BookingHandler {
    public boolean handle(BookingRequest request) {
        if (request.getSeatId() == null) {
            System.out.println("Invalid seat");
            return false;
        }
        return nextHandler == null || nextHandler.handle(request);
    }
}

class AvailabilityHandler extends BookingHandler {
    public boolean handle(BookingRequest request) {
        if (!request.isSeatAvailable()) {
            System.out.println("Seat unavailable");
            return false;
        }
        return nextHandler == null || nextHandler.handle(request);
    }
}
```

Build the chain:

```java
BookingHandler auth = new AuthenticationHandler();
BookingHandler validation = new ValidationHandler();
BookingHandler availability = new AvailabilityHandler();

auth.setNext(validation).setNext(availability);
boolean accepted = auth.handle(request);
```

`auth` is the entry point. Each handler forwards the request only if its own check succeeds.

## Handler ordering
A typical order:
1. Authentication
2. Authorization
3. Request validation
4. Business checks such as seat availability

Order matters: later checks may depend on earlier checks, and security checks should happen before exposing business information.

## Real-world uses
- Servlet Filters
- Spring Security filter chain
- Logging pipelines
- Request validation
- Approval workflows

## Chain of Responsibility vs Strategy

| Chain of Responsibility | Strategy |
|---|---|
| Multiple handlers form a chain. | Select one algorithm/strategy. |
| Request passes from handler to handler. | Context delegates to selected strategy. |
| Focus: request-processing flow. | Focus: interchangeable behaviour. |

## Interview-ready answer
“Chain of Responsibility is a behavioural design pattern where a request passes through multiple handlers. Each handler can process, reject, or forward the request to the next handler. I can use it in an authentication and validation pipeline where JWT authentication, authorization, request validation and business checks happen in a defined order.”

## Interview checks
1. What happens when a handler rejects a request?
2. Why does handler ordering matter?
3. How is Chain of Responsibility different from Strategy?
4. Is Spring Security's filter chain an example of this pattern?

## Suggested Git branch
`day-11/chain-of-responsibility`

## Suggested package
`day11.chainofresponsibility`
