# Parking Lot LLD — Core Entities and UML Revision Notes

## 1. Core entities

| Entity | Important attributes | Purpose |
|---|---|---|
| ParkingLot | id, name, address | Entire parking facility |
| ParkingFloor | id, floorNumber | One floor |
| ParkingSpot | id, spotNumber, spotType, status | Physical parking space |
| Vehicle | id, registrationNumber, vehicleType, brand, model | Vehicle information |
| Customer | id, name, phoneNumber | Vehicle owner/customer |
| Membership | id, type, discountPercentage | Customer membership benefits |
| ParkingTicket | id, entryTime, exitTime, status | One parking session |
| Payment | paymentId, amount, method, status, paidAt | Payment attempt/transaction |
| Gate | id, gateNumber, gateType | Entry or exit gate |

## 2. Enums

```java
enum VehicleType { BIKE, CAR }
enum SpotType { TWO_WHEELER, FOUR_WHEELER }
enum SpotStatus { AVAILABLE, OCCUPIED, MAINTENANCE }
enum TicketStatus { ACTIVE, CLOSED }
enum PaymentMethod { CASH, UPI, CREDIT_CARD, DEBIT_CARD }
enum PaymentStatus { PENDING, SUCCESS, FAILED }
enum GateType { ENTRY, EXIT }
enum MembershipType { REGULAR, PREMIUM }
```

`ParkingFloor` should normally be a class, not an enum, because the number of floors is configurable.

## 3. UML class diagram

```mermaid
classDiagram
    class ParkingLot {
        -Long id
        -String name
        -String address
    }
    class ParkingFloor {
        -Long id
        -int floorNumber
    }
    class ParkingSpot {
        -Long id
        -String spotNumber
        -SpotType spotType
        -SpotStatus status
    }
    class Vehicle {
        -Long id
        -String registrationNumber
        -VehicleType vehicleType
        -String brand
        -String model
    }
    class Customer {
        -Long id
        -String name
        -String phoneNumber
    }
    class Membership {
        -Long id
        -MembershipType type
        -BigDecimal discountPercentage
    }
    class ParkingTicket {
        -Long id
        -LocalDateTime entryTime
        -LocalDateTime exitTime
        -TicketStatus status
    }
    class Payment {
        -UUID paymentId
        -BigDecimal amount
        -PaymentMethod method
        -PaymentStatus status
        -LocalDateTime paidAt
    }
    class Gate {
        -Long id
        -String gateNumber
        -GateType gateType
    }

    ParkingLot "1" *-- "1..*" ParkingFloor : contains
    ParkingFloor "1" *-- "1..*" ParkingSpot : contains
    ParkingLot "1" *-- "1..*" Gate : has
    Customer "1" o-- "0..*" Vehicle : owns
    Customer "1" o-- "0..1" Membership : has
    Vehicle "1" -- "0..*" ParkingTicket : parking history
    ParkingSpot "1" -- "0..*" ParkingTicket : used by
    ParkingTicket "0..*" --> "1" Gate : entry gate
    ParkingTicket "0..*" --> "0..1" Gate : exit gate
    ParkingTicket "1" *-- "0..*" Payment : payment attempts
```

## 4. Relationship explanations

| Relationship | UML type | Explanation |
|---|---|---|
| ParkingLot → ParkingFloor | Composition | Floors are parts of the parking facility |
| ParkingFloor → ParkingSpot | Composition | Spots belong to a floor |
| ParkingLot → Gate | Composition | Gates belong to the facility |
| Customer → Vehicle | Aggregation | Customer owns vehicles |
| Customer → Membership | Aggregation | Customer may have membership |
| Vehicle → ParkingTicket | Association | One vehicle can have many historical tickets |
| ParkingSpot → ParkingTicket | Association | One spot can have many historical tickets |
| ParkingTicket → Payment | Composition | Payment attempts belong to a ticket |

Important: a spot can have many historical tickets, but at most one active ticket at a time. Composition describes the chosen domain ownership model; it does not require deleting audit/history records when a parent is deleted.

## 5. Services

| Service | Main methods |
|---|---|
| ParkingAllocationService | allocateSpot(), releaseSpot() |
| TicketService | generateTicket(), closeTicket() |
| PricingService | calculateFee() |
| PaymentService | processPayment() |
| MembershipService | validateMembership(), getDiscount() |

## 6. Remember
- Entities = what the system contains.
- Services = what the system does.
- Enums = fixed categories or states.
- Repositories = how entities are persisted and retrieved.

Memory flow: Infrastructure (ParkingLot → Floor → Spot) → Vehicle → Ticket → Payment. Customer may own vehicles and hold a membership.

## Interview reminder
A ParkingSpot can have many historical tickets, but it must not have more than one active ticket at a time.

Suggested branch: `day-14/parking-lot-design`
