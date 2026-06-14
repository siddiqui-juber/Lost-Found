import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.text.SimpleDateFormat;

public class DashboardFrame extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    // Modern Colors
    private final Color primaryColor = new Color(26, 115, 232); // Google Blue
    private final Color primaryHoverColor = new Color(21, 87, 176);
    private final Color darkColor = new Color(32, 33, 36);
    private final Color textMutedColor = new Color(95, 99, 104);
    private final Color sidebarBgColor = new Color(44, 62, 80); // Dark Slate Blue
    private final Color sidebarBtnHover = new Color(52, 73, 94);
    private final Color sidebarBtnSelected = new Color(41, 128, 185);
    private final Color bodyBgColor = new Color(240, 244, 249);
    private final Color cardBgColor = Color.WHITE;
    private final Color borderColor = new Color(218, 220, 224);

    // Modern Fonts
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
    private final Font subtitleFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font sectionFont = new Font("Segoe UI", Font.BOLD, 16);
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
    private final Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);
    
    // Sidebar Navigation Buttons
    private SidebarButton btnOverview;
    private SidebarButton btnLost;
    private SidebarButton btnFound;
    private SidebarButton btnSearch;
    
    // Stat labels on Overview panel
    private JLabel lblTotalCount;
    private JLabel lblLostCount;
    private JLabel lblFoundCount;
    private DefaultTableModel recentTableModel;
    
    // Search panel elements
    private DefaultTableModel searchTableModel;
    private JTable searchTable;

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Lost & Found Management System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 650);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(950, 580));
        
        // Layout structure: Left Sidebar & Center Main Content
        setLayout(new BorderLayout());
        
        // 1. Sidebar Panel
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);
        
        // 2. Main Content Wrapper
        JPanel mainWrapper = new JPanel(new BorderLayout());
        mainWrapper.setBackground(bodyBgColor);
        
        // Top Header
        JPanel header = createHeader();
        mainWrapper.add(header, BorderLayout.NORTH);
        
        // Center Content using CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(bodyBgColor);
        
        // Add modules to card panel
        contentPanel.add(createOverviewPanel(), "OVERVIEW");
        contentPanel.add(createAddItemPanel("LOST"), "ADD_LOST");
        contentPanel.add(createAddItemPanel("FOUND"), "ADD_FOUND");
        contentPanel.add(createSearchPanel(), "SEARCH");
        
        mainWrapper.add(contentPanel, BorderLayout.CENTER);
        add(mainWrapper, BorderLayout.CENTER);
        
        // Default card
        showCard("OVERVIEW");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 650));
        sidebar.setBackground(sidebarBgColor);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        // Brand / Logo Panel
        JLabel brandIcon = new JLabel("🔍");
        brandIcon.setFont(new Font("Segoe UI", Font.PLAIN, 40));
        brandIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandIcon.setForeground(Color.WHITE);
        
        JLabel brandName = new JLabel("Lost & Found");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        brandName.setForeground(Color.WHITE);
        brandName.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel brandSub = new JLabel("Management System");
        brandSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        brandSub.setForeground(new Color(189, 195, 199));
        brandSub.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        sidebar.add(brandIcon);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(brandName);
        sidebar.add(brandSub);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));

        // Navigation Buttons
        btnOverview = createSidebarButton("Dashboard Overview", "OVERVIEW");
        btnLost = createSidebarButton("Report Lost Item", "ADD_LOST");
        btnFound = createSidebarButton("Report Found Item", "ADD_FOUND");
        btnSearch = createSidebarButton("Search & View Items", "SEARCH");
        
        sidebar.add(btnOverview);
        sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        sidebar.add(btnLost);
        sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        sidebar.add(btnFound);
        sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        sidebar.add(btnSearch);
        
        // Log out button at bottom
        sidebar.add(Box.createVerticalGlue());
        
        JButton btnLogout = new JButton("Logout 🚪");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogout.setForeground(new Color(231, 76, 60));
        btnLogout.setBackground(sidebarBgColor);
        btnLogout.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        btnLogout.setMaximumSize(new Dimension(250, 45));
        btnLogout.setContentAreaFilled(false);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnLogout.setForeground(new Color(242, 38, 19));
            }
            public void mouseExited(MouseEvent e) {
                btnLogout.setForeground(new Color(231, 76, 60));
            }
        });
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        
        sidebar.add(btnLogout);
        
        return sidebar;
    }

    private SidebarButton createSidebarButton(String text, String cardName) {
        SidebarButton btn = new SidebarButton(text);
        btn.addActionListener(e -> showCard(cardName));
        return btn;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, borderColor),
                new EmptyBorder(15, 30, 15, 30)
        ));
        
        JLabel lblWelcome = new JLabel("Welcome back, " + currentUser.getFullName());
        lblWelcome.setFont(sectionFont);
        lblWelcome.setForeground(darkColor);
        
        JLabel lblRole = new JLabel("Role: User (" + currentUser.getUsername() + ")");
        lblRole.setFont(subtitleFont);
        lblRole.setForeground(textMutedColor);
        
        JPanel userInfoPanel = new JPanel(new GridLayout(2, 1));
        userInfoPanel.setBackground(Color.WHITE);
        userInfoPanel.add(lblWelcome);
        userInfoPanel.add(lblRole);
        
        header.add(userInfoPanel, BorderLayout.WEST);
        
        // System status timestamp on the right
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy");
        JLabel lblDate = new JLabel("📅 Date: " + sdf.format(new java.util.Date()));
        lblDate.setFont(subtitleFont);
        lblDate.setForeground(textMutedColor);
        header.add(lblDate, BorderLayout.EAST);
        
        return header;
    }

    private void showCard(String cardName) {
        cardLayout.show(contentPanel, cardName);
        
        // Reset navigation buttons selection
        btnOverview.setSelected(false);
        btnLost.setSelected(false);
        btnFound.setSelected(false);
        btnSearch.setSelected(false);
        
        // Highlight active button
        switch (cardName) {
            case "OVERVIEW":
                btnOverview.setSelected(true);
                refreshOverviewData();
                break;
            case "ADD_LOST":
                btnLost.setSelected(true);
                break;
            case "ADD_FOUND":
                btnFound.setSelected(true);
                break;
            case "SEARCH":
                btnSearch.setSelected(true);
                refreshSearchData("", "All", "All");
                break;
        }
    }

    // ----------------------------------------------------
    // Panel 1: Dashboard Overview
    // ----------------------------------------------------
    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(bodyBgColor);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));

        // Stats Cards Container
        JPanel statsContainer = new JPanel(new GridLayout(1, 3, 20, 0));
        statsContainer.setBackground(bodyBgColor);

        // Stats boxes
        lblTotalCount = new JLabel("0", SwingConstants.CENTER);
        JPanel cardTotal = createStatCard("Total Items Reported", lblTotalCount, new Color(41, 128, 185));

        lblLostCount = new JLabel("0", SwingConstants.CENTER);
        JPanel cardLost = createStatCard("Active Lost Items", lblLostCount, new Color(231, 76, 60));

        lblFoundCount = new JLabel("0", SwingConstants.CENTER);
        JPanel cardFound = createStatCard("Active Found Items", lblFoundCount, new Color(46, 204, 113));

        statsContainer.add(cardTotal);
        statsContainer.add(cardLost);
        statsContainer.add(cardFound);
        panel.add(statsContainer, BorderLayout.NORTH);

        // Recent items table container
        JPanel tableContainer = new JPanel(new BorderLayout(10, 10));
        tableContainer.setBackground(cardBgColor);
        tableContainer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(15, 20, 15, 20)
        ));

        JLabel tblTitle = new JLabel("Recently Reported Items");
        tblTitle.setFont(sectionFont);
        tblTitle.setForeground(darkColor);
        tableContainer.add(tblTitle, BorderLayout.NORTH);

        String[] columns = {"ID", "Item Name", "Category", "Status", "Date", "Location"};
        recentTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable recentTable = new JTable(recentTableModel);
        recentTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        recentTable.setRowHeight(25);
        recentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        recentTable.getTableHeader().setBackground(new Color(245, 246, 248));
        
        JScrollPane scrollPane = new JScrollPane(recentTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        panel.add(tableContainer, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(cardBgColor);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                BorderFactory.createMatteBorder(5, 0, 0, 0, accentColor)
        ));
        card.setPreferredSize(new Dimension(200, 120));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(labelFont);
        titleLabel.setForeground(textMutedColor);
        titleLabel.setBorder(new EmptyBorder(15, 0, 5, 0));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(darkColor);
        valueLabel.setBorder(new EmptyBorder(0, 0, 15, 0));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void refreshOverviewData() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Count total
            String q1 = "SELECT COUNT(*) FROM items";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(q1)) {
                if (rs.next()) lblTotalCount.setText(String.valueOf(rs.getInt(1)));
            }
            
            // Count lost
            String q2 = "SELECT COUNT(*) FROM items WHERE status = 'LOST'";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(q2)) {
                if (rs.next()) lblLostCount.setText(String.valueOf(rs.getInt(1)));
            }

            // Count found
            String q3 = "SELECT COUNT(*) FROM items WHERE status = 'FOUND'";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(q3)) {
                if (rs.next()) lblFoundCount.setText(String.valueOf(rs.getInt(1)));
            }

            // Load recent table (limit 5)
            recentTableModel.setRowCount(0);
            String q4 = "SELECT id, name, category, status, date_reported, location FROM items ORDER BY id DESC LIMIT 5";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(q4)) {
                while (rs.next()) {
                    recentTableModel.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("category"),
                            rs.getString("status"),
                            rs.getDate("date_reported").toString(),
                            rs.getString("location")
                    });
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // ----------------------------------------------------
    // Panel 2 & 3: Add Lost / Add Found Item Panel
    // ----------------------------------------------------
    private JPanel createAddItemPanel(String itemType) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bodyBgColor);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(cardBgColor);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Report " + (itemType.equals("LOST") ? "Lost" : "Found") + " Item Details");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(darkColor);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(titleLabel, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("Fill out the details accurately to help recovery efforts.");
        subtitle.setFont(subtitleFont);
        subtitle.setForeground(textMutedColor);
        gbc.gridy = 1;
        card.add(subtitle, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // Name
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel nameLabel = new JLabel("Item Name *");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(darkColor);
        card.add(nameLabel, gbc);

        gbc.gridx = 1;
        JTextField nameField = new JTextField();
        nameField.setFont(inputFont);
        nameField.setPreferredSize(new Dimension(300, 35));
        card.add(nameField, gbc);

        // Category
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel catLabel = new JLabel("Category *");
        catLabel.setFont(labelFont);
        catLabel.setForeground(darkColor);
        card.add(catLabel, gbc);

        gbc.gridx = 1;
        String[] categories = {"Electronics", "Books", "Accessories", "Documents", "Clothing", "Personal Items", "Others"};
        JComboBox<String> catBox = new JComboBox<>(categories);
        catBox.setFont(inputFont);
        catBox.setPreferredSize(new Dimension(300, 35));
        card.add(catBox, gbc);

        // Date
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel dateLabel = new JLabel("Date " + (itemType.equals("LOST") ? "Lost" : "Found") + " (YYYY-MM-DD) *");
        dateLabel.setFont(labelFont);
        dateLabel.setForeground(darkColor);
        card.add(dateLabel, gbc);

        gbc.gridx = 1;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        JTextField dateField = new JTextField(sdf.format(new java.util.Date()));
        dateField.setFont(inputFont);
        dateField.setPreferredSize(new Dimension(300, 35));
        card.add(dateField, gbc);

        // Location
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel locLabel = new JLabel("Location *");
        locLabel.setFont(labelFont);
        locLabel.setForeground(darkColor);
        card.add(locLabel, gbc);

        gbc.gridx = 1;
        JTextField locField = new JTextField();
        locField.setFont(inputFont);
        locField.setPreferredSize(new Dimension(300, 35));
        card.add(locField, gbc);

        // Description
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel descLabel = new JLabel("Description & Key Identifiers");
        descLabel.setFont(labelFont);
        descLabel.setForeground(darkColor);
        card.add(descLabel, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JTextArea descArea = new JTextArea(4, 20);
        descArea.setFont(inputFont);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        descScroll.setPreferredSize(new Dimension(300, 80));
        card.add(descScroll, gbc);

        // Contact Info
        gbc.gridx = 0;
        gbc.gridy = 7;
        JLabel contactLabel = new JLabel("Reporter Contact Info *");
        contactLabel.setFont(labelFont);
        contactLabel.setForeground(darkColor);
        card.add(contactLabel, gbc);

        gbc.gridx = 1;
        JTextField contactField = new JTextField(currentUser.getContact());
        contactField.setFont(inputFont);
        contactField.setPreferredSize(new Dimension(300, 35));
        card.add(contactField, gbc);

        // Action Buttons Panel
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        
        ModernButton submitBtn = new ModernButton("Submit Report", primaryColor, primaryHoverColor);
        submitBtn.setFont(buttonFont);
        submitBtn.setPreferredSize(new Dimension(180, 40));
        
        card.add(submitBtn, gbc);

        // Submit logic
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String category = (String) catBox.getSelectedItem();
                String dateStr = dateField.getText().trim();
                String location = locField.getText().trim();
                String description = descArea.getText().trim();
                String contact = contactField.getText().trim();

                if (name.isEmpty() || dateStr.isEmpty() || location.isEmpty() || contact.isEmpty()) {
                    JOptionPane.showMessageDialog(card, "Please fill in all required fields (*)!", "Missing Information", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Validate Date format
                Date sqlDate;
                try {
                    java.util.Date parsedDate = sdf.parse(dateStr);
                    sqlDate = new Date(parsedDate.getTime());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(card, "Invalid date format! Use YYYY-MM-DD.", "Date Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql = "INSERT INTO items (name, category, description, status, date_reported, location, reported_by, contact_info) " +
                                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setString(1, name);
                        pstmt.setString(2, category);
                        pstmt.setString(3, description);
                        pstmt.setString(4, itemType); // "LOST" or "FOUND"
                        pstmt.setDate(5, sqlDate);
                        pstmt.setString(6, location);
                        pstmt.setString(7, currentUser.getFullName());
                        pstmt.setString(8, contact);

                        int rows = pstmt.executeUpdate();
                        if (rows > 0) {
                            JOptionPane.showMessageDialog(card, "Item successfully reported!", "Success", JOptionPane.INFORMATION_MESSAGE);
                            // Clear form
                            nameField.setText("");
                            locField.setText("");
                            descArea.setText("");
                            dateField.setText(sdf.format(new java.util.Date()));
                            
                            // Redirect to overview
                            showCard("OVERVIEW");
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(card, "Failed to submit report. Database Error!", "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add container to panel and center it
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bodyBgColor);
        wrapper.add(card);
        
        panel.add(wrapper, BorderLayout.CENTER);
        return panel;
    }

    // ----------------------------------------------------
    // Panel 4: Search & View Items Panel
    // ----------------------------------------------------
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(bodyBgColor);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));

        // Search options header card
        JPanel filterCard = new JPanel(new GridBagLayout());
        filterCard.setBackground(cardBgColor);
        filterCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 8, 0, 8);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSearch = new JLabel("Search Name:");
        lblSearch.setFont(labelFont);
        lblSearch.setForeground(darkColor);
        gbc.gridx = 0;
        filterCard.add(lblSearch, gbc);

        JTextField txtSearch = new JTextField();
        txtSearch.setFont(inputFont);
        txtSearch.setPreferredSize(new Dimension(130, 30));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        filterCard.add(txtSearch, gbc);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setFont(labelFont);
        lblStatus.setForeground(darkColor);
        gbc.gridx = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        filterCard.add(lblStatus, gbc);

        String[] statuses = {"All", "LOST", "FOUND"};
        JComboBox<String> comboStatus = new JComboBox<>(statuses);
        comboStatus.setFont(inputFont);
        comboStatus.setPreferredSize(new Dimension(90, 30));
        gbc.gridx = 3;
        filterCard.add(comboStatus, gbc);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(labelFont);
        lblCategory.setForeground(darkColor);
        gbc.gridx = 4;
        filterCard.add(lblCategory, gbc);

        String[] categories = {"All", "Electronics", "Books", "Accessories", "Documents", "Clothing", "Personal Items", "Others"};
        JComboBox<String> comboCategory = new JComboBox<>(categories);
        comboCategory.setFont(inputFont);
        comboCategory.setPreferredSize(new Dimension(110, 30));
        gbc.gridx = 5;
        filterCard.add(comboCategory, gbc);

        ModernButton btnFilter = new ModernButton("Filter 🔍", primaryColor, primaryHoverColor);
        btnFilter.setFont(buttonFont);
        btnFilter.setPreferredSize(new Dimension(95, 30));
        gbc.gridx = 6;
        gbc.insets = new Insets(0, 15, 0, 0);
        filterCard.add(btnFilter, gbc);

        panel.add(filterCard, BorderLayout.NORTH);

        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(cardBgColor);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(15, 20, 15, 20)
        ));

        String[] columns = {"ID", "Item Name", "Category", "Status", "Date", "Location", "Reported By", "Contact"};
        searchTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        searchTable = new JTable(searchTableModel);
        searchTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchTable.setRowHeight(25);
        searchTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        searchTable.getTableHeader().setBackground(new Color(245, 246, 248));
        searchTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(searchTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Action Panel at bottom
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setBackground(cardBgColor);
        
        ModernButton btnDelete = new ModernButton("Delete Record 🗑️", new Color(231, 76, 60), new Color(192, 57, 43));
        btnDelete.setFont(buttonFont);
        btnDelete.setPreferredSize(new Dimension(160, 35));
        actionPanel.add(btnDelete);
        tablePanel.add(actionPanel, BorderLayout.SOUTH);

        panel.add(tablePanel, BorderLayout.CENTER);

        // Filter Action
        btnFilter.addActionListener(e -> {
            String searchKeyword = txtSearch.getText().trim();
            String status = (String) comboStatus.getSelectedItem();
            String category = (String) comboCategory.getSelectedItem();
            refreshSearchData(searchKeyword, status, category);
        });

        // Delete Action
        btnDelete.addActionListener(e -> {
            int selectedRow = searchTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(panel, "Please select an item from the table to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) searchTable.getValueAt(selectedRow, 0);
            String reportedBy = (String) searchTable.getValueAt(selectedRow, 6);

            // Access Control: Allow delete if user is reporter OR if user is "admin"
            if (!currentUser.getFullName().equalsIgnoreCase(reportedBy) && !currentUser.getUsername().equalsIgnoreCase("admin")) {
                JOptionPane.showMessageDialog(panel, "You can only delete items reported by yourself!", "Permission Denied", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this record?", "Delete Record", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql = "DELETE FROM items WHERE id = ?";
                    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setInt(1, id);
                        pstmt.executeUpdate();
                        JOptionPane.showMessageDialog(panel, "Record successfully deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        // Refresh
                        String searchKeyword = txtSearch.getText().trim();
                        String status = (String) comboStatus.getSelectedItem();
                        String category = (String) comboCategory.getSelectedItem();
                        refreshSearchData(searchKeyword, status, category);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(panel, "Failed to delete record. Database Error!", "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private void refreshSearchData(String keyword, String status, String category) {
        searchTableModel.setRowCount(0);
        
        StringBuilder query = new StringBuilder("SELECT * FROM items WHERE 1=1");
        
        if (!keyword.isEmpty()) {
            query.append(" AND name LIKE ?");
        }
        if (!status.equals("All")) {
            query.append(" AND status = ?");
        }
        if (!category.equals("All")) {
            query.append(" AND category = ?");
        }
        query.append(" ORDER BY id DESC");

        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
                int paramIdx = 1;
                
                if (!keyword.isEmpty()) {
                    pstmt.setString(paramIdx++, "%" + keyword + "%");
                }
                if (!status.equals("All")) {
                    pstmt.setString(paramIdx++, status);
                }
                if (!category.equals("All")) {
                    pstmt.setString(paramIdx++, category);
                }

                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        searchTableModel.addRow(new Object[]{
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("category"),
                                rs.getString("status"),
                                rs.getDate("date_reported").toString(),
                                rs.getString("location"),
                                rs.getString("reported_by"),
                                rs.getString("contact_info")
                        });
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
