package Strategy;

public class ExpressDeliveryPricingStrategy implements DynamicPricingStrategy{
	
    private final double multiplier;

	
	 public ExpressDeliveryPricingStrategy() {
	        this.multiplier = 1.5;//50%
	    }

	    public double CalcPrice(double basePrice) {

	        if (basePrice < 0) {
	            throw new IllegalArgumentException(
	                    "Base price cannot be negative");
	        }

	        return basePrice * multiplier;
	    }
	
	
	

}
