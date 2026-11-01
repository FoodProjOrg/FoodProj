package observer;

import domain.Driver;
import domain.Order;
import service.NotificationService;

public class DriverNotificationObserver implements OrderObserver {

    private final NotificationService notificationService;
    private final Driver driver;

    public DriverNotificationObserver(
            NotificationService notificationService,
            Driver driver) {

        if (notificationService == null) {
            throw new IllegalArgumentException(
                    "Notification service cannot be null"
            );
        }

        if (driver == null) {
            throw new IllegalArgumentException(
                    "Driver cannot be null"
            );
        }

        this.notificationService = notificationService;
        this.driver = driver;
    }

    @Override
    public void update(Order order, String message) {
        notificationService.sendNotification(
                driver.getEmail(),
                message
        );
    }
}