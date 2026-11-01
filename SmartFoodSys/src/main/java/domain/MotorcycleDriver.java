package domain;

public class MotorcycleDriver extends Driver {
	
    private static final double  maxDelDistanceKM = 20.0;
    
    
    public MotorcycleDriver(int id, String name, String email,
            double distanceToRestaurant,
            double estimatedDeliveryMinutes) {

    super(id, name, email, distanceToRestaurant,
    estimatedDeliveryMinutes);
    }

    public boolean canHandleDelivery(double deliveryDistanceKm) {
        return deliveryDistanceKm >= 0
                && deliveryDistanceKm <= maxDelDistanceKM;
    }
	

}
