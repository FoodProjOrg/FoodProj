package domain;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import observer.OrderObserver;

public class OrderObserverTest {

    @Test
    void shouldNotifyObserverWhenOrderStartsPreparing() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        OrderObserver observer = mock(OrderObserver.class);
        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();

        verify(observer)
            .update(order, "Order status changed to PREPARING");
    }

    @Test
    void shouldNotifyObserverWhenDriverIsAssigned() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        OrderObserver observer = mock(OrderObserver.class);
        order.addObserver(observer);

        Driver driver = new Driver(
                1,
                "Ahmad",
                "ahmad@example.com",
                2.0,
                10
        );

        order.assignDriver(driver);

        verify(observer)
            .update(order, "Driver Ahmad assigned to order");
    }

    @Test
    void shouldNotifyObserverWhenOrderIsOutForDelivery() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        OrderObserver observer = mock(OrderObserver.class);
        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();

        verify(observer)
            .update(order, "Your order is out for delivery");
    }

    @Test
    void shouldNotifyObserverWhenOrderIsDelivered() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        OrderObserver observer = mock(OrderObserver.class);
        order.addObserver(observer);

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();
        order.markDelivered();

        verify(observer)
            .update(order, "Your order has been delivered");
    }

    @Test
    void shouldNotifyObserverWhenOrderIsCancelled() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        OrderObserver observer = mock(OrderObserver.class);
        order.addObserver(observer);

        order.cancel();

        verify(observer)
            .update(order, "Order status changed to CANCELLED");
    }
}