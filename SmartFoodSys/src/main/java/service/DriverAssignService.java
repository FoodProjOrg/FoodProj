package service;

import java.util.List;
import java.util.Optional;

import Strategy.DriverSelectionStrategy;
import domain.Driver;
import domain.Order;
import observer.DriverNotificationObserver;
import presistance.DriverRepository;

public class DriverAssignService {

    private final DriverRepository driverRepository;
    private final DriverSelectionStrategy selectionStrategy;
    private final NotificationService notificationService;

    public DriverAssignService(
            DriverRepository driverRepository,
            DriverSelectionStrategy selectionStrategy,
            NotificationService notificationService) {

        if (driverRepository == null) {
            throw new IllegalArgumentException(
                    "Driver repository cannot be null"
            );
        }

        if (selectionStrategy == null) {
            throw new IllegalArgumentException(
                    "Driver selection strategy cannot be null"
            );
        }

        if (notificationService == null) {
            throw new IllegalArgumentException(
                    "Notification service cannot be null"
            );
        }

        this.driverRepository = driverRepository;
        this.selectionStrategy = selectionStrategy;
        this.notificationService = notificationService;
    }

    public Driver assignDriver(Order order) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null"
            );
        }

        if (order.getAssignedDriver() != null) {
            throw new IllegalStateException(
                    "Order already has an assigned driver"
            );
        }

        List<Driver> drivers = driverRepository.findAll();

        Optional<Driver> selectedDriver =
                selectionStrategy.selectDriver(drivers);

        Driver driver = selectedDriver.orElseThrow(
                () -> new IllegalStateException(
                        "No available driver found"
                )
        );

        DriverNotificationObserver driverObserver =
                new DriverNotificationObserver(
                        notificationService,
                        driver
                );

        order.addObserver(driverObserver);

        order.assignDriver(driver);

        driver.markBusy();

        return driver;
    }
}