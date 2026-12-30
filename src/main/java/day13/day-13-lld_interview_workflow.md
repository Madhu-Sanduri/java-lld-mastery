# Day 13 — LLD Interview Workflow

## Golden rule
Do not start coding immediately. Understand requirements, define boundaries, identify objects and relationships, then design APIs and handle edge cases.

## Five-step workflow
1. Clarify scope and requirements.
2. Identify objects and responsibilities.
3. Define APIs and methods.
4. Establish relationships.
5. Handle edge cases and extensibility.

## Example: Movie ticket booking

### Clarify requirements
Ask:
- Can users book multiple seats?
- Can two users book the same seat?
- Are seats held temporarily during payment?
- What happens if payment fails?
- Can confirmed bookings be cancelled?
- Are refunds supported?

Functional requirements: search movies, view shows and seats, book, pay, cancel.
Non-functional requirements: prevent double booking, security, availability, consistency and scalability.

Clarify core use cases and business rules first.

## Identify objects and responsibilities

| Class | Responsibility |
|---|---|
| User | User information |
| Movie | Movie details |
| Theatre | Theatre information |
| Screen | Screen details |
| Seat | Physical seat information |
| Show | Movie screening details |
| Booking | Booking lifecycle |
| Payment | Payment information |
| BookingService | Booking orchestration |

Extract candidate nouns from requirements, then check whether each has identity, data or responsibility. Do not turn every noun into a class automatically.

## Define APIs

```java
class BookingService {
    List<Show> searchShows(Long movieId);
    List<Seat> getAvailableSeats(Long showId);
    Booking createBooking(Long userId, Long showId, List<Long> seatIds);
    Payment processPayment(Long bookingId);
    void cancelBooking(Long bookingId);
}
```

Ask what input is required, what is returned, how it can fail, and which class owns the responsibility. Keep booking orchestration separate from payment processing.

## Establish relationships
- Theatre contains Screens.
- Screen contains physical Seats.
- Show represents a movie screening.
- ShowSeat represents the status of a physical seat for a particular show.
- Booking is associated with the user and selected show seats.

Important: a physical Seat belongs to a Screen, but availability is specific to a Show. A separate ShowSeat (or equivalent inventory entity) models this.

## Edge cases

| Scenario | Expected handling |
|---|---|
| Unavailable seat selected | Reject booking |
| Two users select same seat | Prevent double booking |
| Payment fails | Release held seats according to policy |
| User clicks Pay twice | Prevent duplicate payment |
| Booking expires | Release seat holds |
| Invalid booking ID | Return appropriate error |
| Cancellation after show starts | Reject according to business rules |

For concurrency in a distributed application, do not rely only on Java `synchronized`. Consider database transactions with locking or atomic conditional updates.

## Suggested 45-minute time allocation

| Activity | Time |
|---|---:|
| Requirement clarification | 5 min |
| Classes and responsibilities | 10 min |
| Relationships / UML | 8 min |
| API design | 7 min |
| Java implementation | 10 min |
| Edge cases and discussion | 5 min |

Adjust to interviewer expectations. If asked to code, avoid spending too long drawing diagrams.

## Interview checklist
- [ ] Clarified functional requirements and scope.
- [ ] Identified important entities.
- [ ] Assigned clear responsibilities.
- [ ] Considered SOLID and composition.
- [ ] Identified relationships and multiplicities.
- [ ] Designed clear APIs.
- [ ] Considered invalid inputs and failures.
- [ ] Considered concurrency where relevant.
- [ ] Explained how the design can evolve.

## Practice prompt
Design a Parking Lot system using this workflow. Start by asking requirement-clarification questions; do not jump directly into Java classes.

## Suggested Git branch
`day-13/lld-interview-workflow`

## Suggested package
`day13.lldworkflow`
