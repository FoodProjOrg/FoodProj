package observer;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Role;
import domain.User;
import service.NotificationService;

public class OrderEmailNotificationTest {

    @Test
    void shouldSendEmailWhenDriverIsAssigned() {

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

        order.addObserver(observer);

        domain.Driver driver =
                new domain.Driver(
                        1,
                        "Ahmad",
                        "ahmad@example.com",
                        2.0,
                        10
                );

        order.assignDriver(driver);

        verify(notificationService)
                .sendNotification(
                        "sara@example.com",
                        "Driver Ahmad assigned to order"
                );
    }

    @Test
    void shouldSendEmailWhenOrderIsOutForDelivery() {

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

        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();

        verify(notificationService)
                .sendNotification(
                        "sara@example.com",
                        "Your order is out for delivery"
                );
    }

    @Test
    void shouldSendEmailWhenOrderIsDelivered() {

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

        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();
        order.markDelivered();

        verify(notificationService)
                .sendNotification(
                        "sara@example.com",
                        "Your order has been delivered"
                );
    }

    @Test
    void shouldSendEmailWhenOrderStatusChangesToPreparing() {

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

        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();

        verify(notificationService)
                .sendNotification(
                        "sara@example.com",
                        "Order status changed to PREPARING"
                );
    }
}