package service;

import domain.Order;
import domain.Restaurant;
import presistance.OrderRepository;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order placeOrder(Order order, Restaurant restaurant,
                            double deliveryDistance, String address) {
    	
    	
    	if (!restaurant.isOpen()) {
    	    throw new IllegalArgumentException("Restaurant is closed");
    	}

        if (deliveryDistance > restaurant.getMaxDeliveryDistance()) {
            throw new IllegalArgumentException(
                "Restaurant is outside the delivery zone"
            );
        }

        if (order.getTotal() < restaurant.getMinimumOrderValue()) {
            throw new IllegalArgumentException(
                "Order is below the minimum order value"
            );
        }

        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Invalid delivery address"
            );
        }

        orderRepository.save(order);

        return order;
    }

    public void cancelOrder(int orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Order not found")
                );

        order.cancel();
    }
}