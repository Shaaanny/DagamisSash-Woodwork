import java.awt.*; 
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ItemsPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, priceField, stockField;
    private JComboBox<String> categoryDropdown;
    private JButton addBtn;
    private CategoriesPanel categoriesPanel;

    private ArrayList<String> items = new ArrayList<>();

    public ItemsPanel(CategoriesPanel categoriesPanel) {
        this.categoriesPanel = categoriesPanel;
        setLayout(null);
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(50, 20, 200, 30);
        add(title);

        // Labels for each input
        JLabel lblName = new JLabel("Item Name:");
        lblName.setBounds(50, 50, 100, 15);
        add(lblName);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(240, 50, 100, 15);
        add(lblPrice);

        JLabel lblStock = new JLabel("Stock:");
        lblStock.setBounds(350, 50, 100, 15);
        add(lblStock);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(440, 50, 100, 15);
        add(lblCategory);

        // Input Fields
        nameField = new JTextField();
        nameField.setBounds(50, 70, 180, 30);
        add(nameField);

        priceField = new JTextField();
        priceField.setBounds(240, 70, 100, 30);
        add(priceField);

        stockField = new JTextField();
        stockField.setBounds(350, 70, 80, 30);
        add(stockField);

        categoryDropdown = new JComboBox<>();
        categoryDropdown.setBounds(440, 70, 150, 30);
        add(categoryDropdown);

        addBtn = new JButton("Add Item");
        addBtn.setBounds(600, 70, 120, 30);
        add(addBtn);

        // Table
        String[] columns = {"ID", "Name", "Category", "Price", "Stock", "Action"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return col == 5; }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 120, 900, 480);
        add(scroll);

        // Button Actions
        addBtn.addActionListener(e -> addItem());
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if (col == 5) {
                    deleteItem(row);
                }
            }
        });

        loadCategories();
        loadItems();
    }

    public void loadCategories() {
        categoryDropdown.removeAllItems();
        for (String cat : categoriesPanel.getCategories()) {
            categoryDropdown.addItem(cat);
        }
    }

    private void loadItems() {
        model.setRowCount(0);
        for (int i = 0; i < items.size(); i++) {
            model.addRow(new Object[]{i + 1, items.get(i), "Category", "0", "0", "Delete"});
        }
    }

    private void addItem() {
        String name = nameField.getText().trim();
        if (!name.isEmpty()) {
            items.add(name);
            nameField.setText("");
            priceField.setText("");
            stockField.setText("");
            categoryDropdown.setSelectedIndex(0);
            loadItems();
        }
    }

    private void deleteItem(int row) {
        if (row >= 0 && row < items.size()) {
            items.remove(row);
            loadItems();
        }
    }
}
