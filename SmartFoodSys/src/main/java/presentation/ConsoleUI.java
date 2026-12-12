package presentation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.InputStream;
import java.util.logging.Logger;

import Strategy.DeliveryDistanceBasedDistanceStrategy;
import Strategy.NearestDriverStrartegy;
import domain.Driver;
import domain.ExpressOrder;
import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.OrderStatus;
import domain.PaymentStatus;
import domain.Restaurant;
import domain.Role;
import domain.ScheduledOrder;
import domain.StandardOrder;
import domain.User;
import presistance.DriverRepository;
import presistance.InMemDriverRepository;
import presistance.InMemoryOrderRepository;
import presistance.InMemoryRestRepository;
import presistance.InMemoryUserRepository;
import presistance.OrderRepository;
import presistance.ResturantRepository;
import presistance.UserRepository;
import service.AuthService;
import service.AuthenticationException;
import service.CashPaymentService;
import service.DriverAssignService;
import service.NotificationService;
import service.OrderPaymentService;
import service.OrderPricingservice;
import service.OrderService;
import service.ResturantService;
import time.SystemTimeProvider;

@SuppressWarnings("java:S106")
public class ConsoleUI {

    private final Scanner scanner;
    private final UserRepository userRepository = new InMemoryUserRepository();
    private final ResturantRepository restaurantRepository = new InMemoryRestRepository();
    private final OrderRepository orderRepository = new InMemoryOrderRepository();
    private final DriverRepository driverRepository = new InMemDriverRepository();
    private final AuthService authService = new AuthService(userRepository);
    private final ResturantService restaurantService = new ResturantService(restaurantRepository);
    private static final String ORDER_ID_PROMPT = "Order ID: ";
    private static final String CHOICE_PROMPT = "Choice: ";
    private static final Logger LOGGER =
            Logger.getLogger(ConsoleUI.class.getName()); 
    
    // Console demo: no real email is sent.
    private final NotificationService notificationService =
            (email, message) -> LOGGER.info(
                    "[Notification to " + email + "] " + message);

    private final OrderService orderService = new OrderService(orderRepository, notificationService);
    private final OrderPaymentService paymentService = new OrderPaymentService(new CashPaymentService());
    private final DriverAssignService driverAssignService = new DriverAssignService(
            driverRepository, new NearestDriverStrartegy(), notificationService);

    // Demo pricing: 5.0 base fee + 1.0 per km, no dynamic surcharge.
    private final OrderPricingservice pricingService = new OrderPricingservice(
            new DeliveryDistanceBasedDistanceStrategy(5.0, 1.0), price -> price);

    private final Map<Integer, Integer> orderOwners = new HashMap<>();
    private final Map<Integer, Double> finalBills = new HashMap<>();
    private final Map<Integer, Double> deliveryCosts = new HashMap<>();
    private int nextOrderId = 1;

    public ConsoleUI() {
        this(System.in);
    }

    public ConsoleUI(InputStream input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        this.scanner = new Scanner(input);
        initializeUsers();
        initializeRestaurants();
        initializeDrivers();
    }

    private void initializeUsers() {
        userRepository.save(new User(1, "sara", "1234", Role.CUSTOMER, "sara@example.com"));
        userRepository.save(new User(2, "admin", "admin123", Role.MANAGER, "admin@example.com"));
    }

    private void initializeRestaurants() {
        Restaurant burger = new Restaurant(1, "Burger House", "burger@example.com", true, 10.0, 20.0);
        burger.addMenuItem(new Menu(1, "Burger", 25.0, true));
        burger.addMenuItem(new Menu(2, "Fries", 10.0, true));
        burger.addMenuItem(new Menu(3, "Chicken Wrap", 20.0, false));

        Restaurant pizza = new Restaurant(2, "Pizza House", "pizza@example.com", true, 15.0, 25.0);
        pizza.addMenuItem(new Menu(4, "Margherita Pizza", 30.0, true));
        pizza.addMenuItem(new Menu(5, "Pepperoni Pizza", 40.0, true));
        pizza.addMenuItem(new Menu(6, "Garlic Bread", 12.0, false));

        Restaurant sushi = new Restaurant(3, "Sushi House", "sushi@example.com", false, 8.0, 30.0);
        sushi.addMenuItem(new Menu(7, "Salmon Roll", 35.0, true));
        restaurantRepository.save(burger);
        restaurantRepository.save(pizza);
        restaurantRepository.save(sushi);
    }

