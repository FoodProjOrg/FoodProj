package presistance;

import java.util.List;
import java.util.Optional;

import domain.Order;

public interface OrderRepository {

    void save(Order order);

    Optional<Order> findById(int id);

    List<Order> findAll();
}