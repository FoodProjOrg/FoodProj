package Strategy;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DistanceBasedDeliveryPricingTest {

	private DeliveryDistanceBasedDistanceStrategy pricing;

    @BeforeEach
    void setUp() {
        pricing = new DeliveryDistanceBasedDistanceStrategy(2.0, 0.5); //BaseFee = 2 , CostBerkM = 0.5 
    }

    @Test
    void calculateDeliveryCostForPositiveDistance() {

        double result = pricing.CalcDeliveryCost(6.0);

        assertEquals(5.0, result, 0.001);
    }

    @Test
    void calculateDeliveryCostForZeroDistance() {

        double result = pricing.CalcDeliveryCost(0.0);

        assertEquals(2.0, result, 0.001);
    }

    @Test
    void calculateDeliveryCostForNegativeDistance() {

        assertThrows(
                IllegalArgumentException.class,
                () -> pricing.CalcDeliveryCost(-3.0)
        );
    }

    @Test
    void constructorRejectsNegativeBaseFee() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new DeliveryDistanceBasedDistanceStrategy(-2.0, 0.5)
        );
    }

    @Test
    void constructorRejectsNegativeCostPerKm() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new DeliveryDistanceBasedDistanceStrategy(2.0, -0.5)
        );
    }
    
    
    @Test
    void calculateDeliveryCostWithZeroFees() {

    	DeliveryDistanceBasedDistanceStrategy zeroPricing =
                new DeliveryDistanceBasedDistanceStrategy(0.0, 0.0);

        double result = zeroPricing.CalcDeliveryCost(10.0);

        assertEquals(0.0, result, 0.001);
    }
}


