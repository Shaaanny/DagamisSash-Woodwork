import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StocksPanel extends JPanel {
    public StocksPanel() {
        setLayout(null);
        setBackground(new Color(230, 230, 230));

        JLabel title = new JLabel("Stocks");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(50, 30, 200, 30);
        add(title);

        String[] columns = {"Item", "Stock", "Adjust"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 100, 1090, 500);
        add(scroll);
    }
}
