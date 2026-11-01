package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class StandardOrderTest {

    @Test
    void shouldUseNormalOrderTotal() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 2);

        StandardOrder order =
                new StandardOrder(
                        1,
                        Arrays.asList(item)
                );

        assertEquals(20.0, order.getTotal());
    }
}