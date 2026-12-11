package service;


import Strategy.DeliveryPrcingStrategy;
import Strategy.DynamicPricingStrategy;
import domain.Order;

public class OrderPricingservice {

	
	private final DeliveryPrcingStrategy deliveryStrategy;
	
	private final DynamicPricingStrategy dynamicPricingStrategy;
	
	
	public OrderPricingservice(  DeliveryPrcingStrategy deliveryStrategy,  DynamicPricingStrategy dynamicPricingStrategy) {

	    if (deliveryStrategy == null || dynamicPricingStrategy == null) {
	        throw new IllegalArgumentException(
	                "Pricing strategies cannot be null");
	    }

	    this.deliveryStrategy = deliveryStrategy;
	    this.dynamicPricingStrategy = dynamicPricingStrategy;
	}

	public double calculateDeliveryCost(double distanceKm) {

	    double baseCost =
	            deliveryStrategy.CalcDeliveryCost(distanceKm);

	    return dynamicPricingStrategy.CalcPrice(baseCost);
	}

	public double calculateFinalBill(Order order, double distanceKm) {

	    if (order == null) {
	        throw new IllegalArgumentException(
	                "Order cannot be null"
	        );
	    }

	    double deliveryCost = calculateDeliveryCost(distanceKm);

	    return order.getFinalTotal() + deliveryCost;
	}
	
	
}
