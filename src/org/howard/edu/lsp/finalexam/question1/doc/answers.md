# Question 1 – Answers

## Part C

### A. Pattern Identification
The refactored design uses the **Strategy pattern**.

- `PaymentStrategy` is the strategy interface declaring `pay(double amount)`.
- `CreditCardPayment`, `PayPalPayment`, and `BankTransferPayment` are the concrete strategies; each encapsulates one payment behavior and its exact message.
- `PaymentProcessor` is the context. It holds a reference to the current `PaymentStrategy` (the `current` field), `setPaymentType()` selects which strategy is active, and `processPayment()` simply delegates with `current.pay(amount)`.

### B. Design Justification
The original `processPayment(String, double)` was a single if/else chain that mixed *choosing* a behavior with *performing* it. Every new payment method meant editing that method, which violates the Open/Closed Principle and risks breaking existing behavior.

Strategy fits because the behavior varies by a runtime choice while the interface stays constant. In my implementation:

- Each behavior lives in its own class, so it is encapsulated and independently testable.
- `processPayment(double)` contains no payment-type conditionals; it only checks that a strategy has been selected (throwing `IllegalStateException`) and delegates.
- Switching at runtime needs no new `PaymentProcessor`: calling `setPaymentType("PAYPAL")` just swaps the `current` reference on the same instance.
- Messages are preserved exactly (`"Credit Card payment: $" + amount`), and no amount validation was added, so zero and negative amounts behave as before.
- The `Map<String, PaymentStrategy>` lookup (keys uppercased) replaces the conditional chain and gives case-insensitivity and the required `IllegalArgumentException("Unsupported payment type")`.

## Part D – Requirements Evolution (Apple Pay and Google Pay)
1. **Add** `ApplePayPayment.java` implementing `PaymentStrategy`, with `pay(double)` returning the Apple Pay message.
2. **Add** `GooglePayPayment.java` implementing `PaymentStrategy`, likewise.
3. **Modify** the `PaymentProcessor` constructor only, adding two registrations: `strategies.put("APPLEPAY", new ApplePayPayment());` and `strategies.put("GOOGLEPAY", new GooglePayPayment());`.
4. **Add** tests for the new types to `PaymentProcessorTest`.

No changes are needed to `PaymentStrategy`, `CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`, `setPaymentType()`, or `processPayment()`. (If registration should avoid touching `PaymentProcessor` at all, the constructor could instead accept a map of strategies or a `registerStrategy(String, PaymentStrategy)` method could be added.)
