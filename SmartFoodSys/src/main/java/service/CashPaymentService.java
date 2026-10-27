package service;

public class CashPaymentService implements PaymentService {

    @Override
    public boolean processPayment(double amountDue, double amountPaid) {

        if (amountDue <= 0 || amountPaid <= 0) {
            return false;
        }

        return amountPaid >= amountDue;
    }
}