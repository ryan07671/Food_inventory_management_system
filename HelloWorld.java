import java.io.*;
import java.util.*;
import javax.swing.SwingUtilities;

public class HelloWorld {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        OrderManager orderManager = new OrderManager();
        Admin admin = new Admin(menu, orderManager);
        Customer customer = new Customer(menu, orderManager);

        System.out.println("Enter Your Name/Nickname:");
        String Login_credentials = scanner.nextLine();
        boolean Premium_status = false;
        while (true) {
            System.out.println("Are you a VIP member?(yes) or yet to be one(no)?:");
            String vipInput = scanner.nextLine().toLowerCase();
            if (vipInput.equals("yes")) {
                Premium_status = true;
                break;
            } else if (vipInput.equals("no")) {
                Premium_status = false;
                break;
            } else {
                System.out.println("Invalid option u choose! Please re-enter 'yes' or 'no'.");
            }
        }

        User user = new User(Login_credentials, Premium_status);
        customer.setUser(user);



        menu.addItem(new MenuItem("Burger", 5, "Meals", true));
        menu.addItem(new MenuItem("Pizza", 8, "Meals", true));
        menu.addItem(new MenuItem("Fries", 2, "Snacks", true));
        menu.addItem(new MenuItem("Coke", 1, "Beverages", true));
        menu.addItem(new MenuItem("Coffee", 2, "Beverages", true));
        menu.addItem(new MenuItem("Salad", 4, "Meals", true));
        menu.addItem(new MenuItem("Ice Cream", 3, "Desserts", true));

        while (true) {
            System.out.println("Welcome to Byte Me! Canteen");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Open GUI and see the magic");
            System.out.println("4. BYE");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    admin.adminInterface(scanner);
                    break;
                case 2:
                    customer.customerInterface(scanner);
                    break;
                case 3:
                    // Launch the GUI
                    SwingUtilities.invokeLater(() -> new GUI(menu, orderManager));
                    break;
                case 4:
                    System.out.println("Thank you for using Byte Me!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. DONTN WORRY YOU CAN try again.");
            }
        }

    }
}

class Menu {
    private List<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void updateItem(int index, MenuItem item) {
        if (index >= 0 && index < items.size()) {
            items.set(index, item);
        }
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void displayMenu() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }

    public List<MenuItem> searchItems(String keyword) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }

    public List<MenuItem> filterByCategory(String category) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<MenuItem> sortByPrice(boolean ascending) {
        List<MenuItem> sortedItems = new ArrayList<>(items);
        sortedItems.sort(Comparator.comparingDouble(MenuItem::getPrice));
        if (!ascending) {
            Collections.reverse(sortedItems);
        }
        return sortedItems;
    }
}

class MenuItem {
    private String name;
    private double price;
    private String category;
    private boolean available;
    private List<String> reviews;

    public MenuItem(String name, double price, String category, boolean available) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = available;
        this.reviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void addReview(String review) {
        reviews.add(review);
    }

    public List<String> getReviews() {
        return reviews;
    }

    @Override
    public String toString() {
        return name + " - aed" + price + " (" + category + ") " + (available ? "Available" : "WILL BE AVAILABLE SOON SIR");
    }
}

// New User class
class User {
    private String Login_credentials;
    private boolean Premium_status;

    public User(String Login_credentials, boolean Premium_status) {
        this.Login_credentials = Login_credentials;
        this.Premium_status = Premium_status;
    }

    public String getLogin_credentials() {
        return Login_credentials;
    }

    public boolean Premium_status() {
        return Premium_status;
    }
}

// Modified Order class - add Login_credentials field
class Order {
    private List<MenuItem> items;
    private String status;
    private String specialRequest;
    private boolean Premium_status;
    private Date timestamp;
    private String deliveryAddress;
    private String paymentDetails;
    private String Login_credentials; // Add Login_credentials field

