import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleSelection;
    private JButton loginButton, exitButton;

    public Login() {
        setTitle("Dagamis Sash and Woodwork - Login");
        setSize(380, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ===== LOGO & TITLE =====
        JLabel logo = new JLabel("🏠", SwingConstants.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 70));
        logo.setForeground(new Color(66, 133, 244));
        logo.setBounds(0, 30, 380, 80);
        add(logo);

        JLabel title = new JLabel("Dagamis Sash and Woodwork", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        title.setForeground(Color.GRAY);
        title.setBounds(0, 100, 380, 30);
        add(title);

        JLabel welcome = new JLabel("Welcome", SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcome.setBounds(0, 130, 380, 30);
        add(welcome);

        // ===== USERNAME =====
        JLabel userLabel = new JLabel("USERNAME");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        userLabel.setBounds(60, 180, 150, 15);
        add(userLabel);

        usernameField = new JTextField("Username");
        usernameField.setForeground(Color.GRAY);
        usernameField.setBounds(60, 200, 260, 35);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(usernameField);

        usernameField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (usernameField.getText().equals("Username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (usernameField.getText().isEmpty()) {
                    usernameField.setText("Username");
                    usernameField.setForeground(Color.GRAY);
                }
            }
        });

        // ===== PASSWORD =====
        JLabel passLabel = new JLabel("PASSWORD");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        passLabel.setBounds(60, 250, 150, 15);
        add(passLabel);

        passwordField = new JPasswordField("Password");
        passwordField.setForeground(Color.GRAY);
        passwordField.setBounds(60, 270, 260, 35);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setEchoChar((char)0);
        add(passwordField);

        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                String pass = new String(passwordField.getPassword());
                if (pass.equals("Password")) {
                    passwordField.setText("");
                    passwordField.setEchoChar('•');
                    passwordField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                String pass = new String(passwordField.getPassword());
                if (pass.isEmpty()) {
                    passwordField.setText("Password");
                    passwordField.setEchoChar((char)0);
                    passwordField.setForeground(Color.GRAY);
                }
            }
        });

        // ===== ROLE =====
        JLabel roleLabel = new JLabel("LOGIN AS");
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        roleLabel.setBounds(60, 330, 150, 15);
        add(roleLabel);

        roleSelection = new JComboBox<>(new String[]{"Admin", "Cashier"});
        roleSelection.setBounds(60, 350, 260, 35);
        roleSelection.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(roleSelection);

        // ===== BUTTONS =====
        loginButton = new JButton("Log In");
        loginButton.setBounds(60, 400, 260, 40);
        loginButton.setBackground(new Color(66, 133, 244));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginButton.setFocusPainted(false);
        add(loginButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(60, 450, 260, 35);
        exitButton.setBackground(Color.WHITE);
        exitButton.setForeground(Color.GRAY);
        exitButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        exitButton.setBorderPainted(false);
        add(exitButton);

        // ===== ACTIONS =====
        loginButton.addActionListener(e -> login());
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void login() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();
        String role = roleSelection.getSelectedItem().toString();

        if (user.isEmpty() || user.equals("Username") ||
            pass.isEmpty() || pass.equals("Password")) {

            JOptionPane.showMessageDialog(this,
                "Please enter both username and password.",
                "Login Error", JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean valid = false;

        if (role.equals("Admin") && user.equals("admin") && pass.equals("admin")) valid = true;
        if (role.equals("Cashier") && user.equals("cashier") && pass.equals("cashier")) valid = true;

        if (!valid) {
            JOptionPane.showMessageDialog(this,
                "Invalid username or password.",
                "Login Failed", JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // ===== SUCCESS =====
        if (role.equals("Admin")) {
            new AdminDashboard(user, role).setVisible(true);
        } else {
            new CashierDashboard(user, role).setVisible(true);
        }

        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
