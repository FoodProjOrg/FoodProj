package service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import domain.Driver;
import domain.Menu;
import domain.Order;
import domain.OrderItem;
import presistance.DriverRepository;
import presistance.InMemDriverRepository;
import Strategy.DriverSelectionStrategy;
import Strategy.NearestDriverStrartegy;
import Strategy.FastestDriverStrategy;

class DriverAssignmentServiceTest {

    @Test
    void AssignNearestDriverAndChangeHimToBusy() {

        Menu menu = new Menu(
                1, "Burger", 10.0, true);

        OrderItem item = new OrderItem(menu, 2);

        Order order = new Order(
                101, Arrays.asList(item));

        Driver nearestDriver = new Driver(
                1,
                "Ahmad",
                "ahmad@example.com",
                2.0,
                20.0
        );

        Driver fartherDriver = new Driver(
                2,
                "Ali",
                "ali@example.com",
                5.0,
                15.0
        );

        DriverRepository driverRepository =
                new InMemDriverRepository();

        driverRepository.save(nearestDriver);
        driverRepository.save(fartherDriver);

        DriverSelectionStrategy strategy =
                new NearestDriverStrartegy();

        NotificationService notificationService =
                mock(NotificationService.class);

        DriverAssignService service =
                new DriverAssignService(
                        driverRepository,
                        strategy,
                        notificationService
                );

        Driver assignedDriver =
                service.assignDriver(order);

        assertNotNull(assignedDriver);

        assertEquals(
                nearestDriver.getId(),
                assignedDriver.getId()
        );

        assertEquals(
                nearestDriver.getId(),
                order.getAssignedDriver().getId()
        );

        assertFalse(assignedDriver.isAvailable());
    }

    @Test
    void ThrowsExcepWhenAlreadyOrderHasDriver() {

        Menu menu =
                new Menu(1, "Pizza", 10.0, true);

        OrderItem item =
                new OrderItem(menu, 2);

        Order order =
                new Order(101, Arrays.asList(item));

        Driver driver = new Driver(
                1,
                "Ali",
                "ali@example.com",
                2.0,
                20.0
        );

        DriverRepository driverRepository =
                new InMemDriverRepository();

        driverRepository.save(driver);

        DriverSelectionStrategy strategy =
                new FastestDriverStrategy();

        NotificationService notificationService =
                mock(NotificationService.class);

        DriverAssignService service =
                new DriverAssignService(
                        driverRepository,
                        strategy,
                        notificationService
                );

        service.assignDriver(order);

        assertThrows(
                IllegalStateException.class,
                () -> service.assignDriver(order)
        );
    }

    @Test
    void ThrowExcepWhenNoDriverIsAvailable() {

        DriverRepository driverRepository =
                new InMemDriverRepository();

        DriverSelectionStrategy strategy =
                new NearestDriverStrartegy();

        NotificationService notificationService =
                mock(NotificationService.class);

        DriverAssignService service =
                new DriverAssignService(
                        driverRepository,
                        strategy,
                        notificationService
                );

        Menu menu = new Menu(
                1,
                "Pizza",
                10.0,
                true
        );

        OrderItem item =
                new OrderItem(menu, 2);

        Order order = new Order(
                101,
                Arrays.asList(item)
        );

        assertThrows(
                IllegalStateException.class,
                () -> service.assignDriver(order)
        );
    }
}