package domain;

import java.util.ArrayList;
import java.util.List;

import observer.OrderObserver;

public class Order {

    private final List<OrderItem> items;
    private OrderStatus status;
    private final double total;
    private final int id;

    private final List<OrderObserver> observers = new ArrayList<>();
    private Driver assignedDriver;
    private PaymentStatus paymentStatus;

    public Order(int id, List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order cannot be empty");
        }

        this.id = id;
        this.items = items;
        this.status = OrderStatus.PENDING;
        this.paymentStatus = PaymentStatus.PENDING;
        this.total = calculateTotal();
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getTotal() {
        return total;
    }
    public double getFinalTotal() {
        return getTotal();
    }

    public int getId() {
        return id;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {

        ensureNotDelivered();

        if (paymentStatus == null) {
            throw new IllegalArgumentException(
                    "Payment status cannot be null"
            );
        }

        this.paymentStatus = paymentStatus;
    }

    private double calculateTotal() {

        double sum = 0;

        for (OrderItem orderItem : items) {
            sum += orderItem.getItem().getPrice()
                    * orderItem.getQuantity();
        }

        return sum;
    }

    public void confirmOrder() {
        updateStatus(OrderStatus.CONFIRMED);
    }

    public void startPreparing() {
        updateStatus(OrderStatus.PREPARING);
    }

    public void markReady() {
        updateStatus(OrderStatus.READY);
    }

    public void markOutForDelivery() {
        updateStatus(OrderStatus.OUT_FOR_DELIVERY);
    }

    public void markDelivered() {
        updateStatus(OrderStatus.DELIVERED);
    }

    public void cancel() {

        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException(
                    "Order cannot be cancelled"
            );
        }

        status = OrderStatus.CANCELLED;

        notifyObservers(
                "Order status changed to CANCELLED"
        );
    }

    public void updateStatus(OrderStatus newStatus) {

        if (newStatus == null) {
            throw new IllegalArgumentException(
                    "Order status cannot be null"
            );
        }

        boolean validTransition =
                (status == OrderStatus.PENDING
                        && newStatus == OrderStatus.CONFIRMED)

                || (status == OrderStatus.CONFIRMED
                        && newStatus == OrderStatus.PREPARING)

                || (status == OrderStatus.PREPARING
                        && newStatus == OrderStatus.READY)

                || (status == OrderStatus.READY
                        && newStatus == OrderStatus.OUT_FOR_DELIVERY)

                || (status == OrderStatus.OUT_FOR_DELIVERY
                        && newStatus == OrderStatus.DELIVERED);

        if (!validTransition) {
            throw new IllegalStateException(
                    "Invalid order status transition from "
                            + status + " to " + newStatus
            );
        }

        status = newStatus;

        if (newStatus == OrderStatus.OUT_FOR_DELIVERY) {
            notifyObservers(
                    "Your order is out for delivery"
            );
        } else if (newStatus == OrderStatus.DELIVERED) {
            notifyObservers(
                    "Your order has been delivered"
            );
        } else {
            notifyObservers(
                    "Order status changed to " + newStatus
            );
        }
    }

    public Driver getAssignedDriver() {
        return assignedDriver;
    }

    public void assignDriver(Driver driver) {

        ensureNotDelivered();

        if (driver == null) {
            throw new IllegalArgumentException(
                    "Driver cannot be null"
            );
        }

        if (!driver.isAvailable()) {
            throw new IllegalArgumentException(
                    "Driver is not available"
            );
        }

        this.assignedDriver = driver;

        notifyObservers(
                "Driver " + driver.getName()
                        + " assigned to order"
        );
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {

        for (OrderObserver observer : observers) {
            observer.update(this, message);
        }
    }

    private void ensureNotDelivered() {

        if (status == OrderStatus.DELIVERED) {
            throw new IllegalStateException(
                    "Delivered order cannot be modified"
            );
        }
    }
}