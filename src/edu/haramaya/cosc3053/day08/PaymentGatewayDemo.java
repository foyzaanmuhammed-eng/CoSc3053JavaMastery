
package edu.haramaya.cosc3053.day08;

import java.util.Locale;

public class PaymentGatewayDemo {

    // Interface: Payment contract
    public interface Payable {

        boolean processPayment(double amount);

        String getReceipt();

        // Default method
        default void logTrace(double amount) {
            System.out.println(
                    "[AUDIT] Processing payment: $" + amount
            );
        }
    }

    // Abstract class: Shared payment gateway foundation
    public static abstract class AbstractGateway
            implements Payable {

        private final String merchantId;

        public AbstractGateway(String merchantId) {

            if (merchantId == null || merchantId.isBlank()) {
                throw new IllegalArgumentException(
                        "Merchant ID cannot be empty."
                );
            }

            this.merchantId = merchantId;
        }

        public String getMerchantId() {
            return merchantId;
        }

        public abstract double calculateFee(double amount);
    }

    // TODO 8.1: Implement CreditCardGateway
    public static class CreditCardGateway
            extends AbstractGateway {

        private String receipt = "No payment processed.";

        public CreditCardGateway(String merchantId) {
            super(merchantId);
        }

        // TODO 8.2: Calculate 2.5% processing fee
        @Override
        public double calculateFee(double amount) {

            if (!Double.isFinite(amount) || amount <= 0.0) {
                throw new IllegalArgumentException(
                        "Payment amount must be positive and finite."
                );
            }

            return amount * 0.025;
        }

        // TODO 8.3: Process payment
        @Override
        public boolean processPayment(double amount) {

            if (!Double.isFinite(amount) || amount <= 0.0) {
                receipt = "Payment rejected: Invalid amount.";
                return false;
            }

            // Record payment activity
            logTrace(amount);

            double fee = calculateFee(amount);
            double total = amount + fee;

            receipt = String.format(
                    Locale.US,
                    "Payment successful | Merchant: %s | "
                            + "Amount: $%.2f | Fee: $%.2f | Total: $%.2f",
                    getMerchantId(),
                    amount,
                    fee,
                    total
            );

            return true;
        }

        // Return payment receipt
        @Override
        public String getReceipt() {
            return receipt;
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Day 08 Interfaces & Abstract Classes Challenge"
        );

        // The required output contains only the heading.
        // Payment testing can be performed separately.
    }
}

