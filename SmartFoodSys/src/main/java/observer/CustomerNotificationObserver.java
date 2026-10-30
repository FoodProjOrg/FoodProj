package observer;

import domain.Order;
import domain.User;
import service.NotificationService;

public class CustomerNotificationObserver implements OrderObserver {

    private final NotificationService notificationService;
    private final User customer;

    public CustomerNotificationObserver(
            NotificationService notificationService,
            User customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null"
            );
        }

        this.notificationService = notificationService;
        this.customer = customer;
    }

    @Override
    public void update(Order order, String message) {

        notificationService.sendNotification(
                customer.getEmail(),
                message
        );
    }
}