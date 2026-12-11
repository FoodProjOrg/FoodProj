package domain;

import java.util.List;

public class ExpressOrder extends Order {

    private final double expressFee;

    public ExpressOrder(int id, List<OrderItem> items, double expressFee) {
        super(id, items);

        if (expressFee < 0) {
            throw new IllegalArgumentException(
                    "Express fee cannot be negative"
            );
        }

        this.expressFee = expressFee;
    }

    public double getExpressFee() {
        return expressFee;
    }
    @Override
    public double getFinalTotal() {
        return getTotal() + expressFee;
    }
}