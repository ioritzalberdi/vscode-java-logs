package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simulates order processing.
 * Demonstrates INFO and WARN level logs in a realistic business scenario.
 */
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    /**
     * Places an order and logs each step.
     *
     * @param orderId   unique order identifier
     * @param product   product name (null triggers a warning)
     * @param quantity  quantity requested (0 triggers a warning)
     */
    public void placeOrder(String orderId, String product, int quantity) {

        log.debug("DEBUG – placeOrder called: orderId={}, product={}, quantity={}",
                orderId, product, quantity);

        // Validate – log warnings for bad input
        if (product == null || product.isBlank()) {
            log.warn("WARN  – order {} has no product name; order will be rejected.", orderId);
            return;
        }
        if (quantity <= 0) {
            log.warn("WARN  – order {} has an invalid quantity ({}); minimum is 1.", orderId, quantity);
            return;
        }

        // Happy path
        log.info("INFO  – order {} accepted: product='{}', quantity={}", orderId, product, quantity);
        log.info("INFO  – order {} is being prepared for shipment.", orderId);
        log.debug("DEBUG – order {} successfully queued in the fulfilment system.", orderId);
    }
}
