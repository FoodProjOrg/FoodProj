package service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import domain.OrderStatus;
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        service.placeOrder(
                order,
                restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        service.placeOrder(
                order,
                restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        service.placeOrder(
                order,
                restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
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
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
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

        OrderRepository repository = new InMemoryOrderRepository();
        repository.save(order);

        OrderService service = new OrderService(repository);

        service.cancelOrder(1);

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }
    
    @Test
    public void preparingOrderCannotBeCancelled() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 1);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        order.startPreparing();

        OrderRepository repository = new InMemoryOrderRepository();
        repository.save(order);

        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalStateException.class,
            () -> service.cancelOrder(1)
        );
    }
    
    @Test
    public void cancellingNonExistingOrderIsRejected() {

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.cancelOrder(999)
        );
    }
    
    @Test
    public void rejectedOrderIsNotSaved() {

        Menu burger = new Menu(1, "Burger", 20.0, true);
        OrderItem burgerItem = new OrderItem(burger, 2);

        Order order = new Order(
                1,
                Arrays.asList(burgerItem)
        );

        Restaurant restaurant =
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        OrderRepository repository = new InMemoryOrderRepository();
        OrderService service = new OrderService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.placeOrder(
                    order,
                    restaurant,
                    15.0,
                    "Nablus"
            )
        );

        assertEquals(0, repository.findAll().size());
    }
}