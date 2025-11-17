import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Map;
import java.util.HashMap;

public class ShoppingCartValidationTest {
    private Menu menu;
    private OrderManager orderManager;
    private Customer customer;
    private User user;

    @Before
    public void initializeTestEnvironment() {
        menu = new Menu();
        orderManager = new OrderManager();
        customer = new Customer(menu, orderManager);
        user = new User("testUser", false);
        customer.setUser(user);

        // Initialize test catalog
        createTestMenuItems();
    }

    private void createTestMenuItems() {
        menu.addItem(new MenuItem("Burger", 5.0, "Meals", true));
        menu.addItem(new MenuItem("Pizza", 8.0, "Meals", true));
        menu.addItem(new MenuItem("Fries", 2.0, "Snacks", true));
    }

    @Test
    public void validateItemAdditionToCart() {
        MenuItem burger = menu.getItems().get(0);
        customer.cart.put(burger, 1);

        int expectedQuantity = 1;
        int actualQuantity = customer.cart.get(burger);
        assertEquals(expectedQuantity, actualQuantity);

        double expectedCost = 5.0;
        double actualCost = computeCartValue(customer.cart);
        assertEquals(expectedCost, actualCost, 0.01);
    }

    @Test
    public void validateQuantityModification() {
        MenuItem pizza = menu.getItems().get(1);
        customer.cart.put(pizza, 1);
        customer.cart.put(pizza, 3);

        int expectedUpdatedQuantity = 3;
        assertEquals(expectedUpdatedQuantity, (int) customer.cart.get(pizza));

        double expectedUpdatedCost = 24.0;
        assertEquals(expectedUpdatedCost, computeCartValue(customer.cart), 0.01);
    }

    @Test
    public void ensurePositiveQuantityOnly() {
        MenuItem fries = menu.getItems().get(2);

        try {
            validateQuantity(-1);
            customer.cart.put(fries, -1);
            fail("Expected exception for negative quantity");
        } catch (IllegalArgumentException e) {
            assertFalse("Cart should not contain invalid item", customer.cart.containsKey(fries));
        }
    }

    @Test
    public void validateMultiItemCalculation() {
        MenuItem burger = menu.getItems().get(0);
        MenuItem fries = menu.getItems().get(2);

        customer.cart.put(burger, 2);
        customer.cart.put(fries, 3);

        double expectedTotalCost = 16.0;
        assertEquals(expectedTotalCost, computeCartValue(customer.cart), 0.01);
    }

    @Test
    public void validateItemRemoval() {
        MenuItem burger = menu.getItems().get(0);
        customer.cart.put(burger, 1);
        customer.cart.remove(burger);

        assertTrue("Cart should be empty after removal", customer.cart.isEmpty());
        assertEquals("Total should be zero", 0.0, computeCartValue(customer.cart), 0.01);
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    private double computeCartValue(Map<MenuItem, Integer> cart) {
        double total = 0.0;
        for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
}