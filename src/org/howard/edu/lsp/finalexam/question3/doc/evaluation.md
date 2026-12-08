# Question 3 – Part A: Design Evaluation of `ReservationProcessor`

`ReservationProcessor` is a single class that does nearly everything in the application. The main deficiencies are:

## 1. Violation of the Single Responsibility Principle / low cohesion
`processReservation()` performs at least six unrelated jobs: (1) choosing hourly rates by facility type, (2) applying discounts by requester type, (3) computing the total, (4) printing the confirmation, (5) persisting to `reservations.txt` with `FileWriter`, and (6) "sending" the notification and logging a timestamp. Pricing, persistence, and notification change for different reasons, yet they are all tangled in one method, so a change to any one risks the others.

## 2. Violation of the Open/Closed Principle (type-code conditionals)
The `if/else` chains on `facilityType` and `requesterType` mean each new facility (e.g., a lab) or requester category (e.g., staff, alumni) requires editing `processReservation()`. The class is open to modification rather than extension. Behavior varies by type, which is what polymorphism is meant to handle.

## 3. Poor encapsulation
All fields (`requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType`, `hours`) are `public`. Any client can set or corrupt state directly, and the class cannot enforce its own invariants. Data and behavior are not protected behind an interface.

## 4. Primitive obsession / missing domain abstractions
Facilities, requesters, and reservations are not modeled as objects. Facility type and requester type are `String` codes, and requester data and facility data are mixed in one flat bag of fields. Concepts like `Facility`, `Requester`, `Reservation`, and `Receipt` exist in the domain but not in the design. The rate and discount knowledge is not owned by the objects it belongs to ("Tell, don't ask" is violated: the processor asks for the type and decides everything).

## 5. High coupling to concrete implementations / violation of the Dependency Inversion Principle
The high-level business logic directly depends on low-level details: `System.out` for display, `FileWriter` and a hard-coded file name for persistence, and `LocalDateTime.now()`. There are no abstractions (interfaces) between policy and mechanism, so storage cannot be swapped (e.g., database) and notification cannot be replaced (e.g., real email/SMS) without rewriting the class.

## 6. Poor extensibility and reuse
Because behaviors are hard-wired, none can be reused independently (e.g., price a reservation without printing or writing a file), and the anticipated growth of the application will force repeated edits to this one class, making it a "God class" / change hotspot.

## 7. Weak responsibility distribution
The class holds data *and* a large procedural method (an anemic, procedural design inside a class). Responsibilities are not distributed among collaborating objects, which is the central idea of responsibility-driven design.
