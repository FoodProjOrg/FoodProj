package service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CashPaymentServiceTest {

    @Test
    void shouldAcceptExactPaymentAmount() {

        CashPaymentService service = new CashPaymentService();

        assertTrue(service.processPayment(20.0, 20.0));
    }

    @Test
    void shouldAcceptPaymentGreaterThanAmountDue() {

        CashPaymentService service = new CashPaymentService();

        assertTrue(service.processPayment(20.0, 25.0));
    }

    @Test
    void shouldRejectPaymentLessThanAmountDue() {

        CashPaymentService service = new CashPaymentService();

        assertFalse(service.processPayment(20.0, 5.0));
    }

    @Test
    void shouldRejectZeroOrNegativePayment() {

        CashPaymentService service = new CashPaymentService();

        assertFalse(service.processPayment(20.0, 0.0));
        assertFalse(service.processPayment(20.0, -5.0));
    }
}