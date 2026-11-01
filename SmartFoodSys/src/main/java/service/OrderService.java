package service;

import domain.Order;
import domain.Restaurant;
import domain.User;
import observer.CustomerNotificationObserver;
import observer.RestaurantNotificationObserver;
import presistance.OrderRepository;

public class OrderService {

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderService(
            OrderRepository orderRepository,
            NotificationService notificationService) {

        if (orderRepository == null) {
            throw new IllegalArgumentException(
                    "Order repository cannot be null"
            );
        }

        if (notificationService == null) {
            throw new IllegalArgumentException(
                    "Notification service cannot be null"
            );
        }

        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public Order placeOrder(
            Order order,
            Restaurant restaurant,
            User customer,
            double deliveryDistance,
            String address) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null"
            );
        }

        if (restaurant == null) {
            throw new IllegalArgumentException(
                    "Restaurant cannot be null"
            );
        }

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null"
            );
        }

        if (!restaurant.isOpen()) {
            throw new IllegalArgumentException(
                    "Restaurant is closed"
            );
        }

        if (deliveryDistance > restaurant.getMaxDeliveryDistance()) {
            throw new IllegalArgumentException(
                    "Restaurant is outside the delivery zone"
            );
        }

        if (order.getTotal() < restaurant.getMinimumOrderValue()) {
            throw new IllegalArgumentException(
                    "Order is below the minimum order value"
            );
        }

        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid delivery address"
            );
        }

        CustomerNotificationObserver customerObserver =
                new CustomerNotificationObserver(
                        notificationService,
                        customer
                );

        RestaurantNotificationObserver restaurantObserver =
                new RestaurantNotificationObserver(
                        notificationService,
                        restaurant
                );

        order.addObserver(customerObserver);
        order.addObserver(restaurantObserver);

        orderRepository.save(order);

        return order;
    }

    public void cancelOrder(int orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Order not found")
                );

        order.cancel();
    }
}