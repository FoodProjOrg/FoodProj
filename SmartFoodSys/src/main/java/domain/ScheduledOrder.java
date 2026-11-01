package domain;

import java.time.LocalDateTime;
import java.util.List;

import time.TimeProvider;

public class ScheduledOrder extends Order {

    private final LocalDateTime scheduledTime;

    public ScheduledOrder(
            int id,
            List<OrderItem> items,
            LocalDateTime scheduledTime,
            TimeProvider timeProvider) {

        super(id, items);

        if (scheduledTime == null) {
            throw new IllegalArgumentException(
                    "Scheduled delivery time is required"
            );
        }

        if (timeProvider == null) {
            throw new IllegalArgumentException(
                    "Time provider is required"
            );
        }

        if (!scheduledTime.isAfter(timeProvider.now())) {
            throw new IllegalArgumentException(
                    "Scheduled delivery time must be in the future"
            );
        }

        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }
}