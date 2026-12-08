# Question 3 – Part C: Justification of Proposed Design

The proposed design fixes each deficiency identified in Part A.

**Single responsibility / cohesion (Part A #1, #7).** The six jobs of `processReservation()` are now spread across focused classes: `PricingPolicy` (cost), `ReservationRepository` (persistence), `Notifier` (notification), `ConfirmationPrinter` (display), and `ReservationService` (coordination only). Each CRC card has a single reason to change.

**Open/Closed (Part A #2).** The `if/else` chains are replaced by polymorphism. Adding a facility means adding a `Facility` subclass (created via `FacilityFactory`); adding a requester type means adding a `RequesterCategory` implementation. Neither requires modifying `ReservationService` or `PricingPolicy`.

**Encapsulation and domain modeling (Part A #3, #4).** `Reservation`, `Requester`, and `Facility` become real domain objects with private state, replacing public string-typed fields. `Facility` owns its hourly rate and `RequesterCategory` owns its discount, following "tell, don't ask" instead of one class interrogating type codes.

**Loose coupling / Dependency Inversion (Part A #5).** `ReservationService` collaborates with the `ReservationRepository` and `Notifier` *interfaces*, not with `FileWriter` or `System.out`. Storage can move to a database or notification to real email by supplying a new implementation, and the service can be tested with fake collaborators.

**Extensibility and reuse (Part A #6).** Pricing can be used without persisting or printing, and each collaborator can be reused or replaced independently. Functionality is preserved: the same rates, discounts, confirmation output, record format, and notification are produced, just by collaborating objects rather than one "God class."