    private void initializeDrivers() {
        driverRepository.save(new Driver(1, "Ahmad", "ahmad@example.com", 2.0, 15.0));
        driverRepository.save(new Driver(2, "Ali", "ali@example.com", 5.0, 20.0));
        driverRepository.save(new Driver(3, "Omar", "omar@example.com", 8.0, 30.0));
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n==================================");
            System.out.println("  SMART FOOD DELIVERY SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            String choice = readText(CHOICE_PROMPT);
            switch (choice) {
                case "1": login(); break;
                case "0": System.out.println("Goodbye!"); running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void login() {
        System.out.println("\n---------- LOGIN ----------");
        String username = readText("Username: ");
        String password = readText("Password: ");
        try {
            User user = authService.login(username, password);
            System.out.println("Welcome, " + user.getUsername() + "!");
            if (user.getRole() == Role.CUSTOMER) {
                customerMenu(user);
            } else if (user.getRole() == Role.MANAGER) {
                managerMenu();
            }
        } catch (AuthenticationException e) {
            System.out.println("Login failed: " + e.getMessage());
            pause();
        }
    }

    private void customerMenu(User customer) {
        while (true) {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. View Restaurants");
            System.out.println("2. View Restaurant Menu");
            System.out.println("3. Place Order");
            System.out.println("4. My Orders");
            System.out.println("5. Track Order");
            System.out.println("6. Cancel Order");
            System.out.println("7. Pay for Order");
            System.out.println("0. Logout");
            String choice = readText(CHOICE_PROMPT);
            switch (choice) {
                case "1": viewRestaurants(); break;
                case "2": viewRestaurantMenu(); break;
                case "3": placeOrder(customer); break;
                case "4": viewMyOrders(customer); break;
                case "5": trackOrder(customer); break;
                case "6": cancelOrder(customer); break;
                case "7": payOrder(customer); break;
                case "0": System.out.println("Logged out."); return;
                default: System.out.println("Invalid choice");
            }
            pause();
        }
    }

    private void managerMenu() {
        while (true) {
            System.out.println("\n========== MANAGER MENU ==========");
            System.out.println("1. View All Orders");
            System.out.println("2. View Drivers");
            System.out.println("3. Assign Driver");
            System.out.println("4. Update Order Status");
            System.out.println("5. View Restaurants");
            System.out.println("0. Logout");
            String choice = readText(CHOICE_PROMPT);
            switch (choice) {
                case "1": viewAllOrders(); break;
                case "2": viewDrivers(); break;
                case "3": assignDriver(); break;
                case "4": updateOrderStatus(); break;
                case "5": viewRestaurants(); break;
                case "0": System.out.println("Logged out."); return;
                default: System.out.println("Invalid choice");
            }
            pause();
        }
    }

    private void viewRestaurants() {
        System.out.println("\n----- AVAILABLE RESTAURANTS -----");
        List<Restaurant> restaurants = restaurantService.getAvailableRestaurants();
        if (restaurants.isEmpty()) {
            System.out.println("No available restaurants.");
        }
        for (Restaurant r : restaurants) {
            System.out.println(r.getId() + ". " + r.getName()
                    + " | Minimum: " + r.getMinimumOrderValue()
                    + " | Max Distance: " + r.getMaxDeliveryDistance());
        }
    }

    private Restaurant selectRestaurant() {
        viewRestaurants();
        int id = readInt("Restaurant ID: ");
        for (Restaurant r : restaurantService.getAvailableRestaurants()) {
            if (r.getId() == id) {
                return r;
            }
        }
        throw new IllegalArgumentException("Restaurant not found or closed.");
    }

    private List<Menu> printMenu(Restaurant restaurant) {
        List<Menu> menu = restaurantService.getAvailableMenu(restaurant.getId());
        System.out.println("\n----- " + restaurant.getName() + " MENU -----");
        for (Menu item : menu) {
            System.out.println(item.getId() + ". " + item.getName() + " | Price: " + item.getPrice());
        }
        if (menu.isEmpty()) {
            System.out.println("No available items.");
        }
        return menu;
    }

    private void viewRestaurantMenu() {
        try {
            printMenu(selectRestaurant());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }


private void placeOrder(User customer) {
    System.out.println("\n---------- PLACE ORDER ----------");

    try {
        Restaurant restaurant = selectRestaurant();
        List<Menu> menu = printMenu(restaurant);

        if (menu.isEmpty()) {
            return;
        }

        List<OrderItem> items = collectOrderItems(menu);

        if (items.isEmpty()) {
            System.out.println("No items selected.");
            return;
        }

        Order order = createOrder(items);

        if (order == null) {
            return;
        }

        double distance = readDouble("Distance (km): ");
        validateDistance(distance);

        String address = readText("Delivery address: ");

        saveOrder(order, restaurant, customer, distance, address);

    } catch (DateTimeParseException e) {
        System.out.println("Invalid date. Use yyyy-MM-dd HH:mm");
    } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Order rejected: " + e.getMessage());
    }
}



private List<OrderItem> collectOrderItems(List<Menu> menu) {
    List<OrderItem> items = new ArrayList<>();

    int itemId;

    do {
        itemId = readInt("Item ID (0 to finish): ");

        if (itemId != 0) {
            Menu selected = findMenuItem(menu, itemId);

            if (selected == null) {
                System.out.println("Invalid item.");
            } else {
                addOrderItem(items, selected);
            }
        }

    } while (itemId != 0);

    return items;
}




private void addOrderItem(List<OrderItem> items, Menu selected) {
    int quantity = readInt("Quantity: ");

    try {
        items.add(new OrderItem(selected, quantity));
        System.out.println("Item added.");
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }
}



private Menu findMenuItem(List<Menu> menu, int itemId) {
    for (Menu item : menu) {
        if (item.getId() == itemId) {
            return item;
        }
    }

    return null;
}



private Order createOrder(List<OrderItem> items) {
    System.out.println("\n1. Standard");
    System.out.println("2. Express");
    System.out.println("3. Scheduled");

    int type = readInt("Order type: ");

    switch (type) {
        case 1:
            return new StandardOrder(nextOrderId, items);

        case 2:
            return new ExpressOrder(nextOrderId, items, 5.0);

        case 3:
            String input = readText("Date (yyyy-MM-dd HH:mm): ");

            LocalDateTime scheduled = LocalDateTime.parse(
                    input,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
            );

            return new ScheduledOrder(
                    nextOrderId,
                    items,
                    scheduled,
                    new SystemTimeProvider()
            );

        default:
            System.out.println("Invalid order type.");
            return null;
    }
}



private void validateDistance(double distance) {
    if (distance < 0) {
        throw new IllegalArgumentException(
                "Distance cannot be negative."
        );
    }
}



private void saveOrder(
        Order order,
        Restaurant restaurant,
        User customer,
        double distance,
        String address) {

    // Validate and save before storing the calculated invoice.
    orderService.placeOrder(order, restaurant, customer, distance, address);

    double deliveryFee = pricingService.calculateDeliveryCost(distance);
    double finalBill = pricingService.calculateFinalBill(order, distance);

    orderOwners.put(order.getId(), customer.getId());
    deliveryCosts.put(order.getId(), deliveryFee);
    finalBills.put(order.getId(), finalBill);

    nextOrderId++;

    System.out.println("\nORDER PLACED SUCCESSFULLY!");
    printOrder(order);
}



    private void printOrder(Order order) {
        System.out.println("----------------------------");
        System.out.println(ORDER_ID_PROMPT + order.getId());
        System.out.println("Type: " + order.getClass().getSimpleName());
        System.out.println("Status: " + order.getStatus());
        System.out.println("Items:");
        for (OrderItem item : order.getItems()) {
            System.out.println("- " + item.getItem().getName() + " x " + item.getQuantity());
        }
        System.out.println("Items Total: " + order.getTotal());
        if (order instanceof ExpressOrder) {
            ExpressOrder express = (ExpressOrder) order;
            System.out.println("Express Fee: " + express.getExpressFee());
        }
        if (order instanceof ScheduledOrder) {
            ScheduledOrder scheduled = (ScheduledOrder) order;
            System.out.println("Scheduled Time: " + scheduled.getScheduledTime());
        }
        Double deliveryFee = deliveryCosts.get(order.getId());
        Double finalBill = finalBills.get(order.getId());
        if (deliveryFee != null) {
            System.out.println("Delivery Fee: " + deliveryFee);
        }
        if (finalBill != null) {
            System.out.println("FINAL BILL: " + finalBill);
        }
        System.out.println("Payment: " + order.getPaymentStatus());
        if (order.getAssignedDriver() != null) {
            System.out.println("Driver: " + order.getAssignedDriver().getName());
        }
        System.out.println("----------------------------");
    }

    private Order findCustomerOrder(User customer, int id) {
        Order order = findOrder(id);
        Integer ownerId = orderOwners.get(id);
        if (ownerId == null || ownerId != customer.getId()) {
            throw new IllegalArgumentException("You cannot access this order.");
        }
        return order;
    }

    private Order findOrder(int id) {
        return orderRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Order not found."));
    }

    private void viewMyOrders(User customer) {
        System.out.println("\n---------- MY ORDERS ----------");
        boolean found = false;
        for (Order order : orderRepository.findAll()) {
            Integer ownerId = orderOwners.get(order.getId());
            if (ownerId != null && ownerId == customer.getId()) {
                printOrder(order);
                found = true;
            }
        }
        if (!found) {
            System.out.println("You have no orders.");
        }
    }

    private void trackOrder(User customer) {
        try {
            printOrder(findCustomerOrder(customer, readInt(ORDER_ID_PROMPT)));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void cancelOrder(User customer) {
        try {
            int id = readInt(ORDER_ID_PROMPT + "to cancel: ");
            findCustomerOrder(customer, id);
            orderService.cancelOrder(id);
            System.out.println("Order cancelled successfully.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Cancellation failed: " + e.getMessage());
        }
    }

    private void payOrder(User customer) {
        try {
            int id = readInt(ORDER_ID_PROMPT + "to pay: ");
            Order order = findCustomerOrder(customer, id);
            if (order.getStatus() == OrderStatus.CANCELLED) {
                System.out.println("Cannot pay a cancelled order.");
                return;
            }
            if (order.getPaymentStatus() == PaymentStatus.PAID) {
                System.out.println("Order already paid.");
                return;
            }
            Double amountDue = finalBills.get(id);
            if (amountDue == null) {
                throw new IllegalStateException("Final bill not found.");
            }
            System.out.println("Final amount due: " + amountDue);
            double amountPaid = readDouble("Cash amount paid: ");
            paymentService.processPayment(order, amountDue, amountPaid);
            System.out.println("Payment successful! Status: " + order.getPaymentStatus());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Payment failed: " + e.getMessage());
        }
    }

    private void viewAllOrders() {
        System.out.println("\n---------- ALL ORDERS ----------");
        List<Order> orders = orderRepository.findAll();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        }
        for (Order order : orders) {
            printOrder(order);
        }
    }

    private void viewDrivers() {
        System.out.println("\n---------- DRIVERS ----------");
        for (Driver driver : driverRepository.findAll()) {
            System.out.println("ID: " + driver.getId() + " | Name: " + driver.getName()
                    + " | Status: " + driver.getStatus()
                    + " | Distance: " + driver.getDistanceToRestaurant());
        }
    }

    private void assignDriver() {
        try {
            Order order = findOrder(readInt(ORDER_ID_PROMPT));
            if (order.getStatus() == OrderStatus.CANCELLED
                    || order.getStatus() == OrderStatus.DELIVERED) {
                System.out.println("Cannot assign a driver to this order.");
                return;
            }
            Driver driver = driverAssignService.assignDriver(order);
            System.out.println("Assigned Driver: " + driver.getName());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Assignment failed: " + e.getMessage());
        }
    }

    private void updateOrderStatus() {
        try {
            Order order = findOrder(readInt(ORDER_ID_PROMPT));
            System.out.println("Current Status: " + order.getStatus());
            switch (order.getStatus()) {
                case PENDING: order.confirmOrder(); break;
                case CONFIRMED: order.startPreparing(); break;
                case PREPARING: order.markReady(); break;
                case READY:
                    if (order.getAssignedDriver() == null) {
                        System.out.println("Assign a driver before dispatch.");
                        return;
                    }
                    order.markOutForDelivery();
                    break;
                case OUT_FOR_DELIVERY: order.markDelivered(); break;
                default:
                    System.out.println("No further status updates allowed.");
                    return;
            }
            System.out.println("Updated Status: " + order.getStatus());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    private String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            try {
                double value = Double.parseDouble(readText(message));
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    throw new NumberFormatException();
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
