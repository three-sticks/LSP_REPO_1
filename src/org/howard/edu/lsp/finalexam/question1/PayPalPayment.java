package org.howard.edu.lsp.finalexam.question1;

/**
 * Concrete strategy for PayPal payments.
 */
public class PayPalPayment implements PaymentStrategy {
    /**
     * Processes a PayPal payment.
     *
     * @param amount the payment amount
     * @return the confirmation message
     */
    @Override
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}
