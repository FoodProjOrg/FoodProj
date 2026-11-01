package domain;

import java.util.List;

public class StandardOrder extends Order {

    public StandardOrder(int id, List<OrderItem> items) {
        super(id, items);
    }
}