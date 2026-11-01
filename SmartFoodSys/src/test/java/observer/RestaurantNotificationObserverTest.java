package observer;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;

import domain.Restaurant;
import service.NotificationService;

public class RestaurantNotificationObserverTest {

    @Test
    void shouldSendNotificationToRestaurantEmail() {

        NotificationService notificationService =
                mock(NotificationService.class);

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        RestaurantNotificationObserver observer =
                new RestaurantNotificationObserver(
                        notificationService,
                        restaurant
                );

        observer.update(
                null,
                "New confirmed order"
        );

        verify(notificationService)
                .sendNotification(
                        "burgerhouse@example.com",
                        "New confirmed order"
                );

        verifyNoMoreInteractions(notificationService);
    }

    @Test
    void shouldRejectNullRestaurant() {

        NotificationService notificationService =
                mock(NotificationService.class);

        assertThrows(
                IllegalArgumentException.class,
                () -> new RestaurantNotificationObserver(
                        notificationService,
                        null
                )
        );
    }

    @Test
    void shouldRejectNullNotificationService() {

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> new RestaurantNotificationObserver(
                        null,
                        restaurant
                )
        );
    }
}