    // Update constructor
    public Order(String Login_credentials, boolean Premium_status) {
        this.Login_credentials = Login_credentials;
        this.items = new ArrayList<>();
        this.status = "Pending";
        this.Premium_status = Premium_status;
        this.timestamp = new Date();
        this.deliveryAddress = "";
        this.paymentDetails = "";
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setPaymentDetails(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
    }

    public String getSpecialRequest() {
        return specialRequest;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public boolean Premium_status() {
        return Premium_status;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getLogin_credentials() {
        return Login_credentials;
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                ", status='" + status + '\'' +
                ", specialRequest='" + specialRequest + '\'' +
                ", Premium_status=" + Premium_status +
                ", timestamp=" + timestamp +
                '}';
    }
}

// Add OrderHistory class to handle file operations
class OrderHistory {
    private static final String ORDER_HISTORY_DIR = "order_histories/";

    public OrderHistory() {
        // Create directory if it doesn't exist
        new File(ORDER_HISTORY_DIR).mkdirs();
    }

    public void saveOrder(Order order) {
        String filename = ORDER_HISTORY_DIR + order.getLogin_credentials() + "_history.txt";
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println("Order Date: " + order.getTimestamp());
            //out.println("Status: " + order.getStatus());
            out.println("Customer Status: " + (order.Premium_status() ? "VIP" : "Regular"));
            out.println("Delivery Address: " + order.getDeliveryAddress());
            out.println("Payment Method: " + order.getPaymentDetails());
            out.println("Order Items:");
            double total = 0;
            for (MenuItem item : order.getItems()) {
                out.println("- " + item.getName() + " : AED" + item.getPrice());
                total += item.getPrice();
            }
            out.println("Total: AED" + total);
            out.println("Special Request: " + order.getSpecialRequest());
            out.println("------------------");

        } catch (IOException e) {
            System.err.println("Error saving order history: " + e.getMessage());
        }
    }

    public List<String> loadOrderHistory(String Login_credentials) {
        List<String> history = new ArrayList<>();
        String filename = ORDER_HISTORY_DIR + Login_credentials + "_history.txt";
        File file = new File(filename);

        if (!file.exists()) {
            return history;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error loading order history: " + e.getMessage());
        }

        return history;
    }
}

// Modify OrderManager class
class OrderManager {
    private PriorityQueue<Order> pendingOrders;
    private OrderHistory orderHistory;

    public OrderManager() {
        pendingOrders = new PriorityQueue<>(new OrderComparator());
        orderHistory = new OrderHistory();
    }

    public void addOrder(Order order) {
        pendingOrders.add(order);
        orderHistory.saveOrder(order);
    }

    public Order getNextOrder() {
        return pendingOrders.poll();
    }
    


    public List<Order> getPendingOrders() {
        return new ArrayList<>(pendingOrders);
    }

    public void updateOrderStatus(Order order, String status) {
        order.setStatus(status);
        if (status.equals("Completed") || status.equals("Denied")) {
            pendingOrders.remove(order);
            orderHistory.saveOrder(order);
            viewOrderStatus.saveOrder(order);
            
            
            
        }
    }

    public void processRefund(Order order) {
        order.setStatus("Refunded");
        pendingOrders.remove(order);
        orderHistory.saveOrder(order);
    }

    public List<Order> getOrderHistory() {
        return new ArrayList<>(pendingOrders);
    }

    public List<String> getUserOrderHistory(String Login_credentials) {
        return orderHistory.loadOrderHistory(Login_credentials);
    }
}

class OrderComparator implements Comparator<Order> {
    @Override
    public int compare(Order o1, Order o2) {
        if (o1.Premium_status() && !o2.Premium_status()) {
            return -1;
        } else if (!o1.Premium_status() && o2.Premium_status()) {
            return 1;
        } else {
            return o1.getTimestamp().compareTo(o2.getTimestamp());
        }
    }
}

// Add new CartStorage class
class CartStorage {
    private static final String CART_DIR = "carts/";
    private String cartFile;

    public CartStorage(String Login_credentials) {
        new File(CART_DIR).mkdirs();
        this.cartFile = CART_DIR + Login_credentials + "_cart.txt";
    }

    public void saveCart(Map<MenuItem, Integer> cart) {
        try (PrintWriter out = new PrintWriter(new FileWriter(cartFile))) {
            for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
                MenuItem item = entry.getKey();
                out.println("Name: " + item.getName());
                out.println("Price: " + item.getPrice() + "aed");
                out.println("Category: " + item.getCategory());
                out.println("Quantity: " + entry.getValue());
                out.println("Total " + entry.getValue()*item.getPrice());

            }
        } catch (IOException e) {
            System.err.println("Error saving cart: " + e.getMessage());
        }
    }

    public Map<MenuItem, Integer> loadCart(Menu menu) {
        Map<MenuItem, Integer> cart = new HashMap<>();
        File file = new File(cartFile);

        if (!file.exists()) {
            return cart;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];

                // Find matching menu item
                for (MenuItem menuItem : menu.getItems()) {
                    if (menuItem.getName().equals(name)) {
                        cart.put(menuItem, Integer.parseInt(parts[4]));
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading cart: " + e.getMessage());
        }
        return cart;
    }

    public void clearCart() {
        File file = new File(cartFile);
        if (file.exists()) {
            file.delete();
        }
    }
}
class Customer {
    private Menu menu;
    private OrderManager orderManager;
    Map<MenuItem, Integer> cart;
    private User user;
    private CartStorage cartStorage;

    public Customer(Menu menu, OrderManager orderManager) {
        this.menu = menu;
        this.orderManager = orderManager;
        this.cart = new HashMap<>();
    }

    public void setUser(User user) {
        this.user = user;
        this.cartStorage = new CartStorage(user.getLogin_credentials());
        this.cart = cartStorage.loadCart(menu);
    }

    public void customerInterface(Scanner scanner) {
        while (true) {
            System.out.println("Customer Interface");
            System.out.println("1. Browse Menu");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. Modify Item Quantity in Cart");
            System.out.println("4. Remove Item from Cart");
            System.out.println("5. View Cart Total");
            System.out.println("6. Checkout");
            System.out.println("7. View Order History");
            System.out.println("8. View Order Status");
            System.out.println("9. Cancel Order");
            System.out.println("10. Leave Review");
            System.out.println("11. View Reviews");
            System.out.println("12. BYE");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    browseMenu(scanner);
                    break;
                case 2:
                    addItemToCart(scanner);
                    break;
                case 3:
                    modifyItemQuantity(scanner);
                    break;
                case 4:
                    removeItemFromCart(scanner);
                    break;
                case 5:
                    viewCartTotal();
                    break;
                case 6:
                    checkout(scanner);
                    break;
                case 7:
                    viewOrderHistory();
                    break;
                case 8:
                    viewOrderStatus(scanner);
                    break;
                case 9:
                    cancelOrder(scanner);
                    break;
                case 10:
                    leaveReview(scanner);
                    break;
                case 11:
                    viewReviews(scanner);
                    break;
                case 12:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void browseMenu(Scanner scanner) {
        while (true) {
            System.out.println("Browse Menu");
            System.out.println("1. View All Items");
            System.out.println("2. Search Items");
            System.out.println("3. Filter by Category");
            System.out.println("4. Sort by Price");
            System.out.println("5. Back");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    menu.displayMenu();
                    break;
                case 2:
                    System.out.println("Enter keyword to search:");
                    String keyword = scanner.nextLine();
                    List<MenuItem> searchResults = menu.searchItems(keyword);
                    displayItems(searchResults);
                    break;
                case 3:
                    System.out.println("Enter category to filter:");
                    String category = scanner.nextLine();
                    List<MenuItem> filteredItems = menu.filterByCategory(category);
                    displayItems(filteredItems);
                    break;
                case 4:
                    System.out.println("Sort by price (1. Ascending, 2. Descending):");
                    int sortChoice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    boolean ascending = sortChoice == 1;
                    List<MenuItem> sortedItems = menu.sortByPrice(ascending);
                    displayItems(sortedItems);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayItems(List<MenuItem> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }

    void addItemToCart(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to add to cart:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            MenuItem item = menu.getItems().get(itemNumber - 1);
            if (item.isAvailable()) {
                int quantity = 0;
                while (true) {
                    System.out.println("Enter quantity (must be positive):");
                    try {
                        quantity = scanner.nextInt();
                        if (quantity <= 0) {
                            System.out.println("Error: Quantity must be positive. Please try again.");
                            continue;
                        }
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Please enter a valid number.");
                        scanner.nextLine(); // Clear invalid input
                    }
                }
                scanner.nextLine(); // Consume newline
                cart.put(item, cart.getOrDefault(item, 0) + quantity);
                cartStorage.saveCart(cart);
                System.out.println("Item added to cart.");
            } else {
                System.out.println("Item is WILL BE AVAILABLE SOON SIR. Please select another item.");
            }
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    void modifyItemQuantity(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        displayCart();
        System.out.println("Enter item number to modify quantity:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= cart.size()) {
            MenuItem item = (MenuItem) cart.keySet().toArray()[itemNumber - 1];
            int quantity = 0;
            while (true) {
                System.out.println("Enter new quantity (must be positive, or 0 to remove):");
                try {
                    quantity = scanner.nextInt();
                    if (quantity < 0) {
                        System.out.println("Error: Quantity cannot be negative. Please try again.");
                        continue;
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.nextLine(); // Clear invalid input
                }
            }
            scanner.nextLine(); // Consume newline

            if (quantity > 0) {
                cart.put(item, quantity);
                cartStorage.saveCart(cart);
                System.out.println("Item quantity updated.");
            } else {
                cart.remove(item);
                cartStorage.saveCart(cart);
                System.out.println("Item removed from cart.");
            }
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    void removeItemFromCart(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        displayCart();
        System.out.println("Enter item number to remove from cart:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= cart.size()) {
            MenuItem item = (MenuItem) cart.keySet().toArray()[itemNumber - 1];
            cart.remove(item);
            cartStorage.saveCart(cart);
            System.out.println("Item removed from cart.");
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    void viewCartTotal() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        double total = 0;
        for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        System.out.println("Total price of items in cart: $" + total);
    }

    private void checkout(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("Enter your payment details:");
        String paymentDetails = scanner.nextLine();
        System.out.println("Enter your delivery address:");
        String deliveryAddress = scanner.nextLine();
        Order order = new Order(user.getLogin_credentials(), user.Premium_status());
        order.setPaymentDetails(paymentDetails);
        order.setDeliveryAddress(deliveryAddress);

        // Remove the VIP check here since we already have it from User
        //Order order = new Order(user.getLogin_credentials(), user.Premium_status());
        for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                order.addItem(entry.getKey());
            }
        }

        System.out.println("Enter any special requests (or press Enter to skip):");
        String specialRequest = scanner.nextLine();
        order.setSpecialRequest(specialRequest);

        orderManager.addOrder(order);
        cart.clear();
        cartStorage.clearCart();
        System.out.println("Order placed successfully!");
    }

    private void displayCart() {
        int index = 1;
        for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
            System.out.println(index + ". " + entry.getKey() + " - Quantity: " + entry.getValue());
            index++;
        }
    }

    private void viewOrderHistory() {
        List<String> history = orderManager.getUserOrderHistory(user.getLogin_credentials());
        if (history.isEmpty()) {
            System.out.println("No order history found.");
        } else {
            System.out.println("Order History for " + user.getLogin_credentials() + ":");
            for (String line : history) {
                System.out.println(line);
            }
        }
    }

    private void viewOrderStatus(Scanner scanner) {
        System.out.println("Enter order number to view status:");
        int orderNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline
    
        List<Order> orderHistory = orderManager.getOrderHistory();
        if (orderNumber > 0 && orderNumber <= orderHistory.size()) {
            Order order = orderHistory.get(orderNumber - 1);
            System.out.println("Order Status: " + order.getStatus());
        } else {
            System.out.println("Invalid order number. Please try again.");
        }
    }

    private void cancelOrder(Scanner scanner) {
        System.out.println("Enter order number to cancel:");
        int orderNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Order> pendingOrders = orderManager.getPendingOrders();
        if (orderNumber > 0 && orderNumber <= pendingOrders.size()) {
            Order order = pendingOrders.get(orderNumber - 1);
            if (order.getStatus().equals("Completed")) {
                System.out.println("Order cannot be canceled as it is already completed.");
            } else {
                orderManager.updateOrderStatus(order, "Cancelled");
                System.out.println("Order canceled successfully!");
            }
        } else {
            System.out.println("Invalid order number. Please try again.");
        }
    }

    private void leaveReview(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to leave a review:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            MenuItem item = menu.getItems().get(itemNumber - 1);
            System.out.println("Enter your review:");
            String review = scanner.nextLine();
            item.addReview(review);
            System.out.println("Review added successfully!");
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    private void viewReviews(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to view reviews:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            MenuItem item = menu.getItems().get(itemNumber - 1);
            List<String> reviews = item.getReviews();
            if (reviews.isEmpty()) {
                System.out.println("No reviews for this item.");
            } else {
                System.out.println("Reviews for " + item.getName() + ":");
                for (String review : reviews) {
                    System.out.println("- " + review);
                }
            }
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }
}
class Admin {
    private Menu menu;
    private OrderManager orderManager;

    public Admin(Menu menu, OrderManager orderManager) {
        this.menu = menu;
        this.orderManager = orderManager;
    }

    public void adminInterface(Scanner scanner) {
        while (true) {
            System.out.println("Admin Interface");
            System.out.println("1. Add Menu Item");
            System.out.println("2. Update Menu Item");
            System.out.println("3. Remove Menu Item");
            System.out.println("4. View Pending Orders");
            System.out.println("5. Update Order Status");
            System.out.println("6. Process Refunds");
            System.out.println("7. Generate Daily Sales Report");
            System.out.println("8. View Reviews");
            System.out.println("9. BYE");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addMenuItem(scanner);
                    break;
                case 2:
                    updateMenuItem(scanner);
                    break;
                case 3:
                    removeMenuItem(scanner);
                    break;
                case 4:
                    viewPendingOrders();
                    break;
                case 5:
                    updateOrderStatus(scanner);
                    break;
                case 6:
                    processRefund(scanner);
                    break;
                case 7:
                    generateDailySalesReport();
                    break;
                case 8:
                    viewReviews(scanner);
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addMenuItem(Scanner scanner) {
        System.out.println("Enter item name:");
        String name = scanner.nextLine();
        System.out.println("Enter item price:");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.println("Enter item category:");
        String category = scanner.nextLine();

        boolean available = false;
        while (true) {
            System.out.println("Is the item available? (true/false):");
            String availableInput = scanner.nextLine();
            if (availableInput.equalsIgnoreCase("true")) {
                available = true;
                break;
            } else if (availableInput.equalsIgnoreCase("false")) {
                available = false;
                break;
            } else {
                System.out.println("Invalid input. Please enter 'true' or 'false'.");
            }
        }

        MenuItem item = new MenuItem(name, price, category, available);
        if (!available) {
            System.out.println("Item can't be added to the menu as it is WILL BE AVAILABLE SOON SIR");
        } else {
            menu.addItem(item);
            System.out.println("Item added successfully!");
        }
    }

    private void updateMenuItem(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to update:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            System.out.println("Enter new item name:");
            String name = scanner.nextLine();
            System.out.println("Enter new item price:");
            double price = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            System.out.println("Enter new item category:");
            String category = scanner.nextLine();
            System.out.println("Is the item available? (true/false):");
            boolean available = scanner.nextBoolean();
            scanner.nextLine(); // Consume newline

            MenuItem item = new MenuItem(name, price, category, available);
            menu.updateItem(itemNumber - 1, item);
            System.out.println("Item updated successfully!");
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    private void removeMenuItem(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to remove:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            MenuItem removedItem = menu.getItems().get(itemNumber - 1);
            menu.removeItem(itemNumber - 1);
            System.out.println("Item removed successfully!");

            // Update pending orders containing the removed item to "Denied"
            List<Order> pendingOrders = orderManager.getPendingOrders();
            for (Order order : pendingOrders) {
                if (order.getItems().contains(removedItem)) {
                    orderManager.updateOrderStatus(order, "Denied");
                }
            }
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }

    private void viewPendingOrders() {
        List<Order> pendingOrders = orderManager.getPendingOrders();
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders.");
        } else {
            for (Order order : pendingOrders) {
                System.out.println(order);
            }
        }
    }

    private void updateOrderStatus(Scanner scanner) {
        viewPendingOrders();
        System.out.println("Enter order number to update status:");
        int orderNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Order> pendingOrders = orderManager.getPendingOrders();
        if (orderNumber > 0 && orderNumber <= pendingOrders.size()) {
            Order order = pendingOrders.get(orderNumber - 1);
            System.out.println("Enter new status (e.g., Preparing, Out for Delivery, Completed, Denied):");
            String status = scanner.nextLine();
            orderManager.updateOrderStatus(order, status);
            System.out.println("Order status updated successfully!");
        } else {
            System.out.println("Invalid order number. Please try again.");
        }
    }

    private void processRefund(Scanner scanner) {
        viewPendingOrders();
        System.out.println("Enter order number to process refund:");
        int orderNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Order> pendingOrders = orderManager.getPendingOrders();
        if (orderNumber > 0 && orderNumber <= pendingOrders.size()) {
            Order order = pendingOrders.get(orderNumber - 1);
            orderManager.processRefund(order);
            System.out.println("Refund processed successfully!");
        } else {
            System.out.println("Invalid order number. Please try again.");
        }
    }

    private void generateDailySalesReport() {
        List<Order> orderHistory = orderManager.getOrderHistory();
        double totalSales = 0;
        Map<String, Integer> itemCount = new HashMap<>();

        for (Order order : orderHistory) {
            if ("Completed".equals(order.getStatus())) {
                for (MenuItem item : order.getItems()) {
                    totalSales += item.getPrice();
                    itemCount.put(item.getName(), itemCount.getOrDefault(item.getName(), 0) + 1);
                }
            }
        }

        System.out.println("Daily Sales Report:");
        System.out.println("Total Sales: aed" + totalSales);
        System.out.println("Most Popular Items:");
        itemCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue() + " orders"));
    }

    private void viewReviews(Scanner scanner) {
        menu.displayMenu();
        System.out.println("Enter item number to view reviews:");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (itemNumber > 0 && itemNumber <= menu.getItems().size()) {
            MenuItem item = menu.getItems().get(itemNumber - 1);
            List<String> reviews = item.getReviews();
            if (reviews.isEmpty()) {
                System.out.println("No reviews for this item.");
            } else {
                System.out.println("Reviews for " + item.getName() + ":");
                for (String review : reviews) {
                    System.out.println("- " + review);
                }
            }
        } else {
            System.out.println("Invalid item number. Please try again.");
        }
    }
}