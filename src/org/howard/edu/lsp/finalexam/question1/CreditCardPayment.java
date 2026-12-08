package org.howard.edu.lsp.finalexam.question1;

/**
 * Concrete strategy for Credit Card payments.
 */
public class CreditCardPayment implements PaymentStrategy {
    /**
     * Processes a Credit Card payment.
     *
     * @param amount the payment amount
     * @return the confirmation message
     */
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}
