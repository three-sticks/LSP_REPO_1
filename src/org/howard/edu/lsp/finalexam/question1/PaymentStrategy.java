package org.howard.edu.lsp.finalexam.question1;

/**
 * Strategy interface: one implementation per payment-processing behavior.
 */
public interface PaymentStrategy {
    /**
     * Processes a payment of the given amount.
     *
     * @param amount the payment amount (no validation is performed)
     * @return the payment confirmation message
     */
    String pay(double amount);
}
