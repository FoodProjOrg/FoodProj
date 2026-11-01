package observer;

import domain.Order;
import domain.Restaurant;
import service.NotificationService;

public class RestaurantNotificationObserver implements OrderObserver {

    private final NotificationService notificationService;
    private final Restaurant restaurant;

    public RestaurantNotificationObserver(
            NotificationService notificationService,
            Restaurant restaurant) {

        if (notificationService == null) {
            throw new IllegalArgumentException(
                    "Notification service cannot be null"
            );
        }

        if (restaurant == null) {
            throw new IllegalArgumentException(
                    "Restaurant cannot be null"
            );
        }

        this.notificationService = notificationService;
        this.restaurant = restaurant;
    }

    @Override
    public void update(Order order, String message) {
        notificationService.sendNotification(
                restaurant.getEmail(),
                message
        );
    }
}