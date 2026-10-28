package Strategy;

public class PromotionalPricingStrategy implements DynamicPricingStrategy {
	
	
private final double multiplier;

	
	
    public PromotionalPricingStrategy() {
        this.multiplier = 0.7  ;  //30% decrease
    }
    
    
    public double CalcPrice(double basePrice) {
    if (basePrice < 0) {
        throw new IllegalArgumentException(
                "Base price cannot be negative");
    }

    return basePrice * multiplier;
} 
	
	
	
	
	

}
