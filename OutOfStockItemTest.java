import org.junit.After;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class OutOfStockItemTest {
    private Menu menu;
    private OrderManager orderManager;
    private Customer customer;
    private ByteArrayOutputStream outContent;
    private final PrintStream originalOut = System.out;

    @Before
    public void setup() {
        menu = new Menu();
        orderManager = new OrderManager();
        customer = new Customer(menu, orderManager);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Set up a test user
        User testUser = new User("testUser", false);
        customer.setUser(testUser);
    }

    @Test
    public void testOutOfStockItemOrder() {
        // Create and add an unavailable item to menu
        MenuItem unavailableItem = new MenuItem("Test Item", 10.0, "Test Category", false);
        menu.addItem(unavailableItem);

        // Simulate user input for adding item to cart
        String input = "1\n1\n"; // Select first item, quantity 1
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);

        // Attempt to add unavailable item to cart
        customer.addItemToCart(scanner);

        // Verify error message
        assertTrue(outContent.toString().contains("Item is WILL BE AVAILABLE SOON SIR"));

        // Verify cart is empty
        assertTrue(customer.cart.isEmpty());
    }

    @Test
    public void testAvailableItemOrder() {
        // Create and add an available item to menu
        MenuItem availableItem = new MenuItem("Test Item", 10.0, "Test Category", true);
        menu.addItem(availableItem);

        // Simulate user input for adding item to cart
        String input = "1\n1\n"; // Select first item, quantity 1
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);

        // Add available item to cart
        customer.addItemToCart(scanner);

        // Verify success message
        assertTrue(outContent.toString().contains("Item added to cart"));

        // Verify item is in cart
        assertFalse(customer.cart.isEmpty());
        assertEquals(Integer.valueOf(1), customer.cart.get(availableItem));
    }

    @Test
    public void testInvalidItemNumber() {
        // Simulate invalid item selection
        String input = "999\n"; // Invalid item number
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);

        // Attempt to add invalid item to cart
        customer.addItemToCart(scanner);

        // Verify error message
        assertTrue(outContent.toString().contains("Invalid item number"));

        // Verify cart remains empty
        assertTrue(customer.cart.isEmpty());
    }

    @Test
    public void testNegativeQuantity() {
        // Create and add an available item
        MenuItem availableItem = new MenuItem("Test Item", 10.0, "Test Category", true);
        menu.addItem(availableItem);

        // Simulate user input with negative quantity
        String input = "1\n-1\n1\n"; // Select first item, try negative quantity, then valid quantity
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);

        // Attempt to add item with negative quantity
        customer.addItemToCart(scanner);

        // Verify error handling
        assertTrue(outContent.toString().contains("Quantity must be positive"));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
    }
}
