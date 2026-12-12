package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.OrderStatus;
import domain.Restaurant;
import domain.Role;
import domain.User;
import presistance.InMemoryOrderRepository;
import presistance.OrderRepository;

public class OrderServiceTest {

    @Test
    public void orderOutsideDeliveryZoneIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 2);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    15.0,
                    "Nablus"
            )
        );
    }

    @Test
    public void orderBelowMinimumValueIsRejected() {

        Menu burger = new Menu(1, "Burger", 10.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    5.0,
                    "Nablus"
            )
        );
    }

    @Test
    public void invalidDeliveryAddressIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    5.0,
                    ""
            )
        );
    }

    @Test
    public void validOrderIsAcceptedAndSaved() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 2);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        service.placeOrder(
                order,
                restaurant,
                customer,
                5.0,
                "Nablus"
        );

        assertEquals(1, repository.findAll().size());
    }

    @Test
    public void orderAtMaximumDeliveryDistanceIsAccepted() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 2);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        service.placeOrder(
                order,
                restaurant,
                customer,
                10.0,
                "Nablus"
        );

        assertEquals(1, repository.findAll().size());
    }

    @Test
    public void orderAtMinimumValueIsAccepted() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        service.placeOrder(
                order,
                restaurant,
                customer,
                5.0,
                "Nablus"
        );

        assertEquals(1, repository.findAll().size());
    }

    @Test
    public void nullDeliveryAddressIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    5.0,
                    null
            )
        );
    }

    @Test
    public void blankDeliveryAddressIsRejected() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    5.0,
                    "   "
            )
        );
    }

    @Test
    public void pendingOrderCanBeCancelled() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        repository.save(order);

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        service.cancelOrder(1);

        assertEquals(
                OrderStatus.CANCELLED,
                order.getStatus()
        );
    }

    @Test
    void preparingOrderCannotBeCancelled() {

        Menu menu =
                new Menu(1, "Burger", 10.0, true);

        OrderItem item =
                new OrderItem(menu, 1);

        Order order =
                new Order(1, Arrays.asList(item));

        order.confirmOrder();
        order.startPreparing();

        assertThrows(
                IllegalStateException.class,
                () -> order.cancel()
        );
    }

    @Test
    public void cancellingNonExistingOrderIsRejected() {

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.cancelOrder(999)
        );
    }

    @Test
    public void rejectedOrderIsNotSaved() {

        Menu burger =
                new Menu(1, "Burger", 20.0, true);

        OrderItem burgerItem =
                new OrderItem(burger, 2);

        Order order =
                new Order(
                        1,
                        Arrays.asList(burgerItem)
                );

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "restaurant@example.com",
                        true,
                        10.0,
                        20.0
                );

        User customer = new User(
                1,
                "sara",
                "1234",
                Role.CUSTOMER,
                "sara@example.com"
        );

        OrderRepository repository =
                new InMemoryOrderRepository();

        NotificationService notificationService =
                mock(NotificationService.class);

        OrderService service =
                new OrderService(
                        repository,
                        notificationService
                );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    customer,
                    15.0,
                    "Nablus"
            )
        );

        assertEquals(
                0,
                repository.findAll().size()
        );
    }
}