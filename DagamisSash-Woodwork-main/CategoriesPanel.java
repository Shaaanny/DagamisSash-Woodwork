import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class CategoriesPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField categoryField;
    private JButton addBtn, editBtn;
    private ItemsPanel itemsPanel;

    private ArrayList<String> categories = new ArrayList<>();

    public CategoriesPanel() {
        setLayout(null);
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Categories");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(50, 20, 200, 30);
        add(title);

        categoryField = new JTextField();
        categoryField.setBounds(250, 25, 220, 30);
        categoryField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        categoryField.setBorder(new LineBorder(Color.GRAY, 1, true));
        add(categoryField);

        addBtn = createButton("Add", new Color(0, 123, 255));
        addBtn.setBounds(480, 25, 90, 30);
        add(addBtn);

        editBtn = createButton("Edit", new Color(40, 167, 69));
        editBtn.setBounds(580, 25, 90, 30);
        add(editBtn);

        String[] columns = {"ID", "Name", "Action"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return col == 2; }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(33, 33, 33));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(200, 200, 255));
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 80, 900, 500);
        add(scroll);

        // Sample data
        categories.add("Wood");
        categories.add("Metal");
        categories.add("Glass");
        loadCategories();

        addBtn.addActionListener(e -> addCategory());
        editBtn.addActionListener(e -> editCategory());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if (col == 2) {
                    deleteCategory(row);
                } else if (col == 1) {
                    categoryField.setText((String) model.getValueAt(row, 1));
                }
            }
        });
    }

    public void setItemsPanel(ItemsPanel itemsPanel) {
        this.itemsPanel = itemsPanel;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new LineBorder(color.darker(), 1, true));
        return btn;
    }

    public void loadCategories() {
        model.setRowCount(0);
        for (int i = 0; i < categories.size(); i++) {
            model.addRow(new Object[]{i + 1, categories.get(i), "Delete"});
        }
        if (itemsPanel != null) {
            itemsPanel.loadCategories();
        }
    }

    private void addCategory() {
        String name = categoryField.getText().trim();
        if (!name.isEmpty()) {
            categories.add(name);
            categoryField.setText("");
            loadCategories();
        }
    }

    private void editCategory() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String newName = categoryField.getText().trim();
            if (!newName.isEmpty()) {
                categories.set(row, newName);
                categoryField.setText("");
                loadCategories();
            }
        }
    }

    private void deleteCategory(int row) {
        if (row >= 0 && row < categories.size()) {
            categories.remove(row);
            loadCategories();
        }
    }

    public ArrayList<String> getCategories() {
        return new ArrayList<>(categories);
    }
}
