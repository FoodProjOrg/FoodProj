package Strategy;

public class NormalPricingStrategy implements DynamicPricingStrategy {
	
	
	
	
	
	  public double CalcPrice(double basePrice) {

	        if (basePrice < 0) {
	            throw new IllegalArgumentException(
	                    "Base price cannot be negative");
	        }

	        return basePrice;
	    }
	

}
