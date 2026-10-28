package service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Strategy.DeliveryDistanceBasedDistanceStrategy;
import Strategy.NormalPricingStrategy;
import Strategy.PeakHourPricingStrategy;
import domain.Menu;
import domain.Order;
import domain.OrderItem;






import java.util.Arrays;


class OrderPricingTest {

	private Order createOrder() {
	    Menu item = new Menu(1, "Burger", 20.0, true);

	    OrderItem orderItem = new OrderItem(item, 1);

	    return new Order(1, Arrays.asList(orderItem));
	}

	@Test
	void calculateFinalBillWithNormalPricing() {

	    Order order = createOrder();

	    OrderPricingservice service = new OrderPricingservice(
	            new DeliveryDistanceBasedDistanceStrategy(2.0, 0.5),
	            new NormalPricingStrategy()
	    );

	    double result = service.calculateFinalBill(order, 6.0);

	    assertEquals(25.0, result, 0.001);
	}

	@Test
	void calculateFinalBillWithPeakHourPricing() {

	    Order order = createOrder();

	    OrderPricingservice service = new OrderPricingservice(
	            new DeliveryDistanceBasedDistanceStrategy(2.0, 0.5),
	            new PeakHourPricingStrategy()
	    );

	    double result = service.calculateFinalBill(order, 6.0);

	    assertEquals(26.0, result, 0.001);
	}

	@Test
	void calculateFinalBillRejectsNullOrder() {

	    OrderPricingservice service = new OrderPricingservice(
	            new DeliveryDistanceBasedDistanceStrategy(2.0, 0.5),
	            new NormalPricingStrategy()
	    );

	    assertThrows(
	            IllegalArgumentException.class,
	            () -> service.calculateFinalBill(null, 6.0)
	    );
	}

}
