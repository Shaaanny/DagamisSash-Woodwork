import java.awt.*;
import javax.swing.*;

public class AdminDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel, sidebar, topNavbar;
    private JButton btnDashboard, btnReports, btnInventory, btnItems, btnCategories, btnEmployees, btnLogout;
    private JLabel titleLabel;

    // User info
    private String username, role;

    // Panels
    private InventoryPanel inventoryPanel;
    private ReportsPanel reportsPanel;
    private CategoriesPanel categoriesPanel;
    private ItemsPanel itemsPanel;
    private EmployeePanel employeesPanel;

    public AdminDashboard(String username, String role) {
        this.username = username;
        this.role = role;

        setTitle("Dagamis Sash and Woodwork - Admin Dashboard");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== TOP NAVBAR =====
        topNavbar = new JPanel();
        topNavbar.setPreferredSize(new Dimension(1400, 60));
        topNavbar.setBackground(new Color(245, 245, 245));
        topNavbar.setLayout(new BorderLayout());
        topNavbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        topNavbar.add(titleLabel, BorderLayout.WEST);

        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        profilePanel.setBackground(new Color(245, 245, 245));
        JLabel userInfo = new JLabel( username + " | " + role + "   ");
        userInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        profilePanel.add(userInfo);
        topNavbar.add(profilePanel, BorderLayout.EAST);
        add(topNavbar, BorderLayout.NORTH);

        // ===== SIDEBAR =====
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 740));
        sidebar.setBackground(new Color(255, 255, 255));
        sidebar.setLayout(new GridLayout(10, 1, 0, 5));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(220, 220, 220)));

        btnDashboard = createSidebarButton("Dashboard");
        btnReports = createSidebarButton("Reports");
        btnInventory = createSidebarButton("Inventory");
        btnItems = createSidebarButton("Items");
        btnCategories = createSidebarButton("Categories");
        btnEmployees = createSidebarButton("Employees");
        btnLogout = createSidebarButton("Logout");

        sidebar.add(btnDashboard);
        sidebar.add(btnReports);
        sidebar.add(btnInventory);
        sidebar.add(btnItems);
        sidebar.add(btnCategories);
        sidebar.add(btnEmployees);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // ===== MAIN PANEL =====
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Initialize all panels
        categoriesPanel = new CategoriesPanel();
        itemsPanel = new ItemsPanel(categoriesPanel);  
        categoriesPanel.setItemsPanel(itemsPanel);     
        inventoryPanel = new InventoryPanel();
        reportsPanel = new ReportsPanel();
        employeesPanel = new EmployeePanel();

        // Add panels to card layout
        mainPanel.add(new JPanel(), "dashboard");
        mainPanel.add(reportsPanel, "reports");
        mainPanel.add(inventoryPanel, "inventory");
        mainPanel.add(itemsPanel, "items");
        mainPanel.add(categoriesPanel, "categories");
        mainPanel.add(employeesPanel, "employees");

        add(mainPanel, BorderLayout.CENTER);

        // ===== SIDEBAR BUTTON ACTIONS =====
        btnDashboard.addActionListener(e -> switchPanel("dashboard", "Dashboard"));
        btnReports.addActionListener(e -> switchPanel("reports", "Reports"));
        btnInventory.addActionListener(e -> switchPanel("inventory", "Inventory"));
        btnItems.addActionListener(e -> switchPanel("items", "Items"));
        btnCategories.addActionListener(e -> switchPanel("categories", "Categories"));
        btnEmployees.addActionListener(e -> switchPanel("employees", "Employees"));

        btnLogout.addActionListener(e -> {
            dispose();
            new Login().setVisible(true); 
        });

        setVisible(true);
    }

    private void switchPanel(String panelName, String title) {
        cardLayout.show(mainPanel, panelName);
        titleLabel.setText(title);
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setForeground(new Color(50, 50, 50));
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(15);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        addHoverEffect(btn, new Color(255, 255, 255), new Color(230, 230, 230));
        return btn;
    }

    private void addHoverEffect(JButton btn, Color normal, Color hover) {
        btn.setBackground(normal);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { btn.setBackground(hover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { btn.setBackground(normal); }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard("admin", "Admin"));
    }
}
