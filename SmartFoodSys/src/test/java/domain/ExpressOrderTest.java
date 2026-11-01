package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class ExpressOrderTest {

    @Test
    void shouldAddExpressFeeToFinalTotal() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 2);

        ExpressOrder order =
                new ExpressOrder(
                        1,
                        Arrays.asList(item),
                        5.0
                );

        assertEquals(25.0, order.getFinalTotal());
    }

    @Test
    void shouldStoreExpressFeeCorrectly() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);

        ExpressOrder order =
                new ExpressOrder(
                        1,
                        Arrays.asList(item),
                        7.0
                );

        assertEquals(7.0, order.getExpressFee());
    }

    @Test
    void shouldRejectNegativeExpressFee() {

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> new ExpressOrder(
                        1,
                        Arrays.asList(item),
                        -5.0
                )
        );
    }
}