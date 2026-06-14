import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginFrame extends JFrame {
    private JPanel cardPanel;
    private CardLayout cardLayout;
    
    // Modern Fonts
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
    private final Font subtitleFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 12);
    private final Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);
    
    // Modern Colors
    private final Color primaryColor = new Color(26, 115, 232); // Google Blue
    private final Color primaryHoverColor = new Color(21, 87, 176);
    private final Color textColor = new Color(32, 33, 36);
    private final Color textMutedColor = new Color(95, 99, 104);
    private final Color bgColor = new Color(240, 244, 249); // Soft light blue-gray
    private final Color cardBgColor = Color.WHITE;
    private final Color borderColor = new Color(218, 220, 224);
    private final Color errorColor = new Color(217, 48, 37);
    private final Color successColor = new Color(19, 115, 51);

    public LoginFrame() {
        setTitle("Lost & Found Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 620);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(bgColor);

        JPanel loginPanel = createLoginPanel();
        JPanel registerPanel = createRegisterPanel();

        cardPanel.add(loginPanel, "LOGIN");
        cardPanel.add(registerPanel, "REGISTER");

        add(cardPanel);
        
        cardLayout.show(cardPanel, "LOGIN");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        
        // Inner card for styling
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardBgColor);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(40, 40, 40, 40)
        ));
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgColor);
        wrapper.add(card);
        panel.add(wrapper, BorderLayout.CENTER);

        // Header Title
        JLabel titleLabel = new JLabel("Welcome Back");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(textColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Log in to report or search items");
        subtitleLabel.setFont(subtitleFont);
        subtitleLabel.setForeground(textMutedColor);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(subtitleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 30)));

        // Form Fields
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(labelFont);
        userLabel.setForeground(textMutedColor);
        
        JTextField userField = new JTextField();
        userField.setFont(inputFont);
        userField.setMaximumSize(new Dimension(350, 40));
        userField.setPreferredSize(new Dimension(350, 40));
        userField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel userPanel = createFieldPanel(userLabel, userField, 65);
        card.add(userPanel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(labelFont);
        passLabel.setForeground(textMutedColor);
        
        JPasswordField passField = new JPasswordField();
        passField.setFont(inputFont);
        passField.setMaximumSize(new Dimension(350, 40));
        passField.setPreferredSize(new Dimension(350, 40));
        passField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel passPanel = createFieldPanel(passLabel, passField, 65);
        card.add(passPanel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        // Error message label
        JLabel errorLabel = new JLabel(" ");
        errorLabel.setFont(subtitleFont);
        errorLabel.setForeground(errorColor);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(errorLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        // Login Button
        ModernButton loginBtn = new ModernButton("Log In", primaryColor, primaryHoverColor);
        loginBtn.setFont(buttonFont);
        loginBtn.setMaximumSize(new Dimension(350, 45));
        loginBtn.setPreferredSize(new Dimension(350, 45));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(loginBtn);
        card.add(Box.createRigidArea(new Dimension(0, 25)));

        // Registration toggle
        JPanel registerTogglePanel = new JPanel();
        registerTogglePanel.setBackground(cardBgColor);
        registerTogglePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        registerTogglePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel noAccountLabel = new JLabel("New user?");
        noAccountLabel.setFont(subtitleFont);
        noAccountLabel.setForeground(textMutedColor);

        JLabel registerLink = new JLabel("Create an account");
        registerLink.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerLink.setForeground(primaryColor);
        registerLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        registerLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                errorLabel.setText(" ");
                userField.setText("");
                passField.setText("");
                cardLayout.show(cardPanel, "REGISTER");
            }
        });

        registerTogglePanel.add(noAccountLabel);
        registerTogglePanel.add(registerLink);
        card.add(registerTogglePanel);

        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    errorLabel.setText("Username and password cannot be empty!");
                    return;
                }

                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
                    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setString(1, username);
                        pstmt.setString(2, password);
                        
                        try (ResultSet rs = pstmt.executeQuery()) {
                            if (rs.next()) {
                                User loggedInUser = new User(
                                    rs.getInt("id"),
                                    rs.getString("username"),
                                    rs.getString("full_name"),
                                    rs.getString("contact")
                                );
                                
                                DashboardFrame dashboard = new DashboardFrame(loggedInUser);
                                dashboard.setVisible(true);
                                dispose();
                            } else {
                                errorLabel.setText("Invalid username or password!");
                            }
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    errorLabel.setText("Database connection failed!");
                }
            }
        });

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardBgColor);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(30, 40, 30, 40)
        ));
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgColor);
        wrapper.add(card);
        panel.add(wrapper, BorderLayout.CENTER);

        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(textColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Join us to track and report items");
        subtitleLabel.setFont(subtitleFont);
        subtitleLabel.setForeground(textMutedColor);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(subtitleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // Form Fields
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(textMutedColor);
        
        JTextField nameField = new JTextField();
        nameField.setFont(inputFont);
        nameField.setMaximumSize(new Dimension(350, 35));
        nameField.setPreferredSize(new Dimension(350, 35));
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel namePanel = createFieldPanel(nameLabel, nameField, 60);
        card.add(namePanel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(labelFont);
        userLabel.setForeground(textMutedColor);
        
        JTextField userField = new JTextField();
        userField.setFont(inputFont);
        userField.setMaximumSize(new Dimension(350, 35));
        userField.setPreferredSize(new Dimension(350, 35));
        userField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel userPanel = createFieldPanel(userLabel, userField, 60);
        card.add(userPanel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(labelFont);
        passLabel.setForeground(textMutedColor);
        
        JPasswordField passField = new JPasswordField();
        passField.setFont(inputFont);
        passField.setMaximumSize(new Dimension(350, 35));
        passField.setPreferredSize(new Dimension(350, 35));
        passField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel passPanel = createFieldPanel(passLabel, passField, 60);
        card.add(passPanel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel contactLabel = new JLabel("Contact Number");
        contactLabel.setFont(labelFont);
        contactLabel.setForeground(textMutedColor);
        
        JTextField contactField = new JTextField();
        contactField.setFont(inputFont);
        contactField.setMaximumSize(new Dimension(350, 35));
        contactField.setPreferredSize(new Dimension(350, 35));
        contactField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        
        JPanel contactPanel = createFieldPanel(contactLabel, contactField, 60);
        card.add(contactPanel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel statusLabel = new JLabel(" ");
        statusLabel.setFont(subtitleFont);
        statusLabel.setForeground(errorColor);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(statusLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        ModernButton registerBtn = new ModernButton("Register", primaryColor, primaryHoverColor);
        registerBtn.setFont(buttonFont);
        registerBtn.setMaximumSize(new Dimension(350, 40));
        registerBtn.setPreferredSize(new Dimension(350, 40));
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(registerBtn);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel loginTogglePanel = new JPanel();
        loginTogglePanel.setBackground(cardBgColor);
        loginTogglePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        loginTogglePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel haveAccountLabel = new JLabel("Already have an account?");
        haveAccountLabel.setFont(subtitleFont);
        haveAccountLabel.setForeground(textMutedColor);

        JLabel loginLink = new JLabel("Log In");
        loginLink.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginLink.setForeground(primaryColor);
        loginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        loginLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                statusLabel.setText(" ");
                nameField.setText("");
                userField.setText("");
                passField.setText("");
                contactField.setText("");
                cardLayout.show(cardPanel, "LOGIN");
            }
        });

        loginTogglePanel.add(haveAccountLabel);
        loginTogglePanel.add(loginLink);
        card.add(loginTogglePanel);

        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fullName = nameField.getText().trim();
                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();
                String contact = contactField.getText().trim();

                if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || contact.isEmpty()) {
                    statusLabel.setForeground(errorColor);
                    statusLabel.setText("All fields are required!");
                    return;
                }

                try (Connection conn = DatabaseConnection.getConnection()) {
                    String checkSql = "SELECT username FROM users WHERE username = ?";
                    try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                        checkStmt.setString(1, username);
                        try (ResultSet rs = checkStmt.executeQuery()) {
                            if (rs.next()) {
                                statusLabel.setForeground(errorColor);
                                statusLabel.setText("Username already exists!");
                                return;
                            }
                        }
                    }

                    String insertSql = "INSERT INTO users (username, password, full_name, contact) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                        insertStmt.setString(1, username);
                        insertStmt.setString(2, password);
                        insertStmt.setString(3, fullName);
                        insertStmt.setString(4, contact);
                        insertStmt.executeUpdate();

                        statusLabel.setForeground(successColor);
                        statusLabel.setText("Account created! Please log in.");
                        
                        nameField.setText("");
                        userField.setText("");
                        passField.setText("");
                        contactField.setText("");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    statusLabel.setForeground(errorColor);
                    statusLabel.setText("Registration failed! DB Error.");
                }
            }
        });

        return panel;
    }

    private JPanel createFieldPanel(JLabel label, JComponent field, int height) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setBackground(cardBgColor);
        fieldPanel.setMaximumSize(new Dimension(350, height));
        fieldPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        fieldPanel.add(label);
        fieldPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        fieldPanel.add(field);

        return fieldPanel;
    }
}
