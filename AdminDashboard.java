import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JPanel {
    private User currentUser;
    private UserManager userManager;
    private BookManager bookManager;
    private ActivityLogger activityLogger;
    
    private JTabbedPane tabbedPane;
    private JTable usersTable;
    private JTable logsTable;
    private JTable requestsTable;
    
    // Colors
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    
    public AdminDashboard(User user, UserManager um, BookManager bm, ActivityLogger al) {
        this.currentUser = user;
        this.userManager = um;
        this.bookManager = bm;
        this.activityLogger = al;
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        createHeader();
        createTabs();
        createFooter();
        
        refreshData();
    }
    
    private void createHeader() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel welcomeLabel = new JLabel("Admin Dashboard - Welcome, " + currentUser.getName());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setForeground(Color.WHITE);
        
        JLabel roleLabel = new JLabel("Role: " + currentUser.getRole() + " | Status: " + currentUser.getStatus());
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        roleLabel.setForeground(Color.WHITE);
        
        headerPanel.add(welcomeLabel, BorderLayout.NORTH);
        headerPanel.add(roleLabel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private void createTabs() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // User management tab
        tabbedPane.addTab("👥 User Management", createUserManagementTab());
        
        // System logs tab
        tabbedPane.addTab("📊 System Logs", createSystemLogsTab());
        
        // Pending requests tab
        tabbedPane.addTab("⏳ Pending Requests", createPendingRequestsTab());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createUserManagementTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton refreshButton = createStyledButton("Refresh", PRIMARY_COLOR);
        JButton addUserButton = createStyledButton("Add User", SUCCESS_COLOR);
        
        refreshButton.addActionListener(e -> refreshData());
        addUserButton.addActionListener(e -> showAddUserDialog());
        
        controlPanel.add(refreshButton);
        controlPanel.add(addUserButton);
        
        // Users table
        String[] columnNames = {"Username", "Name", "Role", "Status", "Warnings", "Fines", "Actions"};
        usersTable = new JTable(new DefaultTableModel(columnNames, 0));
        usersTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(usersTable);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createSystemLogsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton refreshButton = createStyledButton("Refresh", PRIMARY_COLOR);
        JButton exportButton = createStyledButton("Export", SUCCESS_COLOR);
        
        refreshButton.addActionListener(e -> refreshData());
        exportButton.addActionListener(e -> exportLogs());
        
        controlPanel.add(refreshButton);
        controlPanel.add(exportButton);
        
        // Logs table
        String[] columnNames = {"Timestamp", "User", "Action", "Description"};
        logsTable = new JTable(new DefaultTableModel(columnNames, 0));
        logsTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(logsTable);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createPendingRequestsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JTabbedPane requestTabs = new JTabbedPane();
        requestTabs.addTab("Borrow Requests", createBorrowRequestsTab());
        requestTabs.addTab("Purchase Requests", createPurchaseRequestsTab());
        requestTabs.addTab("Return Requests", createReturnRequestsTab());
        
        panel.add(requestTabs, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createBorrowRequestsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"User", "Book", "Duration", "Request Date", "Actions"};
        requestsTable = new JTable(new DefaultTableModel(columnNames, 0));
        requestsTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(requestsTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createPurchaseRequestsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"User", "Book", "Price", "Request Date", "Actions"};
        JTable table = new JTable(new DefaultTableModel(columnNames, 0));
        table.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createReturnRequestsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"User", "Book", "Return Date", "Actions"};
        JTable table = new JTable(new DefaultTableModel(columnNames, 0));
        table.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private void createFooter() {
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(236, 240, 241));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton logoutButton = createStyledButton("Logout", DANGER_COLOR);
        logoutButton.addActionListener(e -> logout());
        
        footerPanel.add(logoutButton);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void showAddUserDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New User", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        
        JTextField userField = new JTextField(20);
        JPasswordField passField = new JPasswordField(20);
        JTextField nameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"USER", "LIBRARIAN", "ADMIN"});
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        formPanel.add(userField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(passField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        formPanel.add(roleCombo, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add User");
        JButton cancelButton = new JButton("Cancel");
        
        addButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String fullName = nameField.getText();
            String email = emailField.getText();
            String roleStr = (String) roleCombo.getSelectedItem();
            
            if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (userManager.userExists(username)) {
                JOptionPane.showMessageDialog(dialog, "Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                UserRole role = UserRole.valueOf(roleStr);
                User newUser = new User(username, password, fullName, role, email, "");
                userManager.addUser(newUser);
                
                JOptionPane.showMessageDialog(dialog, "User added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                refreshData();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid role selected", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
    
    private void exportLogs() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export System Logs");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            // Implementation for exporting logs
            JOptionPane.showMessageDialog(this, "Export functionality to be implemented", "Export", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void refreshData() {
        // Refresh users table
        List<User> users = userManager.getAllUsers();
        updateUsersTable(users);
        
        // Refresh logs table
        List<Activity> activities = activityLogger.getAllActivities();
        updateLogsTable(activities);
        
        // Refresh requests table
        List<BorrowRequest> borrowRequests = userManager.getAllBorrowRequests();
        updateRequestsTable(borrowRequests);
    }
    
    private void updateUsersTable(List<User> users) {
        DefaultTableModel model = (DefaultTableModel) usersTable.getModel();
        model.setRowCount(0);
        
        for (User user : users) {
            Object[] row = {
                user.getUsername(),
                user.getName(),
                user.getRole(),
                user.getStatus(),
                user.getWarnings(),
                user.getFines(),
                createUserActionButtons(user)
            };
            model.addRow(row);
        }
    }
    
    private JPanel createUserActionButtons(User user) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton editButton = new JButton("Edit");
        editButton.setFont(new Font("Arial", Font.PLAIN, 12));
        editButton.setBackground(PRIMARY_COLOR);
        editButton.setForeground(Color.WHITE);
        editButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        JButton fineButton = new JButton("Fine");
        fineButton.setFont(new Font("Arial", Font.PLAIN, 12));
        fineButton.setBackground(WARNING_COLOR);
        fineButton.setForeground(Color.WHITE);
        fineButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        JButton banButton = new JButton("Ban");
        banButton.setFont(new Font("Arial", Font.PLAIN, 12));
        banButton.setBackground(DANGER_COLOR);
        banButton.setForeground(Color.WHITE);
        banButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        editButton.addActionListener(e -> editUser(user));
        fineButton.addActionListener(e -> fineUser(user));
        banButton.addActionListener(e -> banUser(user));
        
        buttonPanel.add(editButton);
        buttonPanel.add(fineButton);
        buttonPanel.add(banButton);
        
        return buttonPanel;
    }
    
    private void editUser(User user) {
        // Implementation for editing user
        JOptionPane.showMessageDialog(this, "Edit user functionality to be implemented", "Edit User", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void fineUser(User user) {
        String amountStr = JOptionPane.showInputDialog(this, 
            "Enter fine amount for " + user.getUsername() + ":", 
            "Fine User", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (amountStr != null && !amountStr.isEmpty()) {
            try {
                double amount = Double.parseDouble(amountStr);
                userManager.addFine(user, amount);
                JOptionPane.showMessageDialog(this, 
                    "Fine applied successfully", 
                    "Fine Applied", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, 
                    "Invalid amount entered", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void banUser(User user) {
        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to ban " + user.getUsername() + "?",
            "Confirm Ban",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (choice == JOptionPane.YES_OPTION) {
            userManager.banUser(user.getUsername());
            JOptionPane.showMessageDialog(this,
                "User banned successfully",
                "User Banned",
                JOptionPane.INFORMATION_MESSAGE);
            refreshData();
        }
    }
    
    private void updateLogsTable(List<Activity> activities) {
        DefaultTableModel model = (DefaultTableModel) logsTable.getModel();
        model.setRowCount(0);
        
        for (Activity activity : activities) {
            Object[] row = {
                activity.getFormattedTimestamp(),
                activity.getUser().getUsername(),
                activity.getAction(),
                activity.getDescription()
            };
            model.addRow(row);
        }
    }
    
    private void updateRequestsTable(List<BorrowRequest> requests) {
        DefaultTableModel model = (DefaultTableModel) requestsTable.getModel();
        model.setRowCount(0);
        
        for (BorrowRequest request : requests) {
            if (request.getStatus() == RequestStatus.PENDING) {
                Object[] row = {
                    request.getUser().getUsername(),
                    request.getBook().getTitle(),
                    request.getDurationDays() + " days",
                    request.getRequestDate().toString(),
                    createRequestActionButtons(request)
                };
                model.addRow(row);
            }
        }
    }
    
    private JPanel createRequestActionButtons(BorrowRequest request) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton approveButton = new JButton("Approve");
        approveButton.setFont(new Font("Arial", Font.PLAIN, 12));
        approveButton.setBackground(SUCCESS_COLOR);
        approveButton.setForeground(Color.WHITE);
        approveButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        JButton declineButton = new JButton("Decline");
        declineButton.setFont(new Font("Arial", Font.PLAIN, 12));
        declineButton.setBackground(DANGER_COLOR);
        declineButton.setForeground(Color.WHITE);
        declineButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        approveButton.addActionListener(e -> approveRequest(request));
        declineButton.addActionListener(e -> declineRequest(request));
        
        buttonPanel.add(approveButton);
        buttonPanel.add(declineButton);
        
        return buttonPanel;
    }
    
    private void approveRequest(BorrowRequest request) {
        userManager.approveBorrow(request.getUser().getUsername());
        JOptionPane.showMessageDialog(this,
            "Borrow request approved for " + request.getUser().getUsername(),
            "Request Approved",
            JOptionPane.INFORMATION_MESSAGE);
        refreshData();
    }
    
    private void declineRequest(BorrowRequest request) {
        userManager.declineBorrow(request.getUser().getUsername());
        JOptionPane.showMessageDialog(this,
            "Borrow request declined for " + request.getUser().getUsername(),
            "Request Declined",
            JOptionPane.INFORMATION_MESSAGE);
        refreshData();
    }
    
    private void logout() {
        if (currentUser != null) {
            activityLogger.logActivity(currentUser, "Logout", "Admin logged out");
        }
        // This should trigger a callback to the main GUI to show login panel
        JOptionPane.showMessageDialog(this, "Logout functionality to be implemented", "Logout", JOptionPane.INFORMATION_MESSAGE);
    }
}
