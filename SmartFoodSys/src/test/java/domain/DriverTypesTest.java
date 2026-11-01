package domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DriverTypesTest {

	@Test
    void bicycleDriverShouldAcceptShortDistance() {
        BicycleDriver driver = new BicycleDriver(
                1, "Ahmad", "ahmad@example.com", 2.0, 10.0);

        assertTrue(driver.canHandleDelivery(4.0));
    }

    @Test
    void bicycleDriverShouldRejectLongDistance() {
        BicycleDriver driver = new BicycleDriver(
                1, "Ahmad", "ahmad@example.com", 2.0, 10.0);

        assertFalse(driver.canHandleDelivery(6.0));
    }

    @Test
    void bicycleDriverShouldRejectNegativeDeliveryDistance() {
        BicycleDriver driver = new BicycleDriver(
                1, "Ahmad", "ahmad@example.com", 2.0, 10.0);

        assertFalse(driver.canHandleDelivery(-1.0));
    }


    // ---------- MotorcycleDriver Tests ----------

    @Test
    void motorcycleDriverShouldAcceptMediumDistance() {
        MotorcycleDriver driver = new MotorcycleDriver(
                2, "Sara", "sara@example.com", 3.0, 15.0);

        assertTrue(driver.canHandleDelivery(15.0));
    }

    @Test
    void motorcycleDriverShouldRejectDistanceAboveLimit() {
        MotorcycleDriver driver = new MotorcycleDriver(
                2, "Sara", "sara@example.com", 3.0, 15.0);

        assertFalse(driver.canHandleDelivery(25.0));
    }


    // ---------- CarDriver Tests ----------

    @Test
    void carDriverShouldAcceptLargeOrderWithinCapacity() {
        CarDriver driver = new CarDriver(
                3, "Omar", "omar@example.com", 4.0, 20.0);

        assertTrue(driver.canHandleOrder(15));
    }

    @Test
    void carDriverShouldRejectOrderAboveCapacity() {
        CarDriver driver = new CarDriver(
                3, "Omar", "omar@example.com", 4.0, 20.0);

        assertFalse(driver.canHandleOrder(25));
    }

    @Test
    void carDriverShouldRejectInvalidOrderSize() {
        CarDriver driver = new CarDriver(
                3, "Omar", "omar@example.com", 4.0, 20.0);

        assertFalse(driver.canHandleOrder(0));
    }


    // ---------- ElectricVehicleDriver Tests ----------

    @Test
    void electricVehicleShouldAcceptDeliveryWithinBatteryRange() {
        ElectricVehicleDriver driver = new ElectricVehicleDriver(
                4, "Leen", "leen@example.com",
                2.0, 12.0, 20.0);

        assertTrue(driver.canHandleDelivery(15.0));
    }

    @Test
    void electricVehicleShouldRejectDeliveryBeyondBatteryRange() {
        ElectricVehicleDriver driver = new ElectricVehicleDriver(
                4, "Leen", "leen@example.com",
                2.0, 12.0, 20.0);

        assertFalse(driver.canHandleDelivery(25.0));
    }

    @Test
    void electricVehicleShouldRejectNegativeBatteryRange() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ElectricVehicleDriver(
                    4, "Leen", "leen@example.com",
                    2.0, 12.0, -5.0);
        });
    }
}


