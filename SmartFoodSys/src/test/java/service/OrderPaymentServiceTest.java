package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.PaymentStatus;

public class OrderPaymentServiceTest {

    @Test
    void shouldSetPaymentStatusToPaidWhenPaymentSucceeds() {

        PaymentService paymentService = mock(PaymentService.class);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 2);
        Order order = new Order(1, Arrays.asList(item));

        when(paymentService.processPayment(20.0, 20.0))
                .thenReturn(true);

        OrderPaymentService orderPaymentService =
                new OrderPaymentService(paymentService);

        orderPaymentService.processPayment(order, 20.0);

        assertEquals(PaymentStatus.PAID, order.getPaymentStatus());

        verify(paymentService)
                .processPayment(20.0, 20.0);
    }
    
    @Test
    void shouldSetPaymentStatusToFailedWhenPaymentFails() {

        PaymentService paymentService = mock(PaymentService.class);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 2);
        Order order = new Order(1, Arrays.asList(item));

        when(paymentService.processPayment(20.0, 5.0))
                .thenReturn(false);

        OrderPaymentService orderPaymentService =
                new OrderPaymentService(paymentService);

        assertThrows(IllegalArgumentException.class, () -> {
            orderPaymentService.processPayment(order, 5.0);
        });

        assertEquals(PaymentStatus.FAILED, order.getPaymentStatus());

        verify(paymentService)
                .processPayment(20.0, 5.0);
    }
}