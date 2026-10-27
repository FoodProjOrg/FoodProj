package service;

public interface PaymentService {

    boolean processPayment(double amountDue, double amountPaid);
}