package observer;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;

import domain.Driver;
import service.NotificationService;

public class DriverNotificationObserverTest {

    @Test
    void shouldSendNotificationToDriverEmail() {

        NotificationService notificationService =
                mock(NotificationService.class);

        Driver driver =
                new Driver(
                        1,
                        "Ahmad",
                        "ahmad@example.com",
                        2.0,
                        10.0
                );

        DriverNotificationObserver observer =
                new DriverNotificationObserver(
                        notificationService,
                        driver
                );

        observer.update(
                null,
                "Order is ready for pickup"
        );

        verify(notificationService)
                .sendNotification(
                        "ahmad@example.com",
                        "Order is ready for pickup"
                );

        verifyNoMoreInteractions(notificationService);
    }

    @Test
    void shouldRejectNullDriver() {

        NotificationService notificationService =
                mock(NotificationService.class);

        assertThrows(
                IllegalArgumentException.class,
                () -> new DriverNotificationObserver(
                        notificationService,
                        null
                )
        );
    }

    @Test
    void shouldRejectNullNotificationService() {

        Driver driver =
                new Driver(
                        1,
                        "Ahmad",
                        "ahmad@example.com",
                        2.0,
                        10.0
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> new DriverNotificationObserver(
                        null,
                        driver
                )
        );
    }
}