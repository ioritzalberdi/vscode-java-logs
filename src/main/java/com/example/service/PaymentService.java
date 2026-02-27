package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simulates payment processing.
 * Demonstrates WARN and ERROR level logs in a realistic business scenario.
 */
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private static final double MAX_SINGLE_PAYMENT = 10_000.00;

    /**
     * Processes a payment for the given order.
     *
     * @param orderId order reference
     * @param amount  payment amount in USD (negative triggers an error)
     */
    public void processPayment(String orderId, double amount) {

        log.debug("DEBUG – processPayment called: orderId={}, amount={}", orderId, amount);

        // Negative amount = business error
        if (amount < 0) {
            log.error("ERROR – payment for order {} rejected: amount cannot be negative ({})",
                    orderId, amount);
            return;
        }

        // Large amount = fraud-risk warning
        if (amount > MAX_SINGLE_PAYMENT) {
            log.warn("WARN  – payment for order {} exceeds single-transaction limit: {} > {}",
                    orderId, amount, MAX_SINGLE_PAYMENT);
        }

        // Simulate a payment gateway call that may throw
        try {
            chargeGateway(orderId, amount);
            log.info("INFO  – payment of ${} for order {} processed successfully.", amount, orderId);
        } catch (Exception e) {
            log.error("ERROR – payment gateway failure for order {}: {}", orderId, e.getMessage(), e);
        }
    }

    /**
     * Simulates calling an external payment gateway.
     * Throws if the amount is exactly 0 (edge-case simulation).
     */
    private void chargeGateway(String orderId, double amount) {
        if (amount == 0) {
            throw new RuntimeException("Gateway rejected zero-value transaction for order " + orderId);
        }
        log.debug("DEBUG – gateway charge authorised: orderId={}, amount=${}", orderId, amount);
    }
}
