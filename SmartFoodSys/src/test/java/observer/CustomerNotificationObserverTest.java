package observer;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Role;
import domain.User;
import service.NotificationService;

public class CustomerNotificationObserverTest {

    @Test
    void shouldSendNotificationToCustomerEmail() {

        NotificationService notificationService =
                mock(NotificationService.class);

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );

        CustomerNotificationObserver observer =
                new CustomerNotificationObserver(
                        notificationService,
                        customer
                );

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        observer.update(order, "Test message");

        verify(notificationService, times(1))
                .sendNotification(
                        "sara@example.com",
                        "Test message"
                );

        verifyNoMoreInteractions(notificationService);
    }

    @Test
    void shouldRejectNullCustomer() {

        NotificationService notificationService =
                mock(NotificationService.class);

        assertThrows(
                IllegalArgumentException.class,
                () -> new CustomerNotificationObserver(
                        notificationService,
                        null
                )
        );
    }
}