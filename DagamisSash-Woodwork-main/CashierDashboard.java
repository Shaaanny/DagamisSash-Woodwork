import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CashierDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String username, role; 

    // POS components
    private DefaultTableModel posTableModel;
    private JComboBox<String> itemsCombo;
    private JTextArea receiptArea;
    private double totalAmount = 0.0;

    
    class Item {
        String name;
        double price;
        int stock;

        Item(String n, double p, int s) {
            name = n; price = p; stock = s;
        }
    }

    private java.util.List<Item> itemList = new ArrayList<>();
    private java.util.List<String[]> salesHistory = new ArrayList<>(); // order#, item, qty, total, date

    
    public CashierDashboard(String username, String role) {
        this.username = username;
        this.role = role;

        initializeItems();
        initComponents();
    }

    // Initialize sample items
    private void initializeItems() {
        itemList.add(new Item("Plywood 1/4", 450, 20));
        itemList.add(new Item("Plywood 1/2", 650, 15));
        itemList.add(new Item("Coco Lumber 2x2", 80, 50));
        itemList.add(new Item("Nails 1 inch", 50, 100));
        itemList.add(new Item("Marine Plywood", 950, 10));
    }

    private void initComponents() {
        setTitle("Dagamis Sash & Woodwork - Cashier Dashboard");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color sidebarColor = new Color(25, 25, 25);
        Color sidebarHover = new Color(50, 50, 50);
        Color headerColor = new Color(40, 40, 40);

        // ========================= SIDEBAR =========================
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(230, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel(" Cashier Panel", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setBorder(BorderFactory.createEmptyBorder(25,10,25,10));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);

        JButton posBtn = createSidebarButton(" POS", sidebarColor, sidebarHover);
        JButton transBtn = createSidebarButton(" Transactions", sidebarColor, sidebarHover);
        JButton logoutBtn = createSidebarButton(" Logout", sidebarColor, sidebarHover);

        sidebar.add(posBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(transBtn);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logoutBtn);
        sidebar.add(Box.createVerticalStrut(20));

        add(sidebar, BorderLayout.WEST);

        // ========================= HEADER =========================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(headerColor);
        header.setPreferredSize(new Dimension(getWidth(), 55));

        JLabel headerTitle = new JLabel(" Cashier Dashboard");
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerTitle.setBorder(BorderFactory.createEmptyBorder(0,20,0,0));
        header.add(headerTitle, BorderLayout.WEST);

        JLabel userInfo = new JLabel(   username + " | " + role + "   ");
        userInfo.setForeground(Color.WHITE);
        userInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        header.add(userInfo, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ========================= MAIN PANEL =========================
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);

        mainPanel.add(createPOSPanel(), "POS");
        mainPanel.add(createTransactionsPanel(), "TRANS");

        add(mainPanel, BorderLayout.CENTER);

        // ACTIONS
        posBtn.addActionListener(e -> {
            refreshItems();
            cardLayout.show(mainPanel, "POS");
            headerTitle.setText("Cashier Dashboard - POS");
        });
        transBtn.addActionListener(e -> {
            loadTransactions();
            cardLayout.show(mainPanel, "TRANS");
            headerTitle.setText("Cashier Dashboard - Transactions");
        });
        logoutBtn.addActionListener(e -> {
            dispose();                
            new Login().setVisible(true); 
        });

        setVisible(true);
    }

    private JButton createSidebarButton(String text, Color bg, Color hover) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(200, 45));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }

    // ========================= POS PANEL =========================
    private JPanel createPOSPanel() {

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Point of Sale (POS)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(40, 10, 500, 40);
        panel.add(title);

        // Items
        JLabel itemLbl = new JLabel("Item:");
        itemLbl.setBounds(40, 60, 80, 25);
        panel.add(itemLbl);

        itemsCombo = new JComboBox<>();
        itemsCombo.setBounds(100, 60, 300, 30);
        panel.add(itemsCombo);

        refreshItems();

        JLabel qtyLbl = new JLabel("Qty:");
        qtyLbl.setBounds(420, 60, 40, 25);
        panel.add(qtyLbl);

        JSpinner qtySpin = new JSpinner(new SpinnerNumberModel(1,1,999,1));
        qtySpin.setBounds(460, 60, 60, 30);
        panel.add(qtySpin);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(540, 60, 100, 30);
        addBtn.setBackground(Color.BLACK);
        addBtn.setForeground(Color.WHITE);
        panel.add(addBtn);

        // Cart Table
        posTableModel = new DefaultTableModel(new Object[]{"Item", "Price", "Qty", "Total", "Remove"}, 0);
        JTable table = new JTable(posTableModel);
        table.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 110, 620, 300);
        panel.add(scroll);

        // Receipt
        JLabel receiptLbl = new JLabel("Receipt:");
        receiptLbl.setBounds(40, 430, 100, 25);
        panel.add(receiptLbl);

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane receiptScroll = new JScrollPane(receiptArea);
        receiptScroll.setBounds(40, 460, 620, 160);
        panel.add(receiptScroll);

        JLabel totalLbl = new JLabel("Total: ₱0.00");
        totalLbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalLbl.setBounds(700, 110, 300, 30);
        panel.add(totalLbl);

        JButton chkBtn = new JButton("Checkout");
        chkBtn.setBounds(700, 160, 150, 40);
        chkBtn.setBackground(new Color(0, 129, 55));
        chkBtn.setForeground(Color.WHITE);
        panel.add(chkBtn);

        JButton clrBtn = new JButton("Clear Cart");
        clrBtn.setBounds(700, 210, 150, 40);
        clrBtn.setBackground(new Color(200, 30, 30));
        clrBtn.setForeground(Color.WHITE);
        panel.add(clrBtn);

        // Add to cart
        addBtn.addActionListener(e -> {
            int index = itemsCombo.getSelectedIndex();
            if (index < 0) return;

            Item item = itemList.get(index);
            int qty = (int) qtySpin.getValue();

            if (qty > item.stock) {
                JOptionPane.showMessageDialog(panel, "Insufficient stock!");
                return;
            }

            double total = qty * item.price;
            posTableModel.addRow(new Object[]{
                item.name,
                "₱" + String.format("%.2f", item.price),
                qty,
                "₱" + String.format("%.2f", total),
                "❌"
            });

            item.stock -= qty;
            refreshItems();

            totalAmount += total;
            totalLbl.setText("Total: ₱" + String.format("%.2f", totalAmount));
            updateReceipt();
        });

        // Remove row
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                int col = table.getSelectedColumn();

                if (col == 4) {
                    String name = (String) posTableModel.getValueAt(row, 0);
                    int qty = (int) posTableModel.getValueAt(row, 2);
                    double rowTotal = Double.parseDouble(posTableModel.getValueAt(row, 3).toString().replace("₱",""));

                    // Return stock
                    for (Item item : itemList) {
                        if (item.name.equals(name)) {
                            item.stock += qty;
                        }
                    }

                    posTableModel.removeRow(row);

                    totalAmount -= rowTotal;
                    totalLbl.setText("Total: ₱" + String.format("%.2f", totalAmount));
                    updateReceipt();
                }
            }
        });

        // Clear cart
        clrBtn.addActionListener(e -> {
            posTableModel.setRowCount(0);
            totalAmount = 0;
            totalLbl.setText("Total: ₱0.00");
            receiptArea.setText("");
            refreshItems();
        });

        // Checkout
        chkBtn.addActionListener(e -> {
            if (posTableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(panel, "Cart is empty!");
                return;
            }

            String orderNumber = "ORD-" + System.currentTimeMillis();

            // Save to sales history
            for (int i = 0; i < posTableModel.getRowCount(); i++) {
                salesHistory.add(new String[]{
                    orderNumber,
                    posTableModel.getValueAt(i, 0).toString(),
                    posTableModel.getValueAt(i, 2).toString(),
                    posTableModel.getValueAt(i, 3).toString(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date())
                });
            }

            receiptArea.append("\n\n*** PAYMENT SUCCESSFUL ***\nOrder #: " + orderNumber);

            JOptionPane.showMessageDialog(panel, "Checkout successful!");

            posTableModel.setRowCount(0);
            totalAmount = 0;
            totalLbl.setText("Total: ₱0.00");
            refreshItems();
        });

        return panel;
    }

    private JPanel createTransactionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245,245,245));

        JLabel label = new JLabel("Transaction History", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));
        label.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        panel.add(label, BorderLayout.NORTH);

        String[] cols = {"Order #", "Item", "Qty", "Total", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    private void loadTransactions() {
        JPanel panel = (JPanel) mainPanel.getComponent(1);
        JScrollPane scroll = (JScrollPane) panel.getComponent(1);
        JTable table = (JTable) scroll.getViewport().getView();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        for (String[] sale : salesHistory) {
            model.addRow(sale);
        }
    }

    private void refreshItems() {
        itemsCombo.removeAllItems();
        for (Item item : itemList) {
            if (item.stock > 0) itemsCombo.addItem(item.name);
        }
    }

    private void updateReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("DAGAMIS SASH & WOODWORK\n");
        sb.append("=============================\n");
        sb.append("Date: ").append(new Date()).append("\n");
        sb.append("Cashier: ").append(username).append("\n\n");

        for (int i = 0; i < posTableModel.getRowCount(); i++) {
            sb.append(posTableModel.getValueAt(i, 0)).append("  x")
              .append(posTableModel.getValueAt(i, 2)).append("  = ")
              .append(posTableModel.getValueAt(i, 3)).append("\n");
        }

        sb.append("\nTOTAL: ₱").append(String.format("%.2f", totalAmount)).append("\n");
        sb.append("=============================\n");

        receiptArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CashierDashboard("cashier", "Staff"));
    }
}
