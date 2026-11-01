package domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurant {

    private final int id;
    private final String name;
    private final String email;
    private boolean open;
    private final List<Menu> menu = new ArrayList<>();
    private final double maxDeliveryDistance;
    private final double minimumOrderValue;

    public Restaurant(
            int id,
            String name,
            String email,
            boolean open,
            double maxDeliveryDistance,
            double minimumOrderValue) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Restaurant email is required"
            );
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.open = open;
        this.maxDeliveryDistance = maxDeliveryDistance;
        this.minimumOrderValue = minimumOrderValue;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public List<Menu> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    public double getMaxDeliveryDistance() {
        return maxDeliveryDistance;
    }

    public double getMinimumOrderValue() {
        return minimumOrderValue;
    }

    public void addMenuItem(Menu item) {
        menu.add(item);
    }
}