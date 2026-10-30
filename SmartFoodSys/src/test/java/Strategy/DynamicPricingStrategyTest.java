package Strategy;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;




class DynamicPricingStrategyTest {

	   @Test
	    void normalPricingKeepsBasePrice() {

	        DynamicPricingStrategy strategy =
	                new NormalPricingStrategy();

	        assertEquals(
	                5.0,
	                strategy.CalcPrice(5.0),
	                0.001
	        );
	    }

	    @Test
	    void peakHourPricingIncreasesPriceByTwentyPercent() {

	        DynamicPricingStrategy strategy =
	                new PeakHourPricingStrategy();

	        assertEquals(
	                6.0,
	                strategy.CalcPrice(5.0),
	                0.001
	        );
	    }

	    @Test
	    void expressPricingIncreasesPriceByFiftyPercent() {

	        DynamicPricingStrategy strategy =
	                new ExpressDeliveryPricingStrategy();

	        assertEquals(
	                7.5,
	                strategy.CalcPrice(5.0),
	                0.001
	        );
	    }

	    @Test
	    void normalPricingRejectsNegativePrice() {

	        DynamicPricingStrategy strategy =
	                new NormalPricingStrategy();

	        assertThrows(
	                IllegalArgumentException.class,
	                () -> strategy.CalcPrice(-5.0)
	        );
	    }

	    @Test
	    void peakHourPricingRejectsNegativePrice() {

	        DynamicPricingStrategy strategy =
	                new PeakHourPricingStrategy();

	        assertThrows(
	                IllegalArgumentException.class,
	                () -> strategy.CalcPrice(-5.0)
	        );
	    }

	    @Test
	    void expressPricingRejectsNegativePrice() {

	        DynamicPricingStrategy strategy =
	                new ExpressDeliveryPricingStrategy();

	        assertThrows(
	                IllegalArgumentException.class,
	                () -> strategy.CalcPrice(-5.0)
	        );
	    }
	    
	    
	    @Test
	    void promotionPricingRejectsNegativePrice() {

	        DynamicPricingStrategy strategy =
	                new PromotionalPricingStrategy();

	        assertThrows(
	                IllegalArgumentException.class,
	                () -> strategy.CalcPrice(-5.0)
	        );
	    }

}
