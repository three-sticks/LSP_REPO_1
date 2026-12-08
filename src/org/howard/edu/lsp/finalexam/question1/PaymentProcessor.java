package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Context class of the Strategy pattern. Delegates payment processing to the
 * currently selected {@link PaymentStrategy}, which can be changed at runtime.
 */
public class PaymentProcessor {

    private final Map<String, PaymentStrategy> strategies = new HashMap<>();
    private PaymentStrategy current;

    /**
     * Creates a processor with the supported payment strategies registered.
     * No payment type is selected initially.
     */
    public PaymentProcessor() {
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment type (case-insensitive).
     *
     * @param paymentType "CREDIT", "PAYPAL", or "BANK"
     * @throws IllegalArgumentException with message "Unsupported payment type"
     *         if the type is null or unsupported
     */
    public void setPaymentType(String paymentType) {
        PaymentStrategy s = paymentType == null ? null
                : strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (s == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        current = s;
    }

    /**
     * Processes a payment using the selected strategy.
     *
     * @param amount the payment amount
     * @return the payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (current == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return current.pay(amount);
    }
}
