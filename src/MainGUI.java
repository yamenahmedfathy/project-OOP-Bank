import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankingGUI {
    private JFrame frame;
    private Bank bank;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    public BankingGUI(Bank bank) {
        this.bank = bank;
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Banking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Center the window

        // Set up CardLayout to switch between panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add panels for different screens
        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(createRegistrationPanel(), "Registration");
        mainPanel.add(createCustomerDashboard(), "CustomerDashboard");
        mainPanel.add(createEmployeeDashboard(), "EmployeeDashboard");
        mainPanel.add(createAdminDashboard(), "AdminDashboard");

        frame.add(mainPanel);
        cardLayout.show(mainPanel, "Login");
        frame.setVisible(true);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Banking System Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);

        JTextField usernameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);

        JPasswordField passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(loginButton, gbc);

        JButton registerButton = new JButton("Register");
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(registerButton, gbc);

        // Action listeners
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            User user = bank.login(username, password);
            if (user != null && user.isLoggedIn()) {
                String role = user.getRole();
                if (role.equals("Customer")) {
                    cardLayout.show(mainPanel, "CustomerDashboard");
                } else if (role.equals("Employee")) {
                    cardLayout.show(mainPanel, "EmployeeDashboard");
                    // Set bank for Employee instance
                    if (user instanceof Employee) {
                        ((Employee) user).setBank(bank);
                    }
                } else if (role.equals("Admin")) {
                    cardLayout.show(mainPanel, "AdminDashboard");
                }
                usernameField.setText("");
                passwordField.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        registerButton.addActionListener(e -> cardLayout.show(mainPanel, "Registration"));

        return panel;
    }

    private JPanel createRegistrationPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Customer Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);

        JTextField usernameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);

        JPasswordField passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(passwordField, gbc);

        JLabel nameLabel = new JLabel("Name:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(nameField, gbc);

        JLabel emailLabel = new JLabel("Email:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(emailLabel, gbc);

        JTextField emailField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(emailField, gbc);

        JButton registerButton = new JButton("Register");
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(registerButton, gbc);

        JButton backButton = new JButton("Back to Login");
        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(backButton, gbc);

        // Action listeners
        registerButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();

            if (username.isEmpty() || password.isEmpty() || name.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Customer customer = new Customer(username, password, name, email);
                bank.addUser(customer);
                JOptionPane.showMessageDialog(frame, "Customer registered successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                usernameField.setText("");
                passwordField.setText("");
                nameField.setText("");
                emailField.setText("");
                cardLayout.show(mainPanel, "Login");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, "Registration failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Login"));

        return panel;
    }

    private JPanel createCustomerDashboard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Customer Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JButton openAccountButton = new JButton("Open New Account");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(openAccountButton, gbc);

        JButton viewAccountsButton = new JButton("View Accounts");
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(viewAccountsButton, gbc);

        JButton depositButton = new JButton("Deposit");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(depositButton, gbc);

        JButton withdrawButton = new JButton("Withdraw");
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(withdrawButton, gbc);

        JButton updateProfileButton = new JButton("Update Profile");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(updateProfileButton, gbc);

        JButton logoutButton = new JButton("Logout");
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(logoutButton, gbc);

        // Action listeners (placeholders, to be implemented)
        openAccountButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Open Account functionality to be implemented"));
        viewAccountsButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "View Accounts functionality to be implemented"));
        depositButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Deposit functionality to be implemented"));
        withdrawButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Withdraw functionality to be implemented"));
        updateProfileButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Update Profile functionality to be implemented"));
        logoutButton.addActionListener(e -> {
            // Logout logic: Reset user login status
            for (User user : bank.getUsers()) {
                if (user.isLoggedIn()) {
                    user.logout();
                    break;
                }
            }
            cardLayout.show(mainPanel, "Login");
        });

        return panel;
    }

    private JPanel createEmployeeDashboard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Employee Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JButton createCustomerButton = new JButton("Create Customer Account");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(createCustomerButton, gbc);

        JButton updateProfileButton = new JButton("Update Profile");
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(updateProfileButton, gbc);

        JButton reportButton = new JButton("Generate Report");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(reportButton, gbc);

        JButton logoutButton = new JButton("Logout");
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(logoutButton, gbc);

        // Action listeners (placeholders, to be implemented)
        createCustomerButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Create Customer functionality to be implemented"));
        updateProfileButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Update Profile functionality to be implemented"));
        reportButton.addActionListener(e -> {
            // Find logged-in employee and call report method
            for (User user : bank.getUsers()) {
                if (user.isLoggedIn() && user instanceof Employee) {
                    JTextArea textArea = new JTextArea(10, 40);
                    textArea.setEditable(false);
                    // Redirect console output to text area
                    StringBuilder report = new StringBuilder();
                    report.append("Report:\n");
                    report.append("All Transactions:\n");
                    for (Transaction t : bank.getTransactions()) {
                        report.append(t.getDetails()).append("\n");
                    }
                    report.append("Total number of users: ").append(bank.getUsers().size()).append("\n");
                    textArea.setText(report.toString());
                    JOptionPane.showMessageDialog(frame, new JScrollPane(textArea), "Transaction Report", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
            }
        });
        logoutButton.addActionListener(e -> {
            // Logout logic
            for (User user : bank.getUsers()) {
                if (user.isLoggedIn()) {
                    user.logout();
                    break;
                }
            }
            cardLayout.show(mainPanel, "Login");
        });

        return panel;
    }

    private JPanel createAdminDashboard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JButton createEmployeeButton = new JButton("Create Employee");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(createEmployeeButton, gbc);

        JButton viewCustomerAccountsButton = new JButton("View Customer Accounts");
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(viewCustomerAccountsButton, gbc);

        JButton viewEmployeeAccountsButton = new JButton("View Employee Accounts");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(viewEmployeeAccountsButton, gbc);

        JButton modifySettingsButton = new JButton("Modify System Settings");
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(modifySettingsButton, gbc);

        JButton updateProfileButton = new JButton("Update Profile");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(updateProfileButton, gbc);

        JButton logoutButton = new JButton("Logout");
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(logoutButton, gbc);

        // Action listeners (placeholders, to be implemented)
        createEmployeeButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Create Employee functionality to be implemented"));
        viewCustomerAccountsButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "View Customer Accounts functionality to be implemented"));
        viewEmployeeAccountsButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "View Employee Accounts functionality to be implemented"));
        modifySettingsButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Modify Settings functionality to be implemented"));
        updateProfileButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Update Profile functionality to be implemented"));
        logoutButton.addActionListener(e -> {
            // Logout logic
            for (User user : bank.getUsers()) {
                if (user.isLoggedIn()) {
                    user.logout();
                    break;
                }
            }
            cardLayout.show(mainPanel, "Login");
        });

        return panel;
    }

    public static void main(String[] args) {
        // Initialize Bank and GUI
        SwingUtilities.invokeLater(() -> {
            Bank bank = new Bank();
            // Add initial admin user
            bank.addUser(new Admin("admin", "admin123", "System Admin", "admin@bank.com"));
            new BankingGUI(bank);
        });
    }
}