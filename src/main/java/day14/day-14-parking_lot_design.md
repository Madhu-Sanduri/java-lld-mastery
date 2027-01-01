# Day 14 — Parking Lot LLD Design

## Interview approach
Clarify scope, identify entities, define responsibilities and APIs, establish relationships, then handle concurrency and edge cases.

## 1. Requirements
Functional: support bikes and cars; multiple floors and entry/exit gates; compatible spot allocation; ticket generation; hourly pricing; cash, UPI and card payments; premium discount; release spot after successful exit.

Non-functional: prevent double allocation; maintain payment/ticket consistency; support concurrent entry/exit; quick allocation; protect payment and user information.

## 2. Core entities.

| Entity | Responsibility |
|---|---|
| ParkingLot | Overall facility |
| ParkingFloor | Floor and its spots |
| ParkingSpot | Physical parking space |
| Vehicle | Vehicle identity and details |
| ParkingTicket | One parking session |
| Payment | Payment transaction |
| Membership | Membership benefits |

Enums:
```java
enum VehicleType { BIKE, CAR }
enum SpotType { TWO_WHEELER, FOUR_WHEELER }
enum SpotStatus { AVAILABLE, OCCUPIED, MAINTENANCE }
enum TicketStatus { ACTIVE, CLOSED }
enum PaymentMethod { CASH, UPI, CREDIT_CARD, DEBIT_CARD }
enum PaymentStatus { PENDING, SUCCESS, FAILED }
```
A floor should normally be a class, not an enum, because floor count is configurable.

## 3. Relationships
- ParkingLot contains multiple ParkingFloors.
- ParkingFloor contains multiple ParkingSpots.
- ParkingTicket references one Vehicle and one allocated ParkingSpot.
- One Vehicle can have many historical ParkingTickets.
- A ParkingSpot can be used by many tickets over time, but only one active session at a time.
- A ticket can have one or more payment attempts.

`ParkingSpot` is the physical resource; `ParkingTicket` is one vehicle's parking session.

## 4. Service responsibilities

| Service | Responsibility |
|---|---|
| ParkingAllocationService | Find and allocate a suitable spot |
| TicketService | Generate and close tickets |
| PricingService | Calculate parking fee |
| PaymentService | Process and record payments |
| ParkingService | Coordinate entry and exit workflows |

```java
interface ParkingAllocationService {
    ParkingSpot allocateSpot(Vehicle vehicle);
    void releaseSpot(Long spotId);
}

interface PricingService {
    BigDecimal calculateFee(ParkingTicket ticket);
}

interface PaymentService {
    Payment processPayment(ParkingTicket ticket, PaymentMethod method);
}
```

## 5. Allocation Strategy
Use Strategy Pattern because allocation policy may change.

```java
interface SpotAllocationStrategy {
    ParkingSpot findSpot(Vehicle vehicle, List<ParkingSpot> availableSpots);
}
```
Possible implementations: `FirstAvailableStrategy`, `NearestSpotStrategy`, `LowestFloorStrategy`.

```java
class FirstAvailableStrategy implements SpotAllocationStrategy {
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, List<ParkingSpot> spots) {
        return spots.stream()
            .filter(spot -> spot.isCompatible(vehicle))
            .filter(spot -> spot.getStatus() == SpotStatus.AVAILABLE)
            .findFirst()
            .orElse(null);
    }
}
```
The service depends on the strategy interface, not a concrete strategy. This supports Open/Closed and Dependency Inversion principles.

## 6. Pricing Strategy
Pricing can also use Strategy Pattern.

```java
interface PricingStrategy {
    BigDecimal calculate(Vehicle vehicle, Duration duration);
}
```

```java
class HourlyPricingStrategy implements PricingStrategy {
    @Override
    public BigDecimal calculate(Vehicle vehicle, Duration duration) {
        long hours = Math.max(1,
            (long) Math.ceil(duration.toSeconds() / 3600.0));

        BigDecimal rate =
            vehicle.getVehicleType() == VehicleType.CAR
                ? new BigDecimal("50")
                : new BigDecimal("20");

        return rate.multiply(BigDecimal.valueOf(hours));
    }
}
```
Example: a car stays 2.5 hours. If partial hours round up, billable duration is 3 hours. At ₹50/hour, base fee is ₹150. A 10% premium discount gives ₹135.

Clarify rounding, grace periods, daily caps and discount order. Use `BigDecimal` for money, not `double`.

## 7. Entry workflow
1. Vehicle arrives at entry gate.
2. Identify vehicle type and registration.
3. Allocation service finds a compatible spot.
4. Atomically claim the spot.
5. Ticket service creates a ticket with entry timestamp.
6. Vehicle is allowed to park.

## 8. Exit workflow
1. Vehicle presents ticket.
2. Retrieve ticket and entry time.
3. Pricing service calculates fee.
4. Payment service processes payment.
5. After confirmed payment, close ticket and release spot.
6. Open exit gate.

If payment succeeds but the application crashes before spot release, persist payment outcome, make exit processing idempotent, and support retry/reconciliation.

## 9. Concurrency — prevent double allocation
Unsafe check-then-set:
```java
if (spot.getStatus() == SpotStatus.AVAILABLE) {
    spot.setStatus(SpotStatus.OCCUPIED);
}
```
Two requests can both read AVAILABLE before either updates it.

Atomic conditional database update:
```sql
UPDATE parking_spot
SET status = 'OCCUPIED',
    version = version + 1
WHERE id = :spotId
  AND status = 'AVAILABLE';
```
Check affected rows: 1 means success; 0 means another request claimed it or it is unavailable. Perform the update and ticket creation in a transaction. Alternatives include JPA `@Version` optimistic locking or pessimistic row locking.

Java `synchronized` alone is insufficient across multiple application instances.

## 10. Edge cases

| Scenario | Expected behaviour |
|---|---|
| Parking lot full | Reject entry gracefully |
| Bike requests car-only spot | Reject incompatible spot |
| Duplicate vehicle entry | Check existing active ticket |
| Lost ticket | Follow lost-ticket policy and verify vehicle |
| Payment failure | Keep ticket active; do not release spot |
| Duplicate payment request | Use idempotency key |
| Spot under maintenance | Exclude from allocation |
| Exit through another gate | Validate ticket and allowed exit |
| Database unavailable | Fail safely; do not trust stale availability |

## 11. Interview speaking sequence
1. Clarify requirements and scope.
2. Identify core entities.
3. Separate business logic into services.
4. Explain relationships.
5. Use Strategy Pattern for allocation and pricing.
6. Explain entry and exit workflows.
7. Address concurrency at database level.
8. Cover failures and extensibility.

## Practice questions
1. Why is ParkingTicket separate from Vehicle?
2. Why should Floor be a class rather than an enum?
3. Why is an atomic database update safer than a Java if-check?
4. How would you add EV charging spots?
5. How would you prevent duplicate payment when the user retries?

## Suggested Git branch
`day-14/parking-lot-design`

## Suggested package
`day14.parkinglot`
