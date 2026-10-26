package observer;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import service.NotificationService;

import java.util.Arrays;

public class CustomerNotificationObserverTest {

    @Test
    void shouldSendNotificationWhenObserverIsUpdated() {

        NotificationService notificationService =
                mock(NotificationService.class);

        CustomerNotificationObserver observer =
                new CustomerNotificationObserver(notificationService);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        observer.update(order, "Test message");

        verify(notificationService)
                .sendNotification("Test message");
    }
}