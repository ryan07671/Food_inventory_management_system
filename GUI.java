import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class GUI {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTable menuTable;
    private JTable ordersTable;

    private Menu menu;
    private OrderManager orderManager;

    public GUI(Menu menu, OrderManager orderManager) {
        this.menu = menu;
        this.orderManager = orderManager;
        initialize();
        loadData(); // Load initial data from files
    }

    private void initialize() {
        frame = new JFrame("Byte Me Canteen");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Menu Panel
        JPanel menuPanel = createMenuPanel();
        mainPanel.add(menuPanel, "Menu");

        // Orders Panel
        JPanel ordersPanel = createOrdersPanel();
        mainPanel.add(ordersPanel, "Orders");

        // Navigation Buttons
        JButton viewMenuButton = new JButton("View Menu");
        viewMenuButton.addActionListener(e -> {
            loadData(); // Refresh data when switching to menu
            cardLayout.show(mainPanel, "Menu");
        });

        JButton viewOrdersButton = new JButton("View Pending Orders");
        viewOrdersButton.addActionListener(e -> {
            loadData(); // Refresh data when switching to orders
            cardLayout.show(mainPanel, "Orders");
        });

        JPanel navigationPanel = new JPanel();
        navigationPanel.add(viewMenuButton);
        navigationPanel.add(viewOrdersButton);

        frame.getContentPane().add(navigationPanel, BorderLayout.NORTH);
        frame.getContentPane().add(mainPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columnNames = {"Item Name", "Price", "Availability"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (MenuItem item : menu.getItems()) {
            model.addRow(new Object[]{item.getName(), item.getPrice(), item.isAvailable() ? "Available" : "Not Available"});
        }

        menuTable = new JTable(model);
        menuTable.setDefaultEditor(Object.class, null); // Make the table read-only
        JScrollPane scrollPane = new JScrollPane(menuTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columnNames = {"Order Number", "Items Ordered", "Status"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        List<Order> pendingOrders = orderManager.getPendingOrders();

        for (int i = 0; i < pendingOrders.size(); i++) {
            Order order = pendingOrders.get(i);
            String itemsOrdered = "";
            for (MenuItem item : order.getItems()) {
                itemsOrdered += item.getName() + ", ";
            }
            if (!itemsOrdered.isEmpty()) {
                itemsOrdered = itemsOrdered.substring(0, itemsOrdered.length() - 2); // Remove last comma
            }
            model.addRow(new Object[]{i + 1, itemsOrdered, order.getStatus()});
        }

        ordersTable = new JTable(model);
        ordersTable.setDefaultEditor(Object.class, null); // Make the table read-only
        JScrollPane scrollPane = new JScrollPane(ordersTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadData() {
        // Load menu items and pending orders from files or update them from the CLI.

        // Assuming you have methods in Menu and OrderManager to refresh their data.
        /*menu.loadItemsFromFile(); // Implement this method in your Menu class to load items from a file.
        orderManager.loadPendingOrdersFromFile(); // Implement this method in your OrderManager class.*/

        // Refresh the tables after loading data
        ((DefaultTableModel) menuTable.getModel()).setRowCount(0); // Clear existing rows
        for (MenuItem item : menu.getItems()) {
            ((DefaultTableModel) menuTable.getModel()).addRow(new Object[]{item.getName(), item.getPrice(), item.isAvailable() ? "Available" : "Not Available"});
        }

        ((DefaultTableModel) ordersTable.getModel()).setRowCount(0); // Clear existing rows
        List<Order> pendingOrders = orderManager.getPendingOrders();
        for (int i = 0; i < pendingOrders.size(); i++) {
            Order order = pendingOrders.get(i);
            String itemsOrdered = "";
            for (MenuItem item : order.getItems()) {
                itemsOrdered += item.getName() + ", ";
            }
            if (!itemsOrdered.isEmpty()) {
                itemsOrdered = itemsOrdered.substring(0, itemsOrdered.length() - 2); // Remove last comma
            }
            ((DefaultTableModel) ordersTable.getModel()).addRow(new Object[]{i + 1, itemsOrdered, order.getStatus()});
        }
    }

    public static void main(String[] args) {
        // Sample data initialization
        Menu menu = new Menu();
        OrderManager orderManager = new OrderManager();

        // Populate sample menu items
        menu.addItem(new MenuItem("Burger", 5.0, "Meals", true));
        menu.addItem(new MenuItem("Pizza", 8.0, "Meals", true));

        // Start GUI
        SwingUtilities.invokeLater(() -> new GUI(menu, orderManager));
    }
}

