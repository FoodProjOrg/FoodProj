package domain;

public class OrderItem {
	
	    private final Menu item;
	    private final int quantity;

	    public OrderItem(Menu item, int quantity) {

	        if (quantity <= 0) {
	            throw new IllegalArgumentException("Quantity must be greater than zero");
	        }
	        
	        if (!item.isAvailable()) {
	            throw new IllegalArgumentException("Item is not available");
	        }

	        this.item = item;
	        this.quantity = quantity;
	    }

	    public Menu getItem() {
	        return item;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

}
