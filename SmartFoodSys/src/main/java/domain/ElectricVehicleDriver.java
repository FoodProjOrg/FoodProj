package domain;

public class ElectricVehicleDriver extends Driver {
	
    private final double batteryRangeKm;

    
    public ElectricVehicleDriver(int id, String name, String email,
            double distanceToRestaurant,
            double estimatedDeliveryMinutes,
            double batteryRangeKm) {

         super(id, name, email, distanceToRestaurant,
          estimatedDeliveryMinutes);

     if (batteryRangeKm < 0) {
        throw new IllegalArgumentException(
    "Battery range cannot be negative");
      }
   this.batteryRangeKm = batteryRangeKm;
    }
    
    
    
    public boolean canHandleDelivery(double deliveryDistanceKm) {
        return deliveryDistanceKm >= 0
                && deliveryDistanceKm <= batteryRangeKm;
    }

}
