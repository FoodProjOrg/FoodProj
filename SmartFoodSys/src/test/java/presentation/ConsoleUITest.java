package presentation;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.Test;

/** Integration tests for the real, interactive console menus. */
public class ConsoleUITest {

    /** Runs a scripted user session and captures all console messages. */
    private String run(String... inputs) throws Exception {
        String script = String.join("\n", inputs) + "\n";
        ByteArrayInputStream input = new ByteArrayInputStream(
                script.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try (PrintStream captured = new PrintStream(output, true, "UTF-8")) {
            System.setOut(captured);
            new ConsoleUI(input).start();
        } finally {
            System.setOut(originalOutput);
        }
        return output.toString("UTF-8");
    }

    @Test
    void expressOrderPaymentAndCompleteManagerLifecycle() throws Exception {
        String output = run(
                "1", "sara", "1234", // Login customer
                "1", "",               // Available restaurants + pause
                "2", "1", "",          // Browse Burger House + pause
                "3", "1",              // Place order: restaurant 1
                "1", "2",              // Burger x2
                "2", "1",              // Fries x1
                "0", "2",              // Finish, Express
                "5", "Nablus", "",    // Distance, address, pause
                "4", "",               // My orders + pause
                "5", "1", "",          // Track order + pause
                "7", "1", "75", "",   // Pay full 75 + pause
                "7", "1", "",          // Already paid + pause
                "0",                    // Logout
                "1", "admin", "admin123", // Manager login
                "1", "",               // View all + pause
                "2", "",               // View drivers + pause
                "3", "1", "",          // Assign driver + pause
                "3", "1", "",          // Reassignment rejected + pause
                "4", "1", "",          // CONFIRMED + pause
                "4", "1", "",          // PREPARING + pause
                "4", "1", "",          // READY + pause
                "4", "1", "",          // OUT_FOR_DELIVERY + pause
                "4", "1", "",          // DELIVERED + pause
                "4", "1", "",          // No further transitions + pause
                "5", "",               // Manager restaurants + pause
                "0",                    // Logout
                "1", "sara", "1234", // Customer again
                "5", "1", "",          // Track delivered + pause
                "6", "1", "",          // Cancel delivered rejected + pause
                "0", "0"               // Logout, exit
        );

        assertTrue(output.contains("ORDER PLACED SUCCESSFULLY!"));
        assertTrue(output.contains("FINAL BILL: 75.0"));
        assertTrue(output.contains("Payment successful!"));
        assertTrue(output.contains("Assigned Driver: Ahmad"));
        assertTrue(output.contains("Updated Status: DELIVERED"));
        assertTrue(output.contains("Cancellation failed:"));
        assertTrue(output.contains("[Notification to sara@example.com]"));
    }

    @Test
    void standardOrderCanBeCancelledAndCannotBePaidAfterwards() throws Exception {
        String output = run(
                "1", "sara", "1234",
                "3", "1",              // Place from Burger House
                "1", "1", "0",        // One burger
                "1",                    // Standard
                "2", "Nablus", "",   // Distance, address, pause
                "6", "1", "",        // Cancel pending order
                "7", "1", "",        // Payment should be refused
                "5", "1", "",        // Track cancelled order
                "0", "0"
        );

        assertTrue(output.contains("FINAL BILL: 32.0"));
        assertTrue(output.contains("Order cancelled successfully."));
        assertTrue(output.contains("Cannot pay a cancelled order."));
        assertTrue(output.contains("Status: CANCELLED"));
    }

    @Test
    void scheduledOrderRejectsPastDateAndAcceptsFutureDate() throws Exception {
        String future = LocalDateTime.now().plusDays(3)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        String output = run(
                "1", "sara", "1234",
                "3", "1", "1", "1", "0", "3", // Scheduled, past
                "2000-01-01 12:00", "",           // Rejected and pause
                "3", "1", "1", "1", "0", "3", // Scheduled, future
                future, "3", "Nablus", "",      // Accepted and pause
                "4", "",                         // View order
                "0", "0"
        );

        assertTrue(output.contains("Scheduled delivery time must be in the future"));
        assertTrue(output.contains("ORDER PLACED SUCCESSFULLY!"));
        assertTrue(output.contains("Scheduled Time:"));
        assertTrue(output.contains("FINAL BILL: 33.0"));
    }

    @Test
    void invalidLoginAndInvalidMenuChoicesAreHandled() throws Exception {
        String output = run(
                "9",                          // Invalid main menu
                "1", "sara", "bad", "",   // Login rejected + pause
                "1", "sara", "1234",     // Valid login
                "2", "99", "",            // Invalid restaurant + pause
                "2", "abc", "1", "",     // Invalid integer then valid restaurant + pause
                "3", "3", "",             // Closed restaurant + pause
                "3", "1",                 // Order at Burger House
                "999",                    // Invalid menu item
                "1", "0",                // Invalid quantity
                "1", "1", "0",           // Valid item x1, finish
                "9", "",                  // Invalid order type + pause
                "0", "0"
        );

        assertTrue(output.contains("Login failed:"));
        assertTrue(output.contains("Restaurant not found or closed."));
        assertTrue(output.contains("Please enter a valid whole number."));
        assertTrue(output.contains("Invalid item."));
        assertTrue(output.contains("Quantity must be greater than zero"));
        assertTrue(output.contains("Invalid order type."));
    }

    @Test
    void lowPaymentCanBeRetriedAndDeliveryRulesRejectInvalidOrders() throws Exception {
        String output = run(
                "1", "sara", "1234",
                "3", "1", "1", "1", "0", "1", // Standard Burger x1
                "15", "Nablus", "",            // Beyond distance; reject and pause
                "3", "1", "1", "1", "0", "1", // Standard Burger x1
                "2", "Nablus", "",             // Valid; bill 32
                "7", "1", "20", "",            // Underpay rejected + pause
                "7", "1", "32", "",            // Retry successful + pause
                "0", "0"
        );

        assertTrue(output.contains("Restaurant is outside the delivery zone"));
        assertTrue(output.contains("Payment failed: Invalid payment amount"));
        assertTrue(output.contains("Payment successful!"));
    }

    @Test
    void nullInputStreamIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new ConsoleUI(null));
    }
}
