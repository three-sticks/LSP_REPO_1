# Question 3 – Part B: Proposed Design (CRC Cards)

**Class:** Reservation
**Responsibilities:**
- Hold the requester, facility, and number of hours
- Provide reservation information needed for pricing and processing
**Collaborators:** Requester, Facility, PricingPolicy

---

**Class:** Requester
**Responsibilities:**
- Know name, email, and requester category
- Provide its category's discount policy
**Collaborators:** RequesterCategory

---

**Class:** RequesterCategory (interface; implemented by StudentCategory, FacultyCategory, StandardCategory)
**Responsibilities:**
- Apply its discount to a given amount (50% student, 25% off for faculty, none otherwise)
**Collaborators:** Requester, PricingPolicy

---

**Class:** Facility (abstract; subclasses Classroom, ConferenceRoom, Auditorium)
**Responsibilities:**
- Know its name
- Provide its hourly rate (50, 100, 250 respectively)
**Collaborators:** Reservation, FacilityFactory

---

**Class:** FacilityFactory
**Responsibilities:**
- Create the correct Facility subclass from a facility type (rejecting unsupported types with IllegalArgumentException)
**Collaborators:** Facility, ReservationService

---

**Class:** PricingPolicy
**Responsibilities:**
- Calculate the total: facility hourly rate × hours, then apply the requester category discount
**Collaborators:** Reservation, Facility, RequesterCategory

---

**Class:** ReservationService
**Responsibilities:**
- Coordinate processing of a reservation request: build the Reservation, obtain its total, then store it, display confirmation, and notify
- Contain no pricing rules or I/O details
**Collaborators:** Reservation, FacilityFactory, ReservationRepository, Notifier, ConfirmationPrinter

---

**Class:** ReservationRepository (interface; implemented by FileReservationRepository)
**Responsibilities:**
- Persist a reservation record (name, facility, hours, total)
**Collaborators:** Reservation, ReservationService

---

**Class:** Notifier (interface; implemented by ConsoleEmailNotifier)
**Responsibilities:**
- Send a confirmation to the requester's email address
**Collaborators:** Requester, ReservationService

---

**Class:** ConfirmationPrinter
**Responsibilities:**
- Format and display the reservation confirmation and processing timestamp
**Collaborators:** Reservation, ReservationService
