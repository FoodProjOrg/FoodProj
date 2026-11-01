package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class OrderTest {

    @Test
    public void calculateTotalCorrectly() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        Menu juice = new Menu(2, "Juice", 5.0, true);

        OrderItem burgerItem = new OrderItem(burger, 2);
        OrderItem juiceItem = new OrderItem(juice, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem, juiceItem)
        );

        assertEquals(45.0, order.getTotal());
    }

    @Test
    public void newOrderStartsAsPending() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        assertEquals(OrderStatus.PENDING, order.getStatus());
    }

    @Test
    public void emptyOrderIsRejected() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Order(1, Arrays.asList())
        );
    }

    @Test
    public void invalidQuantityIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);

        assertThrows(
            IllegalArgumentException.class,
            () -> new OrderItem(burger, 0)
        );
    }

    @Test
    public void unavailableItemIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, false);

        assertThrows(
            IllegalArgumentException.class,
            () -> new OrderItem(burger, 1)
        );
    }

    @Test
    public void negativeQuantityIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);

        assertThrows(
            IllegalArgumentException.class,
            () -> new OrderItem(burger, -3)
        );
    }

    @Test
    void shouldFollowValidOrderLifecycle() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        order.confirmOrder();
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());

        order.startPreparing();
        assertEquals(OrderStatus.PREPARING, order.getStatus());

        order.markReady();
        assertEquals(OrderStatus.READY, order.getStatus());

        order.markOutForDelivery();
        assertEquals(OrderStatus.OUT_FOR_DELIVERY, order.getStatus());

        order.markDelivered();
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }

    @Test
    void shouldRejectInvalidStatusTransition() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        assertThrows(IllegalStateException.class, () -> {
            order.markReady();
        });
    }

    @Test
    void deliveredOrderCannotBeModified() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();
        order.markDelivered();

        assertThrows(IllegalStateException.class, () -> {
            order.updateStatus(OrderStatus.CONFIRMED);
        });
    }

    @Test
    void deliveredOrderCannotAssignNewDriver() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();
        order.markDelivered();

        Driver driver = new Driver(
                1,
                "Ahmad",
                "ahmad@example.com",
                2.0,
                10
        );

        assertThrows(IllegalStateException.class, () -> {
            order.assignDriver(driver);
        });
    }

    @Test
    void deliveredOrderCannotChangePaymentStatus() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);
        Order order = new Order(1, Arrays.asList(item));

        order.confirmOrder();
        order.startPreparing();
        order.markReady();
        order.markOutForDelivery();
        order.markDelivered();

        assertThrows(IllegalStateException.class, () -> {
            order.setPaymentStatus(PaymentStatus.PAID);
        });
    }
}