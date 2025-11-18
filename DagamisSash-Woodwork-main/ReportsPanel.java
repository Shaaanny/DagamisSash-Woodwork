import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ReportsPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JSpinner datePicker;
    private ArrayList<Report> reports = new ArrayList<>();

    public ReportsPanel() {
        setLayout(new BorderLayout(15,15));
        setBackground(Color.WHITE);

        // Title
        JLabel title = new JLabel("Reports Panel");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // Top Filter Panel
        JPanel filterPanel = new JPanel();
        filterPanel.setBackground(Color.WHITE);
        filterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 5));

        txtSearch = new JTextField(20);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setBorder(BorderFactory.createTitledBorder("Search by Name"));

        // ---- FIXED: Initialize the datePicker ----
        datePicker = new JSpinner(new SpinnerDateModel());
        datePicker.setPreferredSize(new Dimension(150, 40));
        datePicker.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        datePicker.setBorder(BorderFactory.createTitledBorder("Select Date"));

        JButton btnFilter = new JButton("Filter");
        btnFilter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnFilter.setBackground(new Color(33,150,243));
        btnFilter.setForeground(Color.WHITE);
        btnFilter.setFocusPainted(false);
        btnFilter.setCursor(new Cursor(Cursor.HAND_CURSOR));

        filterPanel.add(txtSearch);
        filterPanel.add(datePicker);  // NO MORE NULL
        filterPanel.add(btnFilter);

        add(filterPanel, BorderLayout.SOUTH);

        // Table
        String[] columns = {"ID", "Report Name", "Date", "Status"};
        model = new DefaultTableModel(columns,0){
            public boolean isCellEditable(int row,int col){ return false; }
        };
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionBackground(new Color(220,220,220));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(200,200,200));
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(scroll, BorderLayout.CENTER);

        // Sample Data
        reports.add(new Report(1,"Monthly Sales","2025-11-01","Completed"));
        reports.add(new Report(2,"Inventory Check","2025-11-05","Pending"));
        reports.add(new Report(3,"Employee Performance","2025-11-10","Completed"));
        loadReports();

        // Filter Action
        btnFilter.addActionListener(e -> filterReports());
    }

    private void loadReports(){
        model.setRowCount(0);
        for(Report r : reports){
            model.addRow(new Object[]{r.id, r.name, r.date, r.status});
        }
    }

    private void filterReports(){
        model.setRowCount(0);
        String query = txtSearch.getText().trim().toLowerCase();
        Date selectedDate = (Date) datePicker.getValue();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dateStr = sdf.format(selectedDate);

        for(Report r : reports){
            boolean matchesName = r.name.toLowerCase().contains(query);
            boolean matchesDate = r.date.equals(dateStr);
            if(matchesName && matchesDate){
                model.addRow(new Object[]{r.id, r.name, r.date, r.status});
            }
        }
    }

    static class Report {
        int id;
        String name, date, status;
        public Report(int id,String name,String date,String status){
            this.id = id;
            this.name = name;
            this.date = date;
            this.status = status;
        }
    }
}
