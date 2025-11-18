import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InventoryPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private ArrayList<InventoryItem> items = new ArrayList<>();

    public InventoryPanel() {
        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Inventory Panel");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // Top search bar
        JPanel searchPanel = new JPanel(new BorderLayout(5,5));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Inventory"));
        txtSearch = new JTextField();
        JButton btnSearch = new JButton("🔎 Search");
        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(btnSearch, BorderLayout.EAST);
        add(searchPanel, BorderLayout.SOUTH);

        // Table
        String[] columns = {"ID", "Item Name", "Category", "Quantity"};
        model = new DefaultTableModel(columns,0) {
            public boolean isCellEditable(int row,int col){ return false; }
        };
        table = new JTable(model);
        table.setRowHeight(28);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // Sample Data
        items.add(new InventoryItem(1,"Wood Door","Doors",15));
        items.add(new InventoryItem(2,"Office Chair","Furniture",20));
        items.add(new InventoryItem(3,"Window Glass","Windows",50));

        loadItems();

        // Search Action
        btnSearch.addActionListener(e -> search());
    }

    private void loadItems() {
        model.setRowCount(0);
        for(InventoryItem item : items){
            model.addRow(new Object[]{item.id, item.name, item.category, item.quantity});
        }
    }

    private void search() {
        String query = txtSearch.getText().trim().toLowerCase();
        model.setRowCount(0);
        for(InventoryItem item : items){
            if(item.name.toLowerCase().contains(query) || item.category.toLowerCase().contains(query)){
                model.addRow(new Object[]{item.id, item.name, item.category, item.quantity});
            }
        }
    }

    // Inventory Item class
    static class InventoryItem {
        int id;
        String name, category;
        int quantity;
        public InventoryItem(int id,String name,String category,int quantity){
            this.id=id; this.name=name; this.category=category; this.quantity=quantity;
        }
    }
}
