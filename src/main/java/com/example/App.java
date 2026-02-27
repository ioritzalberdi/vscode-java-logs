package com.example;

import com.example.service.OrderService;
import com.example.service.PaymentService;
import com.microsoft.applicationinsights.attach.ApplicationInsights;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point – demonstrates DEBUG, INFO, WARN and ERROR logging
 * routed simultaneously to:
 *   1. Console (stdout / stderr)
 *   2. Rolling file  → logs/app.log
 *   3. Azure Application Insights (configured via applicationinsights.json)
 */
public class App {

    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        // Must be the very first call – attaches the Application Insights 3.x agent.
        // Reads configuration from applicationinsights.json on the classpath.
        ApplicationInsights.attach();

        log.info("=== Java Logging Demo started ===");

        // ── Direct log-level examples ─────────────────────────────────────
        directLogExamples();

        // ── Service-level examples ────────────────────────────────────────
        // OrderService   orderService   = new OrderService();
        // PaymentService paymentService = new PaymentService();

        // orderService.placeOrder("ORD-001", "Laptop", 2);
        // orderService.placeOrder("ORD-002", null, 0);          // triggers a warning

        // paymentService.processPayment("ORD-001", 1500.00);
        // paymentService.processPayment("ORD-002", -50.00);     // triggers an error

        log.info("=== Java Logging Demo finished ===");

        // The 3.x agent registers a shutdown hook that flushes telemetry.
        // A short sleep ensures the JVM does not exit before transmission completes.
        try {
            Thread.sleep(5_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    // Inline examples of every log level
    // ─────────────────────────────────────────────────────────────────────

    private static void directLogExamples() {

        log.debug("DEBUG  – low-level diagnostic: checking config values, loop counters, etc.");
        log.debug("DEBUG  – parameterised: user={}, action={}", "alice", "login");

        log.info("INFO   – normal operational message: application started on port {}", 8080);
        log.info("INFO   – feature flag '{}' is {}", "dark-mode", true);

        log.warn("WARN   – something unexpected but recoverable: retry attempt {}/{}", 1, 3);
        log.warn("WARN   – deprecated API called from {}", "LegacyClient");

        try {
            riskyOperation();
        } catch (Exception e) {
            log.error("ERROR  – unhandled exception in riskyOperation()", e);
        }
    }

    /** Simulates an operation that fails. */
    private static void riskyOperation() {
        throw new IllegalStateException("Simulated failure for error-log demonstration");
    }
}
