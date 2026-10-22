package domain;

import java.util.List;

public class Order {

    private final List<OrderItem> items;
    private OrderStatus status;
    private double total;
    private final int id;
    
    private Driver assignedDriver;

    public Order(int id, List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order cannot be empty");
        }

        this.id = id;
        this.items = items;
        this.status = OrderStatus.PENDING;
        this.total = calculateTotal();
    }
    
    public List<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getTotal() {
        return total;
    }
    
    public int getId() {
        return id;
    }
    
    private double calculateTotal() {
        double sum = 0;

        for (OrderItem orderItem : items) {
            sum += orderItem.getItem().getPrice() * orderItem.getQuantity();
        }

        return sum;
    }
    
    public void startPreparing() {
        status = OrderStatus.PREPARING;
    }
    
    public void cancel() {

        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Order cannot be cancelled");
        }

        status = OrderStatus.CANCELLED;
    }
    
    
    public Driver getAssignedDriver() {
        return assignedDriver;
    }
    
    
    
    public void assignDriver(Driver driver) {
    	if(driver == null) {
    		throw new IllegalArgumentException("Driver cannot be null");
    	}
    	
    	if(!driver.isAvailable()) {
    		throw new IllegalArgumentException("Driver is not available");	
    	}
    	
    	this.assignedDriver = driver;
    }
    
    
    
    
}