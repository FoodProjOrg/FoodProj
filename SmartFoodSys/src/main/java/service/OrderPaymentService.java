
package service;

import domain.Order;
import domain.PaymentStatus;

public class OrderPaymentService {

    private final PaymentService paymentService;

    public OrderPaymentService(PaymentService paymentService) {

        if (paymentService == null) {
            throw new IllegalArgumentException(
                    "Payment service cannot be null"
            );
        }

        this.paymentService = paymentService;
    }

    // Process payment using the order total
    public void processPayment(Order order, double amountPaid) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null"
            );
        }

        processPayment(
                order,
                order.getFinalTotal(),
                amountPaid
        );
    }

    // Process payment using the calculated final bill
    public void processPayment(
            Order order,
            double amountDue,
            double amountPaid) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null"
            );
        }

        if (order.getPaymentStatus() == PaymentStatus.PAID) {
            throw new IllegalStateException(
                    "Order is already paid"
            );
        }

        if (amountDue <= 0 || !Double.isFinite(amountDue)) {
            throw new IllegalArgumentException(
                    "Invalid amount due"
            );
        }

        boolean paymentSuccessful =
                paymentService.processPayment(
                        amountDue,
                        amountPaid
                );

        if (paymentSuccessful) {

            order.setPaymentStatus(PaymentStatus.PAID);

        } else {

            order.setPaymentStatus(PaymentStatus.FAILED);

            throw new IllegalArgumentException(
                    "Invalid payment amount"
            );
        }
    }
}
