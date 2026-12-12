package domain;

public class Driver {

    private final int id;
    private final String name;
    private final String email;
    private DriverStatus status;
    private final double distanceToRestaurant;
    private final double estimatedDeliveryMinutes;

    public Driver(
            int id,
            String name,
            String email,
            double distanceToRestaurant,
            double estimatedDeliveryMinutes) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Driver name is required"
            );
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Driver email is required"
            );
        }

        if (distanceToRestaurant < 0) {
            throw new IllegalArgumentException(
                    "Distance cannot be negative"
            );
        }

        if (estimatedDeliveryMinutes < 0) {
            throw new IllegalArgumentException(
                    "Time cannot be negative"
            );
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.distanceToRestaurant = distanceToRestaurant;
        this.estimatedDeliveryMinutes = estimatedDeliveryMinutes;
        this.status = DriverStatus.AVAILABLE;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public double getDistanceToRestaurant() {
        return distanceToRestaurant;
    }

    public double getEstiDeliveryMin() {
        return estimatedDeliveryMinutes;
    }

    public boolean isAvailable() {
        return status == DriverStatus.AVAILABLE;
    }

    public void markBusy() {
        status = DriverStatus.BUSY;
    }
}