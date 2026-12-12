package Strategy;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import domain.Driver;
import domain.DriverStatus;

class NearestDriverStrategyTest {

    @Test
    void selectsNearestAvailableDriver() {

        // Arrange
        Driver farDriver = new Driver(
                1,
                "Ali",
                "ali@example.com",
                8.0,
                20
        );

        Driver nearDriver = new Driver(
                2,
                "Ahmed",
                "ahmed@example.com",
                2.0,
                15
        );

        Driver busyDriver = new Driver(
                3,
                "Omar",
                "omar@example.com",
                1.0,
                10
        );

        busyDriver.markBusy();

        List<Driver> drivers =
                Arrays.asList(
                        farDriver,
                        nearDriver,
                        busyDriver
                );

        NearestDriverStrartegy strategy =
                new NearestDriverStrartegy();

        // Act
        Driver selected = strategy.selectDriver(drivers)
                .orElseThrow(() ->
                        new AssertionError(
                                "Expected an available driver"
                        )
                );

        // Assert
        assertEquals(
                nearDriver.getId(),
                selected.getId()
        );

        assertEquals(
                DriverStatus.AVAILABLE,
                selected.getStatus()
        );
    }

    @Test
    void ignoresBusyNearestDriver() {

        Driver busyDriver = new Driver(
                1,
                "Ali",
                "ali@example.com",
                1.0,
                10
        );

        Driver availableDriver = new Driver(
                2,
                "Ahmed",
                "ahmed@example.com",
                4.0,
                15
        );

        busyDriver.markBusy();

        List<Driver> drivers =
                Arrays.asList(
                        busyDriver,
                        availableDriver
                );

        NearestDriverStrartegy strategy =
                new NearestDriverStrartegy();

        Driver selected = strategy.selectDriver(drivers)
                .orElseThrow(() ->
                        new AssertionError(
                                "Expected an available driver"
                        )
                );

        assertEquals(
                availableDriver.getId(),
                selected.getId()
        );
    }

    @Test
    void returnsEmptyWhenAllDriversAreBusy() {

        Driver driver1 = new Driver(
                1,
                "Ali",
                "ali@example.com",
                2.0,
                10
        );

        Driver driver2 = new Driver(
                2,
                "Ahmed",
                "ahmed@example.com",
                4.0,
                15
        );

        driver1.markBusy();
        driver2.markBusy();

        List<Driver> drivers =
                Arrays.asList(
                        driver1,
                        driver2
                );

        NearestDriverStrartegy strategy =
                new NearestDriverStrartegy();

        // Act
        Optional<Driver> result =
                strategy.selectDriver(drivers);

        // Assert
        assertTrue(result.isEmpty());
    }
}