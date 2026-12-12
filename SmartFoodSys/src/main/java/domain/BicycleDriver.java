package domain;

public class BicycleDriver extends Driver {

    private static final double MAX_DELV_DISTANCE_KM = 5.0;
    
    public BicycleDriver(int id, String name, String email,
            double distanceToRestaurant,
            double estimatedDeliveryMinutes) {


    	 super(id, name, email, distanceToRestaurant,
                 estimatedDeliveryMinutes);
}
    
    public boolean canHandleDelivery(double deliveryDistanceKm) {
        return deliveryDistanceKm >= 0
                && deliveryDistanceKm <= MAX_DELV_DISTANCE_KM ;
    }
 
    
}
