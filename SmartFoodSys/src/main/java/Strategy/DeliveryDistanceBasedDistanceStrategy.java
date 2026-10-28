package Strategy;

public class DeliveryDistanceBasedDistanceStrategy implements DeliveryPrcingStrategy{
	
	private final double baseFee;
    private final double costPerKm;
    
    public DeliveryDistanceBasedDistanceStrategy(double baseFee, double costPerKm )
    {
      
    	 if (baseFee < 0 || costPerKm < 0) {
             throw new IllegalArgumentException(
                     "Fees cannot be negative");
         }

         this.baseFee = baseFee;
         this.costPerKm = costPerKm;
     }
    	
    	
    

    public double CalcDeliveryCost(double DistanceKM) {
    	
    	

        if (DistanceKM < 0) {
            throw new IllegalArgumentException(
                    "Distance cannot be negative");
        }

        return baseFee + (DistanceKM * costPerKm);
    	
    }
	

}
