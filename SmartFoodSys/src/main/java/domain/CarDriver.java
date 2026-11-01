package domain;

public class CarDriver extends Driver {
	
	 private static final int maxOrderItems = 20;

	    public CarDriver(int id, String name, String email,
	                     double distanceToRestaurant,
	                     double estimatedDeliveryMinutes) {

	        super(id, name, email, distanceToRestaurant,
	              estimatedDeliveryMinutes);
	    }

	    public boolean canHandleOrder(int numberOfItems) {
	        return numberOfItems > 0
	                && numberOfItems <= maxOrderItems;
	    }
	

}
