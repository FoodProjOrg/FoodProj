package observer;

import domain.Order;
import service.NotificationService;

public class CustomerNotificationObserver implements OrderObserver {

    private final NotificationService notificationService;

    public CustomerNotificationObserver(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void update(Order order, String message) {
        notificationService.sendNotification(message);
    }
}