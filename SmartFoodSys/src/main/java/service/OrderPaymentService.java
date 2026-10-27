package service;

import domain.Order;
import domain.PaymentStatus;

public class OrderPaymentService {

    private final PaymentService paymentService;

    public OrderPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processPayment(Order order, double amountPaid) {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        boolean paymentSuccessful =
                paymentService.processPayment(
                        order.getTotal(),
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