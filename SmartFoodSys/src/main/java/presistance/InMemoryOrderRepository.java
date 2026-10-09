package presistance;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import domain.Order;

public class InMemoryOrderRepository implements OrderRepository {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
    }

    @Override
    public Optional<Order> findById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return Optional.of(order);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }
}