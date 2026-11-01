package Strategy;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import domain.Driver;

class FastestDriverStrartegyTest {

    @Test
    void selectsFastestAvailableDriverTest() {

        // Arrange
        Driver slowDriver = new Driver(
                1,
                "Ali",
                "ali@example.com",
                2.0,
                30
        );

        Driver fastDriver = new Driver(
                2,
                "Ahmed",
                "ahmed@example.com",
                8.0,
                10
        );

        List<Driver> drivers =
                Arrays.asList(slowDriver, fastDriver);

        FastestDriverStrategy strategy =
                new FastestDriverStrategy();

        // Act
        Driver selected = strategy.selectDriver(drivers)
                .orElseThrow(() ->
                        new AssertionError(
                                "Expected an available driver"
                        )
                );

        // Assert
        assertEquals(
                fastDriver.getId(),
                selected.getId()
        );
    }

    @Test
    void ignoresBusyFastestDriver() {

        Driver busyDriver = new Driver(
                1,
                "Ali",
                "ali@example.com",
                2.0,
                5
        );

        Driver availableDriver = new Driver(
                2,
                "Ahmed",
                "ahmed@example.com",
                8.0,
                12
        );

        busyDriver.markBusy();

        List<Driver> drivers =
                Arrays.asList(
                        busyDriver,
                        availableDriver
                );

        FastestDriverStrategy strategy =
                new FastestDriverStrategy();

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
                Arrays.asList(driver1, driver2);

        FastestDriverStrategy strategy =
                new FastestDriverStrategy();

        Optional<Driver> result =
                strategy.selectDriver(drivers);

        assertTrue(result.isEmpty());
    }
}