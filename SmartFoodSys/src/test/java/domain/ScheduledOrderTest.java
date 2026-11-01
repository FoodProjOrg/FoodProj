package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import time.TimeProvider;

public class ScheduledOrderTest {

    @Test
    void shouldCreateScheduledOrderWithFutureTime() {

        TimeProvider timeProvider = mock(TimeProvider.class);

        LocalDateTime now =
                LocalDateTime.of(2026, 11, 1, 10, 0);

        when(timeProvider.now()).thenReturn(now);

        LocalDateTime scheduledTime =
                LocalDateTime.of(2026, 11, 1, 12, 0);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);

        ScheduledOrder order =
                new ScheduledOrder(
                        1,
                        Arrays.asList(item),
                        scheduledTime,
                        timeProvider
                );

        assertEquals(
                scheduledTime,
                order.getScheduledTime()
        );
    }

    @Test
    void shouldRejectScheduledTimeInThePast() {

        TimeProvider timeProvider = mock(TimeProvider.class);

        LocalDateTime now =
                LocalDateTime.of(2026, 11, 1, 10, 0);

        when(timeProvider.now()).thenReturn(now);

        LocalDateTime pastTime =
                LocalDateTime.of(2026, 11, 1, 9, 0);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> new ScheduledOrder(
                        1,
                        Arrays.asList(item),
                        pastTime,
                        timeProvider
                )
        );
    }

    @Test
    void shouldRejectScheduledTimeEqualToCurrentTime() {

        TimeProvider timeProvider = mock(TimeProvider.class);

        LocalDateTime now =
                LocalDateTime.of(2026, 11, 1, 10, 0);

        when(timeProvider.now()).thenReturn(now);

        Menu menu = new Menu(1, "Burger", 10.0, true);
        OrderItem item = new OrderItem(menu, 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> new ScheduledOrder(
                        1,
                        Arrays.asList(item),
                        now,
                        timeProvider
                )
        );
    }
}