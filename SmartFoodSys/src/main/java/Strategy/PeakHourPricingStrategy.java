package Strategy;

public class PeakHourPricingStrategy implements DynamicPricingStrategy{
	
    private final double multiplier;

	
	
    public PeakHourPricingStrategy() {
        this.multiplier = 1.2;  //20%
    }
    
    
    public double CalcPrice(double basePrice) {
    if (basePrice < 0) {
        throw new IllegalArgumentException(
                "Base price cannot be negative");
    }

    return basePrice * multiplier;
} 
    
	

}
